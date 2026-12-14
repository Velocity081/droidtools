package com.droidbubble.app.model

val DEFAULT_FEATURE_PRIORITIES = listOf(
    "CALL",
    "MEDIA",
    "PROGRESS",
    "RECORDING",
    "TIMER",
    "NOTIFICATION",
    "FLASHLIGHT",
    "PERSISTENT_CHARGING",
    "ALARM",
    "FPS",
    "RAM",
    "WEATHER",
    "NETWORK_SPEED"
)

val DEFAULT_MEDIA_LAYERS = listOf(
    "COVER_AND_TITLE",
    "SLIDER",
    "CONTROLS"
)

val DEFAULT_DROIDBAR_CONTROL_ORDER = listOf(
    "FLASHLIGHT",
    "RING_MODE",
    "SCREENSHOT",
    "WIFI",
    "MOBILE_DATA",
    "ASSISTANT",
    "MEDIA",
    "SCREEN_LOCK",
    "POWER_MENU",
    "AUTO_ROTATE",
    "DND",
    "AIRPLANE_MODE",
    "BLUETOOTH"
)

data class DroidbarAppFolder(
    val id: String = java.util.UUID.randomUUID().toString(),
    val name: String,
    val packages: List<String> = emptyList()
)

enum class DesignLanguage(val id: String, val displayName: String) {
    DROIDBUBBLE("DROIDBUBBLE", "Droidbubble"),
    GLASS("GLASS", "Droidbubble glass"),
    MATERIAL3("MATERIAL3", "Material 3")
}

enum class IslandStackStyle(val id: String, val displayName: String) {
    CLASSIC("CLASSIC", "Classic"),
    SHELF("SHELF", "Shelf")
}

