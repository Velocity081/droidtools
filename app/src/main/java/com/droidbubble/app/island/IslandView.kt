package com.droidbubble.app.island

import android.app.ActivityOptions
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.media.AudioManager
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.util.Log
import android.view.HapticFeedbackConstants
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CallEnd
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.FastForward
import androidx.compose.material.icons.rounded.FastRewind
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MicOff
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AirplanemodeActive
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.Bluetooth
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FlashlightOff
import androidx.compose.material.icons.filled.FlashlightOn
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.WifiTethering
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Radio
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SignalCellularAlt
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.ui.zIndex
import com.droidbubble.app.model.FpsInfo
import com.droidbubble.app.model.IslandStackStyle
import com.droidbubble.app.model.RamInfo
import com.droidbubble.app.model.HourlyWeather
import com.droidbubble.app.model.WeatherInfo
import com.droidbubble.app.model.NetworkSpeedInfo
import com.droidbubble.app.model.DEFAULT_MEDIA_LAYERS
import com.droidbubble.app.island.IslandStateManager.RingerMode
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.layout
import androidx.compose.ui.layout.onGloballyPositioned
import com.droidbubble.app.service.IslandAccessibilityService
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.droidbubble.app.model.ActiveCallState
import com.droidbubble.app.model.ActiveTimerState
import com.droidbubble.app.model.IslandPriority
import com.droidbubble.app.model.IslandSettings
import com.droidbubble.app.model.DesignLanguage
import com.droidbubble.app.model.MediaInfo
import com.droidbubble.app.model.NotificationInfo
import com.droidbubble.app.model.ScreenRecordingState
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin


private val blurredBitmapCache = java.util.WeakHashMap<Bitmap, Bitmap>()

fun createBlurredBitmap(src: Bitmap, blurRadius: Int = 14, scaleFraction: Float = 0.20f): Bitmap? {
    if (src.isRecycled) return null
    synchronized(blurredBitmapCache) {
        blurredBitmapCache[src]?.let { if (!it.isRecycled) return it }
    }
    return try {
        val w = (src.width * scaleFraction).toInt().coerceAtLeast(16)
        val h = (src.height * scaleFraction).toInt().coerceAtLeast(16)
        val scaled = Bitmap.createScaledBitmap(src, w, h, true)
        val mutable = scaled.copy(Bitmap.Config.ARGB_8888, true)
        if (scaled != src && scaled != mutable && !scaled.isRecycled) {
            scaled.recycle()
        }
        fastBoxBlur(mutable, blurRadius.coerceIn(3, 25))
        synchronized(blurredBitmapCache) {
            blurredBitmapCache[src] = mutable
        }
        mutable
    } catch (_: Throwable) {
        null
    }
}

private fun fastBoxBlur(bitmap: Bitmap, radius: Int) {
    val width = bitmap.width
    val height = bitmap.height
    val pixels = IntArray(width * height)
    bitmap.getPixels(pixels, 0, width, 0, 0, width, height)

    val wm = width - 1
    val hm = height - 1
    val wh = width * height
    val div = radius + radius + 1

    val r = IntArray(wh)
    val g = IntArray(wh)
    val b = IntArray(wh)
    val vmin = IntArray(maxOf(width, height))

    var yw = 0
    var yi = 0

    for (y in 0 until height) {
        var rsum = 0; var gsum = 0; var bsum = 0
        for (i in -radius..radius) {
            val p = pixels[yi + minOf(wm, maxOf(i, 0))]
            rsum += (p shr 16) and 0xff
            gsum += (p shr 8) and 0xff
            bsum += p and 0xff
        }
        for (x in 0 until width) {
            r[yi] = rsum / div
            g[yi] = gsum / div
            b[yi] = bsum / div

            if (y == 0) {
                vmin[x] = minOf(x + radius + 1, wm)
            }
            val p1 = pixels[yw + vmin[x]]
            val p2 = pixels[yw + maxOf(x - radius, 0)]

            rsum += ((p1 shr 16) and 0xff) - ((p2 shr 16) and 0xff)
            gsum += ((p1 shr 8) and 0xff) - ((p2 shr 8) and 0xff)
            bsum += (p1 and 0xff) - (p2 and 0xff)
            yi++
        }
        yw += width
    }

    for (x in 0 until width) {
        var rsum = 0; var gsum = 0; var bsum = 0
        for (i in -radius..radius) {
            yi = maxOf(0, minOf(hm, i)) * width + x
            rsum += r[yi]
            gsum += g[yi]
            bsum += b[yi]
        }
        yi = x
        for (y in 0 until height) {
            pixels[yi] = (0xff shl 24) or ((rsum / div) shl 16) or ((gsum / div) shl 8) or (bsum / div)
            if (x == 0) {
                vmin[y] = minOf(y + radius + 1, hm) * width
            }
            val p1 = x + vmin[y]
            val p2 = x + maxOf(y - radius, 0) * width

            rsum += r[p1] - r[p2]
            gsum += g[p1] - g[p2]
            bsum += b[p1] - b[p2]

            yi += width
        }
    }

    bitmap.setPixels(pixels, 0, width, 0, 0, width, height)
}

private val accentColorCache = java.util.WeakHashMap<Bitmap, Color>()

fun extractMediaAccentColor(bitmap: Bitmap?): Color {
    if (bitmap == null) return Color.Transparent
    synchronized(accentColorCache) {
        accentColorCache[bitmap]?.let { return it }
    }
    return try {
        // Sample with a small 16x16 scaled bitmap for ultra-fast, smooth calculation without JNI pixel bottlenecks
        val scaled = if (bitmap.width > 16 || bitmap.height > 16) {
            Bitmap.createScaledBitmap(bitmap, 16, 16, false)
        } else {
            bitmap
        }
        val pixels = IntArray(scaled.width * scaled.height)
        scaled.getPixels(pixels, 0, scaled.width, 0, 0, scaled.width, scaled.height)
        if (scaled != bitmap && !scaled.isRecycled) {
            scaled.recycle()
        }

        var redSum = 0L
        var greenSum = 0L
        var blueSum = 0L
        var count = 0L

        for (pixel in pixels) {
            val a = (pixel shr 24) and 0xff
            if (a > 60) {
                redSum += (pixel shr 16) and 0xff
                greenSum += (pixel shr 8) and 0xff
                blueSum += pixel and 0xff
                count++
            }
        }

        val color = if (count > 0L) {
            val avgR = (redSum / count).toInt().coerceIn(0, 255)
            val avgG = (greenSum / count).toInt().coerceIn(0, 255)
            val avgB = (blueSum / count).toInt().coerceIn(0, 255)
            Color(avgR, avgG, avgB)
        } else {
            Color.Transparent
        }

        synchronized(accentColorCache) {
            accentColorCache[bitmap] = color
        }
        color
    } catch (_: Exception) {
        Color.Transparent
    }
}

private val LocalIslandHapticsEnabled = androidx.compose.runtime.compositionLocalOf { true }
private val LocalIslandGlassEnabled = androidx.compose.runtime.compositionLocalOf { false }
// Extra camera cut-out clearance relative to the default center gap (user-configurable in Island Dimensions)
private val LocalCutoutGapDelta = androidx.compose.runtime.compositionLocalOf { 0.dp }

@Composable
private fun cutoutGap(base: Dp): Dp = (base + LocalCutoutGapDelta.current).coerceAtLeast(0.dp)

private fun glassButtonHighlightBorder(): BorderStroke = BorderStroke(
    width = 0.85.dp,
    brush = Brush.verticalGradient(
        colorStops = arrayOf(
            0.0f to Color.White.copy(alpha = 0.42f),
            0.22f to Color.White.copy(alpha = 0.04f),
            0.50f to Color.Transparent,
            0.78f to Color.White.copy(alpha = 0.04f),
            1.0f to Color.White.copy(alpha = 0.34f)
        )
    )
)

private fun Modifier.glassButtonHighlight(
    enabled: Boolean,
    shape: Shape = CircleShape
): Modifier = if (!enabled) this else this.border(
    width = 0.85.dp,
    brush = Brush.verticalGradient(
        colorStops = arrayOf(
            0.0f to Color.White.copy(alpha = 0.42f),
            0.22f to Color.White.copy(alpha = 0.04f),
            0.50f to Color.Transparent,
            0.78f to Color.White.copy(alpha = 0.04f),
            1.0f to Color.White.copy(alpha = 0.34f)
        )
    ),
    shape = shape
)

@Composable
private fun ExpandedCardAmbientGlow(
    priority: IslandPriority,
    mediaAccentColor: Color,
    alphaProgress: Float,
    designLanguage: DesignLanguage,
    flashlightBrightnessFraction: Float = 1f,
    modifier: Modifier = Modifier
) {
    if (alphaProgress <= 0.01f) return
    if (designLanguage == DesignLanguage.GLASS) return
    if (designLanguage == DesignLanguage.MATERIAL3 && priority != IslandPriority.MEDIA && priority != IslandPriority.FLASHLIGHT) return

    val animatedFlashFraction by animateFloatAsState(
        targetValue = flashlightBrightnessFraction.coerceIn(0.2f, 1f),
        animationSpec = spring(dampingRatio = 0.82f, stiffness = 420f),
        label = "ambientFlashFraction"
    )
    val effectiveAlpha = if (priority == IslandPriority.FLASHLIGHT) {
        alphaProgress * (0.28f + 0.72f * animatedFlashFraction)
    } else {
        alphaProgress
    }

    val tint = when (priority) {
        IslandPriority.MEDIA -> if (mediaAccentColor != Color.Transparent) mediaAccentColor else Color.Transparent
        IslandPriority.FLASHLIGHT -> lerp(Color(0xFFB8CCE8), Color(0xFFFFF1C9), animatedFlashFraction)
        IslandPriority.SCREEN_RECORDING -> Color(0xFFFF453A)
        IslandPriority.CHARGING -> Color(0xFF7CE8A0)
        IslandPriority.CALL -> Color(0xFF30D158)
        IslandPriority.TIMER, IslandPriority.ALARM -> Color(0xFFFF9F0A)
        IslandPriority.FPS -> Color(0xFF30D158)
        IslandPriority.RAM -> Color(0xFFBF5AF2)
        IslandPriority.WEATHER -> Color(0xFFFFB340)
        IslandPriority.NETWORK_SPEED -> Color(0xFF64D2FF)
        IslandPriority.PROGRESS -> Color(0xFFDCE8FF)
        else -> Color.Transparent
    }
    if (tint == Color.Transparent) return

    if (priority == IslandPriority.MEDIA) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            tint.copy(alpha = 0.35f * effectiveAlpha),
                            tint.copy(alpha = 0.12f * effectiveAlpha),
                            Color.Transparent
                        )
                    )
                )
        )
        return
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas
        drawRect(
            brush = Brush.verticalGradient(
                colorStops = arrayOf(
                    0.0f to Color.Transparent,
                    0.30f to Color.Transparent,
                    0.62f to tint.copy(alpha = 0.07f * effectiveAlpha),
                    0.86f to tint.copy(alpha = 0.19f * effectiveAlpha),
                    1.0f to tint.copy(alpha = 0.30f * effectiveAlpha)
                )
            )
        )
        val bloomRadius = (w * 0.72f).coerceAtLeast(100.dp.toPx())
        val bloomCenter = Offset(w / 2f, h * 1.10f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    tint.copy(alpha = 0.24f * effectiveAlpha),
                    tint.copy(alpha = 0.09f * effectiveAlpha),
                    Color.Transparent
                ),
                center = bloomCenter,
                radius = bloomRadius
            ),
            radius = bloomRadius,
            center = bloomCenter
        )
    }
}

@Composable
private fun BlurredAlbumArtCardBackground(
    bitmap: Bitmap,
    alphaProgress: Float,
    cornerRadius: Dp,
    equalizerMotionEnabled: Boolean,
    isPlaying: Boolean
) {
    val bassPulse: Float
    val midSway: Float
    val trebleGlow: Float
    if (equalizerMotionEnabled && isPlaying) {
        val transition = rememberInfiniteTransition(label = "album_blur_eq")
        val p1 by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 920, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "eqBass"
        )
        val p2 by transition.animateFloat(
            initialValue = -1f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1450, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "eqMid"
        )
        val p3 by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 680, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "eqTreble"
        )
        bassPulse = p1
        midSway = p2
        trebleGlow = p3
    } else {
        bassPulse = 0f
        midSway = 0f
        trebleGlow = 0f
    }

    val eqScaleX = 1.35f + (0.06f * bassPulse)
    val eqScaleY = 1.35f + (0.14f * bassPulse)
    val eqAlpha = (0.75f + (0.12f * trebleGlow)).coerceAtMost(0.92f)
    val midBlackAlpha = 0.42f - (0.16f * ((bassPulse + trebleGlow) * 0.5f))

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(cornerRadius))
    ) {
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .blur(radius = 32.dp, edgeTreatment = BlurredEdgeTreatment.Unbounded)
                .graphicsLayer {
                    scaleX = eqScaleX
                    scaleY = eqScaleY
                    translationX = midSway * 10.dp.toPx()
                    translationY = -bassPulse * 10.dp.toPx()
                    alpha = alphaProgress * eqAlpha
                }
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.38f))
        )
        // Black gradient coming from the top so blurred album art shines through the bottom half
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black,
                            Color.Black.copy(alpha = 0.85f),
                            Color.Black.copy(alpha = midBlackAlpha),
                            Color.Transparent,
                            Color.Transparent
                        )
                    )
                )
        )
    }
}

@Composable
private fun FullCoverAlbumArtCardBackground(
    bitmap: Bitmap,
    alphaProgress: Float,
    cornerRadius: Dp
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(cornerRadius))
    ) {
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    alpha = (0.85f * alphaProgress).coerceIn(0f, 1f)
                }
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color.Black.copy(alpha = 0.90f * alphaProgress),
                            0.40f to Color.Black.copy(alpha = 0.64f * alphaProgress),
                            0.78f to Color.Black.copy(alpha = 0.46f * alphaProgress),
                            1.0f to Color.Black.copy(alpha = 0.58f * alphaProgress)
                        )
                    )
                )
        )
    }
}

private class LiquidCardTouchState(
    val modifier: Modifier,
    val scale: Float,
    val glowAlpha: Float,
    val touchPosition: Offset
)

@Composable
private fun rememberLiquidCardTouchState(enabled: Boolean): LiquidCardTouchState {
    var isPressed by remember { mutableStateOf(false) }
    var touchPosition by remember { mutableStateOf(Offset.Zero) }
    LaunchedEffect(enabled) {
        if (!enabled) isPressed = false
    }
    val scale by animateFloatAsState(
        targetValue = if (enabled && isPressed) 0.968f else 1f,
        animationSpec = if (isPressed) {
            spring(dampingRatio = 0.72f, stiffness = 620f)
        } else {
            spring(dampingRatio = 0.58f, stiffness = 420f)
        },
        label = "liquidCardScale"
    )
    val glowAlpha by animateFloatAsState(
        targetValue = if (enabled && isPressed) 1f else 0f,
        animationSpec = tween(
            durationMillis = if (isPressed) 140 else 320,
            easing = FastOutSlowInEasing
        ),
        label = "liquidCardGlowAlpha"
    )
    val pointerMod = if (enabled) {
        Modifier.pointerInput(Unit) {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                isPressed = true
                touchPosition = down.position
                while (true) {
                    val event = awaitPointerEvent(PointerEventPass.Initial)
                    val active = event.changes.firstOrNull { it.pressed }
                    if (active != null) {
                        touchPosition = active.position
                    } else {
                        break
                    }
                }
                isPressed = false
            }
        }
    } else {
        Modifier
    }
    return LiquidCardTouchState(pointerMod, scale, glowAlpha, touchPosition)
}

@Composable
private fun LiquidTouchGlowOverlay(
    touchState: LiquidCardTouchState,
    modifier: Modifier = Modifier
) {
    if (touchState.glowAlpha > 0.01f) {
        Canvas(modifier = modifier.fillMaxSize()) {
            val glowRadius = (size.height * 0.88f).coerceAtLeast(64.dp.toPx())
            val center = touchState.touchPosition
            val a = touchState.glowAlpha
            drawCircle(
                brush = Brush.radialGradient(
                    colorStops = arrayOf(
                        0.0f to Color.White.copy(alpha = 0.22f * a),
                        0.38f to Color.White.copy(alpha = 0.11f * a),
                        0.72f to Color.White.copy(alpha = 0.03f * a),
                        1.0f to Color.Transparent
                    ),
                    center = center,
                    radius = glowRadius
                ),
                radius = glowRadius,
                center = center
            )
        }
    }
}

@Composable
private fun rememberBounceButtonState(
    pressedScale: Float = 0.92f
): Pair<MutableInteractionSource, Modifier> {
    val interactionSource = remember { MutableInteractionSource() }
    val view = LocalView.current
    val hapticsEnabled = LocalIslandHapticsEnabled.current
    val scale = remember { Animatable(1f) }

    LaunchedEffect(interactionSource, hapticsEnabled) {
        interactionSource.interactions.collect { interaction ->
            when (interaction) {
                is androidx.compose.foundation.interaction.PressInteraction.Press -> {
                    if (hapticsEnabled) {
                        view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                    }
                    launch {
                        scale.animateTo(
                            targetValue = pressedScale,
                            animationSpec = tween(durationMillis = 65, easing = FastOutSlowInEasing)
                        )
                    }
                }
                is androidx.compose.foundation.interaction.PressInteraction.Release -> {
                    launch {
                        scale.animateTo(
                            targetValue = 1f,
                            animationSpec = spring(dampingRatio = 0.48f, stiffness = 520f)
                        )
                    }
                }
                is androidx.compose.foundation.interaction.PressInteraction.Cancel -> {
                    launch {
                        scale.animateTo(
                            targetValue = 1f,
                            animationSpec = spring(dampingRatio = 0.65f, stiffness = 480f)
                        )
                    }
                }
            }
        }
    }

    return interactionSource to Modifier.graphicsLayer {
        scaleX = scale.value
        scaleY = scale.value
    }
}

@Composable
private fun BouncyFilledTonalButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ButtonDefaults.filledTonalShape,
    colors: androidx.compose.material3.ButtonColors = ButtonDefaults.filledTonalButtonColors(),
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    content: @Composable androidx.compose.foundation.layout.RowScope.() -> Unit
) {
    val (interactionSource, bounceModifier) = rememberBounceButtonState()
    val glassButtons = LocalIslandGlassEnabled.current
    FilledTonalButton(
        onClick = onClick,
        modifier = modifier.then(bounceModifier),
        enabled = enabled,
        shape = shape,
        colors = colors,
        border = if (glassButtons) glassButtonHighlightBorder() else null,
        contentPadding = contentPadding,
        interactionSource = interactionSource,
        content = content
    )
}

