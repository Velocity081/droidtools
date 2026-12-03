package com.droidbubble.app.service

import android.accessibilityservice.AccessibilityService

internal object NotificationShadePolicy {
    fun isOpen(actionIds: Collection<Int>): Boolean =
        AccessibilityService.GLOBAL_ACTION_DISMISS_NOTIFICATION_SHADE in actionIds

    fun shouldHide(enabled: Boolean, shadeOpen: Boolean): Boolean = enabled && shadeOpen
}
