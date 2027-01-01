package com.cryptomg.famsbot.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.cryptomg.famsbot.domain.state.SchedulerState
import com.cryptomg.famsbot.ui.theme.FamsColors
import com.cryptomg.famsbot.ui.theme.LocalGlassPreferences

/**
 * Indicateur animé sobre du moteur réel.
 * Aucune animation décorative en veille (IDLE) ou si reduceMotion est actif.
 */
@Composable
fun BotStatusIndicator(
    state: SchedulerState,
    modifier: Modifier = Modifier
) {
    val prefs = LocalGlassPreferences.current
    val isActive = state in setOf(
        SchedulerState.SCANNING,
        SchedulerState.DETECTING,
        SchedulerState.ANALYZING,
        SchedulerState.RUNNING,
        SchedulerState.CAPTURING
    )

    val color = when (state) {
        SchedulerState.COMPLETED -> FamsColors.StateSuccess
        SchedulerState.FAILED -> FamsColors.StateError
        SchedulerState.WAITING_USER, SchedulerState.PAUSED -> FamsColors.StateWarning
        SchedulerState.IDLE -> FamsColors.StateIdle
        else -> FamsColors.OrangeGlow
    }

    val ringProgress = if (isActive && !prefs.reduceMotion) {
        val transition = rememberInfiniteTransition(label = "bot_ring")
        val value by transition.animateFloat(
            initialValue = 0.2f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(1400, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "ring_progress"
        )
        value
    } else {
        0f
    }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Canvas(modifier = Modifier.size(16.dp)) {
            val radius = size.minDimension / 2f
            if (isActive && !prefs.reduceMotion) {
                drawCircle(
                    color = color.copy(alpha = (1f - ringProgress) * 0.55f),
                    radius = radius * (0.55f + ringProgress * 0.45f),
                    style = Stroke(width = 2.dp.toPx())
                )
            }
            drawCircle(
                color = color,
                radius = radius * 0.42f
            )
        }
        Text(
            text = state.labelFr,
            style = MaterialTheme.typography.labelLarge,
            color = color
        )
    }
}