@Composable
private fun BouncyIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable () -> Unit
) {
    val (interactionSource, bounceModifier) = rememberBounceButtonState()
    IconButton(
        onClick = onClick,
        modifier = modifier.then(bounceModifier),
        enabled = enabled,
        interactionSource = interactionSource,
        content = content
    )
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun IslandOverlayRoot(
    settings: IslandSettings,
    onBoundsChange: (widthPx: Int, heightPx: Int) -> Unit = { _, _ -> },
    onCompactRectsChange: (rects: List<android.graphics.Rect>) -> Unit = {}
) {
    androidx.compose.runtime.CompositionLocalProvider(
        LocalIslandHapticsEnabled provides settings.hapticsEnabled,
        LocalIslandGlassEnabled provides settings.isGlass,
        LocalCutoutGapDelta provides (settings.cutoutGapDp - IslandSettings.DEFAULT_CUTOUT_GAP_DP).dp
    ) {
    val isExpanded by IslandStateManager.isExpanded.collectAsState()
    val isDimensionPreview by IslandStateManager.isDimensionPreviewActive.collectAsState()
    val isPopIn by IslandStateManager.isPopInActive.collectAsState()
    val media by IslandStateManager.activeMedia.collectAsState()
    val notification by IslandStateManager.activeNotification.collectAsState()
    val progressNotification by IslandStateManager.activeProgress.collectAsState()
    val recording by IslandStateManager.screenRecordingState.collectAsState()
    val activeCall by IslandStateManager.activeCallState.collectAsState()
    val activeTimer by IslandStateManager.activeTimerState.collectAsState()
    val temporaryCharging by IslandStateManager.activeCharging.collectAsState()
    val persistentChargingInfo by IslandStateManager.persistentCharging.collectAsState()
    val isPersistentChargingActive = settings.persistentCharging && persistentChargingInfo != null
    val isTemporaryChargingActive = settings.showCharging && temporaryCharging != null
    val charging = temporaryCharging ?: if (isPersistentChargingActive) persistentChargingInfo else null
    val isUnlocked by IslandStateManager.isUnlocked.collectAsState()
    val isDeviceLocked by IslandStateManager.isDeviceLocked.collectAsState()
    val isBluetoothConnected by IslandStateManager.isBluetoothConnected.collectAsState()
    val activeRingerMode by IslandStateManager.activeRingerMode.collectAsState()
    val isFlashlightOn by IslandStateManager.isFlashlightOn.collectAsState()
    val flashlightLevel by IslandStateManager.flashlightLevel.collectAsState()
    val maxFlashlightLevel by IslandStateManager.maxFlashlightLevel.collectAsState()
    val isKeyboardFocused by IslandStateManager.isKeyboardFocused.collectAsState()
    val fpsInfo by IslandStateManager.fpsInfo.collectAsState()
    val ramInfo by IslandStateManager.ramInfo.collectAsState()
    val weatherInfo by IslandStateManager.weatherInfo.collectAsState()
    val networkSpeedInfo by IslandStateManager.networkSpeedInfo.collectAsState()

    val view = LocalView.current
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    fun triggerHaptic() {
        if (settings.hapticsEnabled) {
            view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
        }
    }
    var lastRingerMode by remember { mutableStateOf(RingerMode.RING) }
    LaunchedEffect(activeRingerMode) {
        if (activeRingerMode != null) {
            lastRingerMode = activeRingerMode!!
        }
    }
    val displayRingerMode = activeRingerMode ?: lastRingerMode
    val activeAirplaneMode by IslandStateManager.activeAirplaneMode.collectAsState()
    var lastAirplaneMode by remember { mutableStateOf(false) }
    LaunchedEffect(activeAirplaneMode) {
        if (activeAirplaneMode != null) {
            lastAirplaneMode = activeAirplaneMode!!
        }
    }
    val displayAirplaneMode = activeAirplaneMode ?: lastAirplaneMode

    val idleBounceY = remember { Animatable(0f) }
    val idleBounceScale = remember { Animatable(1f) }

    val configuration = androidx.compose.ui.platform.LocalConfiguration.current
    val isLandscape = configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE
    val serviceDisplayRotation by IslandStateManager.displayRotation.collectAsState()
    val allowInOrientation = settings.isEnabled && (settings.showInLandscape || !isLandscape || isExpanded) && (!settings.hideOnLockScreen || !isDeviceLocked)

    if (!allowInOrientation || !settings.isEnabled) {
        return@CompositionLocalProvider
    }

    val currentMedia = media
    val currentLyrics by LyricsManager.currentLyrics.collectAsState()
    val hasAvailableLyrics = settings.showMediaLyrics && currentLyrics.isNotEmpty()
    val currentNotif = notification
    val currentProgress = progressNotification
    val mediaArt = currentMedia?.albumArt ?: currentMedia?.appIcon
    val mediaAccentColor = remember(mediaArt) { extractMediaAccentColor(mediaArt) }
    val blurredMediaArt = remember(mediaArt, settings.blurredAlbumArtBackground) {
        if (settings.blurredAlbumArtBackground && mediaArt != null) {
            createBlurredBitmap(mediaArt)
        } else {
            null
        }
    }
    val isCall = allowInOrientation && activeCall.isActive && settings.showCalls
    val isRecording = allowInOrientation && recording.isRecording && settings.showScreenRecording
    val isTimer = allowInOrientation && activeTimer.isActive && settings.showTimer
    val isProgress = allowInOrientation && currentProgress != null && settings.showLiveProgress
    val isNotification = allowInOrientation && currentNotif != null && settings.showNotifications
    val isMedia = allowInOrientation && currentMedia != null && (!settings.dismissMediaOnPause || currentMedia.isPlaying) && (currentMedia.isPlaying || currentMedia.title.isNotBlank()) && settings.showMedia
    val isFlashlight = allowInOrientation && settings.showFlashlight && isFlashlightOn
    val isPersistentCharging = allowInOrientation && isPersistentChargingActive
    val isCharging = allowInOrientation && isTemporaryChargingActive
    val isUnlock = allowInOrientation && isUnlocked && !isCharging
    val isBluetooth = allowInOrientation && settings.showBluetooth && isBluetoothConnected && !isCharging && !isUnlock
    val isRingerMode = allowInOrientation && settings.showRingerMode && activeRingerMode != null && !isCharging && !isUnlock && !isBluetooth
    val isAirplaneMode = allowInOrientation && settings.showAirplaneMode && activeAirplaneMode != null && !isCharging && !isUnlock && !isBluetooth && !isRingerMode

    val activeClipboardEvent by IslandStateManager.activeClipboardEvent.collectAsState()
    var lastClipboardTimestamp by remember { mutableStateOf<Long?>(null) }
    LaunchedEffect(activeClipboardEvent) {
        if (activeClipboardEvent != null) {
            lastClipboardTimestamp = activeClipboardEvent
        }
    }
    val displayClipboardTimestamp = activeClipboardEvent ?: lastClipboardTimestamp
    val isClipboard = allowInOrientation && settings.showClipboard && activeClipboardEvent != null && !isCharging && !isUnlock && !isBluetooth && !isRingerMode && !isAirplaneMode

    val activeTaskConfirmation by IslandStateManager.activeTaskConfirmation.collectAsState()
    var lastTaskConfirmation by remember { mutableStateOf<IslandStateManager.TaskConfirmation?>(null) }
    LaunchedEffect(activeTaskConfirmation) {
        if (activeTaskConfirmation != null) {
            lastTaskConfirmation = activeTaskConfirmation
        }
    }
    val displayTaskConfirmation = activeTaskConfirmation ?: lastTaskConfirmation
    val isTaskConfirmation = allowInOrientation && activeTaskConfirmation != null && !isCharging && !isUnlock

    val alarmInfo by IslandStateManager.alarmInfo.collectAsState()

    val isAlarm = allowInOrientation && settings.showAlarm && IslandStateManager.isAlarmActive

    val isFps = allowInOrientation && settings.showFps
    val isRam = allowInOrientation && settings.showRam
    val isWeather = allowInOrientation && settings.showWeather
    val isNetworkSpeed = allowInOrientation && settings.showNetworkSpeed
    val hasPersistent = isFps || isRam || isWeather || isNetworkSpeed || isAlarm

    val isOccupied = allowInOrientation && (isCall || isRecording || isTimer || isNotification || isMedia || isProgress || isCharging || isPersistentCharging || isUnlock || isBluetooth || isFlashlight || isRingerMode || isAirplaneMode || isClipboard || isTaskConfirmation || hasPersistent)

    // Unified priority list ordered dynamically by settings.featurePriorities (with persistent views at the bottom by default):
    val orderedActivePriorities = buildList {
        for (featureKey in settings.featurePriorities) {
            when (featureKey) {
                "CALL" -> if (isCall) add(IslandPriority.CALL)
                "MEDIA" -> if (isMedia) add(IslandPriority.MEDIA)
                "PROGRESS" -> if (isProgress) add(IslandPriority.PROGRESS)
                "RECORDING" -> if (isRecording) add(IslandPriority.SCREEN_RECORDING)
                "TIMER" -> if (isTimer) add(IslandPriority.TIMER)
                "NOTIFICATION" -> if (isNotification) add(IslandPriority.POP_NOTIFICATION)
                "FLASHLIGHT" -> if (isFlashlight) add(IslandPriority.FLASHLIGHT)
                "PERSISTENT_CHARGING" -> if (isPersistentCharging) add(IslandPriority.CHARGING)
                "ALARM" -> if (isAlarm) add(IslandPriority.ALARM)
                "FPS" -> if (isFps) add(IslandPriority.FPS)
                "RAM" -> if (isRam) add(IslandPriority.RAM)
                "WEATHER" -> if (isWeather) add(IslandPriority.WEATHER)
                "NETWORK_SPEED" -> if (isNetworkSpeed) add(IslandPriority.NETWORK_SPEED)
            }
        }
        if (isCall && IslandPriority.CALL !in this) add(0, IslandPriority.CALL)
        if (isMedia && IslandPriority.MEDIA !in this) add(IslandPriority.MEDIA)
        if (isProgress && IslandPriority.PROGRESS !in this) add(IslandPriority.PROGRESS)
        if (isRecording && IslandPriority.SCREEN_RECORDING !in this) add(IslandPriority.SCREEN_RECORDING)
        if (isTimer && IslandPriority.TIMER !in this) add(IslandPriority.TIMER)
        if (isNotification && IslandPriority.POP_NOTIFICATION !in this) add(IslandPriority.POP_NOTIFICATION)
        if (isFlashlight && IslandPriority.FLASHLIGHT !in this) add(IslandPriority.FLASHLIGHT)
        if (isPersistentCharging && IslandPriority.CHARGING !in this) add(IslandPriority.CHARGING)
        if (isAlarm && IslandPriority.ALARM !in this) add(IslandPriority.ALARM)
        if (isFps && IslandPriority.FPS !in this) add(IslandPriority.FPS)
        if (isRam && IslandPriority.RAM !in this) add(IslandPriority.RAM)
        if (isWeather && IslandPriority.WEATHER !in this) add(IslandPriority.WEATHER)
        if (isNetworkSpeed && IslandPriority.NETWORK_SPEED !in this) add(IslandPriority.NETWORK_SPEED)
    }

    val activeCount = orderedActivePriorities.size
    val isDual = !isCharging && !isUnlock && !isBluetooth && !isRingerMode && !isAirplaneMode && !isClipboard && !isTaskConfirmation && activeCount >= 2
    val isTriple = !isCharging && !isUnlock && !isBluetooth && !isRingerMode && !isAirplaneMode && !isClipboard && !isTaskConfirmation && activeCount >= 3
    val isCompactDual = isDual && settings.showDualActivityInCompact
    val isShelfStyle = settings.islandStackStyle == IslandStackStyle.SHELF
    val isAuxBubbleMode = isCompactDual && !isShelfStyle
    val speed = settings.animationSpeed.coerceIn(0.5f, 2.0f)
    val speedSq = speed * speed

    val primaryPriority: IslandPriority = orderedActivePriorities.firstOrNull() ?: IslandPriority.IDLE

    val secondaryPriority: IslandPriority? = when {
        !isDual -> null
        isPopIn && isNotification && primaryPriority != IslandPriority.POP_NOTIFICATION -> IslandPriority.POP_NOTIFICATION
        orderedActivePriorities.size >= 2 -> orderedActivePriorities[1]
        else -> null
    }

    var isSwappedCompactActivities by remember { mutableStateOf(false) }
    var isSwapMerging by remember { mutableStateOf(false) }
    var isSwappingActivities by remember { mutableStateOf(false) }
    val bubbleSwapScale = remember { Animatable(1f) }
    val swapContentAlpha = remember { Animatable(1f) }

    LaunchedEffect(secondaryPriority) {
        if (secondaryPriority == null) {
            isSwappedCompactActivities = false
            isSwapMerging = false
            isSwappingActivities = false
        }
    }

    val compactPrimaryPriority = if (isCompactDual && isSwappedCompactActivities && secondaryPriority != null) secondaryPriority else primaryPriority
    val compactSecondaryPriority = if (isCompactDual && isSwappedCompactActivities && secondaryPriority != null) primaryPriority else secondaryPriority

    fun triggerSwapActivities() {
        if (!isCompactDual || secondaryPriority == null || isSwappingActivities) return
        triggerHaptic()
        coroutineScope.launch {
            isSwappingActivities = true
            isSwapMerging = true
            launch {
                bubbleSwapScale.animateTo(0.7f, animationSpec = tween((140 / speed).toInt().coerceAtLeast(50), easing = FastOutSlowInEasing))
            }
            delay((150L / speed).toLong().coerceAtLeast(60L))

            swapContentAlpha.animateTo(0f, animationSpec = tween((60 / speed).toInt().coerceAtLeast(30)))
            isSwappedCompactActivities = !isSwappedCompactActivities
            swapContentAlpha.animateTo(1f, animationSpec = tween((80 / speed).toInt().coerceAtLeast(40)))

            isSwapMerging = false
            launch {
                bubbleSwapScale.animateTo(1f, animationSpec = spring(dampingRatio = settings.splitDamping, stiffness = settings.splitStiffness * speedSq))
            }
            delay((350L / speed).toLong().coerceAtLeast(120L))
            isSwappingActivities = false
        }
    }

    val tertiaryPriority: IslandPriority? = when {
        !isTriple -> null
        orderedActivePriorities.size >= 3 -> orderedActivePriorities.firstOrNull { it != primaryPriority && it != secondaryPriority }
        else -> null
    }

    // Dynamic non-customizable outline colors (around 15% opacity):
    val greenCallOutline = Color(0xFF30D158).copy(alpha = 0.15f)
    val redRecordingOutline = Color(0xFFFF3B30).copy(alpha = 0.15f)
    val defaultTaskOutline = Color.White.copy(alpha = 0.15f)
    val mediaOutline = if (mediaAccentColor != Color.Transparent) {
        mediaAccentColor.copy(alpha = 0.15f)
    } else {
        defaultTaskOutline
    }
    val flashlightOutline = Color.White.copy(alpha = 0.25f)

    // Card 1 (Main Island):
    val primaryOutlineColor = when {
        isCharging -> defaultTaskOutline
        compactPrimaryPriority == IslandPriority.CALL -> greenCallOutline
        compactPrimaryPriority == IslandPriority.SCREEN_RECORDING -> redRecordingOutline
        compactPrimaryPriority == IslandPriority.MEDIA -> mediaOutline
        compactPrimaryPriority == IslandPriority.FLASHLIGHT -> flashlightOutline
        compactPrimaryPriority == IslandPriority.CHARGING -> defaultTaskOutline
        else -> defaultTaskOutline
    }

    // Card 2 / Auxiliary Bubble (Secondary Island):
    val secondaryOutlineColor = when {
        compactSecondaryPriority == IslandPriority.CALL -> greenCallOutline
        compactSecondaryPriority == IslandPriority.SCREEN_RECORDING -> redRecordingOutline
        compactSecondaryPriority == IslandPriority.MEDIA -> mediaOutline
        compactSecondaryPriority == IslandPriority.FLASHLIGHT -> flashlightOutline
        compactSecondaryPriority == IslandPriority.CHARGING -> defaultTaskOutline
        else -> defaultTaskOutline
    }

    // Card 3 (Tertiary Expanded Island):
    val tertiaryOutlineColor = when {
        tertiaryPriority == IslandPriority.CALL -> greenCallOutline
        tertiaryPriority == IslandPriority.SCREEN_RECORDING -> redRecordingOutline
        tertiaryPriority == IslandPriority.MEDIA -> mediaOutline
        tertiaryPriority == IslandPriority.FLASHLIGHT -> flashlightOutline
        else -> defaultTaskOutline
    }



    // Animation Specs (dynamically scaled by settings.animationSpeed):
    val sizeAnimSpecDp = when {
        isCharging || isUnlock || isBluetooth || isRingerMode || isAirplaneMode || isClipboard || isTaskConfirmation -> spring<androidx.compose.ui.unit.Dp>(
            dampingRatio = settings.appearDamping,
            stiffness = settings.appearStiffness * speedSq
        )
        isExpanded -> spring<androidx.compose.ui.unit.Dp>(
            dampingRatio = settings.expandDamping,
            stiffness = settings.expandStiffness * speedSq
        )
        else -> tween<androidx.compose.ui.unit.Dp>(
            durationMillis = (190 / speed).roundToInt(),
            easing = CubicBezierEasing(0.28f, 0.0f, 0.20f, 1.0f)
        )
    }

    val sizeAnimSpecFloat = when {
        isCharging || isUnlock || isBluetooth || isRingerMode || isAirplaneMode || isClipboard || isTaskConfirmation -> spring<Float>(
            dampingRatio = settings.appearDamping,
            stiffness = settings.appearStiffness * speedSq
        )
        isExpanded -> spring<Float>(
            dampingRatio = settings.expandDamping,
            stiffness = settings.expandStiffness * speedSq
        )
        else -> tween<Float>(
            durationMillis = (190 / speed).roundToInt(),
            easing = CubicBezierEasing(0.28f, 0.0f, 0.20f, 1.0f)
        )
    }

    val positionAnimSpecDp = if (isExpanded) {
        spring<androidx.compose.ui.unit.Dp>(
            dampingRatio = settings.expandDamping,
            stiffness = settings.expandStiffness * speedSq
        )
    } else {
        tween<androidx.compose.ui.unit.Dp>(
            durationMillis = (200 / speed).roundToInt(),
            easing = CubicBezierEasing(0.28f, 0.0f, 0.20f, 1.0f)
        )
    }

    // Dedicated spec for compact pill width:
    // When expanding: crisp spring shrinking into 0 width without overshoot
    // When emerging back: subtle horizontal bounce of a few pixels (dampingRatio = 0.63f)!
    val compactPillWidthAnimSpec = if (isExpanded) {
        spring<androidx.compose.ui.unit.Dp>(
            dampingRatio = 0.82f,
            stiffness = 380f * speedSq
        )
    } else {
        spring<androidx.compose.ui.unit.Dp>(
            dampingRatio = settings.splitDamping,
            stiffness = settings.splitStiffness * speedSq
        )
    }

    val expandProgress by animateFloatAsState(
        targetValue = if (isExpanded && !isCharging && !isUnlock && !isBluetooth && !isRingerMode) 1f else 0f,
        animationSpec = sizeAnimSpecFloat,
        label = "expandProgress"
    )

    val chargingContentAlpha by animateFloatAsState(
        targetValue = if (isCharging) 1f else 0f,
        animationSpec = tween(durationMillis = (130 / speed).roundToInt(), easing = FastOutSlowInEasing),
        label = "chargingContentAlpha"
    )

    val unlockContentAlpha by animateFloatAsState(
        targetValue = if (isUnlock) 1f else 0f,
        animationSpec = tween(durationMillis = (130 / speed).roundToInt(), easing = FastOutSlowInEasing),
        label = "unlockContentAlpha"
    )

    var unlockCheckmarkVisible by remember { mutableStateOf(false) }
    LaunchedEffect(isUnlock) {
        if (isUnlock) {
            unlockCheckmarkVisible = false
            kotlinx.coroutines.delay((110L / speed).toLong())
            unlockCheckmarkVisible = true
        } else {
            unlockCheckmarkVisible = false
        }
    }

    val unlockCheckmarkAlpha by animateFloatAsState(
        targetValue = if (unlockCheckmarkVisible && isUnlock) 1f else 0f,
        animationSpec = tween(durationMillis = (150 / speed).roundToInt(), easing = FastOutSlowInEasing),
        label = "unlockCheckmarkAlpha"
    )

    val unlockCheckmarkScale by animateFloatAsState(
        targetValue = if (unlockCheckmarkVisible && isUnlock) 1f else 0.4f,
        animationSpec = spring(
            dampingRatio = 0.52f, // Gentle bounce: overshoots slightly by ~3-4px, then settles
            stiffness = 320f * speedSq
        ),
        label = "unlockCheckmarkScale"
    )

    val bluetoothContentAlpha by animateFloatAsState(
        targetValue = if (isBluetooth) 1f else 0f,
        animationSpec = tween(durationMillis = (130 / speed).roundToInt(), easing = FastOutSlowInEasing),
        label = "bluetoothContentAlpha"
    )

    var bluetoothCheckmarkVisible by remember { mutableStateOf(false) }
    LaunchedEffect(isBluetooth) {
        if (isBluetooth) {
            bluetoothCheckmarkVisible = false
            kotlinx.coroutines.delay((110L / speed).toLong())
            bluetoothCheckmarkVisible = true
        } else {
            bluetoothCheckmarkVisible = false
        }
    }

    val bluetoothCheckmarkAlpha by animateFloatAsState(
        targetValue = if (bluetoothCheckmarkVisible && isBluetooth) 1f else 0f,
        animationSpec = tween(durationMillis = (150 / speed).roundToInt(), easing = FastOutSlowInEasing),
        label = "bluetoothCheckmarkAlpha"
    )

    val bluetoothCheckmarkScale by animateFloatAsState(
        targetValue = if (bluetoothCheckmarkVisible && isBluetooth) 1f else 0.4f,
        animationSpec = spring(
            dampingRatio = 0.52f, // Gentle bounce: overshoots slightly by ~3-4px, then settles
            stiffness = 320f * speedSq
        ),
        label = "bluetoothCheckmarkScale"
    )

    // Ringer Mode (Silent, Vibrate, Ring) animations:
    val ringerContentAlpha by animateFloatAsState(
        targetValue = if (isRingerMode) 1f else 0f,
        animationSpec = tween(durationMillis = (130 / speed).roundToInt(), easing = FastOutSlowInEasing),
        label = "ringerContentAlpha"
    )

    var ringerSecondaryVisible by remember { mutableStateOf(false) }
    LaunchedEffect(isRingerMode) {
        if (isRingerMode) {
            ringerSecondaryVisible = false
            kotlinx.coroutines.delay((110L / speed).toLong())
            ringerSecondaryVisible = true
        } else {
            ringerSecondaryVisible = false
        }
    }

    val ringerSecondaryAlpha by animateFloatAsState(
        targetValue = if (ringerSecondaryVisible && isRingerMode) 1f else 0f,
        animationSpec = tween(durationMillis = (150 / speed).roundToInt(), easing = FastOutSlowInEasing),
        label = "ringerSecondaryAlpha"
    )

    val ringerSecondaryScale by animateFloatAsState(
        targetValue = if (ringerSecondaryVisible && isRingerMode) 1f else 0.4f,
        animationSpec = spring(
            dampingRatio = 0.52f,
            stiffness = 320f * speedSq
        ),
        label = "ringerSecondaryScale"
    )

    val bellShakeRotation = remember { Animatable(0f) }

    LaunchedEffect(isRingerMode, activeRingerMode) {
        if (isRingerMode && activeRingerMode == RingerMode.RING) {
            launch {
                if (settings.hapticsEnabled) {
                    try {
                        val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                            val vm = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                            vm?.defaultVibrator
                        } else {
                            @Suppress("DEPRECATION")
                            context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                        }
                        if (vibrator != null && vibrator.hasVibrator()) {
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                val timings = longArrayOf(0, 25, 100, 25, 100, 25)
                                val amplitudes = intArrayOf(0, 180, 0, 200, 0, 220)
                                vibrator.vibrate(VibrationEffect.createWaveform(timings, amplitudes, -1))
                            } else {
                                @Suppress("DEPRECATION")
                                vibrator.vibrate(longArrayOf(0, 25, 100, 25, 100, 25), -1)
                            }
                        } else {
                            for (i in 0 until 3) {
                                if (i > 0) delay(100)
                                view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                            }
                        }
                    } catch (_: Throwable) {
                        view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                    }
                }
            }
            bellShakeRotation.snapTo(0f)
            val animDuration = (1000 / speed).roundToInt()
            val rotSpec = keyframes<Float> {
                durationMillis = animDuration
                0f at 0 using FastOutSlowInEasing
                -24f at (animDuration * 0.06f).roundToInt() using FastOutSlowInEasing
                24f at (animDuration * 0.13f).roundToInt() using FastOutSlowInEasing
                -18f at (animDuration * 0.22f).roundToInt() using FastOutSlowInEasing
                14f at (animDuration * 0.33f).roundToInt() using FastOutSlowInEasing
                -10f at (animDuration * 0.46f).roundToInt() using FastOutSlowInEasing
                6f at (animDuration * 0.60f).roundToInt() using FastOutSlowInEasing
                -3f at (animDuration * 0.75f).roundToInt() using FastOutSlowInEasing
                1f at (animDuration * 0.88f).roundToInt() using FastOutSlowInEasing
                0f at animDuration using FastOutSlowInEasing
            }
            bellShakeRotation.animateTo(0f, animationSpec = rotSpec)
        } else {
            bellShakeRotation.snapTo(0f)
        }
    }

    val vibrateShakeOffset = remember { Animatable(0f) }
    LaunchedEffect(isRingerMode, activeRingerMode) {
        if (isRingerMode && activeRingerMode == RingerMode.VIBRATE) {
            vibrateShakeOffset.snapTo(0f)
            val vibDuration = (600 / speed).roundToInt()
            val vibSpec = keyframes<Float> {
                durationMillis = vibDuration
                0f at 0 using FastOutSlowInEasing
                -3f at (vibDuration * 0.08f).roundToInt() using FastOutSlowInEasing
                3f at (vibDuration * 0.16f).roundToInt() using FastOutSlowInEasing
                -3f at (vibDuration * 0.25f).roundToInt() using FastOutSlowInEasing
                3f at (vibDuration * 0.35f).roundToInt() using FastOutSlowInEasing
                -2f at (vibDuration * 0.48f).roundToInt() using FastOutSlowInEasing
                2f at (vibDuration * 0.62f).roundToInt() using FastOutSlowInEasing
                -1f at (vibDuration * 0.78f).roundToInt() using FastOutSlowInEasing
                0f at vibDuration using FastOutSlowInEasing
            }
            vibrateShakeOffset.animateTo(0f, animationSpec = vibSpec)
        } else {
            vibrateShakeOffset.snapTo(0f)
        }
    }

    val chargingPct = charging?.percentage ?: 0
    val targetChargingFraction = if (isCharging) (chargingPct.toFloat() / 100f).coerceIn(0f, 1f) else 0f
    val animatedChargingProgress by animateFloatAsState(
        targetValue = targetChargingFraction,
        animationSpec = if (isCharging) {
            tween(
                durationMillis = (750 / speed).roundToInt(),
                delayMillis = (60 / speed).roundToInt(),
                easing = FastOutSlowInEasing
            )
        } else {
            tween(
                durationMillis = (150 / speed).roundToInt(),
                easing = FastOutLinearInEasing
            )
        },
        label = "chargingProgress"
    )

    val taskConfirmationAlpha by animateFloatAsState(
        targetValue = if (isTaskConfirmation) 1f else 0f,
        animationSpec = tween(durationMillis = (130 / speed).roundToInt(), easing = FastOutSlowInEasing),
        label = "taskConfirmationAlpha"
    )

    val clipboardContentAlpha by animateFloatAsState(
        targetValue = if (isClipboard) 1f else 0f,
        animationSpec = tween(durationMillis = (130 / speed).roundToInt(), easing = FastOutSlowInEasing),
        label = "clipboardContentAlpha"
    )

    // Airplane Mode animations:
    val airplaneContentAlpha by animateFloatAsState(
        targetValue = if (isAirplaneMode) 1f else 0f,
        animationSpec = tween(durationMillis = (130 / speed).roundToInt(), easing = FastOutSlowInEasing),
        label = "airplaneContentAlpha"
    )

    var airplaneSecondaryVisible by remember { mutableStateOf(false) }
    LaunchedEffect(isAirplaneMode) {
        if (isAirplaneMode) {
            airplaneSecondaryVisible = false
            kotlinx.coroutines.delay((100L / speed).toLong())
            airplaneSecondaryVisible = true
        } else {
            airplaneSecondaryVisible = false
        }
    }

    val airplaneSecondaryAlpha by animateFloatAsState(
        targetValue = if (airplaneSecondaryVisible && isAirplaneMode) 1f else 0f,
        animationSpec = tween(durationMillis = (150 / speed).roundToInt(), easing = FastOutSlowInEasing),
        label = "airplaneSecondaryAlpha"
    )

    val airplaneSecondaryScale by animateFloatAsState(
        targetValue = if (airplaneSecondaryVisible && isAirplaneMode) 1f else 0.4f,
        animationSpec = spring(
            dampingRatio = 0.52f,
            stiffness = 320f * speedSq
        ),
        label = "airplaneSecondaryScale"
    )

    val airplaneFlightProgress = remember { Animatable(0f) }
    LaunchedEffect(isAirplaneMode, activeAirplaneMode) {
        if (isAirplaneMode && activeAirplaneMode != null) {
            airplaneFlightProgress.snapTo(0f)
            airplaneFlightProgress.animateTo(
                targetValue = 1f,
                animationSpec = if (activeAirplaneMode == true) {
                    tween(durationMillis = (500 / speed).roundToInt(), easing = FastOutSlowInEasing)
                } else {
                    tween(durationMillis = (450 / speed).roundToInt(), easing = FastOutLinearInEasing)
                }
            )
        }
    }

    val teardropEarRadius = if (settings.isTeardropCutout) 11.dp else 0.dp
    var mainPillRect by remember { mutableStateOf<android.graphics.Rect?>(null) }
    var auxBubbleRect by remember { mutableStateOf<android.graphics.Rect?>(null) }
    LaunchedEffect(isAuxBubbleMode) {
        if (!isAuxBubbleMode && auxBubbleRect != null) {
            auxBubbleRect = null
            onCompactRectsChange(listOfNotNull(mainPillRect))
        }
    }
    val isCallActive = isCall && primaryPriority == IslandPriority.CALL
    val isRecordingActive = isRecording && primaryPriority == IslandPriority.SCREEN_RECORDING
    val isTimerActive = isTimer && primaryPriority == IslandPriority.TIMER
    val isFpsActive = isFps && primaryPriority == IslandPriority.FPS
    val isRamActive = isRam && primaryPriority == IslandPriority.RAM
    val isWeatherActive = isWeather && primaryPriority == IslandPriority.WEATHER
    val isNetworkSpeedActive = isNetworkSpeed && primaryPriority == IslandPriority.NETWORK_SPEED

    val isSideCutout = settings.isLeftCutout || settings.isRightCutout
    val callIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(104.dp, 190.dp)
    } else {
        (75.dp + (settings.widthDp * 0.35f).dp).coerceIn(116.dp, 190.dp) + (teardropEarRadius * 2f)
    }
    val recordingIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(98.dp, 190.dp)
    } else {
        (75.dp + (settings.widthDp * 0.35f).dp).coerceIn(116.dp, 190.dp) + (teardropEarRadius * 2f)
    }
    val chargingIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(124.dp, 215.dp)
    } else {
        (115.dp + (settings.widthDp * 0.35f).dp).coerceIn(156.dp, 215.dp) + (teardropEarRadius * 2f)
    }
    val unlockIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(94.dp, 180.dp)
    } else {
        (settings.widthDp * 0.82f).dp.coerceAtLeast(96.dp) + (teardropEarRadius * 2f)
    }
    val ringerIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(114.dp, 200.dp)
    } else {
        (110.dp + (settings.widthDp * 0.35f).dp).coerceIn(150.dp, 205.dp) + (teardropEarRadius * 2f)
    }
    val airplaneIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(98.dp, 190.dp)
    } else {
        (105.dp + (settings.widthDp * 0.35f).dp).coerceIn(148.dp, 200.dp) + (teardropEarRadius * 2f)
    }
    val taskConfirmationIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(96.dp, 190.dp)
    } else {
        (115.dp + (settings.widthDp * 0.35f).dp).coerceIn(150.dp, 205.dp) + (teardropEarRadius * 2f)
    }
    val clipboardIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(96.dp, 190.dp)
    } else {
        (115.dp + (settings.widthDp * 0.35f).dp).coerceIn(150.dp, 205.dp) + (teardropEarRadius * 2f)
    }
    val fpsIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(90.dp, 190.dp)
    } else {
        (75.dp + (settings.widthDp * 0.35f).dp).coerceIn(120.dp, 195.dp) + (teardropEarRadius * 2f)
    }
    val ramIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(90.dp, 190.dp)
    } else {
        (75.dp + (settings.widthDp * 0.35f).dp).coerceIn(120.dp, 195.dp) + (teardropEarRadius * 2f)
    }
    val weatherIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(90.dp, 185.dp)
    } else {
        (70.dp + (settings.widthDp * 0.35f).dp).coerceIn(102.dp, 185.dp) + (teardropEarRadius * 2f)
    }
    val networkSpeedIslandWidth = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(116.dp, 205.dp)
    } else {
        (85.dp + (settings.widthDp * 0.35f).dp).coerceIn(132.dp, 205.dp) + (teardropEarRadius * 2f)
    }

    val minDualCenter = when (compactPrimaryPriority) {
        IslandPriority.NETWORK_SPEED -> 114.dp
        IslandPriority.FPS, IslandPriority.RAM -> 108.dp
        IslandPriority.CHARGING -> 112.dp
        IslandPriority.CALL, IslandPriority.SCREEN_RECORDING, IslandPriority.TIMER -> 104.dp
        IslandPriority.WEATHER -> 98.dp
        IslandPriority.ALARM -> 98.dp
        else -> 96.dp
    }
    val minDualLeft = when (compactPrimaryPriority) {
        IslandPriority.NETWORK_SPEED -> 116.dp
        IslandPriority.CHARGING -> 120.dp
        IslandPriority.CALL -> 104.dp
        IslandPriority.SCREEN_RECORDING, IslandPriority.TIMER -> 98.dp
        IslandPriority.FPS, IslandPriority.RAM -> 90.dp
        IslandPriority.WEATHER -> 90.dp
        IslandPriority.ALARM -> 98.dp
        else -> 92.dp
    }

    val bubbleSize = settings.heightDp.dp
    val dualMainShiftLeft = if (!isSideCutout) (-1).dp else 0.dp
    // Dual activity compact main pill width: clamped at a safe squash floor individually tailored per indicator
    // so indicators like call timer, recording timer, fps, weather, and wifi speed never get squashed.
    val compactMainFull = if (isSideCutout) {
        settings.widthDp.dp.coerceIn(minDualLeft, 160.dp)
    } else {
        (settings.widthDp * 0.53f).dp.coerceIn(minDualCenter, 120.dp)
    }
    val compactMainHalf = compactMainFull / 2f

    var card1PosExpanded by remember { mutableStateOf(false) }
    var card1SizeExpanded by remember { mutableStateOf(false) }
    val card1Active = if (isShelfStyle) card1PosExpanded else isExpanded
    val shelfCard1ExpandProgress by animateFloatAsState(
        targetValue = if (card1PosExpanded && !isCharging && !isUnlock && !isBluetooth && !isRingerMode) 1f else 0f,
        animationSpec = sizeAnimSpecFloat,
        label = "shelfCard1ExpandProgress"
    )
    val card1ExpandProgress = if (isShelfStyle) shelfCard1ExpandProgress else expandProgress

    // Minimised Island Pill: sits docked at settings.topOffsetDp.dp (or flush at 0.dp in Tear-drop mode).
    // When expanding, it animates from its compact width down to 0.dp.
    // When minimising, it animates from 0.dp back to its compact width.
    val targetCompactWidth = when {
        !isOccupied && !settings.alwaysShowPill && !hasPersistent && !isDimensionPreview -> 0.dp
        card1Active -> 0.dp // Shrinks horizontally into 0 width while card expands!
        isDimensionPreview -> {
            if (isSideCutout) {
                settings.widthDp.dp.coerceAtLeast(settings.heightDp.dp)
            } else {
                settings.widthDp.dp.coerceAtLeast(80.dp) + (teardropEarRadius * 2f)
            }
        }
        isCharging || (!isCompactDual && primaryPriority == IslandPriority.CHARGING) -> chargingIslandWidth
        isTaskConfirmation -> taskConfirmationIslandWidth
        isRingerMode -> ringerIslandWidth
        isAirplaneMode -> airplaneIslandWidth
        isClipboard -> clipboardIslandWidth
        isUnlock || isBluetooth -> unlockIslandWidth
        isAuxBubbleMode && !isSwapMerging -> compactMainFull + (teardropEarRadius * 2f)
        isCallActive -> callIslandWidth
        isRecordingActive -> recordingIslandWidth
        isTimerActive -> recordingIslandWidth
        isNetworkSpeedActive -> networkSpeedIslandWidth
        isFpsActive -> fpsIslandWidth
        isRamActive -> ramIslandWidth
        isWeatherActive -> weatherIslandWidth
        isOccupied || hasPersistent -> {
            if (isSideCutout) {
                val minWidth = if (primaryPriority == IslandPriority.MEDIA) 92.dp else settings.heightDp.dp
                settings.widthDp.dp.coerceAtLeast(minWidth)
            } else {
                settings.widthDp.dp.coerceAtLeast(80.dp) + (teardropEarRadius * 2f)
            }
        }
        else -> {
            if (isSideCutout) {
                settings.widthDp.dp.coerceAtLeast(settings.heightDp.dp)
            } else {
                settings.widthDp.dp.coerceAtLeast(80.dp) + (teardropEarRadius * 2f)
            }
        }
    }

    // Expanded Cards: Card 1 (and Card 2 if dual mode).
    // When expanded, Card 1 slides down to (settings.topOffsetDp + 52).dp, widening to 340.dp * scale.
    // When minimising, Card 1 shrinks back to 0.dp width (transitioning into the small circle at the punch hole) as it slides back up.
    val portraitScreenWidthDp = minOf(configuration.screenWidthDp, configuration.screenHeightDp).dp
    val portraitScreenHeightDp = maxOf(configuration.screenWidthDp, configuration.screenHeightDp).dp
    val screenWidth = portraitScreenWidthDp
    val expandedCardFullWidth = (340.dp * settings.expandedScale).coerceAtMost(screenWidth - 16.dp)
    val targetCard1Width = when {
        card1SizeExpanded && card1Active && !isCharging && !isUnlock && !isBluetooth && !isRingerMode && !isAirplaneMode && !isClipboard && !isTaskConfirmation -> expandedCardFullWidth
        card1Active && !isCharging && !isUnlock && !isBluetooth && !isRingerMode && !isAirplaneMode && !isClipboard && !isTaskConfirmation -> (settings.heightDp * 1.35f).dp
        else -> 0.dp
    }

    val notifText = currentNotif?.text ?: ""
    val isLongNotif = notifText.length > 55 || notifText.contains('\n')
    val notifExtraHeight = ((settings.notificationMaxLines - 2).coerceAtLeast(0) * 18).dp
    val notifBaseHeight = when {
        isKeyboardFocused -> 188.dp + notifExtraHeight
        isLongNotif -> 168.dp + notifExtraHeight
        else -> 144.dp + notifExtraHeight
    }

    val mediaExtraLyricsHeight = if (hasAvailableLyrics) (24.dp * settings.expandedScale) else 0.dp
    val expandedCard1FullHeight = when {
        primaryPriority == IslandPriority.SCREEN_RECORDING || primaryPriority == IslandPriority.TIMER || primaryPriority == IslandPriority.CALL || primaryPriority == IslandPriority.FPS || primaryPriority == IslandPriority.RAM || primaryPriority == IslandPriority.WEATHER || primaryPriority == IslandPriority.NETWORK_SPEED || primaryPriority == IslandPriority.CHARGING || primaryPriority == IslandPriority.ALARM -> (78.dp * settings.expandedScale).coerceAtLeast(68.dp)
        primaryPriority == IslandPriority.PROGRESS -> (84.dp * settings.expandedScale).coerceAtLeast(74.dp)
        primaryPriority == IslandPriority.POP_NOTIFICATION -> (notifBaseHeight * settings.expandedScale).coerceAtLeast(136.dp)
        primaryPriority == IslandPriority.FLASHLIGHT -> (98.dp * settings.expandedScale).coerceAtLeast(84.dp)
        primaryPriority == IslandPriority.MEDIA -> ((195.dp * settings.expandedScale) + mediaExtraLyricsHeight).coerceAtLeast(155.dp)
        else -> (195.dp * settings.expandedScale).coerceAtLeast(155.dp)
    }
    val targetCard1Height = if (card1SizeExpanded && card1Active) expandedCard1FullHeight else settings.heightDp.dp

    val targetCornerRadius = when {
        card1SizeExpanded && card1Active && !isCharging && !isUnlock && !isBluetooth && !isRingerMode -> 28.dp
        else -> settings.cornerRadiusDp.dp
    }

    fun getExpandedHeightForPriority(priority: IslandPriority?): Dp {
        val baseH = when (priority) {
            IslandPriority.CALL,
            IslandPriority.SCREEN_RECORDING,
            IslandPriority.TIMER,
            IslandPriority.FPS,
            IslandPriority.RAM,
            IslandPriority.WEATHER,
            IslandPriority.NETWORK_SPEED,
            IslandPriority.CHARGING,
            IslandPriority.ALARM -> 78.dp
            IslandPriority.PROGRESS -> 84.dp
            IslandPriority.POP_NOTIFICATION -> notifBaseHeight
            IslandPriority.FLASHLIGHT -> 98.dp
            IslandPriority.MEDIA -> if (hasAvailableLyrics) 202.dp else 180.dp
            else -> 180.dp
        }
        val minH = when (priority) {
            IslandPriority.CALL,
            IslandPriority.SCREEN_RECORDING,
            IslandPriority.TIMER,
            IslandPriority.FPS,
            IslandPriority.RAM,
            IslandPriority.WEATHER,
            IslandPriority.NETWORK_SPEED,
            IslandPriority.CHARGING,
            IslandPriority.ALARM -> 68.dp
            IslandPriority.PROGRESS -> 74.dp
            IslandPriority.POP_NOTIFICATION -> 136.dp
            IslandPriority.FLASHLIGHT -> 84.dp
            else -> 150.dp
        }
        return (baseH * settings.expandedScale).coerceAtLeast(minH)
    }

    val leftCutoutAnchorCenterX = (-screenWidth / 2f) + 28.dp + settings.horizontalOffsetDp.dp
    val rightCutoutAnchorCenterX = (screenWidth / 2f) - 28.dp + settings.horizontalOffsetDp.dp
    val pillOriginX = when {
        settings.isLeftCutout -> leftCutoutAnchorCenterX
        settings.isRightCutout -> rightCutoutAnchorCenterX
        else -> settings.horizontalOffsetDp.dp
    }
    val pillOriginY = if (settings.isTeardropCutout) 0.dp else settings.topOffsetDp.dp
    val compactPillHeightDp = if (settings.isTeardropCutout) {
        settings.heightDp.dp + (settings.topOffsetDp.dp * 0.25f)
    } else {
        settings.heightDp.dp
    }
    val densityForScreen = LocalDensity.current
    val displayRotation = remember(configuration, serviceDisplayRotation) {
        serviceDisplayRotation.takeIf {
            !isLandscape || it == android.view.Surface.ROTATION_90 || it == android.view.Surface.ROTATION_270
        } ?: runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                view.display?.rotation ?: serviceDisplayRotation
            } else {
                val wm = context.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager
                @Suppress("DEPRECATION")
                wm?.defaultDisplay?.rotation ?: serviceDisplayRotation
            }
        }.getOrDefault(serviceDisplayRotation)
    }
    val isRotated270 = isLandscape && displayRotation == android.view.Surface.ROTATION_270

    val (fullScreenWidthDp, fullScreenHeightDp) = remember(configuration, displayRotation, densityForScreen) {
        val wm = context.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager
        val bounds = if (wm != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            wm.currentWindowMetrics.bounds
        } else if (wm != null) {
            val metrics = android.util.DisplayMetrics()
            @Suppress("DEPRECATION")
            wm.defaultDisplay?.getRealMetrics(metrics)
            android.graphics.Rect(0, 0, metrics.widthPixels, metrics.heightPixels)
        } else {
            null
        }
        if (bounds != null && bounds.width() > 0 && bounds.height() > 0) {
            with(densityForScreen) { bounds.width().toDp() to bounds.height().toDp() }
        } else {
            configuration.screenWidthDp.dp to configuration.screenHeightDp.dp
        }
    }
    val expandedOriginX = if (isLandscape) {
        val pillCenterFromEdge = pillOriginY + (compactPillHeightDp / 2f)
        if (isRotated270) (fullScreenWidthDp / 2f) - pillCenterFromEdge else (-fullScreenWidthDp / 2f) + pillCenterFromEdge
    } else {
        pillOriginX
    }
    val expandedOriginY = if (isLandscape) {
        if (isRotated270) {
            (fullScreenHeightDp / 2f) + pillOriginX - (settings.heightDp.dp / 2f)
        } else {
            (fullScreenHeightDp / 2f) - pillOriginX - (settings.heightDp.dp / 2f)
        }
    } else {
        pillOriginY
    }

    val expandedCard1Y = when {
        isLandscape -> 16.dp
        settings.isTeardropCutout -> (settings.topOffsetDp + 44).dp
        else -> (settings.topOffsetDp + 52).dp
    }
    val cardSpacing = 10.dp

    val showSecondaryCard = !isCharging && !isUnlock && !isBluetooth && !isRingerMode && isDual && secondaryPriority != null
    val showTertiaryCard = !isCharging && !isUnlock && !isBluetooth && !isRingerMode && isTriple && tertiaryPriority != null
    val fullCard2Height = if (showSecondaryCard) getExpandedHeightForPriority(secondaryPriority) else 0.dp
    val fullCard3Height = if (showTertiaryCard) getExpandedHeightForPriority(tertiaryPriority) else 0.dp
    val expandedCard2Y = expandedCard1Y + expandedCard1FullHeight + cardSpacing
    val expandedCard3Y = expandedCard2Y + fullCard2Height + cardSpacing

    // Card 2 & Card 3 independently emerge from the island pill: Y position moves first, then sizing blooms open!
    var card2PosExpanded by remember { mutableStateOf(false) }
    var card2SizeExpanded by remember { mutableStateOf(false) }
    var card3PosExpanded by remember { mutableStateOf(false) }
    var card3SizeExpanded by remember { mutableStateOf(false) }
    LaunchedEffect(isExpanded) {
        if (isExpanded) {
            if (isShelfStyle) {
                if (showSecondaryCard && showTertiaryCard) {
                    launch {
                        card3PosExpanded = true
                        kotlinx.coroutines.delay((30L / speed).toLong().coerceIn(14L, 50L))
                        card3SizeExpanded = true
                    }
                    launch {
                        kotlinx.coroutines.delay((32L / speed).toLong().coerceIn(16L, 48L))
                        card2PosExpanded = true
                        kotlinx.coroutines.delay((30L / speed).toLong().coerceIn(14L, 50L))
                        card2SizeExpanded = true
                    }
                    launch {
                        kotlinx.coroutines.delay((64L / speed).toLong().coerceIn(32L, 95L))
                        card1PosExpanded = true
                        kotlinx.coroutines.delay((34L / speed).toLong().coerceIn(16L, 56L))
                        card1SizeExpanded = true
                    }
                } else if (showSecondaryCard) {
                    launch {
                        card2PosExpanded = true
                        kotlinx.coroutines.delay((32L / speed).toLong().coerceIn(14L, 55L))
                        card2SizeExpanded = true
                    }
                    launch {
                        kotlinx.coroutines.delay((38L / speed).toLong().coerceIn(18L, 55L))
                        card1PosExpanded = true
                        kotlinx.coroutines.delay((36L / speed).toLong().coerceIn(16L, 60L))
                        card1SizeExpanded = true
                    }
                } else {
                    card1PosExpanded = true
                    launch {
                        kotlinx.coroutines.delay((48L / speed).toLong().coerceIn(20L, 85L))
                        card1SizeExpanded = true
                    }
                }
            } else {
                card1PosExpanded = true
                launch {
                    kotlinx.coroutines.delay((48L / speed).toLong().coerceIn(20L, 85L))
                    card1SizeExpanded = true
                }
                launch {
                    kotlinx.coroutines.delay((15L / speed).toLong().coerceAtLeast(8L))
                    card2PosExpanded = true
                    kotlinx.coroutines.delay((50L / speed).toLong().coerceIn(20L, 85L))
                    card2SizeExpanded = true
                }
                launch {
                    kotlinx.coroutines.delay((32L / speed).toLong().coerceAtLeast(16L))
                    card3PosExpanded = true
                    kotlinx.coroutines.delay((52L / speed).toLong().coerceIn(20L, 85L))
                    card3SizeExpanded = true
                }
            }
        } else {
            card1SizeExpanded = false
            card1PosExpanded = false
            card3SizeExpanded = false
            card2SizeExpanded = false
            card3PosExpanded = false
            card2PosExpanded = false
        }
    }

    val shelfOriginY = if (isShelfStyle) expandedOriginY + 5.5.dp else expandedOriginY
    val targetCard2X = if (card2PosExpanded && showSecondaryCard) 0.dp else expandedOriginX
    val targetCard2Y = if (card2PosExpanded && showSecondaryCard) expandedCard2Y else shelfOriginY
    val targetCard2Width = when {
        card2SizeExpanded && showSecondaryCard -> expandedCardFullWidth
        card2PosExpanded && showSecondaryCard -> if (isShelfStyle) (targetCompactWidth.coerceAtLeast(96.dp) * 0.82f) else (settings.heightDp * 1.25f).dp
        else -> 0.dp
    }
    val targetCard2Height = if (card2SizeExpanded && showSecondaryCard) fullCard2Height else settings.heightDp.dp
    val targetCard2CornerRadius = if (card2SizeExpanded && showSecondaryCard) 28.dp else settings.cornerRadiusDp.dp
    val targetCard2Alpha = if (card2PosExpanded && showSecondaryCard) 1f else 0f
    val targetCard2ContentAlpha = if (card2SizeExpanded && showSecondaryCard) 1f else 0f

    val targetCard3X = if (card3PosExpanded && showTertiaryCard) 0.dp else expandedOriginX
    val targetCard3Y = if (card3PosExpanded && showTertiaryCard) expandedCard3Y else shelfOriginY
    val targetCard3Width = when {
        card3SizeExpanded && showTertiaryCard -> expandedCardFullWidth
        card3PosExpanded && showTertiaryCard -> (settings.heightDp * 1.25f).dp
        else -> 0.dp
    }
    val targetCard3Height = if (card3SizeExpanded && showTertiaryCard) fullCard3Height else settings.heightDp.dp
    val targetCard3CornerRadius = if (card3SizeExpanded && showTertiaryCard) 28.dp else settings.cornerRadiusDp.dp
    val targetCard3Alpha = if (card3PosExpanded && showTertiaryCard) 1f else 0f
    val targetCard3ContentAlpha = if (card3SizeExpanded && showTertiaryCard) 1f else 0f

    val targetDualMainShiftX = if (!isCharging && !isUnlock && !isBluetooth && !isRingerMode && isAuxBubbleMode && !isExpanded && !isSideCutout && !isSwapMerging && !isDimensionPreview) {
        -dualMainShiftLeft
    } else {
        0.dp
    }
    val animatedDualMainShiftX by animateDpAsState(
        targetValue = targetDualMainShiftX,
        animationSpec = compactPillWidthAnimSpec,
        label = "dualMainShiftX"
    )
    val bubbleGap = 5.dp
    val restingBubbleCenterX = if (isSideCutout) {
        compactMainFull + bubbleGap + (bubbleSize / 2f)
    } else {
        (compactMainHalf - dualMainShiftLeft) + bubbleGap + (bubbleSize / 2f)
    }

    val shouldEmergeSecondary = !isCharging && !isUnlock && !isBluetooth && !isRingerMode && isAuxBubbleMode && !isExpanded && (isOccupied || hasPersistent) && !isSwapMerging && !isDimensionPreview
    var secondaryBubbleEmerged by remember { mutableStateOf(false) }
    val bubbleEmergeDir = if (settings.isRightCutout) -1f else 1f
    val mainRecoilOffsetX = remember { Animatable(0f) }
    LaunchedEffect(shouldEmergeSecondary) {
        if (shouldEmergeSecondary) {
            kotlinx.coroutines.delay((30L / speed).toLong().coerceAtLeast(10L))
            mainRecoilOffsetX.animateTo(
                targetValue = -bubbleEmergeDir * 7.5f,
                animationSpec = tween(
                    durationMillis = (75 / speed).roundToInt().coerceIn(35, 130),
                    easing = FastOutSlowInEasing
                )
            )
            secondaryBubbleEmerged = true
            launch {
                mainRecoilOffsetX.animateTo(
                    targetValue = 0f,
                    animationSpec = spring(
                        dampingRatio = 0.54f,
                        stiffness = 430f * speedSq
                    )
                )
            }
        } else {
            secondaryBubbleEmerged = false
            mainRecoilOffsetX.animateTo(
                targetValue = 0f,
                animationSpec = spring(
                    dampingRatio = 0.85f,
                    stiffness = 380f * speedSq
                )
            )
        }
    }
    val recoilDp = mainRecoilOffsetX.value.dp

    val targetBubbleOffsetX = when {
        secondaryBubbleEmerged && shouldEmergeSecondary -> restingBubbleCenterX
        isSideCutout -> bubbleSize / 2f
        else -> 0.dp
    }

    val bubbleOffsetAnimSpec = if (secondaryBubbleEmerged && shouldEmergeSecondary) {
        spring<Dp>(
            dampingRatio = settings.splitDamping, // Slight bounce! Gently overshoots by ~3-4dp and bounces back
            stiffness = settings.splitStiffness * speedSq
        )
    } else {
        spring<Dp>(
            dampingRatio = 0.85f, // Smooth retraction back inside the punch hole
            stiffness = 380f * speedSq
        )
    }

    val targetHorizontalOffset = if (card1Active && !isCharging && !isUnlock && !isBluetooth && !isRingerMode) {
        0.dp
    } else {
        expandedOriginX
    }

    val targetTopOffset = if (card1Active && !isCharging && !isUnlock && !isBluetooth && !isRingerMode) {
        expandedCard1Y
    } else {
        expandedOriginY
    }

    val animatedCompactWidth by animateDpAsState(targetValue = targetCompactWidth, animationSpec = compactPillWidthAnimSpec, label = "compactWidth")
    val animatedCard1Width by animateDpAsState(targetValue = targetCard1Width, animationSpec = sizeAnimSpecDp, label = "card1Width")
    val animatedCard1Height by animateDpAsState(targetValue = targetCard1Height, animationSpec = sizeAnimSpecDp, label = "card1Height")
    val animatedCornerRadius by animateDpAsState(targetValue = targetCornerRadius, animationSpec = sizeAnimSpecDp, label = "cornerRadius")
    val animatedCard2X by animateDpAsState(targetValue = targetCard2X, animationSpec = positionAnimSpecDp, label = "card2X")
    val animatedCard2Y by animateDpAsState(targetValue = targetCard2Y, animationSpec = positionAnimSpecDp, label = "card2Y")
    val animatedCard2Width by animateDpAsState(targetValue = targetCard2Width, animationSpec = sizeAnimSpecDp, label = "card2Width")
    val animatedCard2Height by animateDpAsState(targetValue = targetCard2Height, animationSpec = sizeAnimSpecDp, label = "card2Height")
    val animatedCard2CornerRadius by animateDpAsState(targetValue = targetCard2CornerRadius, animationSpec = sizeAnimSpecDp, label = "card2CornerRadius")
    val animatedCard2Alpha by animateFloatAsState(targetValue = targetCard2Alpha, animationSpec = sizeAnimSpecFloat, label = "card2Alpha")
    val animatedCard2ContentAlpha by animateFloatAsState(targetValue = targetCard2ContentAlpha, animationSpec = sizeAnimSpecFloat, label = "card2ContentAlpha")
    val animatedCard3X by animateDpAsState(targetValue = targetCard3X, animationSpec = positionAnimSpecDp, label = "card3X")
    val animatedCard3Y by animateDpAsState(targetValue = targetCard3Y, animationSpec = positionAnimSpecDp, label = "card3Y")
    val animatedCard3Width by animateDpAsState(targetValue = targetCard3Width, animationSpec = sizeAnimSpecDp, label = "card3Width")
    val animatedCard3Height by animateDpAsState(targetValue = targetCard3Height, animationSpec = sizeAnimSpecDp, label = "card3Height")
    val animatedCard3CornerRadius by animateDpAsState(targetValue = targetCard3CornerRadius, animationSpec = sizeAnimSpecDp, label = "card3CornerRadius")
    val animatedCard3Alpha by animateFloatAsState(targetValue = targetCard3Alpha, animationSpec = sizeAnimSpecFloat, label = "card3Alpha")
    val animatedCard3ContentAlpha by animateFloatAsState(targetValue = targetCard3ContentAlpha, animationSpec = sizeAnimSpecFloat, label = "card3ContentAlpha")
    val animatedBubbleOffsetX by animateDpAsState(targetValue = targetBubbleOffsetX, animationSpec = bubbleOffsetAnimSpec, label = "bubbleOffsetX")
    val animatedHorizontalOffset by animateDpAsState(targetValue = targetHorizontalOffset, animationSpec = positionAnimSpecDp, label = "horizontalOffset")
    val animatedTopOffset by animateDpAsState(targetValue = targetTopOffset, animationSpec = positionAnimSpecDp, label = "topOffset")

    val cardContainerAlpha = if (card1Active) 1f else ((card1ExpandProgress - 0.05f) / 0.95f).coerceIn(0f, 1f)

    var card1OffsetX by remember { mutableFloatStateOf(0f) }
    var card2OffsetX by remember { mutableFloatStateOf(0f) }
    var card3OffsetX by remember { mutableFloatStateOf(0f) }

    val animatedCard1OffsetX by animateFloatAsState(
        targetValue = card1OffsetX,
        animationSpec = spring(dampingRatio = 0.76f, stiffness = 420f * speedSq),
        label = "card1OffsetX"
    )
    val animatedCard2OffsetX by animateFloatAsState(
        targetValue = card2OffsetX,
        animationSpec = spring(dampingRatio = 0.76f, stiffness = 420f * speedSq),
        label = "card2OffsetX"
    )
    val animatedCard3OffsetX by animateFloatAsState(
        targetValue = card3OffsetX,
        animationSpec = spring(dampingRatio = 0.76f, stiffness = 420f * speedSq),
        label = "card3OffsetX"
    )

    LaunchedEffect(isExpanded) {
        if (!isExpanded) {
            card1OffsetX = 0f
            card2OffsetX = 0f
            card3OffsetX = 0f
        }
    }

    // Parentheses overshoot animation: curve shoots out with dynamic spring physics and settles
    val parenthesisExtraShoot = remember { Animatable(0f) }
    var wasExpanded by remember { mutableStateOf(isExpanded) }
    var wasOccupied by remember { mutableStateOf(isOccupied) }

    LaunchedEffect(isExpanded, isOccupied, settings.bubbleEffectEnabled) {
        val justMinimised = wasExpanded && !isExpanded
        val justAppeared = !wasOccupied && isOccupied && !isExpanded
        wasExpanded = isExpanded
        wasOccupied = isOccupied

        if (settings.bubbleEffectEnabled && (justMinimised || justAppeared)) {
            parenthesisExtraShoot.snapTo(0f)
            // Wait for minimised island pill to expand close to punch hole exit (~70ms at 1x speed)
            kotlinx.coroutines.delay((70L / speed).toLong().coerceAtLeast(10L))
            // Shoot outward from the main island with spring bounce and settle back to 0
            parenthesisExtraShoot.animateTo(
                targetValue = 0f,
                initialVelocity = 240f * speed,
                animationSpec = spring(
                    dampingRatio = 0.65f,
                    stiffness = 260f * speedSq
                )
            )
        } else {
            parenthesisExtraShoot.snapTo(0f)
        }
    }

    LaunchedEffect(charging?.timestamp) {
        if (charging != null && settings.hapticsEnabled) {
            view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
        }
    }

    LaunchedEffect(isExpanded, isOccupied, primaryPriority) {
        if (isExpanded) {
            if (!isOccupied || primaryPriority == IslandPriority.IDLE) {
                IslandStateManager.collapse()
            }
        }
    }

    val compactReady = !card1Active && (isOccupied || hasPersistent) &&
        animatedCompactWidth >= (targetCompactWidth * 0.72f).coerceAtLeast(36.dp) &&
        card1ExpandProgress < 0.25f
    val compactBlurTarget = if (compactReady) 0f else 1f
    val compactBlurFraction by animateFloatAsState(
        targetValue = compactBlurTarget,
        animationSpec = if (compactBlurTarget == 0f) {
            tween(durationMillis = (240 / speed).roundToInt(), easing = FastOutSlowInEasing)
        } else {
            tween(durationMillis = (110 / speed).roundToInt(), easing = FastOutSlowInEasing)
        },
        label = "compactBlurFraction"
    )
    val compactBlurDp = (compactBlurFraction * 10f).dp



    // Completely idle and collapsed: nothing is visible on screen. Skip rendering the view hierarchy to preserve CPU & battery.
    if (!isOccupied && !settings.alwaysShowPill && !isDimensionPreview && animatedCompactWidth <= 0.1.dp && !isExpanded && expandProgress <= 0.001f) {
        return@CompositionLocalProvider
    }

    val swipeToSwapModifier = if (!isExpanded && isCompactDual && settings.swapActivitiesOnSwipe) {
        Modifier.pointerInput(isSwappingActivities) {
            var totalDragX = 0f
            detectHorizontalDragGestures(
                onDragStart = { totalDragX = 0f },
                onDragEnd = {
                    if (!isSwappingActivities && kotlin.math.abs(totalDragX) > 18f) {
                        triggerSwapActivities()
                    }
                    totalDragX = 0f
                },
                onHorizontalDrag = { change, dragAmount ->
                    totalDragX += dragAmount
                    if (kotlin.math.abs(totalDragX) > 10f) {
                        change.consume()
                    }
                }
            )
        }
    } else Modifier

    val screenDensity = LocalDensity.current.density

    // Outer container: full touch bounds when expanded to capture outside tap, or exact bounds when minimised.
    // When in landscape, locks compact Droidbubble to portrait orientation along the physical top cutout edge,
    // while expanded cards always display upright in landscape orientation at the top-center of the screen!
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        // Tap outside backdrop when expanded (active during whole expand and collapse animation)
        if (expandProgress > 0.05f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        triggerHaptic()
                        IslandStateManager.collapse()
                    }
            )
        }

        // Expanded Cards Container: Card 1, Card 2, and Card 3 each independently emerge from the island pill!
        if (expandProgress > 0.001f || isExpanded || animatedCard2Alpha > 0.01f || animatedCard3Alpha > 0.01f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .zIndex(if (isShelfStyle && isExpanded && showSecondaryCard && !card1PosExpanded) 2f else 0f),
                contentAlignment = Alignment.TopCenter
            ) {
                val card1BlurTarget = if (card1Active && card1ExpandProgress > 0.32f) 0f else 1f
                val card1BlurFraction by animateFloatAsState(
                    targetValue = card1BlurTarget,
                    animationSpec = if (card1BlurTarget == 0f) {
                        tween(durationMillis = (145 / speed).roundToInt(), easing = FastOutSlowInEasing)
                    } else {
                        tween(durationMillis = (140 / speed).roundToInt(), easing = FastOutSlowInEasing)
                    },
                    label = "card1BlurFraction"
                )
                val card2BlurTarget = if (card2SizeExpanded && animatedCard2ContentAlpha > 0.25f) 0f else 1f
                val card2BlurFraction by animateFloatAsState(
                    targetValue = card2BlurTarget,
                    animationSpec = if (card2BlurTarget == 0f) {
                        tween(durationMillis = (145 / speed).roundToInt(), easing = FastOutSlowInEasing)
                    } else {
                        tween(durationMillis = (140 / speed).roundToInt(), easing = FastOutSlowInEasing)
                    },
                    label = "card2BlurFraction"
                )
                val card3BlurTarget = if (card3SizeExpanded && animatedCard3ContentAlpha > 0.25f) 0f else 1f
                val card3BlurFraction by animateFloatAsState(
                    targetValue = card3BlurTarget,
                    animationSpec = if (card3BlurTarget == 0f) {
                        tween(durationMillis = (145 / speed).roundToInt(), easing = FastOutSlowInEasing)
                    } else {
                        tween(durationMillis = (140 / speed).roundToInt(), easing = FastOutSlowInEasing)
                    },
                    label = "card3BlurFraction"
                )
                val card1Liquid = rememberLiquidCardTouchState(settings.liquidTouchEffect && isExpanded)
                val card2Liquid = rememberLiquidCardTouchState(settings.liquidTouchEffect && isExpanded)
                val card3Liquid = rememberLiquidCardTouchState(settings.liquidTouchEffect && isExpanded)
                val swipeUpToCollapseModifier = if (isExpanded) {
                    Modifier.pointerInput(Unit) {
                        detectVerticalDragGestures { _, dragAmount ->
                            if (dragAmount < -15f) {
                                triggerHaptic()
                                IslandStateManager.collapse()
                            }
                        }
                    }
                } else Modifier

                // Card 3: Tertiary Action Card (rendered behind Card 2 and Card 1 so it emerges cleanly from the island pill)
                if (animatedCard3Width > 1.dp && animatedCard3Height > 1.dp && animatedCard3Alpha > 0.01f) {
                    Box(
                        modifier = Modifier
                            .zIndex(0f)
                            .offset {
                                IntOffset(
                                    x = animatedCard3X.roundToPx() + animatedCard3OffsetX.roundToInt(),
                                    y = animatedCard3Y.roundToPx()
                                )
                            }
                            .width(animatedCard3Width.coerceAtLeast(0.dp))
                            .height(animatedCard3Height.coerceAtLeast(0.dp))
                            .graphicsLayer {
                                alpha = animatedCard3Alpha
                                scaleX = card3Liquid.scale
                                scaleY = card3Liquid.scale
                            }
                            .then(swipeUpToCollapseModifier)
                            .then(card3Liquid.modifier)
                            .clip(RoundedCornerShape(animatedCard3CornerRadius))
                            .then(
                                if (settings.isGlass) {
                                    val bottomClearAlpha = (settings.glassOpacity / 100f).coerceIn(0f, 1f)
                                    Modifier.background(
                                        Brush.verticalGradient(
                                            colorStops = arrayOf(
                                                0.0f to Color.Black,
                                                0.26f to Color.Black,
                                                1.0f to Color.Black.copy(alpha = bottomClearAlpha)
                                            )
                                        )
                                    )
                                } else if (settings.designLanguage == DesignLanguage.MATERIAL3) {
                                    val m3CardBg = lerp(
                                        Color.Black,
                                        lerp(Color(0xFF070709), MaterialTheme.colorScheme.primary, 0.06f),
                                        animatedCard3ContentAlpha.coerceIn(0f, 1f)
                                    )
                                    Modifier.background(m3CardBg)
                                } else {
                                    Modifier.background(Color.Black)
                                }
                            )
                            .then(
                                if (settings.showOutline && settings.designLanguage != DesignLanguage.MATERIAL3 && animatedCard3Width > 8.dp) {
                                    Modifier.border(
                                        width = settings.outlineThicknessDp.dp,
                                        color = tertiaryOutlineColor,
                                        shape = RoundedCornerShape(animatedCard3CornerRadius)
                                    )
                                } else Modifier
                            )
                            .then(
                                if (isExpanded && tertiaryPriority != null) {
                                    Modifier.pointerInput(tertiaryPriority) {
                                        detectHorizontalDragGestures(
                                            onDragEnd = {
                                                val threshold = 160f
                                                when (tertiaryPriority) {
                                                    IslandPriority.MEDIA -> {
                                                        if (abs(card3OffsetX) > threshold) {
                                                            triggerHaptic()
                                                            IslandStateManager.dismissMedia()
                                                        }
                                                    }
                                                    IslandPriority.POP_NOTIFICATION -> {
                                                        if (abs(card3OffsetX) > threshold) {
                                                            triggerHaptic()
                                                            IslandStateManager.dismissCurrentNotification()
                                                        }
                                                    }
                                                    IslandPriority.PROGRESS -> {
                                                        if (abs(card3OffsetX) > threshold) {
                                                            triggerHaptic()
                                                            IslandStateManager.dismissProgress()
                                                        }
                                                    }
                                                    else -> Unit
                                                }
                                                card3OffsetX = 0f
                                            },
                                            onDragCancel = {
                                                card3OffsetX = 0f
                                            },
                                            onHorizontalDrag = { _, dragAmount ->
                                                when (tertiaryPriority) {
                                                    IslandPriority.FLASHLIGHT -> Unit
                                                    IslandPriority.CALL,
                                                    IslandPriority.SCREEN_RECORDING,
                                                    IslandPriority.FPS,
                                                    IslandPriority.RAM,
            IslandPriority.RAM,
                                                    IslandPriority.WEATHER,
                                                    IslandPriority.NETWORK_SPEED -> {
                                                        card3OffsetX += dragAmount * 0.18f
                                                    }
                                                    else -> {
                                                        card3OffsetX += dragAmount
                                                    }
                                                }
                                            }
                                        )
                                    }
                                } else Modifier
                            )
                    ) {
                        if (isExpanded) {
                            if (tertiaryPriority == IslandPriority.MEDIA && settings.fullCoverAlbumArtBackground && mediaArt != null) {
                                FullCoverAlbumArtCardBackground(
                                    bitmap = mediaArt,
                                    alphaProgress = animatedCard3ContentAlpha,
                                    cornerRadius = animatedCard3CornerRadius
                                )
                            } else if (tertiaryPriority == IslandPriority.MEDIA && settings.blurredAlbumArtBackground && mediaArt != null) {
                                BlurredAlbumArtCardBackground(
                                    bitmap = blurredMediaArt ?: mediaArt,
                                    alphaProgress = animatedCard3ContentAlpha,
                                    cornerRadius = animatedCard3CornerRadius,
                                    equalizerMotionEnabled = settings.mediaBlurEqualizer,
                                    isPlaying = currentMedia?.isPlaying == true
                                )
                            } else {
                                tertiaryPriority?.let { tPriority ->
                                    ExpandedCardAmbientGlow(
                                        priority = tPriority,
                                        mediaAccentColor = mediaAccentColor,
                                        alphaProgress = animatedCard3ContentAlpha,
                                        designLanguage = settings.designLanguage,
                                        flashlightBrightnessFraction = (flashlightLevel.toFloat() / maxFlashlightLevel.coerceAtLeast(1)).coerceIn(0.2f, 1f)
                                    )
                                }
                            }

                            if (tertiaryPriority == IslandPriority.MEDIA && settings.mediaWaveAnimation) {
                                MediaBottomWaveOverlay(
                                    accentColor = if (mediaAccentColor != Color.Transparent) mediaAccentColor else Color(0xFF64D2FF),
                                    isPlaying = currentMedia?.isPlaying == true,
                                    alphaMultiplier = animatedCard3ContentAlpha,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }

                        if (animatedCard3ContentAlpha > 0.12f && tertiaryPriority != null) {
                            val isCompactRowCard3 = tertiaryPriority == IslandPriority.FLASHLIGHT ||
                                    tertiaryPriority == IslandPriority.SCREEN_RECORDING ||
                                    tertiaryPriority == IslandPriority.TIMER ||
                                    tertiaryPriority == IslandPriority.CALL ||
                                    tertiaryPriority == IslandPriority.PROGRESS ||
                                    tertiaryPriority == IslandPriority.FPS ||
                                    tertiaryPriority == IslandPriority.RAM ||
                                    tertiaryPriority == IslandPriority.WEATHER ||
                                    tertiaryPriority == IslandPriority.NETWORK_SPEED ||
                                    tertiaryPriority == IslandPriority.CHARGING
                            val card3BlurDp = (card3BlurFraction * 15f).dp
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        horizontal = ((if (tertiaryPriority == IslandPriority.FLASHLIGHT) 16.dp else 20.dp) * settings.expandedScale).coerceIn(14.dp, 24.dp),
                                        vertical = ((if (isCompactRowCard3) 12.dp else if (tertiaryPriority == IslandPriority.POP_NOTIFICATION) 16.dp else 20.dp) * settings.expandedScale).coerceIn(10.dp, 22.dp)
                                    )
                                    .then(
                                        if (card3BlurDp > 0.2.dp) {
                                            Modifier.blur(radius = card3BlurDp, edgeTreatment = BlurredEdgeTreatment.Unbounded)
                                        } else {
                                            Modifier
                                        }
                                    )
                                    .graphicsLayer {
                                        alpha = animatedCard3ContentAlpha
                                        scaleX = 0.94f + (0.06f * animatedCard3ContentAlpha)
                                        scaleY = 0.94f + (0.06f * animatedCard3ContentAlpha)
                                    }
                            ) {
                                ExpandedCardContent(
                                    priority = tertiaryPriority,
                                    media = currentMedia,
                                    notification = if (tertiaryPriority == IslandPriority.PROGRESS) currentProgress else currentNotif,
                                    recording = recording,
                                    activeCall = activeCall,
                                    activeTimer = activeTimer,
                                    flashlightLevel = flashlightLevel,
                                    maxFlashlightLevel = maxFlashlightLevel,
                                    fpsInfo = fpsInfo,
                                    ramInfo = ramInfo,
                                    weatherInfo = weatherInfo,
                                    networkSpeedInfo = networkSpeedInfo,
                                    alarmInfo = alarmInfo,
                                    scale = settings.expandedScale,
                                    spinningAlbumArt = settings.spinningAlbumArt,
                                    wavyProgressBar = settings.wavyProgressBar,
                                    showMediaLyrics = settings.showMediaLyrics,
                                    notificationMaxLines = settings.notificationMaxLines,
                                    charging = charging,
                                    designLanguage = settings.designLanguage,
                                    mediaControlAlignment = settings.mediaControlAlignment,
                                    mediaLayersOrder = settings.mediaLayersOrder,
                                    mediaControlsScale = settings.mediaControlsScale,
                                    mediaLyricsScale = settings.mediaLyricsScale,
                                    onCollapse = {
                                        triggerHaptic()
                                        IslandStateManager.collapse()
                                    }
                                )
                            }
                        }
                        LiquidTouchGlowOverlay(touchState = card3Liquid)
                        GlassEdgeHighlight(
                            glassEnabled = settings.isGlass,
                            glassOpacity = settings.glassOpacity,
                            cornerRadius = animatedCard3CornerRadius,
                            modifier = Modifier.align(Alignment.TopCenter)
                        )
                        GlassEdgeHighlight(
                            glassEnabled = settings.isGlass,
                            glassOpacity = settings.glassOpacity,
                            cornerRadius = animatedCard3CornerRadius,
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )
                    }
                }

                // Card 2: Secondary Action Card (independently emerges from the island pill to its Y location, then blooms open!)
                if (animatedCard2Width > 1.dp && animatedCard2Height > 1.dp && animatedCard2Alpha > 0.01f) {
                    Box(
                        modifier = Modifier
                            .zIndex(if (isShelfStyle && !card1PosExpanded) 3f else 1f)
                            .offset {
                                IntOffset(
                                    x = animatedCard2X.roundToPx() + animatedCard2OffsetX.roundToInt(),
                                    y = animatedCard2Y.roundToPx()
                                )
                            }
                            .width(animatedCard2Width.coerceAtLeast(0.dp))
                            .height(animatedCard2Height.coerceAtLeast(0.dp))
                            .graphicsLayer {
                                alpha = animatedCard2Alpha
                                scaleX = card2Liquid.scale
                                scaleY = card2Liquid.scale
                            }
                            .then(swipeUpToCollapseModifier)
                            .then(card2Liquid.modifier)
                            .clip(RoundedCornerShape(animatedCard2CornerRadius))
                            .then(
                                if (settings.isGlass) {
                                    val bottomClearAlpha = (settings.glassOpacity / 100f).coerceIn(0f, 1f)
                                    Modifier.background(
                                        Brush.verticalGradient(
                                            colorStops = arrayOf(
                                                0.0f to Color.Black,
                                                0.26f to Color.Black,
                                                1.0f to Color.Black.copy(alpha = bottomClearAlpha)
                                            )
                                        )
                                    )
                                } else if (settings.designLanguage == DesignLanguage.MATERIAL3) {
                                    val m3CardBg = lerp(
                                        Color.Black,
                                        lerp(Color(0xFF070709), MaterialTheme.colorScheme.primary, 0.06f),
                                        animatedCard2ContentAlpha.coerceIn(0f, 1f)
                                    )
                                    Modifier.background(m3CardBg)
                                } else {
                                    Modifier.background(Color.Black)
                                }
                            )
                            .then(
                                if (settings.showOutline && settings.designLanguage != DesignLanguage.MATERIAL3 && animatedCard2Width > 8.dp) {
                                    Modifier.border(
                                        width = settings.outlineThicknessDp.dp,
                                        color = secondaryOutlineColor,
                                        shape = RoundedCornerShape(animatedCard2CornerRadius)
                                    )
                                } else Modifier
                            )
                            .then(
                                if (isExpanded && secondaryPriority != null) {
                                    Modifier.pointerInput(secondaryPriority) {
                                        detectHorizontalDragGestures(
                                            onDragEnd = {
                                                val threshold = 160f
                                                when (secondaryPriority) {
                                                    IslandPriority.MEDIA -> {
                                                        if (abs(card2OffsetX) > threshold) {
                                                            triggerHaptic()
                                                            IslandStateManager.dismissMedia()
                                                        }
                                                    }
                                                    IslandPriority.POP_NOTIFICATION -> {
                                                        if (abs(card2OffsetX) > threshold) {
                                                            triggerHaptic()
                                                            IslandStateManager.dismissCurrentNotification()
                                                        }
                                                    }
                                                    IslandPriority.PROGRESS -> {
                                                        if (abs(card2OffsetX) > threshold) {
                                                            triggerHaptic()
                                                            IslandStateManager.dismissProgress()
                                                        }
                                                    }
                                                    else -> Unit
                                                }
                                                card2OffsetX = 0f
                                            },
                                            onDragCancel = {
                                                card2OffsetX = 0f
                                            },
                                            onHorizontalDrag = { _, dragAmount ->
                                                when (secondaryPriority) {
                                                    IslandPriority.FLASHLIGHT -> Unit
                                                    IslandPriority.CALL,
                                                    IslandPriority.SCREEN_RECORDING,
                                                    IslandPriority.FPS,
                                                    IslandPriority.RAM,
            IslandPriority.RAM,
                                                    IslandPriority.WEATHER,
                                                    IslandPriority.NETWORK_SPEED -> {
                                                        card2OffsetX += dragAmount * 0.18f
                                                    }
                                                    else -> {
                                                        card2OffsetX += dragAmount
                                                    }
                                                }
                                            }
                                        )
                                    }
                                } else Modifier
                            )
                    ) {
                        if (isExpanded) {
                            if (secondaryPriority == IslandPriority.MEDIA && settings.fullCoverAlbumArtBackground && mediaArt != null) {
                                FullCoverAlbumArtCardBackground(
                                    bitmap = mediaArt,
                                    alphaProgress = animatedCard2ContentAlpha,
                                    cornerRadius = animatedCard2CornerRadius
                                )
                            } else if (secondaryPriority == IslandPriority.MEDIA && settings.blurredAlbumArtBackground && mediaArt != null) {
                                BlurredAlbumArtCardBackground(
                                    bitmap = blurredMediaArt ?: mediaArt,
                                    alphaProgress = animatedCard2ContentAlpha,
                                    cornerRadius = animatedCard2CornerRadius,
                                    equalizerMotionEnabled = settings.mediaBlurEqualizer,
                                    isPlaying = currentMedia?.isPlaying == true
                                )
                            } else {
                                secondaryPriority?.let { sPriority ->
                                    ExpandedCardAmbientGlow(
                                        priority = sPriority,
                                        mediaAccentColor = mediaAccentColor,
                                        alphaProgress = animatedCard2ContentAlpha,
                                        designLanguage = settings.designLanguage,
                                        flashlightBrightnessFraction = (flashlightLevel.toFloat() / maxFlashlightLevel.coerceAtLeast(1)).coerceIn(0.2f, 1f)
                                    )
                                }
                            }

                            if (secondaryPriority == IslandPriority.MEDIA && settings.mediaWaveAnimation) {
                                MediaBottomWaveOverlay(
                                    accentColor = if (mediaAccentColor != Color.Transparent) mediaAccentColor else Color(0xFF64D2FF),
                                    isPlaying = currentMedia?.isPlaying == true,
                                    alphaMultiplier = animatedCard2ContentAlpha,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }

                        if (animatedCard2ContentAlpha > 0.12f && secondaryPriority != null) {
                            val isCompactRowCard2 = secondaryPriority == IslandPriority.FLASHLIGHT ||
                                    secondaryPriority == IslandPriority.SCREEN_RECORDING ||
                                    secondaryPriority == IslandPriority.TIMER ||
                                    secondaryPriority == IslandPriority.CALL ||
                                    secondaryPriority == IslandPriority.PROGRESS ||
                                    secondaryPriority == IslandPriority.FPS ||
                                    secondaryPriority == IslandPriority.RAM ||
                                    secondaryPriority == IslandPriority.WEATHER ||
                                    secondaryPriority == IslandPriority.NETWORK_SPEED ||
                                    secondaryPriority == IslandPriority.CHARGING
                            val card2BlurDp = (card2BlurFraction * 15f).dp
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        horizontal = ((if (secondaryPriority == IslandPriority.FLASHLIGHT) 16.dp else 20.dp) * settings.expandedScale).coerceIn(14.dp, 24.dp),
                                        vertical = ((if (isCompactRowCard2) 12.dp else if (secondaryPriority == IslandPriority.POP_NOTIFICATION) 16.dp else 20.dp) * settings.expandedScale).coerceIn(10.dp, 22.dp)
                                    )
                                    .then(
                                        if (card2BlurDp > 0.2.dp) {
                                            Modifier.blur(radius = card2BlurDp, edgeTreatment = BlurredEdgeTreatment.Unbounded)
                                        } else {
                                            Modifier
                                        }
                                    )
                                    .graphicsLayer {
                                        alpha = animatedCard2ContentAlpha
                                        scaleX = 0.94f + (0.06f * animatedCard2ContentAlpha)
                                        scaleY = 0.94f + (0.06f * animatedCard2ContentAlpha)
                                    }
                            ) {
                                ExpandedCardContent(
                                    priority = secondaryPriority,
                                    media = currentMedia,
                                    notification = if (secondaryPriority == IslandPriority.PROGRESS) currentProgress else currentNotif,
                                    recording = recording,
                                    activeCall = activeCall,
                                    activeTimer = activeTimer,
                                    flashlightLevel = flashlightLevel,
                                    maxFlashlightLevel = maxFlashlightLevel,
                                    fpsInfo = fpsInfo,
                                    ramInfo = ramInfo,
                                    weatherInfo = weatherInfo,
                                    networkSpeedInfo = networkSpeedInfo,
                                    alarmInfo = alarmInfo,
                                    scale = settings.expandedScale,
                                    spinningAlbumArt = settings.spinningAlbumArt,
                                    wavyProgressBar = settings.wavyProgressBar,
                                    showMediaLyrics = settings.showMediaLyrics,
                                    notificationMaxLines = settings.notificationMaxLines,
                                    charging = charging,
                                    designLanguage = settings.designLanguage,
                                    mediaControlAlignment = settings.mediaControlAlignment,
                                    mediaLayersOrder = settings.mediaLayersOrder,
                                    mediaControlsScale = settings.mediaControlsScale,
                                    mediaLyricsScale = settings.mediaLyricsScale,
                                    onCollapse = {
                                        triggerHaptic()
                                        IslandStateManager.collapse()
                                    }
                                )
                            }
                        }
                        LiquidTouchGlowOverlay(touchState = card2Liquid)
                        GlassEdgeHighlight(
                            glassEnabled = settings.isGlass,
                            glassOpacity = settings.glassOpacity,
                            cornerRadius = animatedCard2CornerRadius,
                            modifier = Modifier.align(Alignment.TopCenter)
                        )
                        GlassEdgeHighlight(
                            glassEnabled = settings.isGlass,
                            glassOpacity = settings.glassOpacity,
                            cornerRadius = animatedCard2CornerRadius,
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )
                    }
                }

                // Card 1: Primary Expanded Card (rendered on top)
                if (animatedCard1Width > 1.dp && (card1ExpandProgress > 0.001f || card1Active)) {
                    Box(
                        modifier = Modifier
                            .zIndex(2f)
                            .offset {
                                IntOffset(
                                    x = animatedHorizontalOffset.roundToPx() + animatedCard1OffsetX.roundToInt(),
                                    y = animatedTopOffset.roundToPx()
                                )
                            }
                            .width(animatedCard1Width)
                            .height(animatedCard1Height)
                            .graphicsLayer {
                                alpha = cardContainerAlpha
                                scaleX = card1Liquid.scale
                                val baseScaleY = if (settings.isTeardropCutout) {
                                    transformOrigin = TransformOrigin(0.5f, 0f)
                                    0.88f + 0.12f * expandProgress.coerceIn(0f, 1f)
                                } else {
                                    1f
                                }
                                scaleY = baseScaleY * card1Liquid.scale
                            }
                            .then(swipeUpToCollapseModifier)
                            .then(card1Liquid.modifier)
                            .clip(RoundedCornerShape(animatedCornerRadius))
                            .then(
                                if (animatedCard1Width > 2.dp) {
                                    if (settings.isGlass) {
                                        val bottomClearAlpha = (settings.glassOpacity / 100f).coerceIn(0f, 1f)
                                        Modifier.background(
                                            Brush.verticalGradient(
                                                colorStops = arrayOf(
                                                    0.0f to Color.Black,
                                                    0.26f to Color.Black,
                                                    1.0f to Color.Black.copy(alpha = bottomClearAlpha)
                                                )
                                            )
                                        )
                                    } else if (settings.designLanguage == DesignLanguage.MATERIAL3) {
                                        val m3CardBg = lerp(
                                            Color.Black,
                                            lerp(Color(0xFF070709), MaterialTheme.colorScheme.primary, 0.06f),
                                            expandProgress
                                        )
                                        Modifier.background(m3CardBg)
                                    } else {
                                        Modifier.background(Color.Black)
                                    }
                                } else Modifier.background(Color.Transparent)
                            )
                            .then(
                                if (settings.showOutline && settings.designLanguage != DesignLanguage.MATERIAL3 && animatedCard1Width > 8.dp) {
                                    Modifier.border(
                                        width = settings.outlineThicknessDp.dp,
                                        color = primaryOutlineColor,
                                        shape = RoundedCornerShape(animatedCornerRadius)
                                    )
                                } else Modifier
                            )
                            .then(
                                if (isExpanded) {
                                    Modifier.pointerInput(primaryPriority) {
                                        detectHorizontalDragGestures(
                                            onDragEnd = {
                                                val threshold = 160f
                                                when (primaryPriority) {
                                                    IslandPriority.MEDIA -> {
                                                        if (abs(card1OffsetX) > threshold) {
                                                            triggerHaptic()
                                                            IslandStateManager.dismissMedia()
                                                            if (activeCount <= 1) {
                                                                IslandStateManager.collapse()
                                                            }
                                                        }
                                                    }
                                                    IslandPriority.POP_NOTIFICATION -> {
                                                        if (abs(card1OffsetX) > threshold) {
                                                            triggerHaptic()
                                                            val dismissed = IslandStateManager.dismissCurrentNotification()
                                                            if (dismissed && activeCount <= 1) {
                                                                IslandStateManager.collapse()
                                                            }
                                                        }
                                                    }
                                                    IslandPriority.PROGRESS -> {
                                                        if (abs(card1OffsetX) > threshold) {
                                                            triggerHaptic()
                                                            val dismissed = IslandStateManager.dismissProgress()
                                                            if (dismissed && activeCount <= 1) {
                                                                IslandStateManager.collapse()
                                                            }
                                                        }
                                                    }
                                                    else -> Unit
                                                }
                                                card1OffsetX = 0f
                                            },
                                            onDragCancel = {
                                                card1OffsetX = 0f
                                            },
                                            onHorizontalDrag = { _, dragAmount ->
                                                when (primaryPriority) {
                                                    IslandPriority.FLASHLIGHT -> Unit
                                                    IslandPriority.CALL,
                                                    IslandPriority.SCREEN_RECORDING,
                                                    IslandPriority.FPS,
                                                    IslandPriority.RAM,
            IslandPriority.RAM,
                                                    IslandPriority.WEATHER,
                                                    IslandPriority.NETWORK_SPEED -> {
                                                        card1OffsetX += dragAmount * 0.18f
                                                    }
                                                    else -> {
                                                        card1OffsetX += dragAmount
                                                    }
                                                }
                                            }
                                        )
                                    }
                                } else Modifier
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        // Subtle ambient gradient background or blurred album art for media player or flashlight
                        if (isExpanded) {
                            if (primaryPriority == IslandPriority.MEDIA && settings.fullCoverAlbumArtBackground && mediaArt != null) {
                                FullCoverAlbumArtCardBackground(
                                    bitmap = mediaArt,
                                    alphaProgress = expandProgress,
                                    cornerRadius = animatedCornerRadius
                                )
                            } else if (primaryPriority == IslandPriority.MEDIA && settings.blurredAlbumArtBackground && mediaArt != null) {
                                BlurredAlbumArtCardBackground(
                                    bitmap = blurredMediaArt ?: mediaArt,
                                    alphaProgress = expandProgress,
                                    cornerRadius = animatedCornerRadius,
                                    equalizerMotionEnabled = settings.mediaBlurEqualizer,
                                    isPlaying = currentMedia?.isPlaying == true
                                )
                            } else {
                                ExpandedCardAmbientGlow(
                                    priority = primaryPriority,
                                    mediaAccentColor = mediaAccentColor,
                                    alphaProgress = expandProgress,
                                    designLanguage = settings.designLanguage,
                                    flashlightBrightnessFraction = (flashlightLevel.toFloat() / maxFlashlightLevel.coerceAtLeast(1)).coerceIn(0.2f, 1f)
                                )
                            }

                            if (primaryPriority == IslandPriority.MEDIA && settings.mediaWaveAnimation) {
                                MediaBottomWaveOverlay(
                                    accentColor = if (mediaAccentColor != Color.Transparent) mediaAccentColor else Color(0xFF64D2FF),
                                    isPlaying = currentMedia?.isPlaying == true,
                                    alphaMultiplier = expandProgress,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }

                        // Expanded Card 1 Content (e.g. Media Player or Primary Notification)
                        val expandedAlpha = if (card1Active) {
                            ((card1ExpandProgress - 0.30f) / 0.70f).coerceIn(0f, 1f)
                        } else {
                            ((card1ExpandProgress - 0.45f) / 0.55f).coerceIn(0f, 1f)
                        }

                        if (!isCharging && expandedAlpha > 0.01f) {
                            val isCompactRowCard1 = primaryPriority == IslandPriority.FLASHLIGHT ||
                                    primaryPriority == IslandPriority.SCREEN_RECORDING ||
                                    primaryPriority == IslandPriority.TIMER ||
                                    primaryPriority == IslandPriority.CALL ||
                                    primaryPriority == IslandPriority.PROGRESS ||
                                    primaryPriority == IslandPriority.FPS ||
                                    primaryPriority == IslandPriority.RAM ||
                                    primaryPriority == IslandPriority.WEATHER ||
                                    primaryPriority == IslandPriority.NETWORK_SPEED ||
                                    primaryPriority == IslandPriority.CHARGING
                            val card1BlurDp = (card1BlurFraction * 15f).dp
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        horizontal = ((if (primaryPriority == IslandPriority.FLASHLIGHT) 16.dp else 20.dp) * settings.expandedScale).coerceIn(14.dp, 24.dp),
                                        vertical = ((if (isCompactRowCard1) 12.dp else if (primaryPriority == IslandPriority.POP_NOTIFICATION) 16.dp else 20.dp) * settings.expandedScale).coerceIn(10.dp, 22.dp)
                                    )
                                    .then(
                                        if (card1BlurDp > 0.2.dp) {
                                            Modifier.blur(radius = card1BlurDp, edgeTreatment = BlurredEdgeTreatment.Unbounded)
                                        } else {
                                            Modifier
                                        }
                                    )
                                    .graphicsLayer {
                                        alpha = expandedAlpha
                                        scaleX = 0.94f + (0.06f * expandedAlpha)
                                        scaleY = 0.94f + (0.06f * expandedAlpha)
                                    }
                            ) {
                                ExpandedCardContent(
                                    priority = primaryPriority,
                                    media = currentMedia,
                                    notification = if (primaryPriority == IslandPriority.PROGRESS) currentProgress else currentNotif,
                                    recording = recording,
                                    activeCall = activeCall,
                                    activeTimer = activeTimer,
                                    flashlightLevel = flashlightLevel,
                                    maxFlashlightLevel = maxFlashlightLevel,
                                    fpsInfo = fpsInfo,
                                    ramInfo = ramInfo,
                                    weatherInfo = weatherInfo,
                                    networkSpeedInfo = networkSpeedInfo,
                                    alarmInfo = alarmInfo,
                                    scale = settings.expandedScale,
                                    spinningAlbumArt = settings.spinningAlbumArt,
                                    wavyProgressBar = settings.wavyProgressBar,
                                    showMediaLyrics = settings.showMediaLyrics,
                                    notificationMaxLines = settings.notificationMaxLines,
                                    charging = charging,
                                    designLanguage = settings.designLanguage,
                                    mediaControlAlignment = settings.mediaControlAlignment,
                                    mediaLayersOrder = settings.mediaLayersOrder,
                                    mediaControlsScale = settings.mediaControlsScale,
                                    mediaLyricsScale = settings.mediaLyricsScale,
                                    onCollapse = {
                                        triggerHaptic()
                                        IslandStateManager.collapse()
                                    }
                                )
                            }
                        }
                        LiquidTouchGlowOverlay(touchState = card1Liquid)
                        GlassEdgeHighlight(
                            glassEnabled = settings.isGlass,
                            glassOpacity = settings.glassOpacity,
                            cornerRadius = animatedCornerRadius,
                            modifier = Modifier.align(Alignment.TopCenter)
                        )
                        GlassEdgeHighlight(
                            glassEnabled = settings.isGlass,
                            glassOpacity = settings.glassOpacity,
                            cornerRadius = animatedCornerRadius,
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )
                    }
                }
            }
        }

        // Camera-locked container for the Minimised Island Pill (rotates to lock to the physical camera cutout in landscape)
        val compactThicknessDp = (settings.topOffsetDp + settings.heightDp + 12).dp
        Box(
            modifier = Modifier
                .fillMaxSize()
                .zIndex(1f),
            contentAlignment = when {
                !isLandscape -> Alignment.TopCenter
                isRotated270 -> Alignment.CenterEnd
                else -> Alignment.CenterStart
            }
        ) {
        Box(
            modifier = (if (isLandscape) {
                Modifier.layout { measurable, constraints ->
                    val thicknessPx = compactThicknessDp.roundToPx().coerceAtMost(constraints.maxWidth.coerceAtLeast(1))
                    val spanPx = constraints.maxHeight.coerceAtLeast(1)
                    val placeable = measurable.measure(
                        Constraints.fixed(width = spanPx, height = thicknessPx)
                    )
                    layout(width = placeable.height, height = placeable.width) {
                        val dx = (placeable.height - placeable.width) / 2
                        val dy = (placeable.width - placeable.height) / 2
                        placeable.placeWithLayer(x = dx, y = dy) {
                            rotationZ = if (isRotated270) 90f else -90f
                        }
                    }
                }
            } else {
                Modifier.fillMaxSize()
            })
                .then(
                    if (!isExpanded && expandProgress <= 0.05f && !isLandscape) {
                        Modifier.pointerInput(Unit) {
                            detectVerticalDragGestures { change, dragAmount ->
                                if (dragAmount > 15f) {
                                    change.consume()
                                    val isRightSide = change.position.x > (screenWidth.value * screenDensity * 0.72f)
                                    if (isRightSide) {
                                        if (!IslandAccessibilityService.openQuickSettings()) {
                                            IslandStateManager.expand(primaryPriority)
                                        }
                                    } else {
                                        if (!IslandAccessibilityService.openNotificationShade()) {
                                            IslandStateManager.expand(primaryPriority)
                                        }
                                    }
                                }
                            }
                        }
                    } else Modifier
                ),
            contentAlignment = Alignment.TopCenter
        ) {
        // Minimised Island Container: Positioned strictly at camera cutout level (settings.topOffsetDp.dp, or 0.dp in Tear-drop mode)
        // Shrinks horizontally to 0 width while the card expands downwards, and blossoms from 0 width when minimising!
        val compactContainerOffsetX = when {
            settings.isLeftCutout -> leftCutoutAnchorCenterX
            settings.isRightCutout -> rightCutoutAnchorCenterX
            else -> pillOriginX
        }
        val compactContainerOffsetY = if (settings.isTeardropCutout) {
            0.dp
        } else {
            settings.topOffsetDp.dp
        }
        val compactPillHeight = if (settings.isTeardropCutout) {
            settings.heightDp.dp + (settings.topOffsetDp.dp * 0.25f)
        } else {
            settings.heightDp.dp
        }
        Box(
            modifier = Modifier
                .offset {
                    IntOffset(
                        x = compactContainerOffsetX.roundToPx(),
                        y = compactContainerOffsetY.roundToPx()
                    )
                },
            contentAlignment = Alignment.TopCenter
        ) {
            // Smoothly fade in over the first frames where it is barely a circle emerging from the punch hole,
            // and smoothly fade out when shrinking back into the punch hole.
            // Applies to both single and dual activities!
            val circleThreshold = (settings.heightDp.dp * 0.95f).coerceAtLeast(10.dp)
            val emergenceProgress = (animatedCompactWidth / circleThreshold).coerceIn(0f, 1f)
            val compactPillAlpha = emergenceProgress * emergenceProgress * (3f - 2f * emergenceProgress)

            val mainPillOffsetXPx = with(LocalDensity.current) {
                val base = when {
                    settings.isLeftCutout -> ((animatedCompactWidth - settings.heightDp.dp) / 2f)
                    settings.isRightCutout -> -((animatedCompactWidth - settings.heightDp.dp) / 2f)
                    else -> animatedDualMainShiftX
                }
                (base + recoilDp).roundToPx()
            }

            val metaballDetachedRef = remember { BooleanArray(1) }
            val metaballPath = remember { Path() }

            // 1. Auxiliary Circular Island Bubble: Placed on the LAYER BELOW (rendered first so main pill covers it!)
            // Fixed circular shape & size; emerges and retracts purely along the X axis from the punch hole
            if (isAuxBubbleMode || animatedBubbleOffsetX > 1.dp) {
                val bubbleCenterRelativeToAnchor = when {
                    settings.isLeftCutout -> animatedBubbleOffsetX - (bubbleSize / 2f)
                    settings.isRightCutout -> -(animatedBubbleOffsetX - (bubbleSize / 2f))
                    else -> animatedBubbleOffsetX
                }
                val bubbleOffsetXPx = with(LocalDensity.current) { bubbleCenterRelativeToAnchor.roundToPx() }
                val bubbleOffsetYPx = with(LocalDensity.current) {
                    if (settings.isTeardropCutout) {
                        ((compactPillHeight - bubbleSize) / 2f).coerceAtLeast(2.dp).roundToPx()
                    } else 0
                }
                val baseBubbleAlpha = if (isExpanded) {
                    ((1f - expandProgress * 4f).coerceIn(0f, 1f))
                } else if (!isOccupied && !hasPersistent) {
                    0f
                } else if (isSwapMerging) {
                    (animatedBubbleOffsetX / restingBubbleCenterX.coerceAtLeast(1.dp)).coerceIn(0f, 1f)
                } else {
                    1f
                }
                // When emerging from the punch hole, the secondary bubble also fades in with the main island
                // so no opaque circle sits exposed at the punch hole during the initial frames!
                val bubbleAlpha = baseBubbleAlpha * compactPillAlpha

                if (bubbleAlpha > 0.01f) {
                    val densityLocal = LocalDensity.current
                    val dir = if (settings.isRightCutout) -1f else 1f
                    val rPx = with(densityLocal) { (bubbleSize / 2f).toPx() }
                    val halfPillWPx = with(densityLocal) { (animatedCompactWidth / 2f).toPx() }
                    val pillCenterXPx = mainPillOffsetXPx + dir * (halfPillWPx - rPx)
                    val bubbleCenterXPx = bubbleOffsetXPx.toFloat()
                    val centerDist = (bubbleCenterXPx - pillCenterXPx) * dir
                    val gapPx = centerDist - 2f * rPx
                    val maxGapPx = with(densityLocal) { 4.8.dp.toPx() }
                    val reattachGapPx = with(densityLocal) { 0.5.dp.toPx() }

                    if (!shouldEmergeSecondary || isSwapMerging || gapPx <= reattachGapPx) {
                        metaballDetachedRef[0] = false
                    } else if (gapPx >= maxGapPx) {
                        metaballDetachedRef[0] = true
                    }

                    if (!settings.isTeardropCutout && !isExpanded) {
                        val midCenterXPx = ((pillCenterXPx + bubbleCenterXPx) / 2f).roundToInt()
                        val bridgeCanvasWDp = with(densityLocal) { (rPx * 2f + maxGapPx + 4.dp.toPx()).toDp() }
                        Canvas(
                            modifier = Modifier
                                .offset { IntOffset(x = midCenterXPx, y = bubbleOffsetYPx) }
                                .width(bridgeCanvasWDp)
                                .height(bubbleSize)
                        ) {
                            if (metaballDetachedRef[0] || compactPillAlpha <= 0.15f || bubbleAlpha <= 0.05f) return@Canvas
                            if (!(secondaryBubbleEmerged || animatedBubbleOffsetX > bubbleSize * 0.5f)) return@Canvas
                            if (gapPx <= -rPx * 0.35f || gapPx >= maxGapPx) return@Canvas

                            val w = size.width
                            val h = size.height
                            val cy = h / 2f
                            val midX = w / 2f
                            val halfDist = (centerDist / 2f).coerceAtLeast(1f)
                            val c1x = midX - halfDist
                            val c2x = midX + halfDist

                            val t = (gapPx / maxGapPx).coerceIn(0f, 1f)
                            val smoothT = t * t * (3f - 2f * t)
                            val theta = 0.98f - 0.70f * smoothT
                            val cosT = cos(theta)
                            val sinT = sin(theta)

                            val p1x = c1x + rPx * cosT
                            val p2x = c2x - rPx * cosT
                            val p1yTop = cy - rPx * sinT
                            val p1yBot = cy + rPx * sinT
                            val p2yTop = p1yTop
                            val p2yBot = p1yBot

                            val dx = (midX - p1x).coerceAtLeast(1f)
                            val tangentReach = 0.58f + 0.36f * smoothT
                            val step = (dx * tangentReach) / sinT.coerceAtLeast(0.15f)
                            val cp1x = p1x + step * sinT
                            val cp2x = p2x - step * sinT
                            val cpYTop = (p1yTop + step * cosT).coerceAtMost(cy)
                            val cpYBot = (p1yBot - step * cosT).coerceAtLeast(cy)

                            metaballPath.reset()
                            metaballPath.moveTo(c1x, cy)
                            metaballPath.lineTo(p1x, p1yTop)
                            metaballPath.cubicTo(cp1x, cpYTop, cp2x, cpYTop, p2x, p2yTop)
                            metaballPath.lineTo(c2x, cy)
                            metaballPath.lineTo(p2x, p2yBot)
                            metaballPath.cubicTo(cp2x, cpYBot, cp1x, cpYBot, p1x, p1yBot)
                            metaballPath.close()

                            drawPath(
                                path = metaballPath,
                                color = Color.Black.copy(alpha = (bubbleAlpha * (1f - smoothT * smoothT)).coerceIn(0f, 1f))
                            )
                        }
                    }

                    val mainRightEdgeFromOrigin = if (isSideCutout) compactMainFull else (compactMainHalf + animatedDualMainShiftX)
                    val emergedDistance = animatedBubbleOffsetX - (mainRightEdgeFromOrigin - bubbleSize / 2f)
                    val contentAlpha = ((emergedDistance - bubbleSize * 0.35f) / (bubbleSize * 0.55f)).coerceIn(0f, 1f) * bubbleAlpha

                    Box(
                        modifier = Modifier
                            .offset { IntOffset(x = bubbleOffsetXPx, y = bubbleOffsetYPx) }
                            .size(bubbleSize)
                            .onGloballyPositioned { coordinates ->
                                if (coordinates.isAttached) {
                                    val b = coordinates.boundsInWindow()
                                    val r = android.graphics.Rect(
                                        b.left.toInt(),
                                        b.top.toInt(),
                                        b.right.toInt(),
                                        b.bottom.toInt()
                                    )
                                    if (auxBubbleRect != r) {
                                        auxBubbleRect = r
                                        onCompactRectsChange(listOfNotNull(mainPillRect, r))
                                    }
                                }
                            }
                            .graphicsLayer {
                                alpha = bubbleAlpha
                                scaleX = bubbleSwapScale.value
                                scaleY = bubbleSwapScale.value
                            }
                            .then(swipeToSwapModifier)
                            .clip(CircleShape)
                            .background(Color.Black)
                            .then(
                                if (settings.showOutline && settings.designLanguage != DesignLanguage.MATERIAL3 && animatedBubbleOffsetX > mainRightEdgeFromOrigin * 0.7f) {
                                    Modifier.border(
                                        width = settings.outlineThicknessDp.dp,
                                        color = secondaryOutlineColor,
                                        shape = CircleShape
                                    )
                                } else Modifier
                            )
                            .combinedClickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = {
                                    triggerHaptic()
                                    IslandStateManager.expand(secondaryPriority)
                                },
                                onLongClick = {
                                    triggerHaptic()
                                    openAppForPriority(
                                        context = context,
                                        priority = secondaryPriority,
                                        media = currentMedia,
                                        notification = currentNotif,
                                        progress = currentProgress,
                                        activeCall = activeCall,
                                        onDismissNotification = {
                                            IslandStateManager.dismissCurrentNotification()
                                        }
                                    )
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (contentAlpha > 0.05f) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .graphicsLayer { alpha = contentAlpha * swapContentAlpha.value },
                                contentAlignment = Alignment.Center
                            ) {
                                AuxiliaryBubbleContent(
                                    priority = compactSecondaryPriority,
                                    media = currentMedia,
                                    notification = if (secondaryPriority == IslandPriority.PROGRESS) currentProgress else currentNotif,
                                    recording = recording,
                                    fpsInfo = fpsInfo,
                                    ramInfo = ramInfo,
                                    weatherInfo = weatherInfo,
                                    networkSpeedInfo = networkSpeedInfo,
                                    alarmInfo = alarmInfo,
                                    spinningAlbumArt = settings.spinningAlbumArt,
                                    charging = charging,
                                    designLanguage = settings.designLanguage
                                )
                            }
                        }
                    }
                }
            }

            // 1b. Shelf Style Secondary Pill: Non-blurred smaller shadow-like shelf behind and slightly under the main pill
            val shouldShowShelf = isShelfStyle && !isCharging && !isUnlock && !isBluetooth && !isRingerMode &&
                !isAirplaneMode && !isClipboard && !isTaskConfirmation && isCompactDual &&
                !isExpanded && (isOccupied || hasPersistent) && !isSwapMerging
            val shelfPeekY by animateDpAsState(
                targetValue = if (shouldShowShelf) 5.5.dp else 0.dp,
                animationSpec = if (shouldShowShelf) {
                    spring(dampingRatio = settings.splitDamping, stiffness = settings.splitStiffness * speedSq)
                } else {
                    tween(durationMillis = (140 / speed).roundToInt(), easing = FastOutSlowInEasing)
                },
                label = "shelfPeekY"
            )
            val shelfAlpha by animateFloatAsState(
                targetValue = if (shouldShowShelf) 1f else 0f,
                animationSpec = tween(durationMillis = if (shouldShowShelf) (160 / speed).roundToInt() else 0),
                label = "shelfAlpha"
            )
            if (isShelfStyle && (shouldShowShelf || shelfAlpha > 0.01f) && !isExpanded && animatedCompactWidth > 0.5.dp) {
                val shelfWidth = (animatedCompactWidth * 0.82f).coerceAtLeast(24.dp)
                val shelfShape = RoundedCornerShape(settings.cornerRadiusDp.dp)
                Box(
                    modifier = Modifier
                        .offset { IntOffset(x = mainPillOffsetXPx, y = shelfPeekY.roundToPx()) }
                        .width(shelfWidth)
                        .height(compactPillHeight)
                        .graphicsLayer {
                            alpha = shelfAlpha * compactPillAlpha
                        }
                        .clip(shelfShape)
                        .background(Color(0xFF16161A).copy(alpha = 0.78f))
                        .then(
                            if (settings.showOutline && settings.designLanguage != DesignLanguage.MATERIAL3) {
                                Modifier.border(
                                    width = (settings.outlineThicknessDp * 0.75f).coerceAtLeast(0.75f).dp,
                                    color = secondaryOutlineColor.copy(alpha = 0.55f),
                                    shape = shelfShape
                                )
                            } else Modifier
                        )
                )
            }

            // 2. Main Compact Pill: Rendered on top of the bubble (covers it when sliding near x = 0)
            if (animatedCompactWidth > 0.5.dp) {
                val compactPillShape: Shape = if (settings.isTeardropCutout) {
                    TeardropIslandShape(
                        topEarRadius = teardropEarRadius,
                        bottomCornerRadius = settings.cornerRadiusDp.dp
                    )
                } else {
                    RoundedCornerShape(settings.cornerRadiusDp.dp)
                }
                val teardropScaleY = if (settings.isTeardropCutout) {
                    (0.32f + 0.68f * emergenceProgress) * idleBounceScale.value
                } else {
                    idleBounceScale.value
                }
                Box(
                    modifier = Modifier
                        .offset { IntOffset(x = mainPillOffsetXPx, y = 0) }
                        .width(animatedCompactWidth)
                        .height(compactPillHeight)
                        .onGloballyPositioned { coordinates ->
                            if (coordinates.isAttached) {
                                val b = coordinates.boundsInWindow()
                                val r = android.graphics.Rect(
                                    b.left.toInt(),
                                    b.top.toInt(),
                                    b.right.toInt(),
                                    b.bottom.toInt()
                                )
                                if (mainPillRect != r) {
                                    mainPillRect = r
                                    onCompactRectsChange(listOfNotNull(r, if (isAuxBubbleMode) auxBubbleRect else null))
                                }
                            }
                        }
                        .graphicsLayer {
                            alpha = compactPillAlpha
                            if (settings.isTeardropCutout) {
                                transformOrigin = TransformOrigin(0.5f, 0f)
                            }
                            translationY = idleBounceY.value.dp.toPx()
                            scaleX = idleBounceScale.value
                            scaleY = teardropScaleY
                        }
                        .then(swipeToSwapModifier)
                        .clip(compactPillShape)
                        .background(
                            when {
                                animatedCompactWidth <= 2.dp -> Color.Transparent
                                isDimensionPreview -> Color.White
                                else -> Color.Black
                            }
                        )
                        .then(
                            if (isDimensionPreview && animatedCompactWidth > 8.dp) {
                                val previewBorderColor = Color.Black.copy(alpha = 0.28f * compactPillAlpha)
                                if (settings.isTeardropCutout) {
                                    Modifier.drawWithContent {
                                        drawContent()
                                        drawTeardropOutline(
                                            topEarRadius = teardropEarRadius,
                                            bottomCornerRadius = settings.cornerRadiusDp.dp,
                                            strokeWidth = 1.dp,
                                            color = previewBorderColor
                                        )
                                    }
                                } else {
                                    Modifier.border(
                                        width = 1.dp,
                                        color = previewBorderColor,
                                        shape = RoundedCornerShape(settings.cornerRadiusDp.dp)
                                    )
                                }
                            } else if (settings.showOutline && settings.designLanguage != DesignLanguage.MATERIAL3 && animatedCompactWidth > 8.dp) {
                                val outlineAlpha = primaryOutlineColor.alpha * compactPillAlpha
                                if (settings.isTeardropCutout) {
                                    Modifier.drawWithContent {
                                        drawContent()
                                        drawTeardropOutline(
                                            topEarRadius = teardropEarRadius,
                                            bottomCornerRadius = settings.cornerRadiusDp.dp,
                                            strokeWidth = settings.outlineThicknessDp.dp,
                                            color = primaryOutlineColor.copy(alpha = outlineAlpha)
                                        )
                                    }
                                } else {
                                    Modifier.border(
                                        width = settings.outlineThicknessDp.dp,
                                        color = primaryOutlineColor.copy(alpha = outlineAlpha),
                                        shape = RoundedCornerShape(settings.cornerRadiusDp.dp)
                                    )
                                }
                            } else Modifier
                        )
                        .combinedClickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = {
                                if (isDimensionPreview) return@combinedClickable
                                if (!isExpanded && (isOccupied || hasPersistent) && !isUnlock && !isBluetooth && !isRingerMode && !isAirplaneMode && !isClipboard && !isTaskConfirmation) {
                                    triggerHaptic()
                                    IslandStateManager.expand(primaryPriority)
                                } else if (!isExpanded && !isOccupied && !hasPersistent && settings.alwaysShowPill) {
                                    if (settings.hapticsEnabled) {
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                                            view.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
                                        } else {
                                            view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                                        }
                                    }
                                    coroutineScope.launch {
                                        launch {
                                            idleBounceY.snapTo(0f)
                                            idleBounceY.animateTo(
                                                targetValue = 3.5f,
                                                animationSpec = tween(70, easing = FastOutSlowInEasing)
                                            )
                                            idleBounceY.animateTo(
                                                targetValue = -1.5f,
                                                animationSpec = tween(90, easing = FastOutSlowInEasing)
                                            )
                                            idleBounceY.animateTo(
                                                targetValue = 0f,
                                                animationSpec = spring(
                                                    dampingRatio = Spring.DampingRatioMediumBouncy,
                                                    stiffness = Spring.StiffnessLow
                                                )
                                            )
                                        }
                                        launch {
                                            idleBounceScale.snapTo(1f)
                                            idleBounceScale.animateTo(
                                                targetValue = 0.95f,
                                                animationSpec = tween(70, easing = FastOutSlowInEasing)
                                            )
                                            idleBounceScale.animateTo(
                                                targetValue = 1.04f,
                                                animationSpec = tween(90, easing = FastOutSlowInEasing)
                                            )
                                            idleBounceScale.animateTo(
                                                targetValue = 1.0f,
                                                animationSpec = spring(
                                                    dampingRatio = Spring.DampingRatioMediumBouncy,
                                                    stiffness = Spring.StiffnessLow
                                                )
                                            )
                                        }
                                    }
                                }
                            },
                            onLongClick = {
                                if (isDimensionPreview) return@combinedClickable
                                if (!isExpanded && !isUnlock && !isBluetooth && !isRingerMode && !isAirplaneMode && !isClipboard && !isTaskConfirmation) {
                                    triggerHaptic()
                                    openAppForPriority(
                                        context = context,
                                        priority = primaryPriority,
                                        media = currentMedia,
                                        notification = currentNotif,
                                        progress = currentProgress,
                                        activeCall = activeCall,
                                        onDismissNotification = {
                                            IslandStateManager.dismissCurrentNotification()
                                        }
                                    )
                                }
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    val compactAlpha = if (isExpanded) {
                        (1f - (expandProgress * 3.0f)).coerceIn(0f, 1f)
                    } else {
                        (1f - (expandProgress * 1.8f)).coerceIn(0f, 1f)
                    }

                    // 1. Compact Content or Charging Content: strictly clear 36dp center over punch-hole
                    if (isDimensionPreview) {
                        DimensionPreviewContent(
                            isLeftCutout = settings.isLeftCutout,
                            isRightCutout = settings.isRightCutout,
                            isTeardropCutout = settings.isTeardropCutout,
                            teardropEarInset = teardropEarRadius,
                            pillHeightDp = settings.heightDp
                        )
                    } else if (isCharging || chargingContentAlpha > 0.01f) {
                        val wattage = charging?.wattage
                        val chargingLabel = if (wattage != null && wattage >= 0.5) {
                            "${wattage.roundToInt().coerceAtLeast(1)}W"
                        } else {
                            "Charging"
                        }
                        val isM3 = settings.designLanguage == DesignLanguage.MATERIAL3
                        val chargingAccent = if (isM3) MaterialTheme.colorScheme.primary else Color(0xFF7CE8A0)
                        val chargingTextColor = if (isM3) MaterialTheme.colorScheme.onSurface else Color.White
                        val chargingBoltTint = if (isM3) MaterialTheme.colorScheme.primary else Color(0xFFB8FFD0)
                        val chargingBoltGlow = if (isM3) MaterialTheme.colorScheme.primary else Color(0xFF7CE8A0)

                        if (settings.isLeftCutout || settings.isRightCutout) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        start = if (settings.isLeftCutout) cutoutGap(38.dp) else 10.dp,
                                        end = if (settings.isRightCutout) cutoutGap(38.dp) else 10.dp
                                    )
                                    .graphicsLayer { alpha = chargingContentAlpha },
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(
                                    8.dp,
                                    if (settings.isLeftCutout) Alignment.End else Alignment.Start
                                )
                            ) {
                                Text(
                                    text = chargingLabel,
                                    color = chargingTextColor,
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f, fill = false)
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    Text(
                                        text = "${charging?.percentage ?: 100}%",
                                        color = chargingAccent,
                                        fontSize = 13.5.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                    Spacer(modifier = Modifier.width(3.dp))
                                    Box(
                                        modifier = Modifier.size(22.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(22.dp)
                                                .background(
                                                    Brush.radialGradient(
                                                        colors = listOf(
                                                            chargingBoltGlow.copy(alpha = 0.52f),
                                                            chargingBoltGlow.copy(alpha = 0.20f),
                                                            Color.Transparent
                                                        )
                                                    ),
                                                    shape = CircleShape
                                                )
                                        )
                                        Icon(
                                            imageVector = Icons.Default.Bolt,
                                            contentDescription = "Charging",
                                            tint = chargingBoltTint,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        } else {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(start = 15.dp + teardropEarRadius, end = 10.dp + teardropEarRadius)
                                    .graphicsLayer { alpha = chargingContentAlpha },
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Left: Rounded Wattage in crisp white (e.g. "90W")
                                Box(
                                    modifier = Modifier.weight(1f),
                                    contentAlignment = Alignment.CenterStart
                                ) {
                                    Text(
                                        text = chargingLabel,
                                        color = chargingTextColor,
                                        fontSize = 13.5.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                // Center: 36dp deadzone strictly over camera cutout
                                Spacer(modifier = Modifier.width(cutoutGap(36.dp)))

                                // Right: Current battery percentage in mint green + glowing lightning bolt
                                Box(
                                    modifier = Modifier.weight(1f),
                                    contentAlignment = Alignment.CenterEnd
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.End
                                    ) {
                                        Text(
                                            text = "${charging?.percentage ?: 100}%",
                                            color = chargingAccent,
                                            fontSize = 13.5.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                        Spacer(modifier = Modifier.width(3.dp))
                                        Box(
                                            modifier = Modifier.size(22.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(22.dp)
                                                    .background(
                                                        Brush.radialGradient(
                                                            colors = listOf(
                                                                chargingBoltGlow.copy(alpha = 0.52f),
                                                                chargingBoltGlow.copy(alpha = 0.20f),
                                                                Color.Transparent
                                                            )
                                                        ),
                                                        shape = CircleShape
                                                    )
                                            )
                                            Icon(
                                                imageVector = Icons.Default.Bolt,
                                                contentDescription = "Charging",
                                                tint = chargingBoltTint,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    } else if (isUnlock || unlockContentAlpha > 0.01f) {
                        val unlockIconTint = if (settings.designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.primary else Color.White
                        if (settings.isLeftCutout || settings.isRightCutout) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        start = if (settings.isLeftCutout) cutoutGap(38.dp) else 12.dp,
                                        end = if (settings.isRightCutout) cutoutGap(38.dp) else 12.dp
                                    )
                                    .graphicsLayer { alpha = unlockContentAlpha },
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(
                                    8.dp,
                                    if (settings.isLeftCutout) Alignment.End else Alignment.Start
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LockOpen,
                                    contentDescription = "Unlocked",
                                    tint = unlockIconTint,
                                    modifier = Modifier.size(18.dp)
                                )
                                if (unlockCheckmarkAlpha > 0.01f) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Success",
                                        tint = unlockIconTint,
                                        modifier = Modifier
                                            .graphicsLayer {
                                                alpha = unlockCheckmarkAlpha
                                                scaleX = unlockCheckmarkScale
                                                scaleY = unlockCheckmarkScale
                                            }
                                            .size(18.dp)
                                    )
                                }
                            }
                        } else {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 8.dp + teardropEarRadius)
                                    .graphicsLayer { alpha = unlockContentAlpha },
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Left: Unlocked lock icon at the slight edge of the island
                                Box(
                                    modifier = Modifier.weight(1f),
                                    contentAlignment = Alignment.CenterStart
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.LockOpen,
                                        contentDescription = "Unlocked",
                                        tint = unlockIconTint,
                                        modifier = Modifier.size(19.dp)
                                    )
                                }

                                // Center: 36dp deadzone strictly over camera cutout
                                Spacer(modifier = Modifier.width(cutoutGap(36.dp)))

                                // Right: Checkmark at the slight edge of the island with smooth bounce growth animation
                                Box(
                                    modifier = Modifier.weight(1f),
                                    contentAlignment = Alignment.CenterEnd
                                ) {
                                    if (unlockCheckmarkAlpha > 0.01f) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Success",
                                            tint = unlockIconTint,
                                            modifier = Modifier
                                                .graphicsLayer {
                                                    alpha = unlockCheckmarkAlpha
                                                    scaleX = unlockCheckmarkScale
                                                    scaleY = unlockCheckmarkScale
                                                }
                                                .size(19.dp)
                                        )
                                    }
                                }
                            }
                        }
                    } else if (isBluetooth || bluetoothContentAlpha > 0.01f) {
                        BluetoothModePill(
                            isLeftCutout = settings.isLeftCutout,
                            isRightCutout = settings.isRightCutout,
                            bluetoothContentAlpha = bluetoothContentAlpha,
                            bluetoothCheckmarkAlpha = bluetoothCheckmarkAlpha,
                            bluetoothCheckmarkScale = bluetoothCheckmarkScale,
                            teardropEarRadius = teardropEarRadius,
                            designLanguage = settings.designLanguage
                        )
                    } else if (isRingerMode || ringerContentAlpha > 0.01f) {
                        RingerModePill(
                            displayRingerMode = displayRingerMode,
                            isLeftCutout = settings.isLeftCutout,
                            isRightCutout = settings.isRightCutout,
                            ringerContentAlpha = ringerContentAlpha,
                            ringerSecondaryAlpha = ringerSecondaryAlpha,
                            ringerSecondaryScale = ringerSecondaryScale,
                            bellShakeRotation = bellShakeRotation.value,
                            vibrateShakeOffset = vibrateShakeOffset.value.dp,
                            teardropEarRadius = teardropEarRadius,
                            designLanguage = settings.designLanguage
                        )
                    } else if (isAirplaneMode || airplaneContentAlpha > 0.01f) {
                        AirplaneModePill(
                            displayAirplaneMode = displayAirplaneMode,
                            isLeftCutout = settings.isLeftCutout,
                            isRightCutout = settings.isRightCutout,
                            airplaneContentAlpha = airplaneContentAlpha,
                            airplaneSecondaryAlpha = airplaneSecondaryAlpha,
                            airplaneSecondaryScale = airplaneSecondaryScale,
                            flightProgress = airplaneFlightProgress.value,
                            teardropEarRadius = teardropEarRadius,
                            designLanguage = settings.designLanguage
                        )
                    } else if (isClipboard || clipboardContentAlpha > 0.01f) {
                        ClipboardPill(
                            timestamp = displayClipboardTimestamp,
                            isLeftCutout = settings.isLeftCutout,
                            isRightCutout = settings.isRightCutout,
                            contentAlpha = clipboardContentAlpha,
                            teardropEarRadius = teardropEarRadius,
                            designLanguage = settings.designLanguage
                        )
                    } else if (isTaskConfirmation || taskConfirmationAlpha > 0.01f) {
                        TaskConfirmationPill(
                            confirmation = displayTaskConfirmation,
                            isLeftCutout = settings.isLeftCutout,
                            isRightCutout = settings.isRightCutout,
                            contentAlpha = taskConfirmationAlpha,
                            teardropEarRadius = teardropEarRadius,
                            designLanguage = settings.designLanguage
                        )
                    } else if (compactAlpha > 0.01f && animatedCompactWidth > 24.dp) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .then(
                                    if (compactBlurDp > 0.2.dp) {
                                        Modifier.blur(radius = compactBlurDp, edgeTreatment = BlurredEdgeTreatment.Unbounded)
                                    } else {
                                        Modifier
                                    }
                                )
                                .graphicsLayer { alpha = compactAlpha * swapContentAlpha.value },
                            contentAlignment = Alignment.Center
                        ) {
                            CompactContent(
                                priority = compactPrimaryPriority,
                                media = currentMedia,
                                notification = if (compactPrimaryPriority == IslandPriority.PROGRESS) currentProgress else currentNotif,
                                recording = recording,
                                activeCall = activeCall,
                                activeTimer = activeTimer,
                                isCompactDual = isCompactDual,
                                isLeftCutout = settings.isLeftCutout,
                                isRightCutout = settings.isRightCutout,
                                isTeardropCutout = settings.isTeardropCutout,
                                teardropEarInset = teardropEarRadius,
                                spinningAlbumArt = settings.spinningAlbumArt,
                                flashlightLevel = flashlightLevel,
                                maxFlashlightLevel = maxFlashlightLevel,
                                fpsInfo = fpsInfo,
                                ramInfo = ramInfo,
                                weatherInfo = weatherInfo,
                                networkSpeedInfo = networkSpeedInfo,
                                secondaryPriority = compactSecondaryPriority,
                                charging = charging,
                                alarmInfo = alarmInfo,
                                designLanguage = settings.designLanguage
                            )
                        }
                    }
                }
            }

            // 3. Parentheses Accents: Neat parentheses-shaped brackets on each side of the island
            // Shorter than the height of the island, smoothly positioning symmetrically around 1 or 2 activities, and neatly close to the edges.
            val targetParenthesisAlpha = if (isDimensionPreview || (!isOccupied && !hasPersistent)) 0f else ((1f - expandProgress * 3.5f).coerceIn(0f, 1f))
            val parenthesisAlphaAnim by animateFloatAsState(
                targetValue = targetParenthesisAlpha,
                animationSpec = tween(durationMillis = (130 / speed).roundToInt(), easing = FastOutSlowInEasing),
                label = "parenthesisAlpha"
            )

            // Fades in a split second earlier as the island begins emerging from the punch hole
            val parenthesisEmergenceAlpha = (animatedCompactWidth / 14.dp).coerceIn(0f, 1f)
            val effectiveParenthesisAlpha = parenthesisAlphaAnim * parenthesisEmergenceAlpha

            if (settings.bubbleEffectEnabled && effectiveParenthesisAlpha > 0.01f && animatedCompactWidth > 3.dp) {
                val parenthesisHeight = (settings.heightDp.dp * 0.52f).coerceIn(16.dp, 21.dp)
                val extraShootDp = parenthesisExtraShoot.value.coerceAtLeast(0f).dp
                val parenthesisWidth = 5.0.dp + (extraShootDp * 0.20f)
                val parenthesisGap = 3.5.dp
                val parenthesisStroke = 2.25.dp
                val density = LocalDensity.current

                val pYPx = with(density) { ((compactPillHeight - parenthesisHeight) / 2f).roundToPx() }
                val tipOffsetFromCenter = (parenthesisWidth - parenthesisStroke) / 2f

                // Left parenthesis `(`: tips facing right are at centerX + tipOffsetFromCenter.
                // Sits at islandLeft - parenthesisGap - extraShootDp.
                val mainPillLeftEdge = when {
                    settings.isLeftCutout -> -settings.heightDp.dp / 2f
                    settings.isRightCutout -> -(animatedCompactWidth - settings.heightDp.dp / 2f)
                    settings.isTeardropCutout -> -(animatedCompactWidth / 2f - teardropEarRadius) + animatedDualMainShiftX
                    else -> -animatedCompactWidth / 2f + animatedDualMainShiftX
                } + recoilDp
                val bubbleLeftEdge = -animatedBubbleOffsetX
                val islandLeftDp = if (settings.isRightCutout && !isCharging && !isUnlock && !isBluetooth && !isRingerMode && !isAirplaneMode && !isClipboard && !isTaskConfirmation && animatedBubbleOffsetX > 1.dp) {
                    minOf(mainPillLeftEdge, bubbleLeftEdge)
                } else {
                    mainPillLeftEdge
                }
                val leftCenterXPx = with(density) {
                    (islandLeftDp - parenthesisGap - extraShootDp - tipOffsetFromCenter).roundToPx()
                }

                // Right parenthesis `)`: tips facing left are at centerX - tipOffsetFromCenter.
                // Sits at rightContentEdgeDp + parenthesisGap + extraShootDp.
                // When emerging, curve shoots out slightly further from the island and settles back.
                val mainPillRightEdge = when {
                    settings.isLeftCutout -> animatedCompactWidth - settings.heightDp.dp / 2f
                    settings.isRightCutout -> settings.heightDp.dp / 2f
                    settings.isTeardropCutout -> (animatedCompactWidth / 2f - teardropEarRadius) + animatedDualMainShiftX
                    else -> animatedCompactWidth / 2f + animatedDualMainShiftX
                } + recoilDp
                val bubbleRightEdge = if (settings.isLeftCutout) {
                    animatedBubbleOffsetX
                } else {
                    animatedBubbleOffsetX + (bubbleSize / 2f)
                }
                val rightContentEdgeDp = if (!settings.isRightCutout && !isCharging && !isUnlock && !isBluetooth && !isRingerMode && !isAirplaneMode && !isClipboard && !isTaskConfirmation && animatedBubbleOffsetX > 1.dp) {
                    maxOf(mainPillRightEdge, bubbleRightEdge)
                } else {
                    mainPillRightEdge
                }
                val rightCenterXPx = with(density) {
                    (rightContentEdgeDp + parenthesisGap + extraShootDp + tipOffsetFromCenter).roundToPx()
                }

                val bracketColor = Color.Black

                // Left Parenthesis `(`
                ParenthesisBracket(
                    isLeft = true,
                    width = parenthesisWidth,
                    height = parenthesisHeight,
                    strokeWidth = parenthesisStroke,
                    color = bracketColor,
                    modifier = Modifier
                        .offset { IntOffset(x = leftCenterXPx, y = pYPx) }
                        .graphicsLayer { alpha = effectiveParenthesisAlpha }
                )

                // Right Parenthesis `)`
                ParenthesisBracket(
                    isLeft = false,
                    width = parenthesisWidth,
                    height = parenthesisHeight,
                    strokeWidth = parenthesisStroke,
                    color = bracketColor,
                    modifier = Modifier
                        .offset { IntOffset(x = rightCenterXPx, y = pYPx) }
                        .graphicsLayer { alpha = effectiveParenthesisAlpha }
                )
            }
        }
        }
        }
    }
    }
}

