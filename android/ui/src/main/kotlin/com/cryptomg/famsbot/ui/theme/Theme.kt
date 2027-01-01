package com.cryptomg.famsbot.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

private val FamsDarkColorScheme = darkColorScheme(
    primary = FamsColors.OrangePrimary,
    onPrimary = FamsColors.OnOrange,
    primaryContainer = FamsColors.OrangeDeep,
    onPrimaryContainer = FamsColors.White,
    secondary = FamsColors.OrangeGlow,
    onSecondary = FamsColors.OnOrange,
    background = FamsColors.CharcoalCanvas,
    onBackground = FamsColors.TextPrimary,
    surface = FamsColors.CharcoalDeep,
    onSurface = FamsColors.TextPrimary,
    surfaceVariant = FamsColors.CharcoalElevated,
    onSurfaceVariant = FamsColors.TextSecondary,
    outline = FamsColors.GlassBorder,
    outlineVariant = FamsColors.GlassBorderAccent,
    error = FamsColors.StateError,
    onError = FamsColors.CharcoalCanvas
)

/**
 * Thème principal Material 3 personnalisé pour FAMS BOT.
 * Applique la palette officielle orange / blanc / noir charbon et la configuration Glassmorphism.
 */
@Composable
fun FamsBotTheme(
    glassPreferences: GlassPreferences = GlassPreferences(),
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalGlassPreferences provides glassPreferences) {
        MaterialTheme(
            colorScheme = FamsDarkColorScheme,
            typography = FamsTypography,
            shapes = FamsShapes,
            content = content
        )
    }
}
