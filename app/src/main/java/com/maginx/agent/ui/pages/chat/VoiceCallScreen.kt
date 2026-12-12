package com.maginx.agent.ui.pages.chat

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import me.rerere.hugeicons.HugeIcons
import me.rerere.hugeicons.stroke.StopCircle
import com.maginx.agent.R
import kotlin.math.PI
import kotlin.math.sin

/**
 * Full-screen "call" presentation for an active voice session.
 *
 * The audio engine (ASR -> LLM -> TTS, full-duplex) lives in [VoiceSessionController] and is owned
 * by the chat view model; this composable is a pure, read-only overlay that takes over the screen
 * while a call is in progress, mirroring the ChatGPT voice-call look: an animated orb whose cadence
 * follows the call phase, a live transcript, and a single end-call control.
 */
@Composable
internal fun VoiceCallScreen(
    state: VoiceSessionState,
    assistantName: String,
    onStop: () -> Unit,
) {
    val isError = state.phase == VoicePhase.Error
    val accent = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary

    BackHandler { onStop() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Header — who we are talking to, with a live call orb.
            Spacer(Modifier.height(48.dp))
            CallOrb(phase = state.phase, accent = accent)
            Spacer(Modifier.height(28.dp))
            Text(
                text = assistantName.ifBlank { stringResource(R.string.chat_page_voice_title) },
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = phaseLabel(state.phase),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Spacer(Modifier.weight(1f))

            // Live transcript / status line.
            val caption = state.transcript.ifBlank {
                when (state.phase) {
                    VoicePhase.Speaking -> ""
                    VoicePhase.Error -> state.error.orEmpty()
                    else -> stringResource(R.string.chat_page_voice_listening)
                }
            }
            if (caption.isNotBlank()) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = caption,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (isError) MaterialTheme.colorScheme.error
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 16.dp),
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            if (isError && !state.error.isNullOrBlank()) {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = state.error,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center,
                )
            }

            Spacer(Modifier.weight(1f))

            // End-call control.
            Text(
                text = stringResource(R.string.chat_page_voice_end),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(10.dp))
            Surface(
                onClick = onStop,
                shape = CircleShape,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(72.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = HugeIcons.StopCircle,
                        contentDescription = stringResource(R.string.chat_page_voice_end),
                        tint = Color.White,
                        modifier = Modifier.size(34.dp),
                    )
                }
            }
            Spacer(Modifier.height(56.dp))
        }
    }
}

@Composable
private fun phaseLabel(phase: VoicePhase): String = when (phase) {
    VoicePhase.Off -> ""
    VoicePhase.Connecting -> stringResource(R.string.chat_page_voice_connecting)
    VoicePhase.Listening -> stringResource(R.string.chat_page_voice_listening)
    VoicePhase.Transcribing -> stringResource(R.string.chat_page_voice_transcribing)
    VoicePhase.Waiting -> stringResource(R.string.chat_page_voice_waiting)
    VoicePhase.Speaking -> stringResource(R.string.chat_page_voice_speaking)
    VoicePhase.Error -> stringResource(R.string.chat_page_voice_paused)
}

/**
 * The central call "orb": a glowing core wrapped in a ring of animated radial bars whose speed and
 * amplitude follow the call phase. Drawn on a single [Canvas] driven by one infinite transition
 * (smooth, GPU-friendly).
 */
@Composable
internal fun CallOrb(phase: VoicePhase, accent: Color, modifier: Modifier = Modifier) {
    // (minAmp, maxAmp, cycleMillis) per phase — listening/speaking are the "alive" states.
    val (minAmp, maxAmp, cycle) = when (phase) {
        VoicePhase.Listening -> Triple(0.22f, 1.00f, 620L)
        VoicePhase.Speaking -> Triple(0.30f, 0.92f, 420L)
        VoicePhase.Connecting -> Triple(0.10f, 0.42f, 1100L)
        VoicePhase.Transcribing -> Triple(0.14f, 0.55f, 900L)
        VoicePhase.Waiting -> Triple(0.10f, 0.40f, 1200L)
        VoicePhase.Off, VoicePhase.Error -> Triple(0.08f, 0.10f, 4000L)
    }

    val bars = 36
    val transition = rememberInfiniteTransition(label = "callOrb")
    val t by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(cycle.toInt()), RepeatMode.Reverse),
        label = "callOrbPhase",
    )

    Canvas(modifier = modifier.size(200.dp)) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val baseRadius = size.width * 0.24f
        val maxLen = size.width * 0.24f

        // Soft breathing glow behind the bars.
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(accent.copy(alpha = 0.45f), accent.copy(alpha = 0f)),
                center = Offset(cx, cy),
                radius = baseRadius * 1.25f,
            ),
            radius = baseRadius * 1.25f,
            center = Offset(cx, cy),
        )

        // Radial bars around the core.
        for (i in 0 until bars) {
            val angle = i.toFloat() / bars * 360f
            val wave = 0.5f + 0.5f * sin(t * 2f * PI.toFloat() + i * 0.6f)
            val amp = minAmp + (maxAmp - minAmp) * wave
            val len = maxLen * amp
            rotate(angle) {
                drawLine(
                    color = accent.copy(alpha = (0.5f + 0.5f * amp).coerceIn(0f, 1f)),
                    start = Offset(cx, cy - baseRadius),
                    end = Offset(cx, cy - baseRadius - len),
                    strokeWidth = size.width * 0.022f,
                    cap = StrokeCap.Round,
                )
            }
        }
    }
}