fun launchAppOrIntent(
    context: android.content.Context,
    packageName: String?,
    fallbackPendingIntent: PendingIntent? = null
): Boolean {
    // 1. If it is an app, open it directly via its launcher intent with NEW_TASK
    if (!packageName.isNullOrBlank()) {
        try {
            val pm = context.packageManager
            val launchIntent = pm.getLaunchIntentForPackage(packageName)
            if (launchIntent != null) {
                launchIntent.addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED
                )
                context.startActivity(launchIntent)
                return true
            }
        } catch (e: Throwable) {
            Log.e("IslandView", "Failed to launch app by package name: $packageName", e)
        }
    }

    // 2. If it is not a launchable app or launchIntent failed, try the PendingIntent with background activity start allowed
    if (fallbackPendingIntent != null) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                val options = ActivityOptions.makeBasic().apply {
                    pendingIntentBackgroundActivityStartMode = ActivityOptions.MODE_BACKGROUND_ACTIVITY_START_ALLOWED
                }.toBundle()
                fallbackPendingIntent.send(context, 0, null, null, null, null, options)
            } else {
                fallbackPendingIntent.send()
            }
            return true
        } catch (e: Throwable) {
            Log.e("IslandView", "Failed to send pendingIntent", e)
        }
    }

    return false
}

