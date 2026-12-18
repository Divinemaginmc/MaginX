package com.maginx.agent.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * MAGIN X — AURA design system tokens.
 *
 * Single source of truth for spacing, corner radius, motion durations and the
 * official brand palette. Screens and components should read these instead of
 * inventing their own values. Colors consumed by Material go through the
 * MaginX/MaginX Aura presets; these constants cover branding moments (logo,
 * gradients, special AI states).
 */
object AuraTokens {
    // Spacing scale (4dp base grid)
    val space1 = 4.dp
    val space2 = 8.dp
    val space3 = 12.dp
    val space4 = 16.dp
    val space5 = 20.dp
    val space6 = 24.dp
    val space8 = 32.dp

    // Corner radius
    val radiusSmall = 10.dp
    val radiusMedium = 14.dp
    val radiusLarge = 20.dp
    val radiusXLarge = 26.dp
    val radiusFull = 999.dp

    // Motion (ms) — lightweight by design
    val durationShort = 120
    val durationMedium = 200
    val durationLong = 320

    // Android touch target minimum
    val touchTargetMin = 48.dp
}

object AuraColors {
    // ---- Brand (logo / gradients / special states) ----
    val Violet = Color(0xFF853CFF)
    val ElectricPurple = Color(0xFFA855F7)
    val Magenta = Color(0xFFE83CFF)
    val DeepBlack = Color(0xFF080610)
    val CosmicPurple = Color(0xFF170B2A)
    val Silver = Color(0xFFE8E4F4)

    // ---- Light theme ----
    val LightBackground = Color(0xFFF7F6FB)
    val LightSurface = Color(0xFFFFFFFF)
    val LightSurfaceSecondary = Color(0xFFF0ECF7)
    val LightPrimary = Color(0xFF7650E8)
    val LightDeepPurple = Color(0xFF5130A8)
    val LightAccentPink = Color(0xFFD94D9A)
    val LightSoftAccent = Color(0xFFF8E5F2)
    val LightText = Color(0xFF211B2B)
    val LightTextSecondary = Color(0xFF746C80)
    val LightBorder = Color(0xFFE6DFED)

    // ---- Dark theme ----
    val DarkBackground = Color(0xFF0D0B14)
    val DarkSurface = Color(0xFF171320)
    val DarkSurfaceSecondary = Color(0xFF211B2D)
    val DarkPrimary = Color(0xFFA68AFF)
    val DarkAccentPink = Color(0xFFEC79B7)
    val DarkText = Color(0xFFF5F0FC)
    val DarkTextSecondary = Color(0xFFB8ADC9)
    val DarkBorder = Color(0xFF332B40)
}
