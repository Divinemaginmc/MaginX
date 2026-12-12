package com.maginx.agent.ui.theme.presets

import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.maginx.agent.R
import com.maginx.agent.ui.theme.PresetTheme

/**
 * MaginX brand: deep indigo as the primary, cyan as the "energy" accent,
 * lavender-tinted light surfaces and an indigo-tinted near-black dark mode.
 * Source: #4F46E5 (tonal spot). This is the default theme.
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

private val primaryLight = Color(0xFF3F51D6)
private val onPrimaryLight = Color(0xFFFFFFFF)
private val primaryContainerLight = Color(0xFFDEE0FF)
private val onPrimaryContainerLight = Color(0xFF000F5A)
private val secondaryLight = Color(0xFF5D5E71)
private val onSecondaryLight = Color(0xFFFFFFFF)
private val secondaryContainerLight = Color(0xFFE2E1F9)
private val onSecondaryContainerLight = Color(0xFF1A1B2C)
private val tertiaryLight = Color(0xFF006A72)
private val onTertiaryLight = Color(0xFFFFFFFF)
private val tertiaryContainerLight = Color(0xFF9CF6FF)
private val onTertiaryContainerLight = Color(0xFF002026)
private val errorLight = Color(0xFFBA1A1A)
private val onErrorLight = Color(0xFFFFFFFF)
private val errorContainerLight = Color(0xFFFFDAD6)
private val onErrorContainerLight = Color(0xFF410002)
private val backgroundLight = Color(0xFFFCF9FF)
private val onBackgroundLight = Color(0xFF1B1B21)
private val surfaceLight = Color(0xFFFCF9FF)
private val onSurfaceLight = Color(0xFF1B1B21)
private val surfaceVariantLight = Color(0xFFE4E1EC)
private val onSurfaceVariantLight = Color(0xFF47464F)
private val outlineLight = Color(0xFF787680)
private val outlineVariantLight = Color(0xFFC8C5D0)
private val scrimLight = Color(0xFF000000)
private val inverseSurfaceLight = Color(0xFF303036)
private val inverseOnSurfaceLight = Color(0xFFF3F0F7)
private val inversePrimaryLight = Color(0xFFC0CAFF)
private val surfaceDimLight = Color(0xFFDCD9E0)
private val surfaceBrightLight = Color(0xFFFCF9FF)
private val surfaceContainerLowestLight = Color(0xFFFFFFFF)
private val surfaceContainerLowLight = Color(0xFFF6F4FA)
private val surfaceContainerLight = Color(0xFFF1EEF4)
private val surfaceContainerHighLight = Color(0xFFEBE9EF)
private val surfaceContainerHighestLight = Color(0xFFE6E3E9)

private val primaryDark = Color(0xFFC0CAFF)
private val onPrimaryDark = Color(0xFF2B3BAC)
private val primaryContainerDark = Color(0xFF2B3BAC)
private val onPrimaryContainerDark = Color(0xFFDEE0FF)
private val secondaryDark = Color(0xFFC6C5DD)
private val onSecondaryDark = Color(0xFF2F3041)
private val secondaryContainerDark = Color(0xFF454659)
private val onSecondaryContainerDark = Color(0xFFE2E1F9)
private val tertiaryDark = Color(0xFF4CDDE8)
private val onTertiaryDark = Color(0xFF00373D)
private val tertiaryContainerDark = Color(0xFF005058)
private val onTertiaryContainerDark = Color(0xFF9CF6FF)
private val errorDark = Color(0xFFFFB4AB)
private val onErrorDark = Color(0xFF690005)
private val errorContainerDark = Color(0xFF93000A)
private val onErrorContainerDark = Color(0xFFFFDAD6)
private val backgroundDark = Color(0xFF12102A)
private val onBackgroundDark = Color(0xFFE6E1E9)
private val surfaceDark = Color(0xFF12102A)
private val onSurfaceDark = Color(0xFFE6E1E9)
private val surfaceVariantDark = Color(0xFF47464F)
private val onSurfaceVariantDark = Color(0xFFC8C5D0)
private val outlineDark = Color(0xFF928F99)
private val outlineVariantDark = Color(0xFF47464F)
private val scrimDark = Color(0xFF000000)
private val inverseSurfaceDark = Color(0xFFE6E1E9)
private val inverseOnSurfaceDark = Color(0xFF303036)
private val inversePrimaryDark = Color(0xFF3F51D6)
private val surfaceDimDark = Color(0xFF12102A)
private val surfaceBrightDark = Color(0xFF3B393F)
private val surfaceContainerLowestDark = Color(0xFF0D0B1F)
private val surfaceContainerLowDark = Color(0xFF1B1B21)
private val surfaceContainerDark = Color(0xFF1F1E24)
private val surfaceContainerHighDark = Color(0xFF2A292F)
private val surfaceContainerHighestDark = Color(0xFF35343A)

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