fun openAppForPriority(
    context: android.content.Context,
    priority: IslandPriority?,
    media: MediaInfo?,
    notification: NotificationInfo?,
    progress: NotificationInfo?,
    activeCall: ActiveCallState? = null,
    onDismissNotification: (() -> Unit)? = null
) {
    when (priority) {
        IslandPriority.CALL -> {
            if (activeCall != null) {
                launchAppOrIntent(context, activeCall.packageName, activeCall.contentIntent)
            }
        }
        IslandPriority.TIMER -> {
            val t = IslandStateManager.activeTimerState.value
            launchAppOrIntent(context, t.packageName.ifBlank { null }, t.contentIntent)
        }
        IslandPriority.POP_NOTIFICATION -> {
            if (notification != null) {
                launchAppOrIntent(context, notification.packageName, notification.contentIntent)
                onDismissNotification?.invoke()
            }
        }
        IslandPriority.PROGRESS -> {
            if (progress != null) {
                launchAppOrIntent(context, progress.packageName, progress.contentIntent)
            }
        }
        IslandPriority.MEDIA -> {
            if (media != null) {
                launchAppOrIntent(context, media.packageName, media.sessionActivity)
            }
        }
        IslandPriority.FPS -> {
            runCatching {
                context.startActivity(Intent(android.provider.Settings.ACTION_DISPLAY_SETTINGS).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                })
            }
        }
        IslandPriority.NETWORK_SPEED -> {
            runCatching {
                context.startActivity(Intent(android.provider.Settings.ACTION_WIFI_SETTINGS).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                })
            }
        }
        else -> {}
    }
}

