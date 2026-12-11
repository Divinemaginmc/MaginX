package me.rerere.rikkahub.ui.components.ui

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Neon glow: colored ambient + spot shadow drawn behind the node (renders on API 28+).
 */
fun Modifier.neonGlow(
    color: Color,
    elevation: Dp = 14.dp,
    shape: Shape = RectangleShape,
): Modifier = shadow(
    elevation = elevation,
    shape = shape,
    clip = false,
    ambientColor = color,
    spotColor = color,
)

/** Pink bloom behind text for glowing titles. */
fun textGlow(color: Color, blurRadius: Float = 18f): Shadow = Shadow(
    color = color,
    blurRadius = blurRadius,
)
