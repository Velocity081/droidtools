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

/** A VPN app's ongoing notification becomes a live card with its own buttons while a VPN is up. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class VpnLiveActivityTest {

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

    private fun broadcast(action: String) =
        PendingIntent.getBroadcast(context, action.hashCode(), Intent(action), PendingIntent.FLAG_IMMUTABLE)

    // --- VPN live activity -------------------------------------------------------------------

    private val vpnPackage = "com.example.vpn"

    private fun installVpnApp() {
        val component = ComponentName(vpnPackage, "$vpnPackage.TunnelService")
        val pm = shadowOf(context.packageManager)
        pm.addOrUpdateService(ServiceInfo().apply {
            packageName = vpnPackage
            name = component.className
            permission = Manifest.permission.BIND_VPN_SERVICE
            applicationInfo = android.content.pm.ApplicationInfo().apply { packageName = vpnPackage }
        })
        pm.addIntentFilterForService(component, IntentFilter("android.net.VpnService"))
    }

    private fun setVpnUp(up: Boolean) {
        val cm = context.getSystemService(ConnectivityManager::class.java)
        val network = ShadowNetwork.newInstance(77)
        if (up) {
            val info = ShadowNetworkInfo.newInstance(NetworkInfo.DetailedState.CONNECTED, ConnectivityManager.TYPE_VPN, 0, true, NetworkInfo.State.CONNECTED)
            shadowOf(cm).addNetwork(network, info)
            val caps = ShadowNetworkCapabilities.newInstance()
            shadowOf(caps).addTransportType(NetworkCapabilities.TRANSPORT_VPN)
            shadowOf(cm).setNetworkCapabilities(network, caps)
        } else {
            shadowOf(cm).clearAllNetworks()
        }
    }

    private fun vpnNotification(): StatusBarNotification {
        val n = Notification.Builder(context, "vpn")
            .setSmallIcon(android.R.drawable.ic_lock_lock)
            .setContentTitle("Connected")
            .setContentText("Server: Dubai #12")
            .setOngoing(true)
            .addAction(Notification.Action.Builder(null, "Pause", broadcast("vpn_pause")).build())
            .addAction(Notification.Action.Builder(null, "Disconnect", broadcast("vpn_stop")).build())
            .build()
        return sbn(vpnPackage, 5, n)
    }

    @Test
    fun vpnAppNotificationBecomesLiveCardWithItsButtons() {
        installVpnApp()
        setVpnUp(true)
        service.onNotificationPosted(vpnNotification())

        val card = IslandStateManager.activeProgress.value
        assertTrue(card != null && card.isVpn)
        assertEquals(listOf("Pause", "Disconnect"), card!!.actions.map { it.title })
        assertEquals("Server: Dubai #12", card.text)
    }

    @Test
    fun vpnAppNotificationIsIgnoredWhileNoVpnIsUp() {
        installVpnApp()
        setVpnUp(false)
        service.onNotificationPosted(vpnNotification())

        assertNull(IslandStateManager.activeProgress.value)
    }

    @Test
    fun ongoingNotificationFromNonVpnAppIsNotAVpnCard() {
        setVpnUp(true)
        service.onNotificationPosted(sbn("com.example.music", 5, vpnNotification().notification))

        assertNull(IslandStateManager.activeProgress.value)
    }

}