class TeardropIslandShape(
    private val topEarRadius: Dp,
    private val bottomCornerRadius: Dp
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val w = size.width
        val h = size.height
        val earPx = with(density) { topEarRadius.toPx() }.coerceIn(0f, (w * 0.24f).coerceAtLeast(0f))
        val innerW = (w - 2f * earPx).coerceAtLeast(0f)
        val bottomR = with(density) { bottomCornerRadius.toPx() }
            .coerceIn(0f, minOf(innerW / 2f, (h - earPx).coerceAtLeast(0f)))

        val path = Path().apply {
            moveTo(0f, 0f)
            // Top-left outward-rounded corner (concave flare from top bezel down into left side)
            quadraticTo(earPx, 0f, earPx, earPx)
            // Left vertical side down to bottom-left corner
            lineTo(earPx, h - bottomR)
            // Bottom-left rounded corner (convex)
            quadraticTo(earPx, h, earPx + bottomR, h)
            // Bottom horizontal edge
            lineTo(w - earPx - bottomR, h)
            // Bottom-right rounded corner (convex)
            quadraticTo(w - earPx, h, w - earPx, h - bottomR)
            // Right vertical side up to top-right ear
            lineTo(w - earPx, earPx)
            // Top-right outward-rounded corner (concave flare back up to top bezel)
            quadraticTo(w - earPx, 0f, w, 0f)
            close()
        }
        return Outline.Generic(path)
    }
}

fun androidx.compose.ui.graphics.drawscope.DrawScope.drawTeardropOutline(
    topEarRadius: Dp,
    bottomCornerRadius: Dp,
    strokeWidth: Dp,
    color: Color
) {
    val w = size.width
    val h = size.height
    val strokePx = strokeWidth.toPx()
    val halfStroke = strokePx / 2f
    val earPx = topEarRadius.toPx().coerceIn(0f, (w * 0.24f).coerceAtLeast(0f))
    val innerW = (w - 2f * earPx).coerceAtLeast(0f)
    val bottomR = bottomCornerRadius.toPx()
        .coerceIn(0f, minOf(innerW / 2f, (h - earPx - halfStroke).coerceAtLeast(0f)))

    val path = Path().apply {
        moveTo(0f, halfStroke)
        quadraticTo(earPx, halfStroke, earPx, earPx)
        lineTo(earPx, h - bottomR - halfStroke)
        quadraticTo(earPx, h - halfStroke, earPx + bottomR, h - halfStroke)
        lineTo(w - earPx - bottomR, h - halfStroke)
        quadraticTo(w - earPx, h - halfStroke, w - earPx, h - bottomR - halfStroke)
        lineTo(w - earPx, earPx)
        quadraticTo(w - earPx, halfStroke, w, halfStroke)
    }
    drawPath(
        path = path,
        color = color,
        style = Stroke(width = strokePx, cap = StrokeCap.Round)
    )
}

@Composable
fun CompactSpinningVinylCover(
    bitmap: Bitmap?,
    isPlaying: Boolean,
    size: Dp,
    modifier: Modifier = Modifier,
    shape: Shape = CircleShape
) {
    val vinylRotation = remember { Animatable(0f) }
    LaunchedEffect(isPlaying) {
        if (isPlaying) {
            while (isActive) {
                val startRot = vinylRotation.value % 360f
                vinylRotation.snapTo(startRot)
                vinylRotation.animateTo(
                    targetValue = startRot + 360f,
                    animationSpec = tween(durationMillis = 9000, easing = LinearEasing)
                )
            }
        }
    }

    Box(
        modifier = modifier
            .requiredSize(size)
            .aspectRatio(1f)
            .graphicsLayer {
                rotationZ = vinylRotation.value
            }
            .clip(shape)
            .background(Color(0xFF1C1C1E)),
        contentAlignment = Alignment.Center
    ) {
        if (bitmap != null) {
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = "Vinyl Cover",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .aspectRatio(1f)
            )
        } else {
            Icon(
                imageVector = Icons.Default.MusicNote,
                contentDescription = null,
                tint = Color(0xFFA1A1AA),
                modifier = Modifier.size(size * 0.52f)
            )
        }

        Canvas(modifier = Modifier.fillMaxSize()) {
            val r = this.size.minDimension / 2f
            drawCircle(
                color = Color.White.copy(alpha = 0.24f),
                radius = r - 0.6.dp.toPx(),
                style = Stroke(width = 0.9.dp.toPx())
            )
            drawCircle(
                color = Color.Black.copy(alpha = 0.30f),
                radius = r * 0.66f,
                style = Stroke(width = 0.75.dp.toPx())
            )
            drawCircle(
                color = Color(0xFF141416).copy(alpha = 0.92f),
                radius = r * 0.24f
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.72f),
                radius = r * 0.09f
            )
        }
    }
}

@Composable
fun ParenthesisBracket(
    isLeft: Boolean,
    width: Dp,
    height: Dp,
    strokeWidth: Dp,
    color: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(width, height)) {
        val w = size.width
        val h = size.height
        val strokePx = strokeWidth.toPx()
        val path = Path()

        if (isLeft) {
            // Left parenthesis `(`: curves outward to the left
            path.moveTo(w - strokePx / 2f, strokePx / 2f)
            path.cubicTo(
                x1 = strokePx / 2f, y1 = h * 0.22f,
                x2 = strokePx / 2f, y2 = h * 0.78f,
                x3 = w - strokePx / 2f, y3 = h - strokePx / 2f
            )
        } else {
            // Right parenthesis `)`: curves outward to the right
            path.moveTo(strokePx / 2f, strokePx / 2f)
            path.cubicTo(
                x1 = w - strokePx / 2f, y1 = h * 0.22f,
                x2 = w - strokePx / 2f, y2 = h * 0.78f,
                x3 = strokePx / 2f, y3 = h - strokePx / 2f
            )
        }

        drawPath(
            path = path,
            color = color,
            style = Stroke(
                width = strokePx,
                cap = StrokeCap.Round
            )
        )
    }
}

@Composable
fun AuxiliaryBubbleContent(
    priority: IslandPriority?,
    media: MediaInfo?,
    notification: NotificationInfo?,
    recording: ScreenRecordingState,
    fpsInfo: FpsInfo = FpsInfo(),
    ramInfo: RamInfo = RamInfo(),
    weatherInfo: WeatherInfo = WeatherInfo(),
    networkSpeedInfo: NetworkSpeedInfo = NetworkSpeedInfo(),
    alarmInfo: IslandStateManager.AlarmInfo? = null,
    spinningAlbumArt: Boolean = false,
    charging: IslandStateManager.ChargingInfo? = null,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val isM3 = designLanguage == DesignLanguage.MATERIAL3
    val m3Primary = MaterialTheme.colorScheme.primary
    val m3SurfVariant = MaterialTheme.colorScheme.surfaceVariant

    when (priority) {
        IslandPriority.CALL -> {
            Icon(
                imageVector = Icons.Default.Call,
                contentDescription = "Active Call",
                tint = if (isM3) m3Primary else Color(0xFF30D158),
                modifier = Modifier.size(16.dp)
            )
        }
        IslandPriority.SCREEN_RECORDING -> {
            PulsingRecordingDot(dotColor = if (isM3) MaterialTheme.colorScheme.error else Color(0xFFFF3B30))
        }
        IslandPriority.TIMER -> {
            Icon(
                imageVector = Icons.Rounded.Timer,
                contentDescription = "Timer",
                tint = if (isM3) m3Primary else Color(0xFFFF9F0A),
                modifier = Modifier.size(16.dp)
            )
        }
        IslandPriority.POP_NOTIFICATION -> {
            if (notification?.iconBitmap != null) {
                Image(
                    bitmap = notification.iconBitmap.asImageBitmap(),
                    contentDescription = "Notification Icon",
                    modifier = Modifier
                        .size(18.dp)
                        .clip(if (isM3) M3CookieShape else CircleShape)
                )
            } else {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = null,
                    tint = if (isM3) m3Primary else Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
        IslandPriority.PROGRESS -> {
            val pct = notification?.progressFraction ?: 0f
            val isIndet = notification?.isIndeterminate == true
            val iconBmp = notification?.iconBitmap
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                if (iconBmp != null) {
                    if (isIndet) {
                        Image(
                            bitmap = iconBmp.asImageBitmap(),
                            contentDescription = "Live Activity",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(18.dp)
                        )
                    } else {
                        CircularProgressIndicator(
                            progress = { pct },
                            modifier = Modifier.size(22.dp),
                            strokeWidth = 1.8.dp,
                            color = if (isM3) m3Primary else Color(0xFFE5E5EA),
                            trackColor = if (isM3) m3SurfVariant else Color(0xFF2C2C2E)
                        )
                        Image(
                            bitmap = iconBmp.asImageBitmap(),
                            contentDescription = "Live Activity",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(13.dp)
                        )
                    }
                } else if (isIndet) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        strokeWidth = 2.dp,
                        color = if (isM3) m3Primary else Color(0xFFE5E5EA),
                        trackColor = if (isM3) m3SurfVariant else Color(0xFF2C2C2E)
                    )
                } else {
                    CircularProgressIndicator(
                        progress = { pct },
                        modifier = Modifier.size(17.dp),
                        strokeWidth = 2.dp,
                        color = if (isM3) m3Primary else Color(0xFFE5E5EA),
                        trackColor = if (isM3) m3SurfVariant else Color(0xFF2C2C2E)
                    )
                    Text(
                        text = "${(pct * 100).roundToInt()}",
                        color = if (isM3) m3Primary else Color.White,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        IslandPriority.MEDIA -> {
            val displayArt = media?.albumArt ?: media?.appIcon
            val vinylShape = if (isM3) M3CookieShape else CircleShape
            if (spinningAlbumArt) {
                CompactSpinningVinylCover(
                    bitmap = displayArt,
                    isPlaying = media?.isPlaying == true,
                    size = 20.dp,
                    shape = vinylShape
                )
            } else if (displayArt != null) {
                Image(
                    bitmap = displayArt.asImageBitmap(),
                    contentDescription = "Media Art",
                    modifier = Modifier
                        .size(18.dp)
                        .clip(vinylShape)
                )
            } else {
                EqualizerVisualizer(
                    isPlaying = media?.isPlaying == true,
                    barColor = if (isM3) m3Primary else Color(0xFFE5E5EA)
                )
            }
        }
        IslandPriority.FLASHLIGHT -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    (if (isM3) m3Primary else Color.White).copy(alpha = 0.45f),
                                    (if (isM3) m3Primary else Color.White).copy(alpha = 0.15f),
                                    Color.Transparent
                                )
                            ),
                            shape = CircleShape
                        )
                )
                Icon(
                    imageVector = Icons.Default.FlashlightOn,
                    contentDescription = "Flashlight",
                    tint = if (isM3) m3Primary else Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
        IslandPriority.FPS -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "${fpsInfo.fps}",
                    color = if (isM3) m3Primary else Color(0xFF30D158),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black
                )
            }
        }
        IslandPriority.RAM -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "${ramInfo.usedPercent}%",
                    color = if (isM3) m3Primary else Color(0xFFBF5AF2),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black
                )
            }
        }
        IslandPriority.WEATHER -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "${weatherInfo.temperatureC}°",
                    color = if (isM3) m3Primary else Color(0xFFFF9F0A),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        IslandPriority.NETWORK_SPEED -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.ArrowDownward,
                    contentDescription = null,
                    tint = if (isM3) m3Primary else Color(0xFF64D2FF),
                    modifier = Modifier.size(14.dp)
                )
            }
        }
        IslandPriority.ALARM -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Alarm,
                    contentDescription = "Upcoming Alarm",
                    tint = if (isM3) m3Primary else Color(0xFFFF9F0A),
                    modifier = Modifier.size(15.dp)
                )
            }
        }
        IslandPriority.CHARGING -> {
            val mintChargingGreen = Color(0xFF7CE8A0)
            Text(
                text = "${charging?.percentage ?: 100}%",
                color = if (isM3) m3Primary else mintChargingGreen,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false
            )
        }
        else -> Unit
    }
}

