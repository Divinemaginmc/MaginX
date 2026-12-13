package com.maginx.agent.ui.pages.setting

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeFlexibleTopAppBar
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import me.rerere.hugeicons.HugeIcons
import me.rerere.hugeicons.stroke.ArrowRight01
import me.rerere.hugeicons.stroke.AiMagic
import me.rerere.hugeicons.stroke.Alert01
import me.rerere.hugeicons.stroke.Bookshelf01
import me.rerere.hugeicons.stroke.Brain02
import me.rerere.hugeicons.stroke.Clapping01
import me.rerere.hugeicons.stroke.Database02
import me.rerere.hugeicons.stroke.GlobalSearch
import me.rerere.hugeicons.stroke.Image02
import me.rerere.hugeicons.stroke.LookTop
import me.rerere.hugeicons.stroke.McpServer
import me.rerere.hugeicons.stroke.Refresh01
import me.rerere.hugeicons.stroke.Search01
import me.rerere.hugeicons.stroke.Megaphone01
import me.rerere.hugeicons.stroke.Notification01
import me.rerere.hugeicons.stroke.ServerStack01
import me.rerere.hugeicons.stroke.Settings03
import me.rerere.hugeicons.stroke.Sparkles
import me.rerere.hugeicons.stroke.Share04
import me.rerere.hugeicons.stroke.Tiktok
import me.rerere.hugeicons.stroke.WavingHand01
import com.maginx.agent.R
import com.maginx.agent.Screen
import com.maginx.agent.data.datastore.isNotConfigured
import com.maginx.agent.data.files.FilesManager
import com.maginx.agent.ui.components.nav.BackButton
import com.maginx.agent.ui.components.ui.UIAvatar
import com.maginx.agent.ui.components.ui.CardGroup
import com.maginx.agent.ui.components.ui.CardGroupIcon
import com.maginx.agent.ui.components.ui.permission.LocalNetworkPermissionCard
import com.maginx.agent.ui.components.ui.permission.NotificationPermissionCard
import com.maginx.agent.ui.components.ui.permission.rememberLocalNetworkPermissionState
import com.maginx.agent.ui.components.ui.permission.rememberNotificationPermissionState
import com.maginx.agent.ui.context.LocalNavController
import com.maginx.agent.ui.theme.CustomColors
import com.maginx.agent.utils.joinQQGroup
import com.maginx.agent.utils.openUrl
import com.maginx.agent.utils.plus
import com.maginx.agent.utils.writeClipboardText
import com.maginx.ui.icons.DiscordIcon
import com.maginx.ui.icons.TencentQQIcon
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject

