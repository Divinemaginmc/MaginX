package me.rerere.rikkahub.ui.components.ai

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import me.rerere.rikkahub.data.ai.MaginxModes
import kotlin.uuid.Uuid

/**
 * 输入框上方的模式条：story / companion / compare / playground / code / godot。
 * 横向滚动、默认没有选中的模式，普通对话保持原样；点已选中的 chip 取消选择。
 * 选中的模式只影响出站系统提示词，不改变输入内容。
 */
@Composable
fun MaginxModeBar(
    conversationId: Uuid,
    modifier: Modifier = Modifier,
) {
    val selected = MaginxModes.selectedMode(conversationId)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        MaginxModes.all.forEach { mode ->
            FilterChip(
                selected = mode == selected,
                onClick = { MaginxModes.toggle(conversationId, mode) },
                label = { Text(text = mode, maxLines = 1) },
            )
        }
    }
}
