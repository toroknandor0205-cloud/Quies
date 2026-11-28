package com.quies.app.ui

import android.os.Build
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.outlined.Equalizer
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.quies.app.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.sin

@Composable
fun QuiesApp() {
    val backdrop = rememberLayerBackdrop()
    var isPlaying by remember { mutableStateOf(true) }
    var progress by remember { mutableFloatStateOf(0.32f) }

    LaunchedEffect(isPlaying) {
        while (isPlaying) {
            delay(500)
            progress = (progress + 0.004f).coerceAtMost(1f)
            if (progress >= 1f) {
                isPlaying = false
                progress = 0f
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        MeshGradientBackground(
            modifier = Modifier
                .fillMaxSize()
                .layerBackdrop(backdrop)
        )
        QuiesTopBar(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .align(Alignment.TopCenter)
        )
        SubtleWaveform(
            isPlaying = isPlaying,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(horizontal = 48.dp)
        )
        LiquidGlassDock(
            backdrop = backdrop,
            title = "Midnight Drift",
            artist = "Aurora Vale",
            progress = progress,
            isPlaying = isPlaying,
            onProgressChange = { progress = it },
            onPlayPause = { isPlaying = !isPlaying },
            onPrevious = {
                progress = 0f
                isPlaying = true
            },
            onNext = {
                progress = 0f
                isPlaying = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 20.dp)
        )
    }
}

@Composable
private fun MeshGradientBackground(modifier: Modifier = Modifier) {
    val infinite = rememberInfiniteTransition(label = "mesh")
    val t by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(28000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "meshPhase"
    )
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        drawRect(Color(0xFF07070F))
        val phase = t * 2f * PI.toFloat()
        fun blob(cx: Float, cy: Float, radius: Float, color: Color) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(color, Color.Transparent),
                    center = Offset(cx, cy),
                    radius = radius
                ),
                radius = radius,
                center = Offset(cx, cy)
            )
        }
        blob(
            w * (0.25f + 0.12f * sin(phase)),
            h * (0.30f + 0.08f * sin(phase * 0.7f + 1f)),
            w * 0.55f,
            Color(0xFF1A237E).copy(alpha = 0.55f)
        )
        blob(
            w * (0.75f + 0.10f * sin(phase * 0.9f + 2f)),
            h * (0.55f + 0.10f * sin(phase * 1.1f)),
            w * 0.50f,
            Color(0xFF4A148C).copy(alpha = 0.50f)
        )
        blob(
            w * (0.45f + 0.15f * sin(phase * 0.6f + 0.5f)),
            h * (0.75f + 0.06f * sin(phase * 1.3f + 3f)),
            w * 0.45f,
            Color(0xFF00695C).copy(alpha = 0.45f)
        )
        blob(
            w * (0.60f + 0.08f * sin(phase * 1.2f)),
            h * (0.20f + 0.07f * sin(phase * 0.8f + 2.5f)),
            w * 0.35f,
            Color(0xFF0D47A1).copy(alpha = 0.40f)
        )
    }
}

@Composable
private fun QuiesTopBar(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(R.drawable.ic_quies_logo),
                contentDescription = "Quies",
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = "QUIES",
                color = Color.White.copy(alpha = 0.92f),
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 3.sp
            )
        }
        Icon(
            imageVector = Icons.Outlined.Equalizer,
            contentDescription = "Sound settings",
            tint = Color.White.copy(alpha = 0.85f),
            modifier = Modifier
                .size(24.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { }
        )
    }
}

@Composable
private fun SubtleWaveform(isPlaying: Boolean, modifier: Modifier = Modifier) {
    val infinite = rememberInfiniteTransition(label = "wave")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 2f * PI.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(if (isPlaying) 3200 else 8000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wavePhase"
    )
    Canvas(modifier = modifier.height(80.dp)) {
        val path = Path()
        val midY = size.height / 2f
        val amp = if (isPlaying) size.height * 0.28f else size.height * 0.08f
        for (i in 0..80) {
            val x = size.width * i / 80f
            val y = midY + sin(phase + i * 0.35f) * amp * sin(i * 0.08f + phase * 0.5f)
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(
            path = path,
            color = Color.White.copy(alpha = 0.18f),
            style = Stroke(width = 1.6f, cap = StrokeCap.Round)
        )
    }
}

@Composable
private fun LiquidGlassDock(
    backdrop: com.kyant.backdrop.Backdrop,
    title: String,
    artist: String,
    progress: Float,
    isPlaying: Boolean,
    onProgressChange: (Float) -> Unit,
    onPlayPause: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    val supportsLens = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
    val shape = RoundedCornerShape(32.dp)

    Box(
        modifier = modifier
            .drawBackdrop(
                backdrop = backdrop,
                shape = { shape },
                effects = {
                    vibrancy()
                    blur(if (supportsLens) 12f.dp.toPx() else 18f.dp.toPx())
                    // backdrop 1.0.6: lens(height, amount) only
                    if (supportsLens) {
                        lens(16f.dp.toPx(), 28f.dp.toPx())
                    }
                },
                onDrawSurface = {
                    drawRect(
                        Color(0xFF0C0C14).copy(alpha = if (supportsLens) 0.28f else 0.55f)
                    )
                }
            )
            .clip(shape)
            .padding(horizontal = 22.dp, vertical = 18.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = artist,
                    color = Color.White.copy(alpha = 0.65f),
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Column {
                Slider(
                    value = progress,
                    onValueChange = onProgressChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(20.dp),
                    colors = SliderDefaults.colors(
                        thumbColor = Color.White,
                        activeTrackColor = Color.White.copy(alpha = 0.90f),
                        inactiveTrackColor = Color.White.copy(alpha = 0.22f)
                    )
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = formatTime(progress * 214f),
                        color = Color.White.copy(alpha = 0.55f),
                        fontSize = 11.sp
                    )
                    Text(
                        text = "3:34",
                        color = Color.White.copy(alpha = 0.55f),
                        fontSize = 11.sp
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LiquidPressButton(onClick = onPrevious, modifier = Modifier.size(48.dp)) {
                    Icon(
                        imageVector = Icons.Filled.SkipPrevious,
                        contentDescription = "Previous",
                        tint = Color.White.copy(alpha = 0.90f),
                        modifier = Modifier.size(28.dp)
                    )
                }
                Spacer(Modifier.width(20.dp))
                LiquidPressButton(
                    onClick = onPlayPause,
                    modifier = Modifier.size(64.dp),
                    isPrimary = true
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = if (isPlaying) "Pause" else "Play",
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }
                Spacer(Modifier.width(20.dp))
                LiquidPressButton(onClick = onNext, modifier = Modifier.size(48.dp)) {
                    Icon(
                        imageVector = Icons.Filled.SkipNext,
                        contentDescription = "Next",
                        tint = Color.White.copy(alpha = 0.90f),
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun LiquidPressButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isPrimary: Boolean = false,
    content: @Composable () -> Unit
) {
    val scale = remember { Animatable(1f) }
    val scope = rememberCoroutineScope()

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale.value
                scaleY = scale.value
            }
            .clip(CircleShape)
            .then(
                if (isPrimary) {
                    Modifier.background(Color.White.copy(alpha = 0.12f), CircleShape)
                } else {
                    Modifier
                }
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                scope.launch {
                    scale.animateTo(0.86f, tween(70))
                    scale.animateTo(1f, tween(180))
                }
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

private fun formatTime(seconds: Float): String {
    val total = seconds.toInt().coerceAtLeast(0)
    return "%d:%02d".format(total / 60, total % 60)
}
