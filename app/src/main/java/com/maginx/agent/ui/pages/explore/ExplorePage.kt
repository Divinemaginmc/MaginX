package com.maginx.agent.ui.pages.explore

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import me.rerere.hugeicons.HugeIcons
import me.rerere.hugeicons.stroke.Codesandbox
import me.rerere.hugeicons.stroke.LanguageCircle
import me.rerere.hugeicons.stroke.McpServer
import me.rerere.hugeicons.stroke.Settings03
import com.maginx.agent.R
import com.maginx.agent.Screen
import com.maginx.agent.ui.components.nav.BackButton
import com.maginx.agent.ui.context.LocalNavController
import com.maginx.agent.ui.theme.CustomColors

@Composable
fun ExplorePage() {
    val nav = LocalNavController.current
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.mx_explore)) },
                navigationIcon = { BackButton() },
                colors = CustomColors.topBarColors,
            )
        },
        containerColor = CustomColors.topBarColors.containerColor,
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = stringResource(R.string.mx_explore_desc),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            ExploreRow(HugeIcons.McpServer, stringResource(R.string.setting_page_mcp), stringResource(R.string.setting_page_mcp_desc)) {
                nav.navigate(Screen.SettingMcp)
            }
            ExploreRow(HugeIcons.Codesandbox, stringResource(R.string.skills_page_title), stringResource(R.string.mx_skills_desc)) {
                nav.navigate(Screen.Skills)
            }
            ExploreRow(HugeIcons.LanguageCircle, stringResource(R.string.chat_page_menu_ai_translator), stringResource(R.string.mx_translator_desc)) {
                nav.navigate(Screen.Translator)
            }
            ExploreRow(HugeIcons.Settings03, stringResource(R.string.extensions_page_title), stringResource(R.string.mx_extensions_desc)) {
                nav.navigate(Screen.Extensions)
            }
        }
    }
}

@Composable
private fun ExploreRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = .55f)),
    ) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            androidx.compose.material3.Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text("›", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
