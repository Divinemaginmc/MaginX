package com.maginx.agent.ui.hooks

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.maginx.agent.data.datastore.Settings
import com.maginx.agent.data.datastore.SettingsStore
import com.maginx.agent.ui.theme.CustomTheme
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import org.koin.compose.koinInject

@Composable
fun rememberUserSettingsState(): State<Settings> {
    val store = koinInject<SettingsStore>()
    return store.settingsFlow.collectAsStateWithLifecycle(
        initialValue = Settings.dummy(),
    )
}

/** Only the fields the theme layer reads. */
data class ThemeSettings(
    val dynamicColor: Boolean,
    val themeId: String,
    val customThemes: List<CustomTheme>,
)

/**
 * Theme inputs only, deduplicated.
 *
 * [rememberUserSettingsState] exposes the whole Settings object, so every
 * settings write (launch counters, display toggles, search debounce, …) would
 * re-run MaginxAgentTheme and recompose the entire UI tree. Narrowing the
 * flow to the three fields the theme actually needs keeps unrelated settings
 * writes from touching composition.
 */
@Composable
fun rememberThemeSettings(): State<ThemeSettings> {
    val store = koinInject<SettingsStore>()
    val initial = Settings.dummy()
    return store.settingsFlow
        .map { ThemeSettings(it.dynamicColor, it.themeId, it.customThemes) }
        .distinctUntilChanged()
        .collectAsStateWithLifecycle(
            initialValue = ThemeSettings(initial.dynamicColor, initial.themeId, initial.customThemes),
        )
}