@Composable
fun CompactContent(
    priority: IslandPriority,
    media: MediaInfo?,
    notification: NotificationInfo?,
    recording: ScreenRecordingState,
    activeCall: ActiveCallState = ActiveCallState(),
    activeTimer: ActiveTimerState = ActiveTimerState(),
    isCompactDual: Boolean = false,
    isLeftCutout: Boolean = false,
    isRightCutout: Boolean = false,
    isTeardropCutout: Boolean = false,
    teardropEarInset: Dp = 0.dp,
    spinningAlbumArt: Boolean = false,
    flashlightLevel: Int = 1,
    maxFlashlightLevel: Int = 1,
    fpsInfo: FpsInfo = FpsInfo(),
    ramInfo: RamInfo = RamInfo(),
    weatherInfo: WeatherInfo = WeatherInfo(),
    networkSpeedInfo: NetworkSpeedInfo = NetworkSpeedInfo(),
    secondaryPriority: IslandPriority? = null,
    charging: IslandStateManager.ChargingInfo? = null,
    alarmInfo: IslandStateManager.AlarmInfo? = null,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val isM3 = designLanguage == DesignLanguage.MATERIAL3
    val m3Primary = MaterialTheme.colorScheme.primary
    val m3OnSurface = MaterialTheme.colorScheme.onSurface
    val m3SurfVariant = MaterialTheme.colorScheme.surfaceVariant

    val leadingElement = @Composable {
        when (priority) {
            IslandPriority.CHARGING -> {
                val wattage = charging?.wattage
                val chargingLabel = if (wattage != null && wattage >= 0.5) {
                    "${wattage.roundToInt().coerceAtLeast(1)}W"
                } else {
                    "Charging"
                }
                Box(modifier = Modifier.padding(start = if (isCompactDual) 4.dp else 5.dp)) {
                    val baseTextColor = if (isM3) m3OnSurface else Color.White
                    val iconTint = if (isM3) m3Primary else Color(0xFF7CE8A0)
                    Text(
                        text = chargingLabel,
                        color = lerp(baseTextColor, iconTint, 0.25f),
                        fontSize = if (isCompactDual) 12.sp else 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            IslandPriority.CALL -> {
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = "Active Call",
                    tint = if (isM3) m3Primary else Color(0xFF30D158),
                    modifier = Modifier.size(17.dp)
                )
            }

            IslandPriority.SCREEN_RECORDING -> {
                Box(
                    modifier = Modifier.size(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    PulsingRecordingDot(dotColor = if (isM3) MaterialTheme.colorScheme.error else Color(0xFFFF3B30))
                }
            }

            IslandPriority.TIMER -> {
                Icon(
                    imageVector = Icons.Rounded.Timer,
                    contentDescription = "Timer",
                    tint = if (isM3) m3Primary else Color(0xFFFF9F0A),
                    modifier = Modifier.size(17.dp)
                )
            }

            IslandPriority.FLASHLIGHT -> {
                Box(
                    modifier = if (isLeftCutout || isRightCutout || isCompactDual) Modifier else Modifier.offset(x = (-4).dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        (if (isM3) m3Primary else Color.White).copy(alpha = 0.50f),
                                        (if (isM3) m3Primary else Color.White).copy(alpha = 0.16f),
                                        Color.Transparent
                                    )
                                ),
                                shape = CircleShape
                            )
                    )
                    Icon(
                        imageVector = Icons.Default.FlashlightOn,
                        contentDescription = "Flashlight",
                        tint = if (isM3) m3Primary else Color.White,
                        modifier = Modifier.size(17.dp)
                    )
                }
            }

            IslandPriority.POP_NOTIFICATION -> {
                if (notification?.iconBitmap != null) {
                    Image(
                        bitmap = notification.iconBitmap.asImageBitmap(),
                        contentDescription = "Notification Icon",
                        modifier = Modifier
                            .size(20.dp)
                            .clip(if (isM3) M3CookieShape else CircleShape)
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = null,
                        tint = if (isM3) m3Primary else Color(0xFFE5E5EA),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            IslandPriority.PROGRESS -> {
                if (notification?.iconBitmap != null) {
                    Image(
                        bitmap = notification.iconBitmap.asImageBitmap(),
                        contentDescription = "Download Icon",
                        modifier = Modifier
                            .size(18.dp)
                            .clip(if (isM3) M3CookieShape else CircleShape)
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Download,
                        contentDescription = null,
                        tint = if (isM3) m3Primary else Color(0xFFE5E5EA),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            IslandPriority.MEDIA -> {
                val displayArt = media?.albumArt ?: media?.appIcon
                val vinylShape = if (isM3) M3CookieShape else CircleShape
                val staticMediaShape = if (isM3) M3CookieShape else RoundedCornerShape(5.dp)
                if (spinningAlbumArt) {
                    CompactSpinningVinylCover(
                        bitmap = displayArt,
                        isPlaying = media?.isPlaying == true,
                        size = 22.dp,
                        modifier = if (isLeftCutout || isRightCutout || isCompactDual) Modifier else Modifier.offset(x = (-3).dp),
                        shape = vinylShape
                    )
                } else if (displayArt != null) {
                    Image(
                        bitmap = displayArt.asImageBitmap(),
                        contentDescription = "Media Art",
                        modifier = Modifier
                            .size(20.dp)
                            .clip(staticMediaShape)
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.MusicNote,
                        contentDescription = null,
                        tint = if (isM3) m3Primary else Color(0xFFA1A1AA),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            IslandPriority.FPS -> {
                Icon(
                    imageVector = Icons.Default.Speed,
                    contentDescription = "FPS",
                    tint = if (isM3) m3Primary else if (fpsInfo.isSmooth) Color(0xFF30D158) else Color(0xFFFFD60A),
                    modifier = Modifier.size(15.dp)
                )
            }

            IslandPriority.RAM -> {
                Icon(
                    imageVector = Icons.Default.Memory,
                    contentDescription = "RAM",
                    tint = if (isM3) m3Primary else Color(0xFFBF5AF2),
                    modifier = Modifier.size(15.dp)
                )
            }

            IslandPriority.WEATHER -> {
                val weatherIcon = when {
                    weatherInfo.condition.contains("Sun", ignoreCase = true) || weatherInfo.condition.contains("Clear", ignoreCase = true) -> Icons.Default.WbSunny
                    weatherInfo.condition.contains("Rain", ignoreCase = true) -> Icons.Default.WaterDrop
                    else -> Icons.Default.Cloud
                }
                Icon(
                    imageVector = weatherIcon,
                    contentDescription = "Weather",
                    tint = if (isM3) m3Primary else Color(0xFFFF9F0A),
                    modifier = Modifier.size(15.dp)
                )
            }

            IslandPriority.NETWORK_SPEED -> {
                Icon(
                    imageVector = if (networkSpeedInfo.isWifi) Icons.Default.Wifi else Icons.Default.ArrowDownward,
                    contentDescription = "Speed",
                    tint = if (isM3) m3Primary else Color(0xFF64D2FF),
                    modifier = Modifier.size(14.dp)
                )
            }


            IslandPriority.ALARM -> {
                Icon(
                    imageVector = Icons.Default.Alarm,
                    contentDescription = "Upcoming Alarm",
                    tint = if (isM3) m3Primary else Color(0xFFFF9F0A),
                    modifier = Modifier.size(15.dp)
                )
            }

            IslandPriority.IDLE -> Unit
        }
    }

    val trailingElement = @Composable {
        when (priority) {
            IslandPriority.CALL -> {
                val minutes = activeCall.durationSeconds / 60
                val seconds = activeCall.durationSeconds % 60
                val baseText = if (isM3) m3OnSurface else Color.White
                val iconTint = if (isM3) m3Primary else Color(0xFF30D158)
                Text(
                    text = String.format(Locale.US, "%02d:%02d", minutes, seconds),
                    color = lerp(baseText, iconTint, 0.25f),
                    fontSize = if (isCompactDual) 10.5.sp else 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    softWrap = false
                )
            }

            IslandPriority.SCREEN_RECORDING -> {
                val minutes = recording.durationSeconds / 60
                val seconds = recording.durationSeconds % 60
                val baseText = if (isM3) m3OnSurface else Color.White
                val iconTint = if (isM3) MaterialTheme.colorScheme.error else Color(0xFFFF3B30)
                Text(
                    text = String.format(Locale.US, "%02d:%02d", minutes, seconds),
                    color = lerp(baseText, iconTint, 0.25f),
                    fontSize = if (isCompactDual) 10.5.sp else 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    softWrap = false
                )
            }

            IslandPriority.TIMER -> {
                val baseText = if (isM3) m3OnSurface else Color.White
                val orangeTint = if (isM3) m3Primary else Color(0xFFFF9F0A)
                val timerText = if (activeTimer.isFinished) "00:00" else formatTimerDuration(activeTimer.computeRemainingMs())
                Text(
                    text = timerText,
                    color = lerp(baseText, orangeTint, 0.25f),
                    fontSize = if (isCompactDual) 10.5.sp else 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    softWrap = false
                )
            }

            IslandPriority.FLASHLIGHT -> Unit

            IslandPriority.POP_NOTIFICATION -> {
                Text(
                    text = notification?.title ?: "Notification",
                    color = if (isM3) m3OnSurface else Color(0xFFE5E5EA),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IslandPriority.PROGRESS -> {
                val pct = notification?.progressFraction ?: 0f
                val isIndet = notification?.isIndeterminate == true
                if (isIndet) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(14.dp),
                        strokeWidth = 2.dp,
                        color = if (isM3) m3Primary else Color(0xFFE5E5EA),
                        trackColor = if (isM3) m3SurfVariant else Color(0xFF2C2C2E)
                    )
                } else {
                    Text(
                        text = "${(pct * 100).roundToInt()}%",
                        color = if (isM3) m3Primary else Color(0xFFE5E5EA),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }

            IslandPriority.MEDIA -> {
                val displayArt = media?.albumArt ?: media?.appIcon
                val compactAccent = remember(displayArt) { extractMediaAccentColor(displayArt) }
                val defaultEqTint = if (isM3) m3Primary else Color(0xFFE5E5EA)
                val compactEqTint = if (compactAccent != Color.Transparent) {
                    lerp(defaultEqTint, compactAccent, 0.50f)
                } else {
                    defaultEqTint
                }
                EqualizerVisualizer(
                    isPlaying = media?.isPlaying == true,
                    barColor = compactEqTint,
                    albumArt = displayArt
                )
            }

            IslandPriority.FPS -> {
                val baseText = if (isM3) m3OnSurface else Color.White
                val iconTint = if (isM3) m3Primary else if (fpsInfo.isSmooth) Color(0xFF30D158) else Color(0xFFFFD60A)
                Text(
                    text = "${fpsInfo.fps}",
                    color = lerp(baseText, iconTint, 0.25f),
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )
            }

            IslandPriority.RAM -> {
                val baseText = if (isM3) m3OnSurface else Color.White
                val iconTint = if (isM3) m3Primary else Color(0xFFBF5AF2)
                Text(
                    text = "${ramInfo.usedPercent}%",
                    color = lerp(baseText, iconTint, 0.25f),
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )
            }

            IslandPriority.WEATHER -> {
                val baseText = if (isM3) m3OnSurface else Color.White
                val iconTint = if (isM3) m3Primary else Color(0xFFFF9F0A)
                Text(
                    text = "${weatherInfo.temperatureC}°",
                    color = lerp(baseText, iconTint, 0.25f),
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )
            }

            IslandPriority.NETWORK_SPEED -> {
                val baseText = if (isM3) m3OnSurface else Color.White
                val iconTint = if (isM3) m3Primary else Color(0xFF64D2FF)
                Text(
                    text = "↓ ${networkSpeedInfo.downloadSpeedFormatted}",
                    color = lerp(baseText, iconTint, 0.25f),
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )
            }


            IslandPriority.ALARM -> {
                val baseText = if (isM3) m3OnSurface else Color.White
                val iconTint = if (isM3) m3Primary else Color(0xFFFF9F0A)
                Text(
                    text = alarmInfo?.formattedTime ?: "",
                    color = lerp(baseText, iconTint, 0.25f),
                    fontSize = if (isCompactDual) 10.5.sp else 11.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )
            }

            IslandPriority.CHARGING -> {
                val mintChargingGreen = Color(0xFF7CE8A0)
                val chargingColor = if (isM3) m3Primary else mintChargingGreen
                val baseText = if (isM3) m3OnSurface else Color.White
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(
                        text = "${charging?.percentage ?: 100}%",
                        color = lerp(baseText, chargingColor, 0.25f),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        softWrap = false
                    )
                    if (!isCompactDual) {
                        Spacer(modifier = Modifier.width(3.dp))
                        Box(
                            modifier = Modifier.size(20.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .background(
                                        Brush.radialGradient(
                                            listOf(
                                                chargingColor.copy(alpha = 0.52f),
                                                chargingColor.copy(alpha = 0.20f),
                                                Color.Transparent
                                            )
                                        ),
                                        shape = CircleShape
                                    )
                            )
                            Icon(
                                imageVector = Icons.Default.Bolt,
                                contentDescription = "Charging",
                                tint = if (isM3) m3Primary else Color(0xFFB8FFD0),
                                modifier = Modifier.size(15.dp)
                            )
                        }
                    }
                }
            }

            IslandPriority.IDLE -> Unit
        }
    }

    if (isLeftCutout || isRightCutout) {
        // Side camera cut-out mode:
        // Leave 38dp clear over the camera cut-out, and group both minimised elements together on the opposite side with slight spacing!
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = if (isLeftCutout) cutoutGap(38.dp) else if (isCompactDual) 11.dp else 10.dp,
                    end = if (isRightCutout) cutoutGap(38.dp) else if (isCompactDual) 11.dp else 10.dp
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp, if (isLeftCutout) Alignment.End else Alignment.Start)
        ) {
            leadingElement()
            trailingElement()
        }
    } else {
        val leftWeight = when (priority) {
            IslandPriority.NETWORK_SPEED -> 0.75f
            IslandPriority.FPS -> 0.85f
            IslandPriority.CALL, IslandPriority.SCREEN_RECORDING, IslandPriority.TIMER -> 0.85f
            IslandPriority.WEATHER -> 0.90f
            IslandPriority.ALARM -> 0.85f
            else -> 1f
        }
        val rightWeight = when (priority) {
            IslandPriority.NETWORK_SPEED -> 1.25f
            IslandPriority.FPS -> 1.15f
            IslandPriority.CALL, IslandPriority.SCREEN_RECORDING, IslandPriority.TIMER -> 1.15f
            IslandPriority.WEATHER -> 1.10f
            IslandPriority.ALARM -> 1.15f
            else -> 1f
        }
        val startPadding = (when {
            priority == IslandPriority.CHARGING -> if (isCompactDual) 9.dp else 11.dp
            isCompactDual -> 5.5.dp
            else -> 8.dp
        }) + teardropEarInset
        val endPadding = (if (isCompactDual) 10.dp else 8.dp) + teardropEarInset
        val centerSpacerWidth = when {
            isCompactDual -> 20.dp
            priority == IslandPriority.MEDIA -> 20.dp
            else -> 24.dp
        }
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = startPadding,
                    end = endPadding,
                    top = if (isTeardropCutout) 2.dp else 0.dp
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Leading content: Pinned strictly to the left of the camera punch hole
            Box(
                modifier = Modifier.weight(leftWeight),
                contentAlignment = Alignment.CenterStart
            ) {
                leadingElement()
            }

            // Camera punch-hole deadzone
            Spacer(modifier = Modifier.width(cutoutGap(centerSpacerWidth)))

            // Trailing content: Pinned strictly to the right of the camera punch hole
            Box(
                modifier = Modifier.weight(rightWeight),
                contentAlignment = Alignment.CenterEnd
            ) {
                trailingElement()
            }
        }
    }
}

@Composable
private fun DimensionPreviewContent(
    isLeftCutout: Boolean,
    isRightCutout: Boolean,
    isTeardropCutout: Boolean,
    teardropEarInset: Dp,
    pillHeightDp: Int
) {
    val zoneFill = Color(0xFF1976D2).copy(alpha = 0.28f)
    val zoneBorder = Color(0xFF1976D2).copy(alpha = 0.85f)
    val zoneShape = RoundedCornerShape(6.dp)
    val verticalPad = if (pillHeightDp < 24) 2.dp else 4.dp

    @Composable
    fun TextZoneBox(modifier: Modifier = Modifier) {
        Box(
            modifier = modifier
                .fillMaxHeight()
                .background(zoneFill, zoneShape)
                .border(1.dp, zoneBorder, zoneShape),
            contentAlignment = Alignment.Center
        ) {
            if (pillHeightDp >= 18) {
                Text(
                    text = "Text",
                    color = Color(0xFF0D47A1),
                    fontSize = if (pillHeightDp < 24) 8.sp else 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Clip
                )
            }
        }
    }

    if (isLeftCutout || isRightCutout) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = if (isLeftCutout) cutoutGap(38.dp) else 10.dp,
                    end = if (isRightCutout) cutoutGap(38.dp) else 10.dp,
                    top = verticalPad,
                    bottom = verticalPad
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextZoneBox(modifier = Modifier.weight(1f))
        }
    } else {
        val sidePad = 8.dp + teardropEarInset
        val topPad = verticalPad + if (isTeardropCutout) 2.dp else 0.dp
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = sidePad,
                    end = sidePad,
                    top = topPad,
                    bottom = verticalPad
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextZoneBox(modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.width(cutoutGap(24.dp)))
            TextZoneBox(modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun ExpandedCardContent(
    priority: IslandPriority,
    media: MediaInfo?,
    notification: NotificationInfo?,
    recording: ScreenRecordingState,
    activeCall: ActiveCallState = ActiveCallState(),
    activeTimer: ActiveTimerState = ActiveTimerState(),
    flashlightLevel: Int = 1,
    maxFlashlightLevel: Int = 1,
    fpsInfo: FpsInfo = FpsInfo(),
    ramInfo: RamInfo = RamInfo(),
    weatherInfo: WeatherInfo = WeatherInfo(),
    networkSpeedInfo: NetworkSpeedInfo = NetworkSpeedInfo(),
    alarmInfo: IslandStateManager.AlarmInfo? = null,
    scale: Float = 1.0f,
    spinningAlbumArt: Boolean = false,
    wavyProgressBar: Boolean = true,
    showMediaLyrics: Boolean = true,
    notificationMaxLines: Int = 2,
    charging: IslandStateManager.ChargingInfo? = null,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE,
    mediaControlAlignment: String = "CENTER",
    mediaLayersOrder: List<String> = DEFAULT_MEDIA_LAYERS,
    mediaControlsScale: Float = 1.0f,
    mediaLyricsScale: Float = 1.0f,
    onCollapse: () -> Unit
) {
    when (priority) {
        IslandPriority.CALL -> {
            ExpandedCallView(activeCall, onCollapse, scale, designLanguage = designLanguage)
        }
        IslandPriority.SCREEN_RECORDING -> {
            ExpandedRecordingView(recording, onCollapse, scale, designLanguage = designLanguage)
        }
        IslandPriority.TIMER -> {
            ExpandedTimerView(activeTimer, onCollapse, scale, designLanguage = designLanguage)
        }
        IslandPriority.POP_NOTIFICATION -> {
            ExpandedNotificationView(notification, onCollapse, scale, maxLines = notificationMaxLines, designLanguage = designLanguage)
        }
        IslandPriority.CHARGING -> {
            ExpandedChargingView(charging, onCollapse, scale, designLanguage = designLanguage)
        }
        IslandPriority.PROGRESS -> {
            ExpandedProgressView(notification, onCollapse, scale, designLanguage = designLanguage)
        }
        IslandPriority.MEDIA -> {
            ExpandedMediaView(
                media = media,
                onCollapse = onCollapse,
                scale = scale,
                spinningAlbumArt = spinningAlbumArt,
                wavyProgressBar = wavyProgressBar,
                showMediaLyrics = showMediaLyrics,
                designLanguage = designLanguage,
                mediaControlAlignment = mediaControlAlignment,
                mediaLayersOrder = mediaLayersOrder,
                mediaControlsScale = mediaControlsScale,
                mediaLyricsScale = mediaLyricsScale
            )
        }
        IslandPriority.FLASHLIGHT -> {
            ExpandedFlashlightView(
                level = flashlightLevel,
                onSetLevel = { newLevel ->
                    IslandStateManager.setFlashlightBrightness(newLevel)
                },
                onTurnOff = {
                    IslandStateManager.turnOffFlashlight()
                },
                onCollapse = onCollapse,
                scale = scale,
                designLanguage = designLanguage
            )
        }
        IslandPriority.FPS -> {
            ExpandedFpsView(fpsInfo = fpsInfo, onCollapse = onCollapse, scale = scale, designLanguage = designLanguage)
        }
        IslandPriority.RAM -> {
            ExpandedRamView(ramInfo = ramInfo, onCollapse = onCollapse, scale = scale, designLanguage = designLanguage)
        }
        IslandPriority.WEATHER -> {
            ExpandedWeatherView(weatherInfo = weatherInfo, onCollapse = onCollapse, scale = scale, designLanguage = designLanguage)
        }
        IslandPriority.NETWORK_SPEED -> {
            ExpandedNetworkSpeedView(networkSpeedInfo = networkSpeedInfo, onCollapse = onCollapse, scale = scale, designLanguage = designLanguage)
        }
        IslandPriority.ALARM -> {
            ExpandedAlarmView(alarmInfo = alarmInfo, onCollapse = onCollapse, scale = scale, designLanguage = designLanguage)
        }
        IslandPriority.IDLE -> {
            LaunchedEffect(Unit) {
                onCollapse()
            }
            ExpandedIdleView(onCollapse)
        }
    }
}

@Composable
fun ExpandedFlashlightView(
    level: Int,
    onSetLevel: (Int) -> Unit,
    onTurnOff: () -> Unit,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val view = LocalView.current

    // Current brightness level 1..4
    var currentLevel by remember(level) { mutableIntStateOf(level.coerceIn(1, 4)) }
    LaunchedEffect(level) {
        currentLevel = level.coerceIn(1, 4)
    }

    val currentLevelState = rememberUpdatedState(currentLevel)
    val onSetLevelState = rememberUpdatedState(onSetLevel)

    val labelColor = when (designLanguage) {
        DesignLanguage.DROIDBUBBLE -> Color(0xFFB8B8C0)
        DesignLanguage.GLASS -> Color.White.copy(alpha = 0.85f)
        DesignLanguage.MATERIAL3 -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    val percentColor = when (designLanguage) {
        DesignLanguage.DROIDBUBBLE -> Color(0xFFB8B8C0)
        DesignLanguage.GLASS -> Color.White.copy(alpha = 0.85f)
        DesignLanguage.MATERIAL3 -> MaterialTheme.colorScheme.primary
    }
    val iconColor = when (designLanguage) {
        DesignLanguage.DROIDBUBBLE, DesignLanguage.GLASS -> Color.White
        DesignLanguage.MATERIAL3 -> lerp(Color.White, MaterialTheme.colorScheme.primary, 0.22f)
    }
    val switchCutoutColor = when (designLanguage) {
        DesignLanguage.DROIDBUBBLE, DesignLanguage.GLASS -> Color(0xFF7A7A82)
        DesignLanguage.MATERIAL3 -> MaterialTheme.colorScheme.surfaceContainerLowest
    }
    val beamColor = when (designLanguage) {
        DesignLanguage.DROIDBUBBLE -> Color(0xFFEAF0FA)
        DesignLanguage.GLASS -> Color(0xFFF2F6FF)
        DesignLanguage.MATERIAL3 -> lerp(Color.White, MaterialTheme.colorScheme.primary, 0.30f)
    }
    val arcColor = when (designLanguage) {
        DesignLanguage.DROIDBUBBLE, DesignLanguage.GLASS -> Color.White
        DesignLanguage.MATERIAL3 -> lerp(Color.White, MaterialTheme.colorScheme.primary, 0.16f)
    }

    var isDragging by remember { mutableStateOf(false) }
    var dragFraction by remember { mutableFloatStateOf((currentLevel / 4f).coerceIn(0.20f, 1f)) }

    val targetFraction = if (isDragging) dragFraction else (currentLevel / 4f).coerceIn(0.20f, 1f)
    val animatedFraction by animateFloatAsState(
        targetValue = targetFraction,
        animationSpec = if (isDragging) {
            spring(dampingRatio = 1f, stiffness = 1200f)
        } else {
            spring(dampingRatio = 0.82f, stiffness = 420f)
        },
        label = "flashlightBeamFraction"
    )

    val displayPercent = if (isDragging) {
        (dragFraction * 100f).roundToInt().coerceIn(5, 100)
    } else {
        (currentLevel * 25)
    }
    val headerFontSize = (11.5f * scale).coerceIn(10.5f, 13f).sp

    Column(modifier = Modifier.fillMaxSize()) {
        // Top header: "Flashlight" on left, percentage on right
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Flashlight",
                color = labelColor,
                fontSize = headerFontSize,
                fontWeight = FontWeight.Medium,
                maxLines = 1
            )
            Text(
                text = "$displayPercent%",
                color = percentColor,
                fontSize = headerFontSize,
                fontWeight = FontWeight.Medium,
                maxLines = 1
            )
        }

        // Lower interactive area: Horizontal flashlight icon + volumetric light cone + curved arc handle
        Row(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val (flashBtnInteraction, flashBtnBounce) = rememberBounceButtonState()
            Box(
                modifier = Modifier
                    .width((44.dp * scale).coerceIn(36.dp, 52.dp))
                    .height((31.dp * scale).coerceIn(26.dp, 36.dp))
                    .then(flashBtnBounce)
                    .clickable(
                        interactionSource = flashBtnInteraction,
                        indication = null
                    ) {
                        onTurnOff()
                        onCollapse()
                    },
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    val cy = h / 2f

                    // 1. Handle body
                    val handleRight = w * 0.52f
                    val handleHalfH = h * 0.18f
                    val handleRadius = 4.dp.toPx().coerceAtMost(handleHalfH)
                    val handlePath = Path().apply {
                        addRoundRect(
                            RoundRect(
                                left = 0f,
                                top = cy - handleHalfH,
                                right = handleRight,
                                bottom = cy + handleHalfH,
                                topLeftCornerRadius = CornerRadius(handleRadius, handleRadius),
                                bottomLeftCornerRadius = CornerRadius(handleRadius, handleRadius),
                                topRightCornerRadius = CornerRadius.Zero,
                                bottomRightCornerRadius = CornerRadius.Zero
                            )
                        )
                    }
                    drawPath(path = handlePath, color = iconColor)

                    // 2. Flared bezel trapezoid
                    val bezelLeft = w * 0.50f
                    val bezelRight = w * 0.80f
                    val bezelFarHalfH = h * 0.38f
                    val bezelPath = Path().apply {
                        moveTo(bezelLeft, cy - handleHalfH)
                        lineTo(bezelRight, cy - bezelFarHalfH)
                        lineTo(bezelRight, cy + bezelFarHalfH)
                        lineTo(bezelLeft, cy + handleHalfH)
                        close()
                    }
                    drawPath(path = bezelPath, color = iconColor)

                    // 3. Tall rounded vertical lens cap capsule
                    val capLeft = w * 0.86f
                    val capRight = w * 0.98f
                    val capW = (capRight - capLeft).coerceAtLeast(2.dp.toPx())
                    val capHalfH = h * 0.40f
                    drawRoundRect(
                        color = iconColor,
                        topLeft = Offset(capLeft, cy - capHalfH),
                        size = Size(capW, capHalfH * 2f),
                        cornerRadius = CornerRadius(capW / 2f, capW / 2f)
                    )

                    // 4. Horizontal pill-shaped power switch cutout centered on the handle
                    val switchW = w * 0.18f
                    val switchH = h * 0.10f
                    val switchLeft = (handleRight - switchW) * 0.48f
                    drawRoundRect(
                        color = switchCutoutColor,
                        topLeft = Offset(switchLeft, cy - switchH / 2f),
                        size = Size(switchW, switchH),
                        cornerRadius = CornerRadius(switchH / 2f, switchH / 2f)
                    )
                }
            }

            Spacer(modifier = Modifier.width(5.dp))

            // Right section: Interactive horizontal optical beam + curved arc handle
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .pointerInput(Unit) {
                        awaitEachGesture {
                            val down = awaitFirstDown(requireUnconsumed = false)
                            isDragging = true
                            val w = size.width.toFloat()
                            if (w > 0f) {
                                val relX = (down.position.x / w).coerceIn(0f, 1f)
                                dragFraction = relX.coerceIn(0.20f, 1f)
                                val newLevel = ((relX * 3.999f).toInt() + 1).coerceIn(1, 4)
                                if (newLevel != currentLevelState.value) {
                                    currentLevel = newLevel
                                    view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                                    onSetLevelState.value(newLevel)
                                }
                            }
                            while (true) {
                                val event = awaitPointerEvent()
                                val change = event.changes.firstOrNull() ?: break
                                if (!change.pressed) break
                                change.consume()
                                val currentW = size.width.toFloat()
                                if (currentW > 0f) {
                                    val relX = (change.position.x / currentW).coerceIn(0f, 1f)
                                    dragFraction = relX.coerceIn(0.20f, 1f)
                                    val newLevel = ((relX * 3.999f).toInt() + 1).coerceIn(1, 4)
                                    if (newLevel != currentLevelState.value) {
                                        currentLevel = newLevel
                                        view.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
                                        onSetLevelState.value(newLevel)
                                    }
                                }
                            }
                            isDragging = false
                        }
                    },
                contentAlignment = Alignment.CenterStart
            ) {
                // Layer 1: Blurred volumetric light cone (no guide cone to the right of arc)
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .blur(radius = 9.dp, edgeTreatment = BlurredEdgeTreatment.Unbounded)
                ) {
                    val w = size.width
                    val h = size.height
                    if (w <= 0f || h <= 0f) return@Canvas
                    val centerY = h / 2f

                    val baseHalfH = 5.5.dp.toPx()
                    val farHalfH = (h * 0.40f * (0.68f + 0.32f * animatedFraction)).coerceAtMost(h * 0.46f)
                    val arcX = (w * animatedFraction).coerceIn(20.dp.toPx(), (w - 10.dp.toPx()).coerceAtLeast(20.dp.toPx()))
                    val arcBulge = 4.5.dp.toPx()
                    val intensity = 0.48f + 0.52f * animatedFraction

                    // 1. Outer atmospheric haze cone
                    val hazeHalfH = (farHalfH + 5.dp.toPx()).coerceAtMost(h * 0.54f)
                    val hazePath = Path().apply {
                        moveTo(0f, centerY - baseHalfH - 2.dp.toPx())
                        lineTo(arcX, centerY - hazeHalfH)
                        quadraticTo(arcX + arcBulge * 1.3f, centerY, arcX, centerY + hazeHalfH)
                        lineTo(0f, centerY + baseHalfH + 2.dp.toPx())
                        close()
                    }
                    drawPath(
                        path = hazePath,
                        brush = Brush.horizontalGradient(
                            colorStops = arrayOf(
                                0.0f to beamColor.copy(alpha = 0.22f * intensity),
                                0.65f to beamColor.copy(alpha = 0.16f * intensity),
                                1.0f to beamColor.copy(alpha = 0.04f * intensity)
                            ),
                            startX = 0f,
                            endX = arcX + arcBulge
                        )
                    )

                    // 2. Main volumetric light body reaching right up to arcX
                    val mainPath = Path().apply {
                        moveTo(0f, centerY - baseHalfH)
                        lineTo(arcX, centerY - farHalfH)
                        quadraticTo(arcX + arcBulge, centerY, arcX, centerY + farHalfH)
                        lineTo(0f, centerY + baseHalfH)
                        close()
                    }
                    drawPath(
                        path = mainPath,
                        brush = Brush.horizontalGradient(
                            colorStops = arrayOf(
                                0.0f to beamColor.copy(alpha = 0.58f * intensity),
                                0.50f to beamColor.copy(alpha = 0.42f * intensity),
                                0.90f to beamColor.copy(alpha = 0.26f * intensity),
                                1.0f to beamColor.copy(alpha = 0.08f * intensity)
                            ),
                            startX = 0f,
                            endX = arcX + arcBulge
                        )
                    )

                    // 3. Bright central optical core
                    val coreBaseHalfH = 2.8.dp.toPx()
                    val coreFarHalfH = farHalfH * 0.45f
                    val corePath = Path().apply {
                        moveTo(0f, centerY - coreBaseHalfH)
                        lineTo(arcX, centerY - coreFarHalfH)
                        quadraticTo(arcX + arcBulge * 0.7f, centerY, arcX, centerY + coreFarHalfH)
                        lineTo(0f, centerY + coreBaseHalfH)
                        close()
                    }
                    drawPath(
                        path = corePath,
                        brush = Brush.horizontalGradient(
                            colorStops = arrayOf(
                                0.0f to Color.White.copy(alpha = 0.85f * intensity),
                                0.55f to beamColor.copy(alpha = 0.52f * intensity),
                                1.0f to beamColor.copy(alpha = 0.14f * intensity)
                            ),
                            startX = 0f,
                            endX = arcX + arcBulge
                        )
                    )

                    // 4. Soft blurred glow along the curved arc
                    val arcHalfH = farHalfH * 0.84f
                    val glowArcPath = Path().apply {
                        moveTo(arcX, centerY - arcHalfH)
                        quadraticTo(arcX + arcBulge, centerY, arcX, centerY + arcHalfH)
                    }
                    drawPath(
                        path = glowArcPath,
                        color = arcColor.copy(alpha = 0.40f * intensity),
                        style = Stroke(width = 4.5.dp.toPx(), cap = StrokeCap.Round)
                    )
                }

                // Layer 2: Crisp curved brightness arc handle
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    if (w <= 0f || h <= 0f) return@Canvas
                    val centerY = h / 2f

                    val farHalfH = (h * 0.40f * (0.68f + 0.32f * animatedFraction)).coerceAtMost(h * 0.46f)
                    val arcX = (w * animatedFraction).coerceIn(20.dp.toPx(), (w - 10.dp.toPx()).coerceAtLeast(20.dp.toPx()))
                    val arcBulge = 4.5.dp.toPx()
                    val arcHalfH = farHalfH * 0.84f

                    val arcPath = Path().apply {
                        moveTo(arcX, centerY - arcHalfH)
                        quadraticTo(arcX + arcBulge, centerY, arcX, centerY + arcHalfH)
                    }

                    // Subtle halo stroke
                    drawPath(
                        path = arcPath,
                        color = arcColor.copy(alpha = 0.25f),
                        style = Stroke(width = 3.8.dp.toPx(), cap = StrokeCap.Round)
                    )
                    // Crisp primary arc
                    drawPath(
                        path = arcPath,
                        color = arcColor,
                        style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpandedMediaView(
    media: MediaInfo?,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    spinningAlbumArt: Boolean = false,
    wavyProgressBar: Boolean = true,
    showMediaLyrics: Boolean = true,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE,
    mediaControlAlignment: String = "CENTER",
    mediaLayersOrder: List<String> = DEFAULT_MEDIA_LAYERS,
    mediaControlsScale: Float = 1.0f,
    mediaLyricsScale: Float = 1.0f
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var isSeeking by remember { mutableStateOf(false) }
    var scrubFraction by remember { mutableFloatStateOf(0f) }
    var isSeekPending by remember { mutableStateOf(false) }

    val rawDuration = media?.durationMs ?: 0L
    val hasValidDuration = rawDuration > 0L
    val duration = if (hasValidDuration) rawDuration else 0L

    var livePosition by remember(media?.packageName, media?.title) {
        mutableLongStateOf(media?.computeCurrentPosition() ?: 0L)
    }

    LaunchedEffect(media?.title, media?.artist, media?.durationMs) {
        if (media != null && media.title.isNotBlank()) {
            LyricsManager.onTrackChanged(
                title = media.title,
                artist = media.artist,
                durationMs = media.durationMs
            )
        }
    }

    LaunchedEffect(media?.isPlaying, media?.positionMs, media?.lastPositionUpdateTimeMs, isSeeking, isSeekPending) {
        if (!isSeeking && !isSeekPending) {
            livePosition = media?.computeCurrentPosition() ?: 0L
            if (media?.isPlaying == true) {
                while (isActive) {
                    kotlinx.coroutines.delay(180)
                    if (!isSeeking && !isSeekPending) {
                        livePosition = media?.computeCurrentPosition() ?: 0L
                    }
                }
            }
        }
    }

    val currentPosition = when {
        isSeeking -> if (hasValidDuration) (scrubFraction * duration).toLong().coerceIn(0L, duration) else livePosition
        else -> livePosition
    }

    val sliderProgress = when {
        isSeeking -> scrubFraction
        hasValidDuration -> (livePosition.toFloat() / duration).coerceIn(0f, 1f)
        else -> 0f
    }

    val displayArt = media?.albumArt ?: media?.appIcon
    val mediaAccentColor = remember(displayArt) { extractMediaAccentColor(displayArt) }

    val controlsTint = if (mediaAccentColor != Color.Transparent) {
        lerp(Color(0xFFE5E5EA), mediaAccentColor, 0.40f)
    } else {
        Color(0xFFE5E5EA)
    }

    val sliderActiveTint = if (mediaAccentColor != Color.Transparent) {
        lerp(Color.White, mediaAccentColor, 0.28f)
    } else {
        Color.White
    }

    val playButtonBg = sliderActiveTint.copy(alpha = 0.10f)

    val playButtonIconTint = Color.White

    val eqTint = if (mediaAccentColor != Color.Transparent) {
        lerp(Color(0xFFE5E5EA), mediaAccentColor, 0.50f)
    } else {
        Color(0xFFE5E5EA)
    }

    val sliderInactiveTint = if (mediaAccentColor != Color.Transparent) {
        lerp(Color(0xFF2C2C2E), mediaAccentColor, 0.22f)
    } else {
        Color(0xFF2C2C2E)
    }

    val durationTextTint = if (mediaAccentColor != Color.Transparent) {
        lerp(Color(0xFF8E8E93), mediaAccentColor, 0.35f)
    } else {
        Color(0xFF8E8E93)
    }

    val artSize = (54.dp * scale).coerceIn(40.dp, 64.dp)
    val headerGap = (14.dp * scale).coerceIn(8.dp, 16.dp)
    val titleSize = (17 * scale).coerceIn(14f, 19f).sp
    val artistSize = (13 * scale).coerceIn(11.5f, 15f).sp
    val sliderGapTop = (8.dp * scale).coerceIn(4.dp, 10.dp)
    val sliderGapBottom = (4.dp * scale).coerceIn(2.dp, 8.dp)
    val controlsScale = scale * mediaControlsScale
    val lyricsScale = scale * mediaLyricsScale
    val prevNextSize = (42.dp * controlsScale).coerceIn(26.dp, 62.dp)
    val prevNextIcon = (24.dp * controlsScale).coerceIn(14.dp, 38.dp)
    val playBtnSize = (50.dp * controlsScale).coerceIn(32.dp, 72.dp)
    val playBtnIcon = (30.dp * controlsScale).coerceIn(18.dp, 46.dp)
    val controlsGap = (20.dp * controlsScale).coerceIn(8.dp, 32.dp)

    val isPlaying = media?.isPlaying == true
    val vinylFraction by animateFloatAsState(
        targetValue = if (spinningAlbumArt && isPlaying) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.78f, stiffness = 300f),
        label = "vinylFraction"
    )
    val artCornerRadius = 12.dp + ((artSize / 2f) - 12.dp) * vinylFraction
    val vinylRotation = remember { Animatable(0f) }
    LaunchedEffect(spinningAlbumArt, isPlaying) {
        if (spinningAlbumArt && isPlaying) {
            while (isActive) {
                val startRot = vinylRotation.value % 360f
                vinylRotation.snapTo(startRot)
                vinylRotation.animateTo(
                    targetValue = startRot + 360f,
                    animationSpec = tween(durationMillis = 9000, easing = LinearEasing)
                )
            }
        }
    }

    val resolvedLayers = if (mediaLayersOrder.isNotEmpty()) mediaLayersOrder else DEFAULT_MEDIA_LAYERS

    val trackKey = "${media?.packageName.orEmpty()}|${media?.title.orEmpty()}|${media?.artist.orEmpty()}"
    var shownArt by remember { mutableStateOf(displayArt) }
    var lastTrackKey by remember { mutableStateOf(trackKey) }
    val artFlipRotationY = remember { Animatable(0f) }

    LaunchedEffect(trackKey) {
        if (trackKey != lastTrackKey) {
            lastTrackKey = trackKey
            val targetArt = displayArt
            artFlipRotationY.snapTo(0f)
            val swapJob = launch {
                kotlinx.coroutines.delay(175L)
                shownArt = targetArt
            }
            artFlipRotationY.animateTo(
                targetValue = 738f,
                animationSpec = tween(durationMillis = 390, easing = CubicBezierEasing(0.22f, 0.90f, 0.30f, 1.0f))
            )
            swapJob.cancel()
            shownArt = targetArt
            artFlipRotationY.animateTo(
                targetValue = 720f,
                animationSpec = spring(dampingRatio = 0.56f, stiffness = 460f)
            )
            artFlipRotationY.snapTo(0f)
        }
    }

    LaunchedEffect(displayArt) {
        if (!artFlipRotationY.isRunning) {
            shownArt = displayArt
        }
    }

    val headerLayer: @Composable () -> Unit = {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(artSize)
                    .graphicsLayer {
                        cameraDistance = 12f * density
                        rotationY = artFlipRotationY.value
                        if (spinningAlbumArt || vinylFraction > 0.01f) {
                            rotationZ = vinylRotation.value * vinylFraction
                        }
                    }
                    .clip(RoundedCornerShape(artCornerRadius))
                    .background(Color(0xFF212121))
                    .clickable {
                        launchAppOrIntent(context, media?.packageName, media?.sessionActivity)
                        onCollapse()
                    },
                contentAlignment = Alignment.Center
            ) {
                if (shownArt != null) {
                    Image(
                        bitmap = shownArt!!.asImageBitmap(),
                        contentDescription = "Cover Art",
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Radio,
                        contentDescription = null,
                        tint = Color(0xFFA1A1AA),
                        modifier = Modifier.size((28.dp * scale).coerceIn(20.dp, 32.dp))
                    )
                }

                if (vinylFraction > 0.02f) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val r = size.minDimension / 2f
                        drawCircle(
                            color = Color.White.copy(alpha = 0.22f * vinylFraction),
                            radius = r - 1.dp.toPx(),
                            style = Stroke(width = 1.2.dp.toPx())
                        )
                        drawCircle(
                            color = Color.Black.copy(alpha = 0.28f * vinylFraction),
                            radius = r * 0.68f,
                            style = Stroke(width = 1.dp.toPx())
                        )
                        drawCircle(
                            color = Color(0xFF141416).copy(alpha = 0.90f * vinylFraction),
                            radius = 6.dp.toPx() * vinylFraction
                        )
                        drawCircle(
                            color = Color.White.copy(alpha = 0.65f * vinylFraction),
                            radius = 2.2.dp.toPx() * vinylFraction
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(headerGap))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = media?.title?.ifBlank { "No Media Playing" } ?: "No Media Playing",
                    color = Color.White,
                    fontSize = titleSize,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    modifier = Modifier.basicMarquee(
                        iterations = Int.MAX_VALUE,
                        initialDelayMillis = 1000,
                        velocity = 30.dp
                    )
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = media?.artist?.ifBlank { "Unknown Artist" } ?: "Unknown Artist",
                    color = Color(0xFFA1A1AA),
                    fontSize = artistSize,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    modifier = Modifier.basicMarquee(
                        iterations = Int.MAX_VALUE,
                        initialDelayMillis = 1500,
                        velocity = 26.dp
                    )
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            EqualizerVisualizer(
                isPlaying = media?.isPlaying == true,
                barColor = eqTint,
                albumArt = displayArt
            )
        }
    }

    val sliderLayer: @Composable () -> Unit = {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = formatDuration(currentPosition),
                color = durationTextTint,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.width(10.dp))

            WavyMediaScrubber(
                progress = sliderProgress,
                enabled = hasValidDuration,
                isPlaying = wavyProgressBar && isPlaying && !isSeeking,
                activeColor = sliderActiveTint,
                inactiveColor = sliderInactiveTint,
                onValueChange = { frac ->
                    isSeeking = true
                    scrubFraction = frac
                },
                onValueChangeFinished = {
                    if (hasValidDuration) {
                        val seekTargetMs = (scrubFraction * duration).toLong().coerceIn(0L, duration)
                        livePosition = seekTargetMs
                        isSeekPending = true
                        isSeeking = false
                        IslandStateManager.onSeekTo?.invoke(seekTargetMs)
                        coroutineScope.launch {
                            kotlinx.coroutines.delay(650)
                            isSeekPending = false
                        }
                    } else {
                        isSeeking = false
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(22.dp)
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = if (hasValidDuration) formatDuration(duration) else "--:--",
                color = durationTextTint,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }

    val controlsLayer: @Composable () -> Unit = {
        val controlsBoxAlignment = when (mediaControlAlignment) {
            "LEFT" -> Alignment.CenterStart
            "RIGHT" -> Alignment.CenterEnd
            else -> Alignment.Center
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = if (mediaControlAlignment == "CENTER") 0.dp else 4.dp),
            contentAlignment = controlsBoxAlignment
        ) {
            val isMediaPlaying = media?.isPlaying == true
            val cloverRotation = remember { Animatable(if (isMediaPlaying) 45f else 0f) }
            LaunchedEffect(isMediaPlaying) {
                cloverRotation.animateTo(
                    targetValue = if (isMediaPlaying) 45f else 0f,
                    animationSpec = spring(
                        dampingRatio = 0.55f,
                        stiffness = Spring.StiffnessMediumLow
                    )
                )
            }
            val playBtnShape = if (designLanguage == DesignLanguage.MATERIAL3) M3CloverShape else CircleShape
            val cloverRot = if (designLanguage == DesignLanguage.MATERIAL3) cloverRotation.value else 0f
            val prevNextShape = if (designLanguage == DesignLanguage.MATERIAL3) M3CookieShape else CircleShape
            val prevNextModifier = if (designLanguage == DesignLanguage.MATERIAL3) {
                Modifier
                    .size(prevNextSize)
                    .clip(prevNextShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
            } else {
                Modifier.size(prevNextSize)
            }

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BouncyIconButton(
                    onClick = { IslandStateManager.onSkipPrevious?.invoke() },
                    modifier = prevNextModifier
                ) {
                    Icon(
                        imageVector = Icons.Rounded.FastRewind,
                        contentDescription = "Previous",
                        tint = controlsTint,
                        modifier = Modifier.size(prevNextIcon)
                    )
                }

                Spacer(modifier = Modifier.width(controlsGap))

                val playTapBounce = remember { Animatable(1f) }
                BouncyIconButton(
                    onClick = {
                        IslandStateManager.onPlayPause?.invoke()
                        coroutineScope.launch {
                            playTapBounce.snapTo(1f)
                            playTapBounce.animateTo(
                                targetValue = 0.84f,
                                animationSpec = tween(durationMillis = 70, easing = FastOutSlowInEasing)
                            )
                            playTapBounce.animateTo(
                                targetValue = 1f,
                                animationSpec = spring(dampingRatio = 0.42f, stiffness = 520f)
                            )
                        }
                    },
                    modifier = Modifier
                        .size(playBtnSize)
                        .graphicsLayer {
                            rotationZ = cloverRot
                            scaleX = playTapBounce.value
                            scaleY = playTapBounce.value
                        }
                        .clip(playBtnShape)
                        .background(playButtonBg)
                        .glassButtonHighlight(enabled = LocalIslandGlassEnabled.current, shape = playBtnShape)
                ) {
                    Icon(
                        imageVector = if (media?.isPlaying == true) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = "Play/Pause",
                        tint = playButtonIconTint,
                        modifier = Modifier
                            .size(playBtnIcon)
                            .graphicsLayer {
                                rotationZ = -cloverRot
                            }
                    )
                }

                Spacer(modifier = Modifier.width(controlsGap))

                BouncyIconButton(
                    onClick = { IslandStateManager.onSkipNext?.invoke() },
                    modifier = prevNextModifier
                ) {
                    Icon(
                        imageVector = Icons.Rounded.FastForward,
                        contentDescription = "Next",
                        tint = controlsTint,
                        modifier = Modifier.size(prevNextIcon)
                    )
                }
            }
        }
    }

    val allLyrics by LyricsManager.currentLyrics.collectAsState()
    val activeLyricLine = remember(allLyrics, currentPosition, showMediaLyrics) {
        if (showMediaLyrics && allLyrics.isNotEmpty()) {
            LyricsManager.getCurrentLine(allLyrics, currentPosition)
        } else null
    }

    val lyricsLayer: @Composable () -> Unit = {
        if (activeLyricLine != null) {
            val lyricHighlightTint = if (mediaAccentColor != Color.Transparent) {
                lerp(Color.White, mediaAccentColor, 0.30f)
            } else {
                Color.White
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                AnimatedContent(
                    targetState = activeLyricLine.text,
                    transitionSpec = {
                        (slideInVertically(
                            initialOffsetY = { fullHeight -> (fullHeight * 0.95f).toInt() },
                            animationSpec = tween(durationMillis = 360, easing = CubicBezierEasing(0.22f, 1f, 0.36f, 1f))
                        ) + fadeIn(tween(durationMillis = 300, easing = FastOutSlowInEasing))) togetherWith
                        (slideOutVertically(
                            targetOffsetY = { fullHeight -> -(fullHeight * 0.95f).toInt() },
                            animationSpec = tween(durationMillis = 320, easing = CubicBezierEasing(0.4f, 0f, 0.2f, 1f))
                        ) + fadeOut(tween(durationMillis = 260, easing = FastOutSlowInEasing)))
                    },
                    label = "karaokeLineTransition"
                ) { lineText ->
                    val blurRadius by transition.animateDp(
                        transitionSpec = { tween(durationMillis = 320, easing = FastOutSlowInEasing) },
                        label = "karaokeBlur"
                    ) { state ->
                        when (state) {
                            EnterExitState.Visible -> 0.dp
                            EnterExitState.PreEnter -> 6.dp
                            EnterExitState.PostExit -> 6.dp
                        }
                    }
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                            .then(
                                if (blurRadius > 0.1.dp) {
                                    Modifier.blur(blurRadius, edgeTreatment = BlurredEdgeTreatment.Unbounded)
                                } else {
                                    Modifier
                                }
                            ),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.MusicNote,
                            contentDescription = null,
                            tint = lyricHighlightTint.copy(alpha = 0.85f),
                            modifier = Modifier.size((14.dp * lyricsScale).coerceIn(9.dp, 24.dp))
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = lineText,
                            color = lyricHighlightTint,
                            fontSize = (13.8f * lyricsScale).coerceIn(9.5f, 24f).sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            modifier = Modifier.basicMarquee(
                                iterations = Int.MAX_VALUE,
                                initialDelayMillis = 900,
                                velocity = 28.dp
                            )
                        )
                    }
                }
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        resolvedLayers.forEach { layerKey ->
            when (layerKey) {
                "COVER_AND_TITLE" -> {
                    headerLayer()
                    if (activeLyricLine != null) {
                        lyricsLayer()
                    }
                }
                "SLIDER" -> sliderLayer()
                "CONTROLS" -> controlsLayer()
            }
        }
    }
}

@Composable
fun ExpandedChargingView(
    charging: IslandStateManager.ChargingInfo?,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val mintChargingGreen = Color(0xFF7CE8A0)
    val wattage = charging?.wattage
    val chargingLabel = if (wattage != null && wattage >= 0.5) {
        "${wattage.roundToInt().coerceAtLeast(1)}W"
    } else {
        "Charging"
    }

    val targetProgress = ((charging?.percentage ?: 100).toFloat() / 100f).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = spring(dampingRatio = 0.85f, stiffness = 260f),
        label = "expandedChargingRingProgress"
    )

    val batteryWidth = (50.dp * scale).coerceIn(42.dp, 58.dp)
    val batteryHeight = (21.dp * scale).coerceIn(18.dp, 25.dp)
    val iconGap = (12.dp * scale).coerceIn(8.dp, 16.dp)
    val numberSize = (24f * scale).coerceIn(20f, 28f).sp
    val subtitleSize = (13f * scale).coerceIn(11.5f, 15f).sp

    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .padding(end = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(width = batteryWidth + 4.dp, height = batteryHeight + 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier.size(width = batteryWidth, height = batteryHeight)
                ) {
                    val capWidth = 3.5.dp.toPx()
                    val capGap = 2.dp.toPx()
                    val bodyWidth = (size.width - capWidth - capGap).coerceAtLeast(1f)
                    val bodyHeight = size.height
                    val strokeWidth = 1.6.dp.toPx()
                    val cornerRadiusPx = 5.5.dp.toPx()

                    // Positive terminal cap on the right
                    val capHeight = bodyHeight * 0.42f
                    val capTop = (bodyHeight - capHeight) / 2f
                    drawRoundRect(
                        color = mintChargingGreen.copy(alpha = if (animatedProgress > 0.96f) 0.92f else 0.65f),
                        topLeft = Offset(bodyWidth + capGap, capTop),
                        size = Size(capWidth, capHeight),
                        cornerRadius = CornerRadius(capWidth / 2f, capWidth / 2f)
                    )

                    // Battery outer body
                    drawRoundRect(
                        color = Color(0xFF0E1A13).copy(alpha = 0.90f),
                        topLeft = Offset.Zero,
                        size = Size(bodyWidth, bodyHeight),
                        cornerRadius = CornerRadius(cornerRadiusPx, cornerRadiusPx)
                    )
                    drawRoundRect(
                        color = mintChargingGreen.copy(alpha = 0.65f),
                        topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f),
                        size = Size(bodyWidth - strokeWidth, bodyHeight - strokeWidth),
                        cornerRadius = CornerRadius(cornerRadiusPx - strokeWidth / 2f, cornerRadiusPx - strokeWidth / 2f),
                        style = Stroke(width = strokeWidth)
                    )

                    // Clipped flat inner fill visualizing actual battery percentage
                    val inset = 2.6.dp.toPx()
                    val innerWidth = (bodyWidth - inset * 2f).coerceAtLeast(0f)
                    val innerHeight = (bodyHeight - inset * 2f).coerceAtLeast(0f)
                    val innerCornerPx = 3.2.dp.toPx()
                    val fillWidth = innerWidth * animatedProgress

                    if (fillWidth > 0.5f && innerHeight > 0f) {
                        val innerClipPath = Path().apply {
                            addRoundRect(
                                RoundRect(
                                    left = inset,
                                    top = inset,
                                    right = inset + innerWidth,
                                    bottom = inset + innerHeight,
                                    cornerRadius = CornerRadius(innerCornerPx, innerCornerPx)
                                )
                            )
                        }
                        clipPath(innerClipPath) {
                            drawRect(
                                color = mintChargingGreen,
                                topLeft = Offset(inset, inset),
                                size = Size(fillWidth, innerHeight)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.width(iconGap))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "${charging?.percentage ?: 100}%",
                    color = mintChargingGreen,
                    fontSize = numberSize,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp,
                    maxLines = 1
                )

                Text(
                    text = chargingLabel,
                    color = Color(0xFFA1A1AA),
                    fontSize = subtitleSize,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun ExpandedNotificationView(
    notification: NotificationInfo?,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    maxLines: Int = 2,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val context = LocalContext.current
    var isReplying by remember { mutableStateOf(false) }
    var replyText by remember { mutableStateOf("") }

    val replyAction = remember(notification) {
        notification?.actions?.firstOrNull { it.isReply || it.title.contains("Reply", ignoreCase = true) }
    }

    fun openNotification() {
        IslandStateManager.setKeyboardFocused(false)
        val pendingIntent = notification?.contentIntent
        var launched = false
        if (pendingIntent != null) {
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                    val options = ActivityOptions.makeBasic().apply {
                        pendingIntentBackgroundActivityStartMode = ActivityOptions.MODE_BACKGROUND_ACTIVITY_START_ALLOWED
                    }.toBundle()
                    pendingIntent.send(context, 0, null, null, null, null, options)
                } else {
                    pendingIntent.send()
                }
                launched = true
            } catch (e: Exception) {
                Log.e("ExpandedNotification", "Failed to send contentIntent", e)
            }
        }
        if (!launched && !notification?.packageName.isNullOrBlank()) {
            val launchIntent = context.packageManager.getLaunchIntentForPackage(notification.packageName)
            if (launchIntent != null) {
                launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED)
                context.startActivity(launchIntent)
            }
        }
        onCollapse()
    }

    fun sendReply(text: String) {
        if (text.isBlank() || notification == null) return
        IslandStateManager.onSendReply?.invoke(notification.key, text.trim())
        IslandStateManager.setKeyboardFocused(false)
        IslandStateManager.dismissCurrentNotification()
        onCollapse()
    }

    val iconSize = (40.dp * scale).coerceIn(32.dp, 48.dp)
    val iconGap = (12.dp * scale).coerceIn(8.dp, 16.dp)
    val titleSize = (17 * scale).coerceIn(14f, 19f).sp
    val appNameSize = (13 * scale).coerceIn(11.5f, 15f).sp
    val bodySize = (15 * scale).coerceIn(13f, 17f).sp
    val bodyLineHeight = (20 * scale).coerceIn(17f, 22f).sp
    val bodyMaxLines = maxLines
    val buttonHeight = (38.dp * scale).coerceIn(32.dp, 44.dp)
    val buttonFontSize = (13.5f * scale).coerceIn(12f, 15f).sp

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Top section: Header + Body text
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // App icon (tap to open app)
                Box(
                    modifier = Modifier
                        .size(iconSize)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFF2C2C2E))
                        .clickable {
                            launchAppOrIntent(context, notification?.packageName, notification?.contentIntent)
                            onCollapse()
                        },
                    contentAlignment = Alignment.Center
                ) {
                    if (notification?.iconBitmap != null) {
                        Image(
                            bitmap = notification.iconBitmap.asImageBitmap(),
                            contentDescription = "App Icon",
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = null,
                            tint = Color(0xFFE5E5EA),
                            modifier = Modifier.size((24.dp * scale).coerceIn(18.dp, 28.dp))
                        )
                    }
                }

                Spacer(modifier = Modifier.width(iconGap))

                val notifTitleColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.White
                val notifSubColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFFA1A1AA)
                val notifDismissTint = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFF8E8E93)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = notification?.title ?: "Notification",
                        color = notifTitleColor,
                        fontSize = titleSize,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        modifier = Modifier.basicMarquee(iterations = Int.MAX_VALUE)
                    )
                    Text(
                        text = notification?.appName ?: "",
                        color = notifSubColor,
                        fontSize = appNameSize,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                BouncyIconButton(
                    onClick = {
                        IslandStateManager.setKeyboardFocused(false)
                        IslandStateManager.dismissCurrentNotification()
                        onCollapse()
                    },
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        Icons.Rounded.Close,
                        contentDescription = "Dismiss",
                        tint = notifDismissTint,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            if (!notification?.text.isNullOrBlank()) {
                Spacer(modifier = Modifier.height((6.dp * scale).coerceIn(3.dp, 8.dp)))

                Text(
                    text = notification?.text ?: "",
                    color = Color(0xFFF4F4F5),
                    fontSize = bodySize,
                    lineHeight = bodyLineHeight,
                    fontWeight = FontWeight.Normal,
                    maxLines = bodyMaxLines,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { openNotification() }
                )
            }
        }

        // Action Section: Either Inline Reply Row or Action Buttons
        if (isReplying) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Smart reply choices chips
                val smartChoices = remember(replyAction) {
                    val choices = replyAction?.remoteInputChoices ?: emptyList()
                    if (choices.isNotEmpty()) choices else listOf("OK", "Sure", "Thanks!")
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    smartChoices.take(3).forEach { choice ->
                        val (chipInteraction, chipBounce) = rememberBounceButtonState()
                        Box(
                            modifier = Modifier
                                .then(chipBounce)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFF2C2C2E))
                                .clickable(
                                    interactionSource = chipInteraction,
                                    indication = null
                                ) { sendReply(choice) }
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = choice,
                                color = Color(0xFFE5E5EA),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                // Inline Reply Text Input Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp)
                        .clip(RoundedCornerShape(21.dp))
                        .background(Color(0xFF212121))
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BasicTextField(
                        value = replyText,
                        onValueChange = { replyText = it },
                        modifier = Modifier
                            .weight(1f)
                            .onFocusChanged { focusState ->
                                if (focusState.isFocused) {
                                    IslandStateManager.setKeyboardFocused(true)
                                }
                            },
                        textStyle = TextStyle(
                            color = Color.White,
                            fontSize = 14.sp
                        ),
                        singleLine = true,
                        cursorBrush = SolidColor(Color(0xFFE5E5EA)),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        keyboardActions = KeyboardActions(onSend = { sendReply(replyText) }),
                        decorationBox = { innerTextField ->
                            if (replyText.isEmpty()) {
                                Text(
                                    text = replyAction?.remoteInputLabel ?: "Type a reply...",
                                    color = Color(0xFF71717A),
                                    fontSize = 14.sp
                                )
                            }
                            innerTextField()
                        }
                    )

                    BouncyIconButton(
                        onClick = { sendReply(replyText) },
                        enabled = replyText.isNotBlank(),
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Send,
                            contentDescription = "Send Reply",
                            tint = if (replyText.isNotBlank()) Color.White else Color(0xFF52525B),
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    BouncyIconButton(
                        onClick = {
                            isReplying = false
                            IslandStateManager.setKeyboardFocused(false)
                        },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Cancel",
                            tint = Color(0xFF71717A),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        } else {
            // Action Buttons: Taller, dynamically dividing available width equally, spaced by 4dp,
            // with inner corners facing adjacent buttons being squarish
            val actionItems = remember(notification, replyAction) {
                val list = mutableListOf<NotificationActionItem>()
                val notifActions = notification?.actions ?: emptyList()
                notifActions.take(2).forEach { action ->
                    val isThisReply = action == replyAction || action.isReply || action.title.contains("Reply", ignoreCase = true)
                    list.add(
                        NotificationActionItem(
                            title = action.title,
                            isPrimary = false,
                            onClick = {
                                if (isThisReply) {
                                    isReplying = true
                                    IslandStateManager.setKeyboardFocused(true)
                                } else {
                                    runCatching { action.actionIntent?.send() }
                                    IslandStateManager.dismissCurrentNotification()
                                    onCollapse()
                                }
                            }
                        )
                    )
                }
                list.add(
                    NotificationActionItem(
                        title = "Open",
                        isPrimary = true,
                        onClick = { openNotification() }
                    )
                )
                list
            }

            val totalButtons = actionItems.size
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                actionItems.forEachIndexed { index, item ->
                    val shape = when {
                        totalButtons <= 1 -> RoundedCornerShape(14.dp)
                        index == 0 -> RoundedCornerShape(
                            topStart = 14.dp,
                            bottomStart = 14.dp,
                            topEnd = 4.dp,
                            bottomEnd = 4.dp
                        )
                        index == totalButtons - 1 -> RoundedCornerShape(
                            topStart = 4.dp,
                            bottomStart = 4.dp,
                            topEnd = 14.dp,
                            bottomEnd = 14.dp
                        )
                        else -> RoundedCornerShape(4.dp)
                    }

                    BouncyFilledTonalButton(
                        onClick = item.onClick,
                        modifier = Modifier
                            .weight(1f)
                            .height(buttonHeight),
                        shape = shape,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = when (designLanguage) {
                                DesignLanguage.MATERIAL3 -> if (item.isPrimary) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerHighest
                                DesignLanguage.GLASS -> if (item.isPrimary) Color.White.copy(alpha = 0.24f) else Color.White.copy(alpha = 0.10f)
                                DesignLanguage.DROIDBUBBLE -> if (item.isPrimary) Color(0xFFE5E5EA) else Color(0xFF2C2C2E)
                            },
                            contentColor = when (designLanguage) {
                                DesignLanguage.MATERIAL3 -> if (item.isPrimary) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                DesignLanguage.GLASS -> if (item.isPrimary) Color.White else Color(0xFFF4F4F5)
                                DesignLanguage.DROIDBUBBLE -> if (item.isPrimary) Color.Black else Color(0xFFF4F4F5)
                            }
                        )
                    ) {
                        Text(
                            text = item.title,
                            fontSize = buttonFontSize,
                            fontWeight = if (item.isPrimary) FontWeight.Bold else FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

private data class NotificationActionItem(
    val title: String,
    val isPrimary: Boolean,
    val onClick: () -> Unit
)

@Composable
fun ExpandedProgressView(
    notification: NotificationInfo?,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val context = LocalContext.current
    val progressFraction = notification?.progressFraction ?: 0f
    val isIndet = notification?.isIndeterminate == true
    val percentageText = if (isIndet) "" else "${(progressFraction * 100).roundToInt()}%"

    fun openProgressApp() {
        launchAppOrIntent(context, notification?.packageName, notification?.contentIntent)
        onCollapse()
    }

    val iconSize = (38.dp * scale).coerceIn(30.dp, 46.dp)
    val iconGap = (10.dp * scale).coerceIn(8.dp, 14.dp)
    val titleSize = (15.5f * scale).coerceIn(13.5f, 18f).sp
    val subtitleSize = (12.5f * scale).coerceIn(11f, 14.5f).sp
    val circleButtonSize = (46.dp * scale).coerceIn(38.dp, 54.dp)
    val actionIconSize = (21.dp * scale).coerceIn(17.dp, 25.dp)

    val rawProgressText = notification?.text ?: ""
    val displayProgressText = remember(rawProgressText, notification?.appName) {
        var s = rawProgressText.trim()
        while (s.startsWith("•") || s.startsWith("·") || s.startsWith("-")) {
            s = s.substring(1).trim()
        }
        while (s.endsWith("•") || s.endsWith("·") || s.endsWith("-")) {
            s = s.substring(0, s.length - 1).trim()
        }
        s.ifBlank { notification?.appName?.ifBlank { "In progress..." } ?: "In progress..." }
    }

    val primaryAction = remember(notification) {
        notification?.actions?.firstOrNull()
    }

    val isDestructiveAction = remember(primaryAction) {
        val t = primaryAction?.title ?: ""
        t.contains("cancel", ignoreCase = true) ||
                t.contains("stop", ignoreCase = true) ||
                t.contains("abort", ignoreCase = true) ||
                t.contains("delete", ignoreCase = true) ||
                t.contains("discard", ignoreCase = true) ||
                t.contains("dismiss", ignoreCase = true)
    }

    val primaryActionIcon = remember(primaryAction) {
        val t = primaryAction?.title ?: ""
        when {
            t.contains("pause", ignoreCase = true) -> Icons.Rounded.Pause
            t.contains("resume", ignoreCase = true) ||
                    t.contains("play", ignoreCase = true) ||
                    t.contains("start", ignoreCase = true) ||
                    t.contains("continue", ignoreCase = true) -> Icons.Rounded.PlayArrow
            t.contains("retry", ignoreCase = true) ||
                    t.contains("restart", ignoreCase = true) -> Icons.Rounded.Refresh
            t.contains("stop", ignoreCase = true) -> Icons.Rounded.Stop
            t.contains("cancel", ignoreCase = true) ||
                    t.contains("abort", ignoreCase = true) ||
                    t.contains("close", ignoreCase = true) ||
                    t.contains("dismiss", ignoreCase = true) -> Icons.Rounded.Close
            else -> Icons.Rounded.Check
        }
    }

    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Left section: App Icon + Title/Subtitle + Thin Progress Bar
        Row(
            modifier = Modifier
                .weight(1f)
                .padding(end = 10.dp)
                .clickable { openProgressApp() },
            verticalAlignment = Alignment.CenterVertically
        ) {
            val hasIconBitmap = notification?.iconBitmap != null
            Box(
                modifier = Modifier
                    .size(iconSize)
                    .clip(RoundedCornerShape(10.dp))
                    .then(
                        if (!hasIconBitmap) {
                            Modifier.background(Color(0xFF212121))
                        } else {
                            Modifier
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (notification?.iconBitmap != null) {
                    Image(
                        bitmap = notification.iconBitmap.asImageBitmap(),
                        contentDescription = "App Icon",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Download,
                        contentDescription = null,
                        tint = Color(0xFFE5E5EA),
                        modifier = Modifier.size((22.dp * scale).coerceIn(17.dp, 26.dp))
                    )
                }
            }

            Spacer(modifier = Modifier.width(iconGap))

            val progTitleColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.White
            val progSubColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFFA1A1AA)
            val progPctColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.primary else Color(0xFF64D2FF)
            val progBarColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.primary else Color(0xFFE5E5EA)
            val progTrackColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.surfaceVariant else Color(0xFF2C2C2E)

            val cleanTrackColor = if (designLanguage == DesignLanguage.MATERIAL3) {
                MaterialTheme.colorScheme.surfaceVariant
            } else {
                Color.White.copy(alpha = 0.14f)
            }
            val animatedProgress by animateFloatAsState(
                targetValue = progressFraction,
                animationSpec = spring(dampingRatio = 0.85f, stiffness = 320f),
                label = "expandedProgressFill"
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = notification?.title?.ifBlank { "Downloading" } ?: "Downloading",
                    color = progTitleColor,
                    fontSize = titleSize,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.basicMarquee(iterations = Int.MAX_VALUE)
                )

                Spacer(modifier = Modifier.height(2.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    if (!isIndet && percentageText.isNotEmpty()) {
                        Text(
                            text = percentageText,
                            color = progPctColor,
                            fontSize = subtitleSize,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        Text(
                            text = " • ",
                            color = Color(0xFF71717A),
                            fontSize = subtitleSize,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Text(
                        text = displayProgressText,
                        color = progSubColor,
                        fontSize = subtitleSize,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                if (isIndet) {
                    LinearProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.5.dp)
                            .clip(RoundedCornerShape(2.dp)),
                        color = progBarColor,
                        trackColor = cleanTrackColor,
                        strokeCap = StrokeCap.Round,
                        gapSize = 0.dp
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.5.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(cleanTrackColor)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(animatedProgress.coerceIn(0f, 1f))
                                .clip(RoundedCornerShape(2.dp))
                                .background(progBarColor)
                        )
                    }
                }
            }
        }

        // Right section: Circular Icon Buttons matching Screen Recording and Call cards
        val progActionShape = if (designLanguage == DesignLanguage.MATERIAL3) M3CookieShape else CircleShape
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (primaryAction != null) {
                BouncyFilledTonalButton(
                    onClick = {
                        runCatching { primaryAction.actionIntent?.send() }
                        if (isDestructiveAction) {
                            onCollapse()
                        }
                    },
                    modifier = Modifier.size(circleButtonSize),
                    shape = progActionShape,
                    contentPadding = PaddingValues(0.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (designLanguage == DesignLanguage.MATERIAL3) {
                            if (isDestructiveAction) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.surfaceContainerHighest
                        } else {
                            if (isDestructiveAction) Color(0xFFFF453A).copy(alpha = 0.22f) else Color(0xFF2C2C2E)
                        },
                        contentColor = if (designLanguage == DesignLanguage.MATERIAL3) {
                            if (isDestructiveAction) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSurface
                        } else {
                            if (isDestructiveAction) Color(0xFFFF453A) else Color(0xFFF4F4F5)
                        }
                    )
                ) {
                    val actIconTint = if (designLanguage == DesignLanguage.MATERIAL3) {
                        if (isDestructiveAction) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSurface
                    } else {
                        if (isDestructiveAction) Color(0xFFFF453A) else Color(0xFFF4F4F5)
                    }
                    Icon(
                        imageVector = primaryActionIcon,
                        contentDescription = primaryAction.title,
                        tint = actIconTint,
                        modifier = Modifier.size(actionIconSize)
                    )
                }
            } else {
                BouncyFilledTonalButton(
                    onClick = {
                        IslandStateManager.dismissProgress()
                        onCollapse()
                    },
                    modifier = Modifier.size(circleButtonSize),
                    shape = progActionShape,
                    contentPadding = PaddingValues(0.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.surfaceContainerHighest else Color(0xFF2C2C2E),
                        contentColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color(0xFFF4F4F5)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Dismiss",
                        tint = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color(0xFFF4F4F5),
                        modifier = Modifier.size(actionIconSize)
                    )
                }
            }
        }
    }
}

@Composable
fun ExpandedRecordingView(
    recording: ScreenRecordingState,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val minutes = recording.durationSeconds / 60
    val seconds = recording.durationSeconds % 60
    val timerText = String.format(Locale.US, "%02d:%02d", minutes, seconds)
    val timerSize = (22 * scale).coerceIn(18f, 26f).sp
    val circleButtonSize = (46.dp * scale).coerceIn(38.dp, 54.dp)
    val iconSize = (22.dp * scale).coerceIn(18.dp, 26.dp)

    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Box(
                modifier = Modifier.size(18.dp),
                contentAlignment = Alignment.Center
            ) {
                PulsingRecordingDot(modifier = Modifier.size(11.dp))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = timerText,
                color = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.White,
                fontSize = timerSize,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp,
                maxLines = 1
            )
        }

        val recSecondaryShape = if (designLanguage == DesignLanguage.MATERIAL3) M3CookieShape else CircleShape
        val recPrimaryShape = if (designLanguage == DesignLanguage.MATERIAL3) M3CloverShape else CircleShape
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BouncyFilledTonalButton(
                onClick = {
                    IslandStateManager.onTogglePauseRecording?.invoke()
                },
                modifier = Modifier.size(circleButtonSize),
                shape = recSecondaryShape,
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.surfaceContainerHighest else Color(0xFF2C2C2E),
                    contentColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color(0xFFF4F4F5)
                )
            ) {
                Icon(
                    imageVector = if (recording.isPaused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                    contentDescription = if (recording.isPaused) "Resume" else "Pause",
                    modifier = Modifier.size(iconSize)
                )
            }

            BouncyFilledTonalButton(
                onClick = {
                    IslandStateManager.onStopRecording?.invoke()
                    onCollapse()
                },
                modifier = Modifier.size(circleButtonSize),
                shape = recPrimaryShape,
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.errorContainer else Color(0xFFFF453A).copy(alpha = 0.22f),
                    contentColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onErrorContainer else Color(0xFFFF453A)
                )
            ) {
                Icon(
                    imageVector = Icons.Rounded.Stop,
                    contentDescription = "Stop",
                    tint = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onErrorContainer else Color(0xFFFF453A),
                    modifier = Modifier.size(iconSize)
                )
            }
        }
    }
}

private fun formatTimerDuration(millis: Long): String {
    val totalSeconds = (millis.coerceAtLeast(0L) / 1000L)
    val hours = totalSeconds / 3600L
    val minutes = (totalSeconds % 3600L) / 60L
    val seconds = totalSeconds % 60L
    return if (hours > 0L) {
        String.format(Locale.US, "%d:%02d:%02d", hours, minutes, seconds)
    } else {
        String.format(Locale.US, "%02d:%02d", minutes, seconds)
    }
}

@Composable
fun ExpandedTimerView(
    timer: ActiveTimerState,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val context = LocalContext.current
    val timerOrange = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.primary else Color(0xFFFF9F0A)
    val circleButtonSize = (46.dp * scale).coerceIn(38.dp, 54.dp)
    val iconSize = (22.dp * scale).coerceIn(18.dp, 26.dp)
    val timerSize = (22 * scale).coerceIn(18f, 26f).sp
    val subtitleSize = (12.5f * scale).coerceIn(11f, 14f).sp
    val timerBtnShape = if (designLanguage == DesignLanguage.MATERIAL3) M3CookieShape else CircleShape
    val remainingText = if (timer.isFinished) "00:00" else formatTimerDuration(timer.computeRemainingMs())
    val subtitleText = when {
        timer.isFinished -> "Time's up"
        timer.isPaused -> "Paused"
        else -> timer.label
    }

    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .padding(end = 10.dp)
                .clickable {
                    launchAppOrIntent(context, timer.packageName.ifBlank { null }, timer.contentIntent)
                    onCollapse()
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            val handAngle = remember { Animatable(0f) }
            LaunchedEffect(timer.isPaused, timer.isFinished) {
                if (!timer.isPaused && !timer.isFinished) {
                    while (true) {
                        val current = handAngle.value % 360f
                        handAngle.snapTo(current)
                        handAngle.animateTo(
                            targetValue = current + 360f,
                            animationSpec = tween(durationMillis = 2400, easing = LinearEasing)
                        )
                    }
                }
            }
            Box(
                modifier = Modifier.size((48.dp * scale).coerceIn(42.dp, 56.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size((34.dp * scale).coerceIn(28.dp, 40.dp))) {
                    val strokeW = 2.4.dp.toPx()
                    val cx = size.width / 2f
                    val cy = size.height * 0.56f
                    val r = size.minDimension * 0.36f
                    // Top crown & stem
                    val crownY = cy - r - 3.6.dp.toPx()
                    drawLine(
                        color = timerOrange,
                        start = androidx.compose.ui.geometry.Offset(cx - 3.5.dp.toPx(), crownY),
                        end = androidx.compose.ui.geometry.Offset(cx + 3.5.dp.toPx(), crownY),
                        strokeWidth = strokeW,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = timerOrange,
                        start = androidx.compose.ui.geometry.Offset(cx, crownY),
                        end = androidx.compose.ui.geometry.Offset(cx, cy - r),
                        strokeWidth = strokeW * 0.85f,
                        cap = StrokeCap.Round
                    )
                    // Stopwatch ring
                    drawCircle(
                        color = timerOrange,
                        radius = r,
                        center = androidx.compose.ui.geometry.Offset(cx, cy),
                        style = Stroke(width = strokeW)
                    )
                    // Rotating hand
                    val rad = Math.toRadians((handAngle.value - 90f).toDouble())
                    val handLen = r * 0.66f
                    drawLine(
                        color = timerOrange,
                        start = androidx.compose.ui.geometry.Offset(cx, cy),
                        end = androidx.compose.ui.geometry.Offset(
                            cx + (handLen * cos(rad)).toFloat(),
                            cy + (handLen * sin(rad)).toFloat()
                        ),
                        strokeWidth = strokeW,
                        cap = StrokeCap.Round
                    )
                    drawCircle(
                        color = timerOrange,
                        radius = strokeW * 0.65f,
                        center = androidx.compose.ui.geometry.Offset(cx, cy)
                    )
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(verticalArrangement = Arrangement.Center) {
                Text(
                    text = remainingText,
                    color = timerOrange,
                    fontSize = timerSize,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp,
                    maxLines = 1
                )
                Text(
                    text = subtitleText,
                    color = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFFA1A1AA),
                    fontSize = subtitleSize,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            BouncyFilledTonalButton(
                onClick = { IslandStateManager.onTogglePauseTimer?.invoke() },
                modifier = Modifier.size(circleButtonSize),
                shape = timerBtnShape,
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.primaryContainer else Color(0xFFFF9F0A).copy(alpha = 0.24f),
                    contentColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onPrimaryContainer else Color(0xFFFF9F0A)
                )
            ) {
                Icon(
                    imageVector = if (timer.isPaused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                    contentDescription = if (timer.isPaused) "Resume Timer" else "Pause Timer",
                    tint = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onPrimaryContainer else Color(0xFFFF9F0A),
                    modifier = Modifier.size(iconSize)
                )
            }

            AnimatedVisibility(
                visible = timer.isPaused || timer.isFinished,
                enter = expandHorizontally(
                    expandFrom = Alignment.Start,
                    animationSpec = spring(dampingRatio = 0.72f, stiffness = 420f)
                ) + fadeIn(tween(160)),
                exit = shrinkHorizontally(
                    shrinkTowards = Alignment.Start,
                    animationSpec = spring(dampingRatio = 0.82f, stiffness = 460f)
                ) + fadeOut(tween(120))
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Spacer(modifier = Modifier.width(10.dp))
                    BouncyFilledTonalButton(
                        onClick = {
                            IslandStateManager.onEndTimer?.invoke()
                            onCollapse()
                        },
                        modifier = Modifier.size(circleButtonSize),
                        shape = timerBtnShape,
                        contentPadding = PaddingValues(0.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.surfaceContainerHighest else Color(0xFF2C2C2E),
                            contentColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.White
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "End Timer",
                            tint = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.White,
                            modifier = Modifier.size(iconSize)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ExpandedCallView(
    activeCall: ActiveCallState,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val context = LocalContext.current
    val minutes = activeCall.durationSeconds / 60
    val seconds = activeCall.durationSeconds % 60
    val timerText = String.format(Locale.US, "%02d:%02d", minutes, seconds)
    val callerSize = (16 * scale).coerceIn(14f, 19f).sp
    val timerSize = (13.5f * scale).coerceIn(12f, 16f).sp
    val circleButtonSize = (46.dp * scale).coerceIn(38.dp, 54.dp)
    val iconSize = (22.dp * scale).coerceIn(18.dp, 26.dp)

    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 10.dp)
                .clickable {
                    launchAppOrIntent(context, activeCall.packageName, activeCall.contentIntent)
                    onCollapse()
                },
            verticalArrangement = Arrangement.Center
        ) {
            val callNameColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.White
            val callAccentColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.primary else Color(0xFF30D158)
            Text(
                text = activeCall.callerName.ifBlank { "Active Call" },
                color = callNameColor,
                fontSize = callerSize,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.basicMarquee(iterations = Int.MAX_VALUE)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = null,
                    tint = callAccentColor,
                    modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = timerText,
                    color = callAccentColor,
                    fontSize = timerSize,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.5.sp,
                    maxLines = 1
                )
            }
        }

        val callSecondaryShape = if (designLanguage == DesignLanguage.MATERIAL3) M3CookieShape else CircleShape
        val callPrimaryShape = if (designLanguage == DesignLanguage.MATERIAL3) M3CloverShape else CircleShape
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BouncyFilledTonalButton(
                onClick = {
                    IslandStateManager.onToggleCallMuteOrSpeaker?.invoke()
                },
                modifier = Modifier.size(circleButtonSize),
                shape = callSecondaryShape,
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = if (designLanguage == DesignLanguage.MATERIAL3) {
                        if (activeCall.isMuted) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHighest
                    } else {
                        if (activeCall.isMuted) Color.White else Color(0xFF2C2C2E)
                    },
                    contentColor = if (designLanguage == DesignLanguage.MATERIAL3) {
                        if (activeCall.isMuted) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                    } else {
                        if (activeCall.isMuted) Color.Black else Color(0xFFF4F4F5)
                    }
                )
            ) {
                val secondaryIcon = when {
                    activeCall.isSpeaker -> Icons.AutoMirrored.Rounded.VolumeUp
                    activeCall.isMuted -> Icons.Rounded.MicOff
                    else -> Icons.Rounded.Mic
                }
                Icon(
                    imageVector = secondaryIcon,
                    contentDescription = if (activeCall.isSpeaker) "Speaker" else if (activeCall.isMuted) "Unmute" else "Mute",
                    modifier = Modifier.size(iconSize)
                )
            }

            BouncyFilledTonalButton(
                onClick = {
                    IslandStateManager.onEndCall?.invoke()
                    onCollapse()
                },
                modifier = Modifier.size(circleButtonSize),
                shape = callPrimaryShape,
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.errorContainer else Color(0xFFFF453A),
                    contentColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onErrorContainer else Color.White
                )
            ) {
                Icon(
                    imageVector = Icons.Rounded.CallEnd,
                    contentDescription = "End Call",
                    tint = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onErrorContainer else Color.White,
                    modifier = Modifier.size(iconSize)
                )
            }
        }
    }
}

@Composable
fun ExpandedIdleView(onCollapse: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Droidbubble Island",
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Ready for Media, Notifications & Recording",
            color = Color(0xFFA1A1AA),
            fontSize = 12.sp
        )
        Spacer(modifier = Modifier.height(12.dp))
        BouncyFilledTonalButton(
            onClick = onCollapse,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = Color(0xFF2C2C2E),
                contentColor = Color.White
            )
        ) {
            Text("Collapse", fontSize = 12.sp)
        }
    }
}

@Composable
fun PulsingRecordingDot(modifier: Modifier = Modifier, dotColor: Color = Color(0xFFFF3B30)) {
    val infiniteTransition = rememberInfiniteTransition(label = "recording_pulse")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(650, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_alpha"
    )

    Box(
        modifier = modifier
            .size(11.dp)
            .scale(1f + (alpha * 0.12f))
            .clip(CircleShape)
            .background(dotColor.copy(alpha = alpha))
    )
}

@Composable
fun EqualizerVisualizer(
    isPlaying: Boolean,
    barColor: Color = Color(0xFFE5E5EA),
    albumArt: Bitmap? = null
) {
    val blurredArt = remember(albumArt) {
        albumArt?.let { createBlurredBitmap(it) ?: it }
    }
    val artImageBitmap = remember(blurredArt) {
        blurredArt?.asImageBitmap()
    }

    val h1: Float
    val h2: Float
    val h3: Float
    if (!isPlaying) {
        // Zero CPU usage when paused: render static equalizer bars without triggering infinite frame recompositions
        h1 = 0.3f
        h2 = 0.5f
        h3 = 0.2f
    } else {
        val transition = rememberInfiniteTransition(label = "eq_bars")
        val animH1 by transition.animateFloat(
            initialValue = 0.2f,
            targetValue = 0.9f,
            animationSpec = infiniteRepeatable(
                animation = tween(450, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "h1"
        )
        val animH2 by transition.animateFloat(
            initialValue = 0.8f,
            targetValue = 0.3f,
            animationSpec = infiniteRepeatable(
                animation = tween(380, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "h2"
        )
        val animH3 by transition.animateFloat(
            initialValue = 0.3f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(520, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "h3"
        )
        h1 = animH1
        h2 = animH2
        h3 = animH3
    }

    Canvas(
        modifier = Modifier
            .width(13.dp)
            .height(16.dp)
    ) {
        val barWidth = 3.dp.toPx()
        val gap = 2.dp.toPx()
        val corner = CornerRadius(1.5.dp.toPx(), 1.5.dp.toPx())
        val heights = floatArrayOf(h1, h2, h3)

        val barsPath = Path().apply {
            for (i in 0 until 3) {
                val barH = (size.height * heights[i]).coerceAtLeast(3.dp.toPx())
                val left = i * (barWidth + gap)
                val top = (size.height - barH) / 2f
                addRoundRect(
                    RoundRect(
                        left = left,
                        top = top,
                        right = left + barWidth,
                        bottom = top + barH,
                        cornerRadius = corner
                    )
                )
            }
        }

        clipPath(barsPath) {
            if (artImageBitmap != null) {
                drawImage(
                    image = artImageBitmap,
                    dstSize = IntSize(
                        size.width.roundToInt().coerceAtLeast(1),
                        size.height.roundToInt().coerceAtLeast(1)
                    )
                )
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.30f),
                            Color.White.copy(alpha = 0.08f)
                        )
                    )
                )
            } else {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            lerp(barColor, Color.White, 0.35f),
                            barColor,
                            Color(0xFF64D2FF),
                            Color(0xFFBF5AF2)
                        ),
                        start = Offset.Zero,
                        end = Offset(size.width, size.height)
                    )
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFF375F).copy(alpha = 0.55f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.15f, size.height * 0.85f),
                        radius = size.maxDimension * 0.8f
                    ),
                    radius = size.maxDimension * 0.8f,
                    center = Offset(size.width * 0.15f, size.height * 0.85f)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.45f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.85f, size.height * 0.15f),
                        radius = size.maxDimension * 0.7f
                    ),
                    radius = size.maxDimension * 0.7f,
                    center = Offset(size.width * 0.85f, size.height * 0.15f)
                )
            }
        }
    }
}

