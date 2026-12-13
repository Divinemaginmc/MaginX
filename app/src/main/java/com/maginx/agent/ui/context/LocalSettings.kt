package com.maginx.agent.ui.context

import androidx.compose.runtime.compositionLocalOf
import com.maginx.agent.data.datastore.Settings

val LocalSettings = compositionLocalOf<Settings> {
    error("No SettingsStore provided")
}
