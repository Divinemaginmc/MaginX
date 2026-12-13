package com.maginx.agent.ui.context

import androidx.compose.runtime.compositionLocalOf
import com.maginx.agent.ui.hooks.CustomAsrState

val LocalASRState = compositionLocalOf<CustomAsrState> { error("Not provided yet") }