data class IslandSettings(
    val isEnabled: Boolean = true,
    val widthDp: Int = 180,
    val heightDp: Int = 36,
    val cornerRadiusDp: Int = 22,
    val topOffsetDp: Int = 12,
    val horizontalOffsetDp: Int = 0,
    val cutoutGapDp: Int = DEFAULT_CUTOUT_GAP_DP,
    val isLeftCutout: Boolean = false,
    val isRightCutout: Boolean = false,
    val isTeardropCutout: Boolean = false,
    val showOutline: Boolean = true,
    val outlineColorArgb: Long = 0x33FFFFFF, // Sleek translucent silver
    val outlineThicknessDp: Float = 1.5f,
    val expandedScale: Float = 1.1f,
    val hapticsEnabled: Boolean = true,
    val showCalls: Boolean = true,
    val showMedia: Boolean = true,
    val showNotifications: Boolean = false,
    val showLiveProgress: Boolean = true,
    val showScreenRecording: Boolean = true,
    val showFlashlight: Boolean = true,
    val showBluetooth: Boolean = true,
    val showCharging: Boolean = true,
    val showRingerMode: Boolean = true,
    val showAirplaneMode: Boolean = true,
    val showClipboard: Boolean = true,
    val showInLandscape: Boolean = false,
    val animationSpeed: Float = 0.7f,
    val blockedPackages: Set<String> = emptySet(),
    val restartOnBoot: Boolean = true,
    val bubbleEffectEnabled: Boolean = true,
    val liquidTouchEffect: Boolean = false,
    val dismissMediaOnPause: Boolean = false,
    val alwaysShowPill: Boolean = false,
    val showDualActivityInCompact: Boolean = true,
    val showFps: Boolean = false,
    val showRam: Boolean = false,
    val showWeather: Boolean = false,
    val showNetworkSpeed: Boolean = false,
    val showAlarm: Boolean = true,
    val showTimer: Boolean = true,
    val autoDismissNotifications: Boolean = false,
    val notificationAutoDismissSeconds: Int = 3,
    val persistentCharging: Boolean = false,
    val notificationMaxLines: Int = 2,
    val weatherCity: String = "",
    val fontKey: String = "DEFAULT",
    val swapActivitiesOnSwipe: Boolean = true,
    val blurredAlbumArtBackground: Boolean = false,
    val fullCoverAlbumArtBackground: Boolean = false,
    val mediaBlurEqualizer: Boolean = false,
    val designLanguage: DesignLanguage = DesignLanguage.MATERIAL3,
    val glassEnabled: Boolean = false,
    val glassOpacity: Int = 25,
    val mediaWaveAnimation: Boolean = true,
    val spinningAlbumArt: Boolean = false,
    val wavyProgressBar: Boolean = true,
    val showMediaLyrics: Boolean = true,
    val hideOnLockScreen: Boolean = false,
    val expandDamping: Float = 0.74f,
    val expandStiffness: Float = 380f,
    val appearDamping: Float = 0.6f,
    val appearStiffness: Float = 280f,
    val splitDamping: Float = 0.63f,
    val splitStiffness: Float = 320f,
    val featurePriorities: List<String> = DEFAULT_FEATURE_PRIORITIES,
    val mediaControlAlignment: String = "CENTER",
    val mediaLayersOrder: List<String> = DEFAULT_MEDIA_LAYERS,
    val mediaControlsScale: Float = 1.0f,
    val mediaLyricsScale: Float = 1.0f,
    val droidbarEnabled: Boolean = false,
    val droidbarShowFlashlight: Boolean = true,
    val droidbarShowRingMode: Boolean = true,
    val droidbarShowScreenshot: Boolean = true,
    val droidbarShowWifi: Boolean = true,
    val droidbarShowMobileData: Boolean = true,
    val droidbarShowAssistant: Boolean = true,
    val droidbarUseMostUsedApps: Boolean = true,
    val droidbarCustomApps: List<String> = emptyList(),
    val droidbarShortcutIds: List<String> = emptyList(),
    val droidbarBackgroundOpacity: Float = 1.0f,
    val droidbarCornerRadiusDp: Int = 26,
    val droidbarMaxHeightDp: Int = 600,
    val droidbarYOffsetDp: Int = 0,
    val droidbarHapticsEnabled: Boolean = true,
    val droidbarElementShape: String = "COOKIE",
    val droidbarShowMediaControls: Boolean = false,
    val droidbarShowScreenLock: Boolean = false,
    val droidbarShowPowerMenu: Boolean = false,
    val droidbarShowAutoRotate: Boolean = false,
    val droidbarShowDnd: Boolean = false,
    val droidbarShowAirplaneMode: Boolean = false,
    val droidbarShowBluetooth: Boolean = false,
    val droidbarEdgeSide: String = "RIGHT",
    val droidbarLayoutMode: String = "LIST",
    val droidbarThreeColumnGridEnabled: Boolean = false,
    val droidbarControlOrder: List<String> = DEFAULT_DROIDBAR_CONTROL_ORDER,
    val droidbarCustomHandleEnabled: Boolean = false,
    val droidbarHandleHeightDp: Int = 44,
    val droidbarHandleThicknessDp: Int = 5,
    val droidbarHandleOpacity: Float = 0.70f,
    val droidbarShowHeader: Boolean = false,
    val droidbarCustomSpacingEnabled: Boolean = false,
    val droidbarItemSpacingDp: Int = 6,
    val droidbarPaddingDp: Int = 10,
    val droidbarCustomAccentEnabled: Boolean = false,
    val droidbarAccentColorArgb: Long = 0xFF64D2FFL,
    val droidbarOutlineEnabled: Boolean = false,
    val droidbarOutlineThicknessDp: Float = 1.5f,
    val droidbarShowRecentApps: Boolean = false,
    val droidbarAppFolders: List<DroidbarAppFolder> = emptyList(),
    val islandStackStyle: IslandStackStyle = IslandStackStyle.CLASSIC
) {
    val isGlass: Boolean get() = designLanguage == DesignLanguage.GLASS || glassEnabled
    val isMaterial3: Boolean get() = designLanguage == DesignLanguage.MATERIAL3

    companion object {
        /** Default width (dp) of the clear space kept over the camera cut-out in the compact island. */
        const val DEFAULT_CUTOUT_GAP_DP = 24
    }
}
