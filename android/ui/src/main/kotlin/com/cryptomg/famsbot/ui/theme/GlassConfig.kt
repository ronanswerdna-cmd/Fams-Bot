package com.cryptomg.famsbot.ui.theme

import android.os.Build
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf

/**
 * Préférences visuelles de performance et d'accessibilité.
 * - enableRichGlass : active le flou avancé sur API 31+ ; repli léger sur appareils modestes.
 * - reduceMotion : respecte la préférence système Android ou le réglage utilisateur.
 */
@Immutable
data class GlassPreferences(
    val enableRichGlass: Boolean = true,
    val reduceMotion: Boolean = false
) {
    val supportsNativeBlur: Boolean
        get() = enableRichGlass && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
}

val LocalGlassPreferences = compositionLocalOf { GlassPreferences() }