@Composable
fun SettingPage(vm: SettingVM = koinViewModel()) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    val navController = LocalNavController.current
    val settings by vm.settings.collectAsStateWithLifecycle()
    val launchCount by vm.launchCount.collectAsStateWithLifecycle()
    val filesManager: FilesManager = koinInject()
    val localNetworkPermission = rememberLocalNetworkPermissionState()
    val notificationPermission = rememberNotificationPermissionState()

    if (!settings.init && launchCount > 100 && (launchCount - settings.sponsorAlertDismissedAt) >= 50) {
        AlertDialog(
            onDismissRequest = {
                vm.updateSettings { it.copy(sponsorAlertDismissedAt = launchCount) }
            },
            icon = { Icon(HugeIcons.WavingHand01, null) },
            title = { Text(stringResource(R.string.setting_page_sponsor_alert_title)) },
            text = { Text(stringResource(R.string.setting_page_sponsor_alert_desc)) },
            confirmButton = {
                Button(onClick = {
                    vm.updateSettings { it.copy(sponsorAlertDismissedAt = launchCount) }
                    navController.navigate(Screen.SettingDonate)
                }) {
                    Text(stringResource(R.string.setting_page_sponsor_alert_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    vm.updateSettings { it.copy(sponsorAlertDismissedAt = launchCount) }
                }) {
                    Text(stringResource(R.string.setting_page_sponsor_alert_dismiss))
                }
            },
        )
    }

    Scaffold(
        topBar = {
            LargeFlexibleTopAppBar(
                title = {
                    Text(text = stringResource(R.string.settings))
                },
                navigationIcon = {
                    BackButton()
                },
                scrollBehavior = scrollBehavior,
                colors = CustomColors.topBarColors
            )
        },
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = CustomColors.topBarColors.containerColor,
        bottomBar = { SettingsSearchBar() },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = innerPadding + PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item("magin-id") {
                com.maginx.agent.maginid.MaginAccountEntry()
            }

            if (settings.isNotConfigured()) {
                item {
                    ProviderConfigWarningCard(
                        onClick = { navController.navigate(Screen.QuickStart) }
                    )
                }
            }

            if (localNetworkPermission?.allRequiredPermissionsGranted == false) {
                item("localNetworkPermission") {
                    LocalNetworkPermissionCard(permissionState = localNetworkPermission)
                }
            }

            if (notificationPermission?.allRequiredPermissionsGranted == false) {
                item("notificationPermission") {
                    NotificationPermissionCard(permissionState = notificationPermission)
                }
            }

            // 顶部账户卡(对齐目标 app: 头像+Account / 切换 / 蓝色支持行)
            item("account") {
                CardGroup {
                    item(
                        onClick = { navController.navigate(Screen.SettingAbout) },
                        leadingContent = {
                            UIAvatar(
                                name = settings.displaySetting.userNickname.ifBlank { stringResource(R.string.user_default_name) },
                                value = settings.displaySetting.userAvatar,
                                onUpdate = {},
                                modifier = Modifier.size(36.dp),
                            )
                        },
                        headlineContent = { Text(stringResource(R.string.setting_account)) },
                        trailingContent = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Text(
                                    text = settings.displaySetting.userNickname.ifBlank { stringResource(R.string.user_default_name) },
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.bodyMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                SettingChevron()
                            }
                        },
                    )
                    item(
                        onClick = { navController.navigate(Screen.Assistant) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.Refresh01) },
                        headlineContent = { Text(stringResource(R.string.setting_account_switch)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.SettingDonate) },
                        leadingContent = {
                            Icon(
                                imageVector = HugeIcons.Sparkles,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp),
                            )
                        },
                        headlineContent = {
                            Text(
                                stringResource(R.string.setting_page_donate),
                                color = MaterialTheme.colorScheme.primary,
                            )
                        },
                        trailingContent = {
                            Icon(
                                imageVector = HugeIcons.ArrowRight01,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp),
                            )
                        },
                    )
                }
            }

            // 自定义卡(对齐目标 app 的 Customize 行)
            item("customize") {
                CardGroup {
                    item(
                        onClick = {
                            navController.navigate(Screen.AssistantDetail(id = settings.assistantId.toString()))
                        },
                        leadingContent = { SettingLeadingIcon(HugeIcons.LookTop) },
                        headlineContent = { Text(stringResource(R.string.setting_customize)) },
                        supportingContent = { Text(stringResource(R.string.setting_page_assistant_desc)) },
                        trailingContent = { SettingChevron() },
                    )
                }
            }

            // 主设置卡: 扁平行(图标 + 标题 + 箭头), 对齐目标 app
            item("main") {
                val context = LocalContext.current
                val shareText = stringResource(R.string.setting_page_share_text)
                val share = stringResource(R.string.setting_page_share)
                val noShareApp = stringResource(R.string.setting_page_no_share_app)
                CardGroup {
                    item(
                        onClick = { navController.navigate(Screen.SettingPreferences) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.Settings03) },
                        headlineContent = { Text(stringResource(R.string.setting_page_preferences)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.SettingPreferencesNotification) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.Notification01) },
                        headlineContent = { Text(stringResource(R.string.setting_page_preferences_notification)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.SettingSpeech) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.Megaphone01) },
                        headlineContent = { Text(stringResource(R.string.setting_page_tts_service)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.SettingModels) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.AiMagic) },
                        headlineContent = { Text(stringResource(R.string.setting_page_default_model)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.SettingProvider) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.Brain02) },
                        headlineContent = { Text(stringResource(R.string.setting_page_providers)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.SettingMedia) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.Image02) },
                        headlineContent = { Text(stringResource(R.string.setting_page_media)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.SettingSearch) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.GlobalSearch) },
                        headlineContent = { Text(stringResource(R.string.setting_page_search_service)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.SettingMcp) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.McpServer) },
                        headlineContent = { Text(stringResource(R.string.setting_page_mcp)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.SettingWeb) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.ServerStack01) },
                        headlineContent = { Text(stringResource(R.string.setting_page_web_server)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.Backup) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.Database02) },
                        headlineContent = { Text(stringResource(R.string.setting_page_data_backup)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.Log) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.Bookshelf01) },
                        headlineContent = { Text(stringResource(R.string.setting_page_request_logs)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = {
                            val intent = Intent(Intent.ACTION_SEND)
                            intent.type = "text/plain"
                            intent.putExtra(Intent.EXTRA_TEXT, shareText)
                            try {
                                context.startActivity(Intent.createChooser(intent, share))
                            } catch (e: ActivityNotFoundException) {
                                Toast.makeText(context, noShareApp, Toast.LENGTH_SHORT).show()
                            }
                        },
                        leadingContent = { SettingLeadingIcon(HugeIcons.Share04) },
                        headlineContent = { Text(stringResource(R.string.setting_page_share)) },
                        trailingContent = { SettingChevron() },
                    )
                    item(
                        onClick = { navController.navigate(Screen.SettingAbout) },
                        leadingContent = { SettingLeadingIcon(HugeIcons.Clapping01) },
                        headlineContent = { Text(stringResource(R.string.setting_page_about)) },
                        trailingContent = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                var showQQGroupSheet by remember { mutableStateOf(false) }
                                IconButton(
                                    onClick = { showQQGroupSheet = true },
                                ) {
                                    Icon(
                                        imageVector = TencentQQIcon,
                                        contentDescription = "QQ",
                                        tint = MaterialTheme.colorScheme.secondary,
                                    )
                                }
                                if (showQQGroupSheet) {
                                    QQGroupBottomSheet(
                                        onDismiss = { showQQGroupSheet = false }
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        context.openUrl("https://discord.gg/9weBqxe5c4")
                                    }
                                ) {
                                    Icon(
                                        imageVector = DiscordIcon,
                                        contentDescription = "Discord",
                                        tint = MaterialTheme.colorScheme.secondary,
                                    )
                                }
                                SettingChevron()
                            }
                        },
                    )
                }
            }
        }
    }
}


