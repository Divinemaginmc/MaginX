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
 * A calm, precise, luxurious identity: near-black blue-tinted "titanium" surfaces with a mint
 * aurora primary and a glacier-blue secondary, on porcelain white in light mode. Dark
 * foregrounds sit on the bright accent controls so the mint/glacier read as luminous, not flat.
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
private val primaryDark = Color(0xFF72E5D0)            // aurora mint
private val onPrimaryDark = Color(0xFF04231D)           // dark foreground on the bright accent
private val primaryContainerDark = Color(0xFF0F4A41)
private val onPrimaryContainerDark = Color(0xFFB9F5E9)
private val secondaryDark = Color(0xFF79AEFF)           // glacier blue
private val onSecondaryDark = Color(0xFF051B33)
private val secondaryContainerDark = Color(0xFF173055)
private val onSecondaryContainerDark = Color(0xFFC9DFFF)
private val tertiaryDark = Color(0xFF8FB3D4)            // brushed titanium
private val onTertiaryDark = Color(0xFF07192B)
private val tertiaryContainerDark = Color(0xFF18344E)
private val onTertiaryContainerDark = Color(0xFFCDE2F7)
private val errorDark = Color(0xFFFFB4AB)
private val onErrorDark = Color(0xFF690005)
private val errorContainerDark = Color(0xFF93000A)
private val onErrorContainerDark = Color(0xFFFFDAD6)
private val backgroundDark = Color(0xFF090D12)
private val onBackgroundDark = Color(0xFFF1F6FA)
private val surfaceDark = Color(0xFF161E28)
private val onSurfaceDark = Color(0xFFF1F6FA)
private val surfaceVariantDark = Color(0xFF1E2A38)
private val onSurfaceVariantDark = Color(0xFF9CAEBE)
private val outlineDark = Color(0xFF7E97AB)
private val outlineVariantDark = Color(0xFF33455A)
private val scrimDark = Color(0xFF000000)
private val inverseSurfaceDark = Color(0xFFE0E6EB)
private val inverseOnSurfaceDark = Color(0xFF182230)
private val inversePrimaryDark = Color(0xFF0F3A33)
// Titanium elevation ramp (from AURORA TITANIUM tokens):
//   bg #090D12 · secondary bg #10161E · surface #161E28 · raised #202B36
private val surfaceDimDark = Color(0xFF090D12)
private val surfaceBrightDark = Color(0xFF202B36)
private val surfaceContainerLowestDark = Color(0xFF060A0F)
private val surfaceContainerLowDark = Color(0xFF10161E)
private val surfaceContainerDark = Color(0xFF161E28)
private val surfaceContainerHighDark = Color(0xFF1B2531)
private val surfaceContainerHighestDark = Color(0xFF202B36)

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
private val primaryLight = Color(0xFF006C62)            // deep aurora teal
private val onPrimaryLight = Color(0xFFFFFFFF)
private val primaryContainerLight = Color(0xFFA6F2E6)
private val onPrimaryContainerLight = Color(0xFF00201C)
private val secondaryLight = Color(0xFF3A6BC0)          // glacier blue (deep)
private val onSecondaryLight = Color(0xFFFFFFFF)
private val secondaryContainerLight = Color(0xFFDCE6FF)
private val onSecondaryContainerLight = Color(0xFF0B1E4A)
private val tertiaryLight = Color(0xFF48627C)           // brushed titanium
private val onTertiaryLight = Color(0xFFFFFFFF)
private val tertiaryContainerLight = Color(0xFFDCE7F1)
private val onTertiaryContainerLight = Color(0xFF0E2438)
private val errorLight = Color(0xFFBA1A1A)
private val onErrorLight = Color(0xFFFFFFFF)
private val errorContainerLight = Color(0xFFFFDAD6)
private val onErrorContainerLight = Color(0xFF410002)
private val backgroundLight = Color(0xFFF8FAFC)
private val onBackgroundLight = Color(0xFF101822)
private val surfaceLight = Color(0xFFFFFFFF)
private val onSurfaceLight = Color(0xFF101822)
private val surfaceVariantLight = Color(0xFFDDE9EF)
private val onSurfaceVariantLight = Color(0xFF526474)
private val outlineLight = Color(0xFF7C8E9B)
private val outlineVariantLight = Color(0xFFDFE8EC)     // AURORA TITANIUM border
private val scrimLight = Color(0xFF000000)
private val inverseSurfaceLight = Color(0xFF263241)
private val inverseOnSurfaceLight = Color(0xFFF1F6FA)
private val inversePrimaryLight = Color(0xFF72E5D0)
// Porcelain elevation ramp: bg #F8FAFC · secondary surface #EFF4F7 · surface #FFFFFF
private val surfaceDimLight = Color(0xFFD9E1E6)
private val surfaceBrightLight = Color(0xFFFFFFFF)
private val surfaceContainerLowestLight = Color(0xFFFFFFFF)
private val surfaceContainerLowLight = Color(0xFFF4F8FA)
private val surfaceContainerLight = Color(0xFFEFF4F7)
private val surfaceContainerHighLight = Color(0xFFE9EFF2)
private val surfaceContainerHighestLight = Color(0xFFE3EAEE)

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
