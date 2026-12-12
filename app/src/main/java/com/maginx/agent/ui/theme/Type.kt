package com.maginx.agent.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.maginx.agent.R

/**
 * AURORA TITANIUM typography system.
 *
 * UI type is **Manrope** (open-licensed variable font, wght 200–800) — a precise, slightly
 * geometric grotesque that reads as engineered and premium rather than default. Code uses
 * **JetBrains Mono**. Every Material type role is re-tuned to the AURORA TITANIUM scale:
 * hero 32–38 · page title 24–28 · section 18–21 · body 16 · supporting 13–14 · code 14–15.
 * Sizes use sp so they respect the user's system font scaling; negative tracking on display and
 * headline sizes gives the editorial, tightly-set headline feel.
 */
val Manrope = FontFamily(
    Font(resId = R.font.manrope)
)

@OptIn(ExperimentalTextApi::class)
val JetbrainsMono = FontFamily(
    Font(
        resId = R.font.jetbrains_mono,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(FontWeight.Normal.weight),
        )
    )
)

/** Code / monospace family (alias used across chat, code blocks and the terminal). */
val CodeFont = JetbrainsMono

val base = Typography()

val Typography = base.copy(
    // Hero (32–38)
    displayLarge = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(700),
        fontSize = 34.sp,
        lineHeight = 40.sp,
        letterSpacing = (-0.5).sp,
    ),
    displayMedium = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(650),
        fontSize = 29.sp,
        lineHeight = 36.sp,
        letterSpacing = (-0.3).sp,
    ),
    displaySmall = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(650),
        fontSize = 26.sp,
        lineHeight = 32.sp,
        letterSpacing = (-0.2).sp,
    ),
    // Page title (24–28)
    headlineLarge = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(650),
        fontSize = 26.sp,
        lineHeight = 32.sp,
        letterSpacing = (-0.2).sp,
    ),
    // Section title (18–21)
    headlineMedium = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(650),
        fontSize = 21.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp,
    ),
    headlineSmall = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(600),
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(650),
        fontSize = 20.sp,
        lineHeight = 26.sp,
        letterSpacing = (-0.1).sp,
    ),
    titleMedium = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(600),
        fontSize = 17.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp,
    ),
    titleSmall = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(600),
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp,
    ),
    // Body (16)
    bodyLarge = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(450),
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.1.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(450),
        fontSize = 15.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.1.sp,
    ),
    // Supporting (13–14)
    bodySmall = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(450),
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.1.sp,
    ),
    labelLarge = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(650),
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(650),
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.1.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight(700),
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.2.sp,
    ),
)

/**
 * Semantic AURORA TITANIUM text styles for the editorial layouts (home, conversation). Thin
 * aliases over the Material roles so screens can express intent rather than raw roles.
 */
val AuroraHero: TextStyle get() = Typography.displayLarge
val AuroraPageTitle: TextStyle get() = Typography.headlineLarge
val AuroraSection: TextStyle get() = Typography.headlineMedium
val AuroraBody: TextStyle get() = Typography.bodyLarge
val AuroraSupporting: TextStyle get() = Typography.bodySmall
val AuroraCode = TextStyle(
    fontFamily = CodeFont,
    fontWeight = FontWeight(450),
    fontSize = 14.sp,
    lineHeight = 20.sp,
    letterSpacing = 0.sp,
)
