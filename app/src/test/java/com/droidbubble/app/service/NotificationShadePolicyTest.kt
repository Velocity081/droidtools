package com.droidbubble.app.service

import android.accessibilityservice.AccessibilityService
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NotificationShadePolicyTest {
    @Test fun dismissActionSignalsOpenShade() {
        assertTrue(NotificationShadePolicy.isOpen(listOf(
            AccessibilityService.GLOBAL_ACTION_BACK,
            AccessibilityService.GLOBAL_ACTION_DISMISS_NOTIFICATION_SHADE
        )))
    }

    @Test fun absentDismissActionSignalsClosedShade() {
        assertFalse(NotificationShadePolicy.isOpen(listOf(AccessibilityService.GLOBAL_ACTION_BACK)))
        assertFalse(NotificationShadePolicy.isOpen(emptyList()))
    }

    @Test fun hideOnlyWhenEnabledAndOpen() {
        assertTrue(NotificationShadePolicy.shouldHide(true, true))
        assertFalse(NotificationShadePolicy.shouldHide(true, false))
        assertFalse(NotificationShadePolicy.shouldHide(false, true))
        assertFalse(NotificationShadePolicy.shouldHide(false, false))
    }
}
