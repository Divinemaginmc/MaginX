package me.rerere.rikkahub.data.ai

import android.content.Context
import android.util.Log
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Magin AI 人格：`assets/maginx/personality.md`，对所有会话、所有模式始终生效，
 * 放在出站系统提示词的最前面（模式正文之前）。正文只从 assets 读一次后驻留内存，
 * 界面重组不会重复读文件；读取失败只记日志并当作没有人格，不影响对话。
 */
object MaginxPersonality {
    private const val TAG = "MaginxPersonality"
    private const val ASSET = "maginx/personality.md"

    @Volatile
    private var cached: String? = null

    suspend fun promptFor(context: Context): String? {
        cached?.let { return it }
        val text = try {
            withContext(Dispatchers.IO) {
                context.assets.open(ASSET).bufferedReader().use { it.readText() }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(TAG, "Load personality failed", e)
            return null
        }
        cached = text
        return text
    }
}
