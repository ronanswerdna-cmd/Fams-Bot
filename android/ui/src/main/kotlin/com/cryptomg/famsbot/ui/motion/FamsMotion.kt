package com.cryptomg.famsbot.ui.motion

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.IntOffset
import com.cryptomg.famsbot.ui.theme.LocalGlassPreferences

/**
 * Courbes d'animation légères et économes en batterie.
 * Respecte automatiquement la préférence de réduction des animations.
 */
object FamsMotion {
    private val EaseOutExpo = CubicBezierEasing(0.16f, 1f, 0.3f, 1f)

    @Composable
    fun <T> interactionSpec(): FiniteAnimationSpec<T> {
        val prefs = LocalGlassPreferences.current
        return if (prefs.reduceMotion) snap() else tween(durationMillis = 180, easing = EaseOutExpo)
    }

    @Composable
    fun cardEntranceSpec(index: Int = 0): FiniteAnimationSpec<Float> {
        val prefs = LocalGlassPreferences.current
        if (prefs.reduceMotion) return snap()
        return tween(
            durationMillis = 240,
            delayMillis = (index.coerceAtMost(4) * 35),
            easing = EaseOutExpo
        )
    }

    @Composable
    fun offsetSpec(): FiniteAnimationSpec<IntOffset> {
        val prefs = LocalGlassPreferences.current
        return if (prefs.reduceMotion) snap() else spring(dampingRatio = 0.85f, stiffness = 420f)
    }
}
