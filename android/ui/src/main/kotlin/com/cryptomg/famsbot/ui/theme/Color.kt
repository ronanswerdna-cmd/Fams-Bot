package com.cryptomg.famsbot.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Palette officielle centralisée FAMS BOT — Designed & Developed by CRYPTO MG.
 * Aucune page ne doit définir de palette parallèle.
 */
object FamsColors {
    // Couleurs officielles de marque
    val OrangePrimary = Color(0xFFFF6B1A)
    val OrangeGlow = Color(0xFFFF8F3F)
    val OrangeDeep = Color(0xFFD94F08)
    val OrangeTint = Color(0x29FF6B1A)

    // Arrière-plans noir charbon (neutres froids < 5 % saturation)
    val CharcoalCanvas = Color(0xFF0E0F12)
    val CharcoalDeep = Color(0xFF13151A)
    val CharcoalElevated = Color(0xFF191C22)
    val CharcoalPressed = Color(0xFF21252D)

    // Blanc & gris neutres
    val White = Color(0xFFFFFFFF)
    val TextPrimary = Color(0xFFF4F5F7)
    val TextSecondary = Color(0xFFA0A6B2)
    val TextMuted = Color(0xFF6E7582)
    val OnOrange = Color(0xFF12100E)

    // Surfaces Liquid Glass (couches translucides & reflets)
    val GlassBaseLight = Color(0x16FFFFFF)
    val GlassBaseDark = Color(0xB8181B21)
    val GlassLiteSurface = Color(0xF21A1D24)
    val GlassHighlightTop = Color(0x33FFFFFF)
    val GlassHighlightBottom = Color(0x05FFFFFF)
    val GlassBorder = Color(0x24FFFFFF)
    val GlassBorderAccent = Color(0x66FF8F3F)

    // États sémantiques (toujours accompagnés d'un libellé texte)
    val StateRunning = Color(0xFFFF8F3F)
    val StateSuccess = Color(0xFF34D399)
    val StateWarning = Color(0xFFFBBF24)
    val StateError = Color(0xFFF87171)
    val StateIdle = Color(0xFF9CA3AF)
}
