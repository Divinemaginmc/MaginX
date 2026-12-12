package com.maginx.agent.ui.context

import androidx.compose.runtime.staticCompositionLocalOf
import com.maginx.ui.toast.ToasterState

val LocalToaster = staticCompositionLocalOf<ToasterState> { error("Not provided") }