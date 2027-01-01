package com.cryptomg.famsbot.ui.components

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.cryptomg.famsbot.ui.theme.FamsColors
import com.cryptomg.famsbot.ui.theme.FamsRadii
import com.cryptomg.famsbot.ui.theme.LocalGlassPreferences

/**
 * Surface vitrée inspirée du Liquid Glass :
 * - Gradient de profondeur translucide
 * - Reflet spéculaire discret sur le bord supérieur
 * - Bordure lumineuse subtile
 * - Ombre naturelle douce
 * - Mode léger automatique sans flou coûteux sur appareils modestes ou API < 31
 */
@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(FamsRadii.Card),
    accentBorder: Boolean = false,
    elevation: Dp = 8.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val prefs = LocalGlassPreferences.current
    val borderColor = if (accentBorder) FamsColors.GlassBorderAccent else FamsColors.GlassBorder

    val baseBrush = if (prefs.enableRichGlass) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0x28FFFFFF),
                Color(0xB81B1E26),
                Color(0xCC121419)
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                FamsColors.GlassLiteSurface,
                FamsColors.CharcoalElevated
            )
        )
    }

    val specularBorder = Brush.verticalGradient(
        colors = listOf(
            if (accentBorder) FamsColors.OrangeGlow.copy(alpha = 0.65f) else FamsColors.GlassHighlightTop,
            borderColor,
            FamsColors.GlassHighlightBottom
        )
    )

    Box(
        modifier = modifier
            .shadow(
                elevation = if (prefs.enableRichGlass) elevation else 2.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.45f),
                spotColor = if (accentBorder) FamsColors.OrangePrimary.copy(alpha = 0.25f) else Color.Black.copy(alpha = 0.5f)
            )
            .clip(shape)
    ) {
        // Couche de fond floutée uniquement sur Android 12+ si mode riche activé
        Box(
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer {
                    if (prefs.supportsNativeBlur && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        renderEffect = RenderEffect.createBlurEffect(
                            22f,
                            22f,
                            Shader.TileMode.CLAMP
                        ).asComposeRenderEffect()
                    }
                }
                .background(baseBrush)
        )

        // Contenu net au-dessus du verre + bordure lumineuse spéculaire
        Box(
            modifier = Modifier.border(BorderStroke(1.dp, specularBorder), shape),
            content = content
        )
    }
}
