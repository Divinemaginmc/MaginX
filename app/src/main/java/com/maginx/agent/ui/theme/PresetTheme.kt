package com.maginx.agent.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import com.maginx.agent.ui.theme.presets.AutumnThemePreset
import com.maginx.agent.ui.theme.presets.BlackThemePreset
import com.maginx.agent.ui.theme.presets.ClaudeThemePreset
import com.maginx.agent.ui.theme.presets.MaginXThemePreset
import com.maginx.agent.ui.theme.presets.MaginXNeonThemePreset
import com.maginx.agent.ui.theme.presets.MinimalThemePreset
import com.maginx.agent.ui.theme.presets.OceanThemePreset
import com.maginx.agent.ui.theme.presets.SakuraThemePreset
import com.maginx.agent.ui.theme.presets.SpringThemePreset

data class PresetTheme(
    val id: String,
    val name: @Composable () -> Unit,
    val standardLight: ColorScheme,
    val standardDark: ColorScheme,
) {
    fun getColorScheme(dark: Boolean): ColorScheme {
        return if (dark) standardDark else standardLight
    }
}

val PresetThemes by lazy {
    listOf(
        MaginXThemePreset,
        SakuraThemePreset,
        OceanThemePreset,
        SpringThemePreset,
        AutumnThemePreset,
        BlackThemePreset,
        MinimalThemePreset,
        ClaudeThemePreset,
        MaginXNeonThemePreset,
    )
}

fun findPresetTheme(id: String): PresetTheme {
    return PresetThemes.find { it.id == id } ?: MaginXThemePreset
}

fun findThemeById(id: String, customThemes: List<CustomTheme>): PresetTheme? {
    PresetThemes.find { it.id == id }?.let { return it }
    val custom = customThemes.find { it.id == id } ?: return null
    return PresetTheme(
        id = custom.id,
        name = { androidx.compose.material3.Text(custom.name) },
        standardLight = custom.generateColorScheme(dark = false),
        standardDark = custom.generateColorScheme(dark = true),
    )
}
