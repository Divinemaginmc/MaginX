package com.maginx.agent.ui.theme.presets

import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.maginx.agent.R
import com.maginx.agent.ui.theme.PresetTheme

/**
 * AURORA TITANIUM — the Magin X design system (default theme, id "maginx").
 *
 * A calm, precise identity: near-black blue-tinted surfaces, vivid MaginX-blue accents, and
 * crisp porcelain-white surfaces in light mode. High-contrast accents remain legible and
 * recognizable across the light and dark palettes.
 *
 * The palette is authored directly from the AURORA TITANIUM tokens; the Material 3 role set is
 * derived from them while preserving the surface-elevation ramp (surfaceContainerLowest →
 * surfaceContainerHighest) the rest of the UI depends on.
 */
val MaginXThemePreset by lazy {
    PresetTheme(
        id = "maginx",
        name = {
            Text(stringResource(id = R.string.theme_name_maginx))
        },
        standardLight = lightScheme,
        standardDark = darkScheme,
    )
}

// ----------------------------------------------------------------------------
// AURORA TITANIUM — Dark
// ----------------------------------------------------------------------------
private val primaryDark = Color(0xFF8AB4FF)            // MaginX glacier blue
private val onPrimaryDark = Color(0xFF071A35)
private val primaryContainerDark = Color(0xFF1D3F73)
private val onPrimaryContainerDark = Color(0xFFD7E5FF)
private val secondaryDark = Color(0xFF7DCFFF)           // luminous cyan-blue
private val onSecondaryDark = Color(0xFF062034)
private val secondaryContainerDark = Color(0xFF153B5A)
private val onSecondaryContainerDark = Color(0xFFCBEAFF)
private val tertiaryDark = Color(0xFFB7A7FF)            // MaginX violet glass
private val onTertiaryDark = Color(0xFF1D1642)
private val tertiaryContainerDark = Color(0xFF33285F)
private val onTertiaryContainerDark = Color(0xFFE8E0FF)
private val errorDark = Color(0xFFFFB4AB)
private val onErrorDark = Color(0xFF690005)
private val errorContainerDark = Color(0xFF93000A)
private val onErrorContainerDark = Color(0xFFFFDAD6)
private val backgroundDark = Color(0xFF080B13)
private val onBackgroundDark = Color(0xFFF3F6FF)
private val surfaceDark = Color(0xFF141A28)
private val onSurfaceDark = Color(0xFFF3F6FF)
private val surfaceVariantDark = Color(0xFF20283A)
private val onSurfaceVariantDark = Color(0xFF9CAEBE)
private val outlineDark = Color(0xFF7E97AB)
private val outlineVariantDark = Color(0xFF33455A)
private val scrimDark = Color(0xFF000000)
private val inverseSurfaceDark = Color(0xFFE0E6EB)
private val inverseOnSurfaceDark = Color(0xFF182230)
private val inversePrimaryDark = Color(0xFF17345D)
// Layered midnight elevation ramp: each level is distinct without turning cards gray and flat.
private val surfaceDimDark = Color(0xFF080B13)
private val surfaceBrightDark = Color(0xFF202A40)
private val surfaceContainerLowestDark = Color(0xFF070A11)
private val surfaceContainerLowDark = Color(0xFF101523)
private val surfaceContainerDark = Color(0xFF141A28)
private val surfaceContainerHighDark = Color(0xFF1B2334)
private val surfaceContainerHighestDark = Color(0xFF252F45)

private val darkScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)

// ----------------------------------------------------------------------------
// AURORA TITANIUM — Light (porcelain)
// ----------------------------------------------------------------------------
private val primaryLight = Color(0xFF2457D6)           // MaginX blue
private val onPrimaryLight = Color(0xFFFFFFFF)
private val primaryContainerLight = Color(0xFFDCE7FF)
private val onPrimaryContainerLight = Color(0xFF071A42)
private val secondaryLight = Color(0xFF286795)          // deep glacier blue
private val onSecondaryLight = Color(0xFFFFFFFF)
private val secondaryContainerLight = Color(0xFFD5EBFF)
private val onSecondaryContainerLight = Color(0xFF071E32)
private val tertiaryLight = Color(0xFF6550C8)           // soft violet glass accent
private val onTertiaryLight = Color(0xFFFFFFFF)
private val tertiaryContainerLight = Color(0xFFE9E3FF)
private val onTertiaryContainerLight = Color(0xFF241A55)
private val errorLight = Color(0xFFBA1A1A)
private val onErrorLight = Color(0xFFFFFFFF)
private val errorContainerLight = Color(0xFFFFDAD6)
private val onErrorContainerLight = Color(0xFF410002)
private val backgroundLight = Color(0xFFF6F8FE)
private val onBackgroundLight = Color(0xFF11182A)
private val surfaceLight = Color(0xFFFFFFFF)
private val onSurfaceLight = Color(0xFF11182A)
private val surfaceVariantLight = Color(0xFFE3EAF7)
private val onSurfaceVariantLight = Color(0xFF526474)
private val outlineLight = Color(0xFF7C8E9B)
private val outlineVariantLight = Color(0xFFDFE8EC)     // AURORA TITANIUM border
private val scrimLight = Color(0xFF000000)
private val inverseSurfaceLight = Color(0xFF263241)
private val inverseOnSurfaceLight = Color(0xFFF1F6FA)
private val inversePrimaryLight = Color(0xFF8AB4FF)
// Porcelain-blue elevation ramp adds depth while keeping light screens clean and readable.
private val surfaceDimLight = Color(0xFFD7DFF0)
private val surfaceBrightLight = Color(0xFFFFFFFF)
private val surfaceContainerLowestLight = Color(0xFFFFFFFF)
private val surfaceContainerLowLight = Color(0xFFF2F5FC)
private val surfaceContainerLight = Color(0xFFEDF1FA)
private val surfaceContainerHighLight = Color(0xFFE7ECF7)
private val surfaceContainerHighestLight = Color(0xFFDDE5F3)

private val lightScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)