private fun formatDuration(millis: Long): String {
    if (millis <= 0L) return "0:00"
    val totalSeconds = (millis / 1000).coerceAtLeast(0)
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60
    return if (hours > 0) {
        String.format(Locale.US, "%d:%02d:%02d", hours, minutes, seconds)
    } else {
        String.format(Locale.US, "%02d:%02d", minutes, seconds)
    }
}

@Composable
fun MediaBottomWaveOverlay(
    accentColor: Color,
    isPlaying: Boolean,
    alphaMultiplier: Float = 1f,
    modifier: Modifier = Modifier
) {
    val waveColor = if (accentColor != Color.Transparent) {
        lerp(accentColor, Color.White, 0.14f)
    } else {
        Color(0xFF64D2FF)
    }

    val ampFraction by animateFloatAsState(
        targetValue = if (isPlaying) 1f else 0.22f,
        animationSpec = spring(dampingRatio = 0.8f, stiffness = 200f),
        label = "waveAmpFraction"
    )

    val phase = if (isPlaying) {
        val transition = rememberInfiniteTransition(label = "media_bottom_wave")
        val p by transition.animateFloat(
            initialValue = 0f,
            targetValue = (2.0 * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 3600, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "wavePhase"
        )
        p
    } else {
        0.85f
    }

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f || alphaMultiplier <= 0.01f) return@Canvas

        val steps = 40
        val stepX = w / steps

        fun buildSineWavePath(
            baseYFraction: Float,
            ampDp: Float,
            freq1: Float,
            phaseMul1: Float,
            freq2: Float,
            phaseMul2: Float
        ): Path {
            val path = Path()
            val baseY = h * baseYFraction
            val ampPx = ampDp.dp.toPx() * ampFraction
            path.moveTo(0f, h)
            for (i in 0..steps) {
                val x = i * stepX
                val normX = i.toFloat() / steps
                val angle1 = normX * freq1 * (2f * PI.toFloat()) + phase * phaseMul1
                val angle2 = normX * freq2 * (2f * PI.toPxOrFloat()) - phase * phaseMul2
                val y = baseY + sin(angle1) * ampPx + sin(angle2) * (ampPx * 0.45f)
                path.lineTo(x, y)
            }
            path.lineTo(w, h)
            path.close()
            return path
        }

        // Back atmospheric wave
        val backWave = buildSineWavePath(
            baseYFraction = 0.54f,
            ampDp = 8.5f,
            freq1 = 1.15f,
            phaseMul1 = 1.0f,
            freq2 = 2.1f,
            phaseMul2 = 1.0f
        )
        drawPath(
            path = backWave,
            brush = Brush.verticalGradient(
                colors = listOf(
                    waveColor.copy(alpha = 0.04f * alphaMultiplier),
                    waveColor.copy(alpha = 0.16f * alphaMultiplier),
                    waveColor.copy(alpha = 0.28f * alphaMultiplier)
                ),
                startY = h * 0.42f,
                endY = h
            )
        )

        // Mid harmonic wave
        val midWave = buildSineWavePath(
            baseYFraction = 0.65f,
            ampDp = 6.5f,
            freq1 = 1.45f,
            phaseMul1 = -1.0f,
            freq2 = 2.6f,
            phaseMul2 = -1.0f
        )
        drawPath(
            path = midWave,
            brush = Brush.verticalGradient(
                colors = listOf(
                    waveColor.copy(alpha = 0.08f * alphaMultiplier),
                    waveColor.copy(alpha = 0.24f * alphaMultiplier),
                    waveColor.copy(alpha = 0.38f * alphaMultiplier)
                ),
                startY = h * 0.54f,
                endY = h
            )
        )

        // Front crest wave with soft luminous rim
        val frontWave = Path()
        val frontCrest = Path()
        val frontBaseY = h * 0.76f
        val frontAmpPx = 5.0.dp.toPx() * ampFraction
        frontWave.moveTo(0f, h)
        for (i in 0..steps) {
            val x = i * stepX
            val normX = i.toFloat() / steps
            val angle1 = normX * 1.85f * (2f * PI.toFloat()) + phase * 2.0f + 1.1f
            val angle2 = normX * 0.9f * (2f * PI.toFloat()) - phase * 1.0f
            val y = frontBaseY + sin(angle1) * frontAmpPx + sin(angle2) * (frontAmpPx * 0.35f)
            frontWave.lineTo(x, y)
            if (i == 0) frontCrest.moveTo(x, y) else frontCrest.lineTo(x, y)
        }
        frontWave.lineTo(w, h)
        frontWave.close()

        drawPath(
            path = frontWave,
            brush = Brush.verticalGradient(
                colors = listOf(
                    waveColor.copy(alpha = 0.14f * alphaMultiplier),
                    waveColor.copy(alpha = 0.34f * alphaMultiplier),
                    waveColor.copy(alpha = 0.48f * alphaMultiplier)
                ),
                startY = h * 0.66f,
                endY = h
            )
        )

        drawPath(
            path = frontCrest,
            color = lerp(waveColor, Color.White, 0.38f).copy(alpha = 0.36f * alphaMultiplier * ampFraction),
            style = Stroke(width = 1.3.dp.toPx(), cap = StrokeCap.Round)
        )
    }
}

