package me.rerere.rikkahub.data.ai

import android.content.Context
import me.rerere.ai.core.MessageRole
import me.rerere.ai.provider.Model
import me.rerere.ai.provider.ProviderManager
import me.rerere.ai.provider.ProviderSetting
import me.rerere.ai.ui.UIMessage
import me.rerere.rikkahub.R
import me.rerere.rikkahub.data.datastore.Settings
import me.rerere.rikkahub.data.datastore.findModelById
import me.rerere.rikkahub.data.datastore.findProvider
import me.rerere.rikkahub.data.model.Conversation
import me.rerere.rikkahub.data.model.getChatModelOf
import me.rerere.rikkahub.utils.applyPlaceholders
import java.io.IOException
import java.util.Locale
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay

/** 用快速模型生成会话的标题和聊天建议，只负责请求模型，写回会话由调用方处理 */
class ConversationMetaGenerator(
    private val context: Context,
    private val providerManager: ProviderManager,
    private val usageRecorder: UsageRecorder,
) {
    /** 优先用快速模型；网络抖动重试一次，仍失败回退到首条用户消息，自动标题不再弹错误卡 */
    suspend fun generateTitle(settings: Settings, conversation: Conversation): String {
        val model = settings.findModelById(settings.fastModelId)
            ?: settings.getChatModelOf(conversation)
            ?: settings.providers.firstNotNullOfOrNull { provider -> provider.models.firstOrNull() }
            ?: return titleFallback(conversation)
        val provider = model.findProvider(settings.providers)
            ?: return titleFallback(conversation)
        suspend fun attempt(): String {
            var attempt = 0
            while (true) {
                try {
                    return generate(
                        settings,
                        model,
                        provider,
                        conversation,
                        settings.titlePrompt,
                        recentMessages = 4,
                        UsageSource.TITLE,
                    ).trim()
                } catch (e: IOException) {
                    // DNS/超时这类瞬时网络问题重试一次，仍失败交给下面的回退
                    if (++attempt >= 2) throw e
                    delay(700L * attempt)
                }
            }
        }
        val generated = try {
            attempt()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            null
        }
        return generated?.takeIf { it.isNotBlank() } ?: titleFallback(conversation)
    }

    /** 自动标题的兜底：首条用户消息压成一行；拿不到就保留原标题，不覆盖成空白 */
    private fun titleFallback(conversation: Conversation): String {
        val firstUser = conversation.currentMessages
            .firstOrNull { it.role == MessageRole.USER }
            ?.summaryAsText(maxLength = 60)
            ?.replace('\n', ' ')
            ?.trim()
            .orEmpty()
        return firstUser.ifBlank { conversation.title }
    }

    /** 没有任何可用模型时返回 null */
    suspend fun generateSuggestions(settings: Settings, conversation: Conversation): List<String>? {
        val model = settings.findModelById(settings.fastModelId)
            ?: settings.getChatModelOf(conversation)
            ?: settings.providers.firstNotNullOfOrNull { provider -> provider.models.firstOrNull() }
            ?: return null
        val provider = model.findProvider(settings.providers) ?: return null
        return generate(
            settings,
            model,
            provider,
            conversation,
            settings.suggestionPrompt,
            recentMessages = 8,
            UsageSource.SUGGESTION,
        )
            .split("\n")
            .map { it.trim() }
            .filter { it.isNotBlank() }
            .take(10)
    }

    private suspend fun generate(
        settings: Settings,
        model: Model,
        provider: ProviderSetting,
        conversation: Conversation,
        prompt: String,
        recentMessages: Int,
        source: UsageSource,
    ): String {
        val result = usageRecorder.wrap(
            providerManager.getProviderByType(provider),
            UsageTag(source, conversation.assistantId, conversation.id),
        ).generateText(
            providerSetting = provider,
            messages = listOf(
                UIMessage.user(
                    prompt.applyPlaceholders(
                        "locale" to Locale.getDefault().displayName,
                        "content" to conversation.currentMessages
                            .takeLast(recentMessages).joinToString("\n\n") { it.summaryAsText(maxLength = 500) },
                    )
                ),
            ),
            params = backgroundTextGenerationParams(model, conversation.id, settings.fastModelReasoningLevel),
        )
        return result.message.toText()
    }
}
