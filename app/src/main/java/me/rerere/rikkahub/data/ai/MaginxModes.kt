package me.rerere.rikkahub.data.ai

import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.concurrent.ConcurrentHashMap
import kotlin.uuid.Uuid

/**
 * MaginX 模式：输入框上方的模式条选中某个模式后，把 `assets/maginx/modes/<mode>.md`
 * 作为系统提示词的最前面一段随出站请求发出（只进请求，不写进用户消息，气泡里看不到）。
 *
 * 选中状态按会话记录，默认没有选中，普通对话的系统提示词保持原样；
 * 正文第一次被用到时才从 assets 读，之后驻留内存，界面重组不会重复读文件。
 */
object MaginxModes {
    private const val TAG = "MaginxModes"
    private const val ASSET_DIR = "maginx/modes"

    /** 模式条的顺序，与 assets/maginx/modes/ 下的文件一一对应（video 的文件名是 video-director.md） */
    val all = listOf("story", "companion", "compare", "playground", "code", "godot", "video")

    /** 模式名 -> assets/maginx/modes/ 下的文件名（不含扩展名） */
    private fun assetName(mode: String) = if (mode == "video") "video-director" else mode

    private var selected by mutableStateOf<Map<Uuid, String>>(emptyMap())
    private val textCache = ConcurrentHashMap<String, String>()

    /** 当前会话选中的模式名；null 表示没选中 */
    fun selectedMode(conversationId: Uuid): String? = selected[conversationId]

    /** 点未选中的模式切换过去，点已选中的模式取消选择 */
    fun toggle(conversationId: Uuid, mode: String) {
        selected = if (selected[conversationId] == mode) {
            selected - conversationId
        } else {
            selected + (conversationId to mode)
        }
    }

    /**
     * 出站系统提示词要用的模式正文：没选中返回 null，选中了返回缓存或从 assets 读一次。
     * 读文件失败只记日志并当作没选中，不能把一轮对话卡死。
     */
    suspend fun promptFor(context: Context, conversationId: Uuid): String? {
        val mode = selected[conversationId] ?: return null
        textCache[mode]?.let { return it }
        val text = try {
            withContext(Dispatchers.IO) {
                context.assets.open("$ASSET_DIR/${assetName(mode)}.md").bufferedReader().use { it.readText() }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(TAG, "Load mode prompt failed: $mode", e)
            return null
        }
        textCache[mode] = text
        return text
    }
}
