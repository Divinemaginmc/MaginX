package com.maginx.agent.ui.context

import androidx.compose.runtime.compositionLocalOf
import com.maginx.agent.ui.hooks.CustomTtsState

val LocalTTSState = compositionLocalOf<CustomTtsState> { error("Not provided yet") }
