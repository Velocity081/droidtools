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

/** RAM, network-speed and FPS polling must stop while the screen is off. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class TelemetryScreenOffTest {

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

    // --- Battery: polling stops with the screen off ---------------------------------------------

    @Test
    fun telemetryPollingPausesWhileScreenIsOffAndResumesAfter() {
        val manager = PersistentWidgetTelemetryManager(context)
        manager.updateSettings(IslandSettings(showRam = true, showNetworkSpeed = true))
        fun job(name: String) = PersistentWidgetTelemetryManager::class.java.getDeclaredField(name)
            .apply { isAccessible = true }.get(manager)

        assertTrue(job("ramJob") != null && job("networkJob") != null)
        manager.setScreenOn(false)
        assertNull(job("ramJob")); assertNull(job("networkJob"))
        manager.setScreenOn(true)
        assertTrue(job("ramJob") != null && job("networkJob") != null)
        manager.stop()
    }
}
