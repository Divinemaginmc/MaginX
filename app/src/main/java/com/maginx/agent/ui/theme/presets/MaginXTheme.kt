package com.maginx.agent.ui.theme.presets

import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.maginx.agent.R
import com.maginx.agent.ui.theme.PresetTheme

/**
 * MaginX brand preset — AURA design system palette (light + dark).
 * Shares the official AURA colors with MaginX Aura so the identity stays
 * unified regardless of which brand preset is selected.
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

private val primaryLight = Color(0xFF7650E8)
private val onPrimaryLight = Color(0xFFFFFFFF)
private val primaryContainerLight = Color(0xFFE9E1FF)
private val onPrimaryContainerLight = Color(0xFF5130A8)
private val secondaryLight = Color(0xFFD94D9A)
private val onSecondaryLight = Color(0xFFFFFFFF)
private val secondaryContainerLight = Color(0xFFF8E5F2)
private val onSecondaryContainerLight = Color(0xFF7A2E59)
private val tertiaryLight = Color(0xFF5130A8)
private val onTertiaryLight = Color(0xFFFFFFFF)
private val tertiaryContainerLight = Color(0xFFEDE7FA)
private val onTertiaryContainerLight = Color(0xFF3E2382)
private val errorLight = Color(0xFFBA1A1A)
private val onErrorLight = Color(0xFFFFFFFF)
private val errorContainerLight = Color(0xFFFFDAD6)
private val onErrorContainerLight = Color(0xFF410002)
private val backgroundLight = Color(0xFFF7F6FB)
private val onBackgroundLight = Color(0xFF211B2B)
private val surfaceLight = Color(0xFFFFFFFF)
private val onSurfaceLight = Color(0xFF211B2B)
private val surfaceVariantLight = Color(0xFFF0ECF7)
private val onSurfaceVariantLight = Color(0xFF746C80)
private val outlineLight = Color(0xFFE6DFED)
private val outlineVariantLight = Color(0xFFEFEAF5)
private val scrimLight = Color(0xFF000000)
private val inverseSurfaceLight = Color(0xFF3A3448)
private val inverseOnSurfaceLight = Color(0xFFF7F6FB)
private val inversePrimaryLight = Color(0xFFC7B5FF)
private val surfaceDimLight = Color(0xFFDAD6E4)
private val surfaceBrightLight = Color(0xFFFFFFFF)
private val surfaceContainerLowestLight = Color(0xFFFFFFFF)
private val surfaceContainerLowLight = Color(0xFFF4F2FA)
private val surfaceContainerLight = Color(0xFFF0ECF7)
private val surfaceContainerHighLight = Color(0xFFE9E4F2)
private val surfaceContainerHighestLight = Color(0xFFE2DCEC)

private val primaryDark = Color(0xFFA68AFF)
private val onPrimaryDark = Color(0xFF2A1150)
private val primaryContainerDark = Color(0xFF3B2A7A)
private val onPrimaryContainerDark = Color(0xFFD9CBFF)
private val secondaryDark = Color(0xFFEC79B7)
private val onSecondaryDark = Color(0xFF4A1030)
private val secondaryContainerDark = Color(0xFF47203C)
private val onSecondaryContainerDark = Color(0xFFF8D5E9)
private val tertiaryDark = Color(0xFFC0A8FF)
private val onTertiaryDark = Color(0xFF2A1150)
private val tertiaryContainerDark = Color(0xFF3B2A7A)
private val onTertiaryContainerDark = Color(0xFFD9CBFF)
private val errorDark = Color(0xFFFFB4AB)
private val onErrorDark = Color(0xFF690005)
private val errorContainerDark = Color(0xFF93000A)
private val onErrorContainerDark = Color(0xFFFFDAD6)
private val backgroundDark = Color(0xFF0D0B14)
private val onBackgroundDark = Color(0xFFF5F0FC)
private val surfaceDark = Color(0xFF171320)
private val onSurfaceDark = Color(0xFFF5F0FC)
private val surfaceVariantDark = Color(0xFF211B2D)
private val onSurfaceVariantDark = Color(0xFFB8ADC9)
private val outlineDark = Color(0xFF332B40)
private val outlineVariantDark = Color(0xFF2A2437)
private val scrimDark = Color(0xFF000000)
private val inverseSurfaceDark = Color(0xFFE8E4F4)
private val inverseOnSurfaceDark = Color(0xFF171320)
private val inversePrimaryDark = Color(0xFF7650E8)
private val surfaceDimDark = Color(0xFF0D0B14)
private val surfaceBrightDark = Color(0xFF272034)
private val surfaceContainerLowestDark = Color(0xFF120E1A)
private val surfaceContainerLowDark = Color(0xFF171320)
private val surfaceContainerDark = Color(0xFF211B2D)
private val surfaceContainerHighDark = Color(0xFF2A2338)
private val surfaceContainerHighestDark = Color(0xFF332B40)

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
