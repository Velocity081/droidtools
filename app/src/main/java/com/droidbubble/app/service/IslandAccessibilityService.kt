package com.droidbubble.app.service

import android.accessibilityservice.AccessibilityService
import android.app.KeyguardManager
import android.content.Context
import android.media.AudioManager
import android.os.Build
import android.view.KeyEvent
import android.view.accessibility.AccessibilityEvent
import com.droidbubble.app.island.IslandStateManager
import com.droidbubble.app.tools.SystemToolsManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class IslandAccessibilityService : AccessibilityService() {

    companion object {
        private val _isConnected = MutableStateFlow(false)
        val isConnected = _isConnected.asStateFlow()

        var isNotificationShadeOpen: Boolean = false
            private set

        var instance: IslandAccessibilityService? = null
            private set

        fun openNotificationShade(): Boolean {
            return instance?.performGlobalAction(GLOBAL_ACTION_NOTIFICATIONS) ?: false
        }

        fun openQuickSettings(): Boolean {
            return instance?.performGlobalAction(GLOBAL_ACTION_QUICK_SETTINGS) ?: false
        }

        fun toggleSplitScreen(): Boolean {
            return instance?.performGlobalAction(GLOBAL_ACTION_TOGGLE_SPLIT_SCREEN) ?: false
        }
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
        _isConnected.value = true
        val km = getSystemService(Context.KEYGUARD_SERVICE) as? KeyguardManager
        if (km != null) {
            IslandStateManager.setDeviceLocked(km.isKeyguardLocked)
        }
        refreshNotificationShadeState()
        IslandOverlayService.onAccessibilityServiceChanged(this)
    }

    // Android exposes the dismiss-shade action only while the shade is expanded
    // on AOSP. Observe availability, never execute the action or inspect window content.
    private fun refreshNotificationShadeState() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return
        val actionIds = runCatching { systemActions.map { it.id } }.getOrNull() ?: return
        val open = NotificationShadePolicy.isOpen(actionIds)
        if (isNotificationShadeOpen != open) {
            isNotificationShadeOpen = open
            IslandOverlayService.onNotificationShadeChanged()
        }
    }

    override fun onSystemActionsChanged() {
        super.onSystemActionsChanged()
        refreshNotificationShadeState()
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            val km = getSystemService(Context.KEYGUARD_SERVICE) as? KeyguardManager
            if (km != null) {
                IslandStateManager.setDeviceLocked(km.isKeyguardLocked)
            }
            val pkg = runCatching { rootInActiveWindow?.packageName?.toString() }.getOrNull()
                ?: event.packageName?.toString()
                ?: return
            if (pkg == IslandStateManager.dismissedMediaPackage) {
                IslandStateManager.unDismissMedia(pkg)
            }
            NotificationReceiverService.instance?.refreshMedia()
            SystemToolsManager.getInstance(applicationContext).onForegroundAppChanged(pkg)
        }
    }

    override fun onKeyEvent(event: KeyEvent?): Boolean {
        if (event != null && event.action == KeyEvent.ACTION_DOWN) {
            when (event.keyCode) {
                KeyEvent.KEYCODE_VOLUME_UP -> {
                    SystemToolsManager.getInstance(applicationContext)
                        .onVolumeKeyPressed(AudioManager.ADJUST_RAISE)
                }
                KeyEvent.KEYCODE_VOLUME_DOWN -> {
                    SystemToolsManager.getInstance(applicationContext)
                        .onVolumeKeyPressed(AudioManager.ADJUST_LOWER)
                }
            }
        }
        return super.onKeyEvent(event)
    }

    override fun onInterrupt() {}

    override fun onDestroy() {
        super.onDestroy()
        instance = null
        _isConnected.value = false
        isNotificationShadeOpen = false
        IslandOverlayService.onNotificationShadeChanged()
        IslandOverlayService.onAccessibilityServiceChanged(null)
    }
}
