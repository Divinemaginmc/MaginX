package com.maginx.ai.provider.providers.openai

import kotlinx.coroutines.flow.Flow
import com.maginx.ai.provider.ProviderSetting
import com.maginx.ai.provider.TextGenerationResult
import com.maginx.ai.provider.TextGenerationParams
import com.maginx.ai.ui.StreamChunk
import com.maginx.ai.ui.UIMessage

interface OpenAIImpl {
    suspend fun generateText(
        providerSetting: ProviderSetting.OpenAI,
        messages: List<UIMessage>,
        params: TextGenerationParams,
    ): TextGenerationResult

    suspend fun streamText(
        providerSetting: ProviderSetting.OpenAI,
        messages: List<UIMessage>,
        params: TextGenerationParams,
    ): Flow<StreamChunk>
}