@Composable
private fun ProviderConfigWarningCard(onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.errorContainer,
        contentColor = MaterialTheme.colorScheme.onErrorContainer,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(MaterialTheme.colorScheme.error, MaterialShapes.Cookie9Sided.toShape()),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = HugeIcons.Alert01,
                        contentDescription = null,
                        modifier = Modifier.size(28.dp),
                        tint = MaterialTheme.colorScheme.onError,
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = stringResource(R.string.setting_page_config_api_title),
                        style = MaterialTheme.typography.titleMediumEmphasized,
                    )
                    Text(
                        text = stringResource(R.string.setting_page_config_api_desc),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
            Button(
                onClick = onClick,
                modifier = Modifier.align(Alignment.End),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError,
                ),
            ) {
                Text(stringResource(R.string.setting_page_config))
            }
        }
    }
}

private data class QQGroup(
    val name: String,
    val key: String? = null,
    val number: String? = null,
    val icon: ImageVector = TencentQQIcon,
)

private val QQ_GROUPS = listOf(
    QQGroup("MaginX-Agent Group 1", "4POE46u9e_zoy1TkNfWdCvueR9CKFJdk"),
    QQGroup("MaginX-Agent Group 2", "Qsm0whzbPsm1UyNpR683ulLyMZ2Pqrw0"),
    QQGroup("MaginX-Agent Group 3", "Qc9oP-9tXioZeQEvEvI2_owWtBAIx3lS"),
    QQGroup("Douyin Group 1", number = "569655479852", icon = HugeIcons.Tiktok),
)

