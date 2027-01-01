package com.cryptomg.famsbot.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Échelle de rayons imbriqués cohérente : r_inner = r_outer - padding.
 */
object FamsRadii {
    val Sheet = 28.dp
    val Card = 22.dp
    val Control = 14.dp
    val Compact = 10.dp
    val Pill = 999.dp
}

val FamsShapes = Shapes(
    extraSmall = RoundedCornerShape(FamsRadii.Compact),
    small = RoundedCornerShape(FamsRadii.Control),
    medium = RoundedCornerShape(FamsRadii.Card),
    large = RoundedCornerShape(FamsRadii.Sheet),
    extraLarge = RoundedCornerShape(FamsRadii.Sheet)
)
