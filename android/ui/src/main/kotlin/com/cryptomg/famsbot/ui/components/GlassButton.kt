package com.cryptomg.famsbot.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.cryptomg.famsbot.ui.motion.FamsMotion
import com.cryptomg.famsbot.ui.theme.FamsColors
import com.cryptomg.famsbot.ui.theme.FamsRadii

enum class GlassButtonStyle {
    PRIMARY_ORANGE,
    SECONDARY_GLASS,
    DESTRUCTIVE_OUTLINE
}

/**
 * Bouton vitré tactile respectant la cible tactile Android >= 48dp.
 */
@Composable
fun GlassButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: GlassButtonStyle = GlassButtonStyle.PRIMARY_ORANGE,
    icon: ImageVector? = null,
    enabled: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.97f else 1f,
        animationSpec = FamsMotion.interactionSpec(),
        label = "glass_button_scale"
    )

    val shape = RoundedCornerShape(FamsRadii.Control)

    val backgroundBrush = when {
        !enabled -> Brush.horizontalGradient(listOf(Color(0xFF2A2D35), Color(0xFF252830)))
        style == GlassButtonStyle.PRIMARY_ORANGE -> Brush.verticalGradient(
            listOf(FamsColors.OrangeGlow, FamsColors.OrangePrimary)
        )
        style == GlassButtonStyle.SECONDARY_GLASS -> Brush.verticalGradient(
            listOf(Color(0x26FFFFFF), Color(0x12FFFFFF))
        )
        else -> Brush.verticalGradient(
            listOf(Color(0x1AF87171), Color(0x0DF87171))
        )
    }

    val borderBrush = when {
        !enabled -> Brush.verticalGradient(listOf(Color(0x1FFFFFFF), Color(0x0FFFFFFF)))
        style == GlassButtonStyle.PRIMARY_ORANGE -> Brush.verticalGradient(
            listOf(Color(0x88FFFFFF), FamsColors.OrangeDeep)
        )
        style == GlassButtonStyle.SECONDARY_GLASS -> Brush.verticalGradient(
            listOf(FamsColors.GlassHighlightTop, FamsColors.GlassBorder)
        )
        else -> Brush.verticalGradient(
            listOf(FamsColors.StateError.copy(alpha = 0.55f), FamsColors.StateError.copy(alpha = 0.25f))
        )
    }

    val contentColor = when {
        !enabled -> FamsColors.TextMuted
        style == GlassButtonStyle.PRIMARY_ORANGE -> FamsColors.OnOrange
        style == GlassButtonStyle.DESTRUCTIVE_OUTLINE -> FamsColors.StateError
        else -> FamsColors.TextPrimary
    }

    Row(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .defaultMinSize(minHeight = 48.dp)
            .clip(shape)
            .background(backgroundBrush)
            .border(BorderStroke(1.dp, borderBrush), shape)
            .clickable(
                enabled = enabled,
                role = Role.Button,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = contentColor,
            maxLines = 1
        )
    }
}