@Composable
private fun QQGroupBottomSheet(onDismiss: () -> Unit) {
    val context = LocalContext.current
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            QQ_GROUPS.forEach { group ->
                ListItem(
                    onClick = {
                        if (group.number != null) {
                            context.writeClipboardText(group.number)
                            Toast.makeText(context, context.getString(R.string.qq_group_copied), Toast.LENGTH_SHORT).show()
                        } else {
                            context.joinQQGroup(group.key)
                        }
                        onDismiss()
                    },
                    supportingContent = group.number?.let { number ->
                        { Text(number) }
                    },
                    leadingContent = {
                        Icon(
                            imageVector = group.icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    },
                ) {
                    Text(group.name)
                }
            }
        }
    }
}

// 扁平行图标(无圆形底色), 对齐目标 app 的设置行
@Composable
private fun SettingLeadingIcon(icon: ImageVector) {
    Icon(
        imageVector = icon,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.size(20.dp),
    )
}

// 行尾箭头
@Composable
private fun SettingChevron(
    tint: Color = MaterialTheme.colorScheme.onSurfaceVariant,
) {
    Icon(
        imageVector = HugeIcons.ArrowRight01,
        contentDescription = null,
        tint = tint,
        modifier = Modifier.size(18.dp),
    )
}

// 底部 "搜索设置" 胶囊 + 搜索面板(真实搜索, 不是装饰)
@Composable
private fun SettingsSearchBar() {
    var expanded by remember { mutableStateOf(false) }
    Surface(
        onClick = { expanded = true },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                imageVector = HugeIcons.Search01,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = stringResource(R.string.setting_search_settings),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
    if (expanded) {
        SettingsSearchSheet(onDismiss = { expanded = false })
    }
}

private data class SettingSearchEntry(
    val label: String,
    val icon: ImageVector,
    val onClick: () -> Unit,
)

@Composable
private fun SettingsSearchSheet(onDismiss: () -> Unit) {
    val navController = LocalNavController.current
    var query by rememberSaveable { mutableStateOf("") }
    val entries = listOf(
        SettingSearchEntry(stringResource(R.string.setting_page_preferences), HugeIcons.Settings03) { navController.navigate(Screen.SettingPreferences) },
        SettingSearchEntry(stringResource(R.string.setting_page_preferences_notification), HugeIcons.Notification01) { navController.navigate(Screen.SettingPreferencesNotification) },
        SettingSearchEntry(stringResource(R.string.setting_page_tts_service), HugeIcons.Megaphone01) { navController.navigate(Screen.SettingSpeech) },
        SettingSearchEntry(stringResource(R.string.setting_page_default_model), HugeIcons.AiMagic) { navController.navigate(Screen.SettingModels) },
        SettingSearchEntry(stringResource(R.string.setting_page_providers), HugeIcons.Brain02) { navController.navigate(Screen.SettingProvider) },
        SettingSearchEntry(stringResource(R.string.setting_page_media), HugeIcons.Image02) { navController.navigate(Screen.SettingMedia) },
        SettingSearchEntry(stringResource(R.string.setting_page_search_service), HugeIcons.GlobalSearch) { navController.navigate(Screen.SettingSearch) },
        SettingSearchEntry(stringResource(R.string.setting_page_mcp), HugeIcons.McpServer) { navController.navigate(Screen.SettingMcp) },
        SettingSearchEntry(stringResource(R.string.setting_page_web_server), HugeIcons.ServerStack01) { navController.navigate(Screen.SettingWeb) },
        SettingSearchEntry(stringResource(R.string.setting_page_data_backup), HugeIcons.Database02) { navController.navigate(Screen.Backup) },
        SettingSearchEntry(stringResource(R.string.setting_page_request_logs), HugeIcons.Bookshelf01) { navController.navigate(Screen.Log) },
        SettingSearchEntry(stringResource(R.string.setting_page_about), HugeIcons.Clapping01) { navController.navigate(Screen.SettingAbout) },
    )
    val filtered = if (query.isBlank()) entries else entries.filter { it.label.contains(query, ignoreCase = true) }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text(stringResource(R.string.setting_search_settings)) },
                leadingIcon = { Icon(HugeIcons.Search01, null) },
            )
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                items(filtered) { entry ->
                    ListItem(
                        onClick = {
                            entry.onClick()
                            onDismiss()
                        },
                        leadingContent = { SettingLeadingIcon(entry.icon) },
                        trailingContent = { SettingChevron() },
                        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    ) {
                        Text(entry.label)
                    }
                }
            }
        }
    }
}
