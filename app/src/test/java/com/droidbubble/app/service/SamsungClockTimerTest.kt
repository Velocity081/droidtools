package com.droidbubble.app.service

import android.Manifest
import android.app.Notification
import android.app.PendingIntent
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ServiceInfo
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.NetworkInfo
import android.os.Process
import android.os.SystemClock
import android.os.UserHandle
import android.service.notification.StatusBarNotification
import android.widget.RemoteViews
import androidx.test.core.app.ApplicationProvider
import com.droidbubble.app.island.IslandStateManager
import com.droidbubble.app.model.ActiveTimerState
import com.droidbubble.app.model.IslandSettings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowNetwork
import org.robolectric.shadows.ShadowNetworkCapabilities
import org.robolectric.shadows.ShadowNetworkInfo

/** Replays the timer notifications Samsung Clock posts on a Galaxy S26 Ultra (One UI, Android 17). */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class SamsungClockTimerTest {

    private val context: Context = ApplicationProvider.getApplicationContext()
    private lateinit var service: NotificationReceiverService

    @Before
    fun setUp() {
        IslandStateManager.updateTimerState(ActiveTimerState(isActive = false))
        IslandStateManager.updateProgress(null)
        service = Robolectric.setupService(NotificationReceiverService::class.java)
    }

    @Suppress("DEPRECATION")
    private fun sbn(pkg: String, id: Int, n: Notification) = StatusBarNotification(
        pkg, pkg, id, null, Process.myUid(), 0, 0, n, UserHandle.getUserHandleForUid(Process.myUid()), System.currentTimeMillis(),
    )

    // --- Samsung Clock timer ----------------------------------------------------------------

    private fun broadcast(action: String) =
        PendingIntent.getBroadcast(context, action.hashCode(), Intent(action), PendingIntent.FLAG_IMMUTABLE)

    /** The private chronometer view Samsung Clock ships in `android.ongoingActivityNoti.chronometerRemoteView`. */
    private fun samsungChronometer(base: Long, countDown: Boolean, frozenText: String? = null): RemoteViews {
        val views = Notification.Builder(context, "t")
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setUsesChronometer(true)
            .createContentView()
        val id = context.resources.getIdentifier("chronometer", "id", "android")
        // As on the device: running = counting down to `base`; paused = count-down off, frozen text.
        views.setChronometer(id, base, null, frozenText == null)
        views.setChronometerCountDown(id, countDown)
        if (frozenText != null) views.setTextViewText(id, frozenText)
        return views
    }

    /** Mirrors entry #2/#4 of the dump: title "Timer", no standard chronometer, time only in the private view. */
    private fun samsungTimer(views: RemoteViews, paused: Boolean, id: Int = 0, summary: Boolean = false): StatusBarNotification {
        val builder = Notification.Builder(context, "notification_channel_timer")
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("Timer")
            .setOngoing(true)
        if (summary) {
            builder.setGroup("timer").setGroupSummary(true)
        } else {
            builder.addAction(Notification.Action.Builder(null, "Cancel", broadcast("cancel")).build())
            builder.addAction(Notification.Action.Builder(null, if (paused) "Resume" else "Pause", broadcast(if (paused) "resume" else "pause")).build())
            builder.setGroup("timer")
        }
        val n = builder.build()
        if (!summary) {
            n.extras.putString("android.ongoingActivityNoti.chronometerRemoteViewTag", "timer_ongoing_activity_chronometer")
            n.extras.putParcelable("android.ongoingActivityNoti.chronometerRemoteView", views)
            n.extras.putString("android.ongoingActivityNoti.secondaryInfo", if (paused) "15 m / Paused" else "15 m / 10:17 am")
        }
        return sbn("com.sec.android.app.clockpackage", id, n)
    }

    @Test
    fun runningSamsungTimerShowsItsRealRemainingTime() {
        val end = SystemClock.elapsedRealtime() + 15 * 60_000L
        service.onNotificationPosted(samsungTimer(samsungChronometer(end, countDown = true), paused = false))

        val state = IslandStateManager.activeTimerState.value
        assertTrue(state.isActive)
        assertFalse(state.isPaused)
        assertEquals(15 * 60_000.0, state.computeRemainingMs(SystemClock.elapsedRealtime()).toDouble(), 1_500.0)
    }

    @Test
    fun pausedSamsungTimerKeepsTheFrozenTime() {
        val now = SystemClock.elapsedRealtime()
        service.onNotificationPosted(samsungTimer(samsungChronometer(now, countDown = false, frozenText = "14:56"), paused = true))

        val state = IslandStateManager.activeTimerState.value
        assertTrue(state.isPaused)
        assertEquals(14 * 60_000L + 56_000L, state.remainingMs)
    }

    @Test
    fun groupSummaryPostedAfterTheTimerDoesNotWipeItsButtonsOrTime() {
        val end = SystemClock.elapsedRealtime() + 15 * 60_000L
        service.onNotificationPosted(samsungTimer(samsungChronometer(end, countDown = true), paused = false))
        service.onNotificationPosted(samsungTimer(samsungChronometer(end, countDown = true), paused = false, id = 2147483610, summary = true))

        assertEquals(15 * 60_000.0, IslandStateManager.activeTimerState.value.computeRemainingMs(SystemClock.elapsedRealtime()).toDouble(), 1_500.0)
        // The island's pause button must still reach Samsung Clock's own Pause action.
        IslandStateManager.onTogglePauseTimer?.invoke()
        val sent = shadowOf(context as android.app.Application).broadcastIntents.map { it.action }
        assertTrue("pause action not sent: $sent", "pause" in sent)
    }

}