private fun Double.toPxOrFloat(): Float = this.toFloat()

@Composable
fun WavyMediaScrubber(
    progress: Float,
    enabled: Boolean,
    isPlaying: Boolean,
    activeColor: Color,
    inactiveColor: Color,
    onValueChange: (Float) -> Unit,
    onValueChangeFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currentOnValueChange by rememberUpdatedState(onValueChange)
    val currentOnValueChangeFinished by rememberUpdatedState(onValueChangeFinished)

    val waveAmpFraction by animateFloatAsState(
        targetValue = if (isPlaying && enabled) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.78f, stiffness = 260f),
        label = "scrubberWaveAmp"
    )

    val phase = if (isPlaying && enabled) {
        val transition = rememberInfiniteTransition(label = "wavy_scrubber_phase")
        val p by transition.animateFloat(
            initialValue = 0f,
            targetValue = (2.0 * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1250, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "scrubberPhase"
        )
        p
    } else {
        0f
    }

    Canvas(
        modifier = modifier
            .then(
                if (enabled) {
                    Modifier.pointerInput(Unit) {
                        awaitEachGesture {
                            val down = awaitFirstDown(requireUnconsumed = false)
                            val w = size.width.toFloat()
                            if (w > 0f) {
                                val frac = (down.position.x / w).coerceIn(0f, 1f)
                                currentOnValueChange(frac)
                            }
                            while (true) {
                                val event = awaitPointerEvent()
                                val change = event.changes.firstOrNull() ?: break
                                if (!change.pressed) break
                                change.consume()
                                val currentW = size.width.toFloat()
                                if (currentW > 0f) {
                                    val frac = (change.position.x / currentW).coerceIn(0f, 1f)
                                    currentOnValueChange(frac)
                                }
                            }
                            currentOnValueChangeFinished()
                        }
                    }
                } else Modifier
            )
    ) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas

        val centerY = h / 2f
        val clampedProgress = progress.coerceIn(0f, 1f)
        val thumbX = w * clampedProgress
        val strokeW = 3.2.dp.toPx()
        val wavelengthPx = 20.dp.toPx()
        val maxAmpPx = 2.7.dp.toPx() * waveAmpFraction

        // Inactive flat track from thumbX to w
        if (thumbX < w - 1.dp.toPx()) {
            drawLine(
                color = if (enabled) inactiveColor else inactiveColor.copy(alpha = 0.35f),
                start = Offset(thumbX.coerceAtLeast(0f), centerY),
                end = Offset(w, centerY),
                strokeWidth = strokeW,
                cap = StrokeCap.Round
            )
        }

        // Active wavy (or flat when paused) track from 0 to thumbX
        if (thumbX > 1.dp.toPx()) {
            if (maxAmpPx < 0.15f) {
                drawLine(
                    color = if (enabled) activeColor else inactiveColor.copy(alpha = 0.5f),
                    start = Offset(0f, centerY),
                    end = Offset(thumbX, centerY),
                    strokeWidth = strokeW,
                    cap = StrokeCap.Round
                )
            } else {
                val wavePath = Path()
                val stepPx = 2.dp.toPx().coerceAtLeast(1.5f)
                var x = 0f
                var first = true
                while (x <= thumbX) {
                    // Taper wave amplitude near the ends so it meets the thumb and start cleanly
                    val distFromStart = (x / 8.dp.toPx()).coerceIn(0f, 1f)
                    val distFromThumb = ((thumbX - x) / 8.dp.toPx()).coerceIn(0f, 1f)
                    val envelope = distFromStart * distFromThumb
                    val angle = (x / wavelengthPx) * (2f * PI.toFloat()) - phase
                    val y = centerY + sin(angle) * maxAmpPx * envelope
                    if (first) {
                        wavePath.moveTo(x, y)
                        first = false
                    } else {
                        wavePath.lineTo(x, y)
                    }
                    x += stepPx
                }
                wavePath.lineTo(thumbX, centerY)
                drawPath(
                    path = wavePath,
                    color = activeColor,
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
            }
        }

        // Luminous radial glow at the scrub point (replaces solid handle)
        if (enabled) {
            val glowCenter = Offset(thumbX.coerceIn(0f, w), centerY)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        activeColor.copy(alpha = 0.55f),
                        activeColor.copy(alpha = 0.22f),
                        Color.Transparent
                    ),
                    center = glowCenter,
                    radius = 11.dp.toPx()
                ),
                radius = 11.dp.toPx(),
                center = glowCenter
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.95f),
                        activeColor.copy(alpha = 0.65f),
                        Color.Transparent
                    ),
                    center = glowCenter,
                    radius = 5.5.dp.toPx()
                ),
                radius = 5.5.dp.toPx(),
                center = glowCenter
            )
        }
    }
}

@Composable
fun CellularSignalBars(
    level: Int,
    modifier: Modifier = Modifier
) {
    val activeLevel = level.coerceIn(0, 4)
    Row(
        modifier = modifier.height(11.dp),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.spacedBy(1.5.dp)
    ) {
        val barHeights = listOf(3.5.dp, 6.dp, 8.5.dp, 11.dp)
        for (i in 0 until 4) {
            val isLit = activeLevel > i || (activeLevel == 0 && i == 0)
            Box(
                modifier = Modifier
                    .width(2.5.dp)
                    .height(barHeights[i])
                    .clip(RoundedCornerShape(0.8.dp))
                    .background(if (isLit) Color.White else Color.White.copy(alpha = 0.25f))
            )
        }
    }
}

@Composable
fun ExpandedRamView(
    ramInfo: RamInfo,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val accentColor = Color(0xFFBF5AF2)
    val iconSize = (32.dp * scale).coerceIn(26.dp, 38.dp)
    val iconGap = (12.dp * scale).coerceIn(8.dp, 16.dp)
    val numberSize = (24f * scale).coerceIn(20f, 28f).sp
    val subtitleSize = (13f * scale).coerceIn(11.5f, 15f).sp

    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        val ramIconTint = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.primary else accentColor
        val ramTextColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.White
        val ramSubColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFFA1A1AA)
        Icon(
            imageVector = Icons.Default.Memory,
            contentDescription = "RAM",
            tint = ramIconTint,
            modifier = Modifier.size(iconSize)
        )

        Spacer(modifier = Modifier.width(iconGap))

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "${ramInfo.usedPercent}%",
                color = ramTextColor,
                fontSize = numberSize,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp,
                maxLines = 1
            )

            Text(
                text = String.format(Locale.US, "%.1f / %.1f GB RAM", ramInfo.usedGb, ramInfo.totalGb),
                color = ramSubColor,
                fontSize = subtitleSize,
                fontWeight = FontWeight.Medium,
                maxLines = 1
            )
        }
    }
}

@Composable
fun ExpandedFpsView(
    fpsInfo: FpsInfo,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val context = LocalContext.current
    val isSmooth = fpsInfo.isSmooth
    val statusColor = if (isSmooth) Color(0xFF30D158) else Color(0xFFFFD60A)

    val iconSize = (32.dp * scale).coerceIn(26.dp, 38.dp)
    val iconGap = (12.dp * scale).coerceIn(8.dp, 16.dp)
    val numberSize = (24f * scale).coerceIn(20f, 28f).sp
    val subtitleSize = (13f * scale).coerceIn(11.5f, 15f).sp
    val circleButtonSize = (46.dp * scale).coerceIn(38.dp, 54.dp)
    val actionIconSize = (22.dp * scale).coerceIn(18.dp, 26.dp)

    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .padding(end = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val fpsIconTint = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.primary else statusColor
            val fpsTextColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.White
            val fpsSubColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFFA1A1AA)
            Icon(
                imageVector = Icons.Default.Speed,
                contentDescription = "FPS",
                tint = fpsIconTint,
                modifier = Modifier.size(iconSize)
            )

            Spacer(modifier = Modifier.width(iconGap))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "${fpsInfo.fps}",
                    color = fpsTextColor,
                    fontSize = numberSize,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp,
                    maxLines = 1
                )

                Text(
                    text = "FPS",
                    color = fpsSubColor,
                    fontSize = subtitleSize,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1
                )
            }
        }

        BouncyFilledTonalButton(
            onClick = {
                runCatching {
                    context.startActivity(Intent(android.provider.Settings.ACTION_DISPLAY_SETTINGS).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    })
                }
                onCollapse()
            },
            modifier = Modifier.size(circleButtonSize),
            shape = if (designLanguage == DesignLanguage.MATERIAL3) M3CookieShape else CircleShape,
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.surfaceContainerHighest else Color(0xFFE5E5EA),
                contentColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.Black
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                contentDescription = "Display Settings",
                tint = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.Black,
                modifier = Modifier.size(actionIconSize)
            )
        }
    }
}

@Composable
fun ExpandedWeatherView(
    weatherInfo: WeatherInfo,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val weatherIcon = when {
        weatherInfo.condition.contains("Sun", ignoreCase = true) || weatherInfo.condition.contains("Clear", ignoreCase = true) -> Icons.Default.WbSunny
        weatherInfo.condition.contains("Rain", ignoreCase = true) || weatherInfo.condition.contains("Drizzle", ignoreCase = true) || weatherInfo.condition.contains("Shower", ignoreCase = true) -> Icons.Default.WaterDrop
        weatherInfo.condition.contains("Snow", ignoreCase = true) -> Icons.Default.AcUnit
        weatherInfo.condition.contains("Thunder", ignoreCase = true) -> Icons.Default.Bolt
        else -> Icons.Default.Cloud
    }
    val iconTint = if (weatherIcon == Icons.Default.WbSunny) Color(0xFFFFD60A) else Color(0xFF64D2FF)

    val iconSize = (32.dp * scale).coerceIn(26.dp, 38.dp)
    val iconGap = (12.dp * scale).coerceIn(8.dp, 16.dp)
    val tempSize = (24f * scale).coerceIn(20f, 28f).sp
    val subtitleSize = (13f * scale).coerceIn(11.5f, 15f).sp
    val circleButtonSize = (46.dp * scale).coerceIn(38.dp, 54.dp)
    val actionIconSize = (22.dp * scale).coerceIn(18.dp, 26.dp)

    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .padding(end = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val weatherIconColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.primary else iconTint
            val weatherTextColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.White
            val weatherSubColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFFA1A1AA)
            Icon(
                imageVector = weatherIcon,
                contentDescription = "Weather",
                tint = weatherIconColor,
                modifier = Modifier.size(iconSize)
            )

            Spacer(modifier = Modifier.width(iconGap))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "${weatherInfo.temperatureC}°C",
                    color = weatherTextColor,
                    fontSize = tempSize,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp,
                    maxLines = 1
                )

                Text(
                    text = "${weatherInfo.cityName.ifBlank { "Local Weather" }} • ${weatherInfo.condition.ifBlank { "Clear" }}",
                    color = weatherSubColor,
                    fontSize = subtitleSize,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.basicMarquee(iterations = Int.MAX_VALUE)
                )
            }
        }

        BouncyFilledTonalButton(
            onClick = {
                IslandStateManager.onRefreshWeather?.invoke()
            },
            modifier = Modifier.size(circleButtonSize),
            shape = if (designLanguage == DesignLanguage.MATERIAL3) M3CookieShape else CircleShape,
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.surfaceContainerHighest else Color(0xFF2C2C2E),
                contentColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color(0xFFF4F4F5)
            )
        ) {
            Icon(
                imageVector = Icons.Rounded.Refresh,
                contentDescription = "Refresh Weather",
                modifier = Modifier.size(actionIconSize)
            )
        }
    }
}

@Composable
fun ExpandedNetworkSpeedView(
    networkSpeedInfo: NetworkSpeedInfo,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val context = LocalContext.current
    val iconSize = (32.dp * scale).coerceIn(26.dp, 38.dp)
    val iconGap = (12.dp * scale).coerceIn(8.dp, 16.dp)
    val speedSize = (22f * scale).coerceIn(18.5f, 26f).sp
    val subtitleSize = (13f * scale).coerceIn(11.5f, 15f).sp
    val circleButtonSize = (46.dp * scale).coerceIn(38.dp, 54.dp)
    val actionIconSize = (22.dp * scale).coerceIn(18.dp, 26.dp)
    val cyanAccent = Color(0xFF64D2FF)

    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .padding(end = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val netIconColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.primary else cyanAccent
            val netSpeedColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.White
            val netSubColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFFA1A1AA)
            Icon(
                imageVector = if (networkSpeedInfo.isWifi) Icons.Default.Wifi else Icons.Default.SignalCellularAlt,
                contentDescription = "Network",
                tint = netIconColor,
                modifier = Modifier.size(iconSize)
            )

            Spacer(modifier = Modifier.width(iconGap))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "↓ ${networkSpeedInfo.downloadSpeedFormatted}",
                    color = netSpeedColor,
                    fontSize = speedSize,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )

                Text(
                    text = "↑ ${networkSpeedInfo.uploadSpeedFormatted} • ${networkSpeedInfo.networkLabel.ifBlank { "Network" }}",
                    color = netSubColor,
                    fontSize = subtitleSize,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        BouncyFilledTonalButton(
            onClick = {
                runCatching {
                    context.startActivity(Intent(android.provider.Settings.ACTION_WIFI_SETTINGS).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    })
                }
                onCollapse()
            },
            modifier = Modifier.size(circleButtonSize),
            shape = if (designLanguage == DesignLanguage.MATERIAL3) M3CookieShape else CircleShape,
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.surfaceContainerHighest else Color(0xFFE5E5EA),
                contentColor = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.Black
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                contentDescription = "Wi-Fi Settings",
                tint = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.onSurface else Color.Black,
                modifier = Modifier.size(actionIconSize)
            )
        }
    }
}


@Composable
private fun BluetoothModePill(
    isLeftCutout: Boolean,
    isRightCutout: Boolean = false,
    bluetoothContentAlpha: Float,
    bluetoothCheckmarkAlpha: Float,
    bluetoothCheckmarkScale: Float,
    teardropEarRadius: Dp,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val btTint = if (designLanguage == DesignLanguage.MATERIAL3) MaterialTheme.colorScheme.primary else Color.White
    if (isLeftCutout || isRightCutout) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = if (isLeftCutout) cutoutGap(38.dp) else 12.dp,
                    end = if (isRightCutout) cutoutGap(38.dp) else 12.dp
                )
                .graphicsLayer { alpha = bluetoothContentAlpha },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp, if (isLeftCutout) Alignment.End else Alignment.Start)
        ) {
            Icon(
                imageVector = Icons.Default.Bluetooth,
                contentDescription = "Bluetooth",
                tint = btTint,
                modifier = Modifier.size(18.dp)
            )
            if (bluetoothCheckmarkAlpha > 0.01f) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Connected",
                    tint = btTint,
                    modifier = Modifier
                        .graphicsLayer {
                            alpha = bluetoothCheckmarkAlpha
                            scaleX = bluetoothCheckmarkScale
                            scaleY = bluetoothCheckmarkScale
                        }
                        .size(18.dp)
                )
            }
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp + teardropEarRadius)
                .graphicsLayer { alpha = bluetoothContentAlpha },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {
                Icon(
                    imageVector = Icons.Default.Bluetooth,
                    contentDescription = "Bluetooth",
                    tint = btTint,
                    modifier = Modifier.size(19.dp)
                )
            }

            Spacer(modifier = Modifier.width(cutoutGap(36.dp)))

            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterEnd
            ) {
                if (bluetoothCheckmarkAlpha > 0.01f) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Connected",
                        tint = btTint,
                        modifier = Modifier
                            .graphicsLayer {
                                alpha = bluetoothCheckmarkAlpha
                                scaleX = bluetoothCheckmarkScale
                                scaleY = bluetoothCheckmarkScale
                            }
                            .size(19.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun RingerModePill(
    displayRingerMode: IslandStateManager.RingerMode,
    isLeftCutout: Boolean,
    isRightCutout: Boolean = false,
    ringerContentAlpha: Float,
    ringerSecondaryAlpha: Float,
    ringerSecondaryScale: Float,
    bellShakeRotation: Float,
    vibrateShakeOffset: Dp,
    teardropEarRadius: Dp,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val isM3 = designLanguage == DesignLanguage.MATERIAL3
    val icon = when (displayRingerMode) {
        IslandStateManager.RingerMode.SILENT -> Icons.Default.NotificationsOff
        IslandStateManager.RingerMode.VIBRATE -> Icons.Default.Vibration
        IslandStateManager.RingerMode.RING -> Icons.Default.Notifications
    }
    val iconTint = if (displayRingerMode == IslandStateManager.RingerMode.SILENT) {
        if (isM3) MaterialTheme.colorScheme.error else Color(0xFFFF3B30)
    } else {
        if (isM3) MaterialTheme.colorScheme.primary else Color.White
    }
    val labelText = when (displayRingerMode) {
        IslandStateManager.RingerMode.SILENT -> "Silent"
        IslandStateManager.RingerMode.VIBRATE -> "Vibrate"
        IslandStateManager.RingerMode.RING -> "Ring"
    }
    val labelColor = if (displayRingerMode == IslandStateManager.RingerMode.SILENT) {
        if (isM3) MaterialTheme.colorScheme.error else Color(0xFFFF3B30)
    } else {
        if (isM3) MaterialTheme.colorScheme.onSurface else Color.White
    }

    if (isLeftCutout || isRightCutout) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = if (isLeftCutout) cutoutGap(38.dp) else 12.dp,
                    end = if (isRightCutout) cutoutGap(38.dp) else 12.dp
                )
                .graphicsLayer { alpha = ringerContentAlpha },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp, if (isLeftCutout) Alignment.End else Alignment.Start)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = displayRingerMode.name,
                tint = iconTint,
                modifier = Modifier
                    .graphicsLayer {
                        if (displayRingerMode == IslandStateManager.RingerMode.RING) {
                            transformOrigin = TransformOrigin(0.5f, 0.0f)
                            rotationZ = bellShakeRotation
                        } else if (displayRingerMode == IslandStateManager.RingerMode.VIBRATE) {
                            transformOrigin = TransformOrigin.Center
                            translationX = vibrateShakeOffset.toPx()
                        } else {
                            transformOrigin = TransformOrigin.Center
                        }
                    }
                    .size(18.dp)
            )
            if (ringerSecondaryAlpha > 0.01f) {
                Text(
                    text = labelText,
                    color = labelColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    modifier = Modifier.graphicsLayer {
                        alpha = ringerSecondaryAlpha
                        scaleX = ringerSecondaryScale
                        scaleY = ringerSecondaryScale
                    }
                )
            }
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp + teardropEarRadius)
                .graphicsLayer { alpha = ringerContentAlpha },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.weight(0.85f),
                contentAlignment = Alignment.CenterStart
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = displayRingerMode.name,
                    tint = iconTint,
                    modifier = Modifier
                        .graphicsLayer {
                            if (displayRingerMode == IslandStateManager.RingerMode.RING) {
                                transformOrigin = TransformOrigin(0.5f, 0.0f)
                                rotationZ = bellShakeRotation
                            } else if (displayRingerMode == IslandStateManager.RingerMode.VIBRATE) {
                                transformOrigin = TransformOrigin.Center
                                translationX = vibrateShakeOffset.toPx()
                            } else {
                                transformOrigin = TransformOrigin.Center
                            }
                        }
                        .size(19.dp)
                )
            }

            Spacer(modifier = Modifier.width(cutoutGap(28.dp)))

            Box(
                modifier = Modifier.weight(1.15f),
                contentAlignment = Alignment.CenterEnd
            ) {
                if (ringerSecondaryAlpha > 0.01f) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.graphicsLayer {
                            alpha = ringerSecondaryAlpha
                            scaleX = ringerSecondaryScale
                            scaleY = ringerSecondaryScale
                        }
                    ) {
                        Text(
                            text = labelText,
                            color = labelColor,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AirplaneModePill(
    displayAirplaneMode: Boolean,
    isLeftCutout: Boolean,
    isRightCutout: Boolean = false,
    airplaneContentAlpha: Float,
    airplaneSecondaryAlpha: Float,
    airplaneSecondaryScale: Float,
    flightProgress: Float,
    teardropEarRadius: Dp,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val isM3 = designLanguage == DesignLanguage.MATERIAL3
    val airplaneColor = if (isM3) MaterialTheme.colorScheme.primary else Color(0xFFFF9500)
    val labelColor = if (isM3) MaterialTheme.colorScheme.onSurface else Color.White
    val labelText = if (displayAirplaneMode) "On" else "Off"
    val p = flightProgress
    val transX = if (displayAirplaneMode) {
        (-42f * (1f - p)).dp
    } else {
        if (isLeftCutout || isRightCutout) (-32f * p).dp else (34f * p).dp
    }
    val transY = if (displayAirplaneMode) {
        ((1f - p) * 6f - kotlin.math.sin(p * Math.PI).toFloat() * 4f).dp
    } else {
        0.dp
    }
    val rotZ = if (displayAirplaneMode) {
        72f + (18f * p)
    } else {
        if (isLeftCutout || isRightCutout) -90f else 90f
    }
    val planeScale = if (displayAirplaneMode) {
        0.7f + (0.3f * p)
    } else {
        (1f - 0.85f * p).coerceAtLeast(0.1f)
    }
    val planeAlpha = if (displayAirplaneMode) {
        p.coerceIn(0f, 1f)
    } else {
        (1f - p).coerceIn(0f, 1f)
    }

    if (isLeftCutout || isRightCutout) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = if (isLeftCutout) cutoutGap(38.dp) else 12.dp,
                    end = if (isRightCutout) cutoutGap(38.dp) else 12.dp
                )
                .graphicsLayer { alpha = airplaneContentAlpha },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp, if (isLeftCutout) Alignment.End else Alignment.Start)
        ) {
            Icon(
                imageVector = Icons.Default.AirplanemodeActive,
                contentDescription = "Airplane Mode",
                tint = airplaneColor,
                modifier = Modifier
                    .graphicsLayer {
                        translationX = transX.toPx()
                        translationY = transY.toPx()
                        rotationZ = rotZ
                        scaleX = planeScale
                        scaleY = planeScale
                        alpha = planeAlpha
                    }
                    .size(18.dp)
            )
            if (airplaneSecondaryAlpha > 0.01f) {
                Text(
                    text = labelText,
                    color = labelColor,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    modifier = Modifier.graphicsLayer {
                        alpha = airplaneSecondaryAlpha
                        scaleX = airplaneSecondaryScale
                        scaleY = airplaneSecondaryScale
                    }
                )
            }
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp + teardropEarRadius)
                .graphicsLayer { alpha = airplaneContentAlpha },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.weight(0.85f),
                contentAlignment = Alignment.CenterStart
            ) {
                Icon(
                    imageVector = Icons.Default.AirplanemodeActive,
                    contentDescription = "Airplane Mode",
                    tint = airplaneColor,
                    modifier = Modifier
                        .graphicsLayer {
                            translationX = transX.toPx()
                            translationY = transY.toPx()
                            rotationZ = rotZ
                            scaleX = planeScale
                            scaleY = planeScale
                            alpha = planeAlpha
                        }
                        .size(19.dp)
                )
            }

            Spacer(modifier = Modifier.width(cutoutGap(28.dp)))

            Box(
                modifier = Modifier.weight(1.15f),
                contentAlignment = Alignment.CenterEnd
            ) {
                if (airplaneSecondaryAlpha > 0.01f) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.graphicsLayer {
                            alpha = airplaneSecondaryAlpha
                            scaleX = airplaneSecondaryScale
                            scaleY = airplaneSecondaryScale
                        }
                    ) {
                        Text(
                            text = labelText,
                            color = labelColor,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GlassEdgeHighlight(
    glassEnabled: Boolean,
    glassOpacity: Int,
    cornerRadius: Dp,
    modifier: Modifier = Modifier
) {
    if (glassEnabled) {
        val alphaMultiplier = (glassOpacity / 100f).coerceIn(0.25f, 1f)
        Box(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = (cornerRadius * 0.45f).coerceAtLeast(6.dp))
                .height(1.2.dp)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.02f),
                            Color.White.copy(alpha = 0.55f),
                            Color.White.copy(alpha = 0.02f)
                        )
                    )
                )
        )
    }
}


@Composable
fun ExpandedAlarmView(
    alarmInfo: IslandStateManager.AlarmInfo?,
    onCollapse: () -> Unit,
    scale: Float = 1.0f,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val iconSize = (30.dp * scale).coerceIn(24.dp, 36.dp)
    val iconGap = (12.dp * scale).coerceIn(8.dp, 16.dp)
    val titleSize = (20f * scale).coerceIn(17f, 24f).sp
    val subtitleSize = (13f * scale).coerceIn(11.5f, 15f).sp
    val circleButtonSize = (44.dp * scale).coerceIn(38.dp, 52.dp)
    val actionIconSize = (20.dp * scale).coerceIn(18.dp, 24.dp)

    val isM3 = designLanguage == DesignLanguage.MATERIAL3
    val iconColor = if (isM3) MaterialTheme.colorScheme.primary else Color(0xFFFF9F0A)
    val textColor = if (isM3) MaterialTheme.colorScheme.onSurface else Color.White
    val subColor = if (isM3) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFFA1A1AA)

    val timeText = alarmInfo?.formattedTime?.ifBlank { "Upcoming Alarm" } ?: "Upcoming Alarm"
    val subText = if (alarmInfo != null && alarmInfo.timeRemainingFormatted.isNotBlank()) {
        "Alarm • ${alarmInfo.timeRemainingFormatted}"
    } else {
        "Next Alarm"
    }

    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .padding(end = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Alarm,
                contentDescription = "Alarm",
                tint = iconColor,
                modifier = Modifier.size(iconSize)
            )

            Spacer(modifier = Modifier.width(iconGap))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = timeText,
                    color = textColor,
                    fontSize = titleSize,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp,
                    maxLines = 1
                )

                Text(
                    text = subText,
                    color = subColor,
                    fontSize = subtitleSize,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        BouncyFilledTonalButton(
            onClick = {
                if (alarmInfo?.showIntent != null) {
                    runCatching {
                        alarmInfo.showIntent.send()
                    }.onFailure {
                        runCatching {
                            val intent = android.content.Intent(android.provider.AlarmClock.ACTION_SHOW_ALARMS).apply {
                                flags = android.content.Intent.FLAG_ACTIVITY_NEW_TASK
                            }
                            context.startActivity(intent)
                        }
                    }
                } else {
                    runCatching {
                        val intent = android.content.Intent(android.provider.AlarmClock.ACTION_SHOW_ALARMS).apply {
                            flags = android.content.Intent.FLAG_ACTIVITY_NEW_TASK
                        }
                        context.startActivity(intent)
                    }
                }
            },
            modifier = Modifier.size(circleButtonSize),
            shape = if (isM3) M3CookieShape else CircleShape,
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = if (isM3) MaterialTheme.colorScheme.surfaceContainerHighest else Color(0xFF2C2C2E),
                contentColor = if (isM3) MaterialTheme.colorScheme.onSurface else Color(0xFFF4F4F5)
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = "Open Alarms",
                modifier = Modifier.size(actionIconSize)
            )
        }
    }
}


@Composable
private fun TaskConfirmationPill(
    confirmation: IslandStateManager.TaskConfirmation?,
    isLeftCutout: Boolean,
    isRightCutout: Boolean = false,
    contentAlpha: Float,
    teardropEarRadius: Dp,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    if (confirmation == null) return
    val isM3 = designLanguage == DesignLanguage.MATERIAL3
    val checkmarkTint = if (isM3) MaterialTheme.colorScheme.primary else Color(0xFF30D158)
    val checkmarkScale = remember { Animatable(0.4f) }
    LaunchedEffect(confirmation.timestamp) {
        checkmarkScale.snapTo(0.4f)
        checkmarkScale.animateTo(
            1f,
            spring(dampingRatio = 0.52f, stiffness = 550f)
        )
    }

    if (isLeftCutout || isRightCutout) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = if (isLeftCutout) cutoutGap(38.dp) else 12.dp,
                    end = if (isRightCutout) cutoutGap(38.dp) else 12.dp
                )
                .graphicsLayer { alpha = contentAlpha },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp, if (isLeftCutout) Alignment.End else Alignment.Start)
        ) {
            Icon(
                imageVector = com.droidbubble.app.tasks.TaskIcons.getIcon(confirmation.iconName),
                contentDescription = confirmation.taskName,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Success",
                tint = checkmarkTint,
                modifier = Modifier
                    .size(18.dp)
                    .graphicsLayer {
                        scaleX = checkmarkScale.value
                        scaleY = checkmarkScale.value
                    }
            )
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp + teardropEarRadius)
                .graphicsLayer { alpha = contentAlpha },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {
                Icon(
                    imageVector = com.droidbubble.app.tasks.TaskIcons.getIcon(confirmation.iconName),
                    contentDescription = confirmation.taskName,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(19.dp)
                )
            }

            Spacer(modifier = Modifier.width(cutoutGap(28.dp)))

            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Success",
                    tint = checkmarkTint,
                    modifier = Modifier
                        .size(19.dp)
                        .graphicsLayer {
                            scaleX = checkmarkScale.value
                            scaleY = checkmarkScale.value
                        }
                )
            }
        }
    }
}

@Composable
private fun ClipboardPill(
    timestamp: Long?,
    isLeftCutout: Boolean,
    isRightCutout: Boolean = false,
    contentAlpha: Float,
    teardropEarRadius: Dp,
    designLanguage: DesignLanguage = DesignLanguage.DROIDBUBBLE
) {
    val isM3 = designLanguage == DesignLanguage.MATERIAL3
    val clipboardTint = if (isM3) MaterialTheme.colorScheme.onSurface else Color.White
    val checkmarkTint = if (isM3) MaterialTheme.colorScheme.primary else Color(0xFF30D158)
    val checkmarkScale = remember { Animatable(0.4f) }
    LaunchedEffect(timestamp) {
        if (timestamp != null) {
            checkmarkScale.snapTo(0.4f)
            checkmarkScale.animateTo(
                1f,
                spring(dampingRatio = 0.52f, stiffness = 550f)
            )
        }
    }

    if (isLeftCutout || isRightCutout) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = if (isLeftCutout) cutoutGap(38.dp) else 12.dp,
                    end = if (isRightCutout) cutoutGap(38.dp) else 12.dp
                )
                .graphicsLayer { alpha = contentAlpha },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp, if (isLeftCutout) Alignment.End else Alignment.Start)
        ) {
            Icon(
                imageVector = Icons.Default.ContentPaste,
                contentDescription = "Clipboard",
                tint = clipboardTint,
                modifier = Modifier.size(18.dp)
            )
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Copied",
                tint = checkmarkTint,
                modifier = Modifier
                    .size(18.dp)
                    .graphicsLayer {
                        scaleX = checkmarkScale.value
                        scaleY = checkmarkScale.value
                    }
            )
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp + teardropEarRadius)
                .graphicsLayer { alpha = contentAlpha },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {
                Icon(
                    imageVector = Icons.Default.ContentPaste,
                    contentDescription = "Clipboard",
                    tint = clipboardTint,
                    modifier = Modifier.size(19.dp)
                )
            }

            Spacer(modifier = Modifier.width(cutoutGap(28.dp)))

            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Copied",
                    tint = checkmarkTint,
                    modifier = Modifier
                        .size(19.dp)
                        .graphicsLayer {
                            scaleX = checkmarkScale.value
                            scaleY = checkmarkScale.value
                        }
                )
            }
        }
    }
}
