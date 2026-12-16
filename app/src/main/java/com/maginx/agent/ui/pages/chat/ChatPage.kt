package com.maginx.agent.ui.pages.chat

import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.foundation.layout.heightIn
import androidx.compose.ui.text.font.FontWeight
import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenuGroup
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.DropdownMenuPopup
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.adaptive.currentWindowDpSize
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.maginx.ui.components.MaginConfirmDialog
import com.maginx.ui.toast.ToastType
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import com.maginx.ai.provider.Model
import com.maginx.ai.provider.ProviderSetting
import me.rerere.hugeicons.HugeIcons
import me.rerere.hugeicons.stroke.Delete01
import me.rerere.hugeicons.stroke.LeftToRightListBullet
import me.rerere.hugeicons.stroke.Menu03
import me.rerere.hugeicons.stroke.MessageAdd01
import me.rerere.hugeicons.stroke.MoreVertical
import me.rerere.hugeicons.stroke.Share04
import com.maginx.agent.R
import com.maginx.agent.Screen
import com.maginx.agent.data.datastore.ChatScrollMode
import com.maginx.agent.data.datastore.Settings
import com.maginx.agent.data.datastore.findProvider
import com.maginx.agent.data.datastore.getSelectedASRProvider
import com.maginx.agent.data.model.Assistant
import com.maginx.agent.data.model.Conversation
import com.maginx.agent.data.repository.WorkspaceRepository
import com.maginx.agent.service.BackgroundShellStatus
import com.maginx.agent.service.ChatError
import com.maginx.agent.service.SessionActivity
import com.maginx.agent.ui.components.ai.BackgroundTasksSheet
import com.maginx.agent.ui.components.ai.ChatAttachmentPickerActions
import com.maginx.agent.ui.components.ai.ChatInput
import com.maginx.agent.ui.components.ai.ChatTopBarCapsule
import com.maginx.agent.ui.components.ai.FilesPicker
import com.maginx.agent.ui.components.ai.SearchMode
import com.maginx.agent.ui.components.ai.completion.WorkspaceCompletionProvider
import com.maginx.agent.ui.components.ai.rememberChatAttachmentPickerActions
import com.maginx.agent.ui.context.LocalNavController
import com.maginx.agent.ui.context.LocalToaster
import com.maginx.agent.ui.context.Navigator
import com.maginx.agent.ui.hooks.ChatInputState
import com.maginx.agent.ui.hooks.EditStateContent
import com.maginx.agent.ui.hooks.useEditState
import com.maginx.agent.utils.base64Decode
import com.maginx.agent.utils.navigateToChatPage
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf
import kotlin.uuid.Uuid

@Composable
fun ChatPage(id: Uuid, text: String?, files: List<Uri>, nodeId: Uuid? = null) {
    val vm: ChatVM = koinViewModel(
        parameters = {
            parametersOf(id.toString())
        }
    )
    val navController = LocalNavController.current
    val scope = rememberCoroutineScope()

    val setting by vm.settings.collectAsStateWithLifecycle()
    val conversation by vm.conversation.collectAsStateWithLifecycle()
    val loadingJob by vm.conversationJob.collectAsStateWithLifecycle()
    val processingStatus by vm.processingStatus.collectAsStateWithLifecycle()
    val currentChatModel by vm.currentChatModel.collectAsStateWithLifecycle()
    val assistant by vm.assistant.collectAsStateWithLifecycle()
    val errors by vm.errors.collectAsStateWithLifecycle()

    // 新会话发出第一条消息前，跟随抽屉当前选中的文件夹（#2133）
    val drawerVm: ChatDrawerVM = koinViewModel(viewModelStoreOwner = LocalContext.current as ComponentActivity)
    val selectedFolderId by drawerVm.selectedFolderId.collectAsStateWithLifecycle()
    LaunchedEffect(selectedFolderId) {
        vm.updateDraftFolder(selectedFolderId)
    }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val softwareKeyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    // Handle back press when drawer is open
    BackHandler(enabled = drawerState.isOpen) {
        scope.launch {
            drawerState.close()
        }
    }

    // Clear input focus so popup transitions cannot reopen the keyboard.
    LaunchedEffect(drawerState.isOpen) {
        if (drawerState.isOpen) {
            focusManager.clearFocus(force = true)
            softwareKeyboardController?.hide()
        }
    }

    val windowAdaptiveInfo = currentWindowDpSize()
    val isBigScreen =
        windowAdaptiveInfo.width > windowAdaptiveInfo.height && windowAdaptiveInfo.width >= 1100.dp

    // 进入大屏（永久抽屉）模式时重置抽屉状态为关闭，
    // 避免从横屏旋转回竖屏后，模态抽屉残留为打开状态且无法关闭（#1304）
    LaunchedEffect(isBigScreen) {
        if (isBigScreen && drawerState.isOpen) {
            drawerState.close()
        }
    }

    val startVoiceMode = rememberVoiceModeStarter(vm, setting)

    val inputState = vm.inputState

    // 处理传入的 files 和 text 参数，和草稿的先后由 VM 决定
    LaunchedEffect(files, text) {
        vm.applyIncomingContent(files, text?.base64Decode())
    }

    val chatListState = rememberLazyListState()
    LaunchedEffect(nodeId, conversation.messageNodes.size) {
        if (!vm.chatListInitialized && conversation.messageNodes.isNotEmpty()) {
            if (nodeId != null) {
                val index = conversation.messageNodes.indexOfFirst { it.id == nodeId }
                if (index >= 0) {
                    chatListState.scrollToItem(index)
                }
            } else {
                chatListState.requestScrollToItem(conversation.currentMessages.size + 5)
            }
            vm.chatListInitialized = true
        }
    }

    val voiceState by vm.voiceSession.state.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        when {
            isBigScreen -> {
                PermanentNavigationDrawer(
                    drawerContent = {
                        ChatDrawerContent(
                            navController = navController,
                            current = conversation,
                            vm = vm,
                            settings = setting
                        )
                    }
                ) {
                    ChatPageContent(
                        onStartVoiceMode = startVoiceMode,
                        inputState = inputState,
                        loadingJob = loadingJob,
                        processingStatus = processingStatus,
                        setting = setting,
                        conversation = conversation,
                        drawerState = drawerState,
                        navController = navController,
                        vm = vm,
                        chatListState = chatListState,
                        assistant = assistant,
                        currentChatModel = currentChatModel,
                        bigScreen = true,
                        errors = errors,
                        onDismissError = { vm.dismissError(it) },
                        onClearAllErrors = { vm.clearAllErrors() },
                    )
                }
            }

            else -> {
                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        ChatDrawerContent(
                            navController = navController,
                            current = conversation,
                            vm = vm,
                            settings = setting
                        )
                    }
                ) {
                    ChatPageContent(
                        onStartVoiceMode = startVoiceMode,
                        inputState = inputState,
                        loadingJob = loadingJob,
                        processingStatus = processingStatus,
                        setting = setting,
                        conversation = conversation,
                        drawerState = drawerState,
                        navController = navController,
                        vm = vm,
                        chatListState = chatListState,
                        assistant = assistant,
                        currentChatModel = currentChatModel,
                        bigScreen = false,
                        errors = errors,
                        onDismissError = { vm.dismissError(it) },
                        onClearAllErrors = { vm.clearAllErrors() },
                    )
                }
                BackHandler(drawerState.isOpen) {
                    scope.launch { drawerState.close() }
                }
            }
        }
        // Full-screen "call" presentation while the voice session is live. Read-only overlay: the
        // audio engine stays owned by the view model, so this never restarts or cancels the session.
        if (voiceState.isActive) {
            VoiceCallScreen(
                state = voiceState,
                assistantName = assistant.name,
                onStop = { vm.voiceSession.stop() },
            )
        }
    }
}

@Composable
private fun ChatPageContent(
    onStartVoiceMode: () -> Unit,
    inputState: ChatInputState,
    loadingJob: Job?,
    processingStatus: String? = null,
    setting: Settings,
    bigScreen: Boolean,
    conversation: Conversation,
    drawerState: DrawerState,
    navController: Navigator,
    vm: ChatVM,
    chatListState: LazyListState,
    assistant: Assistant,
    currentChatModel: Model?,
    errors: List<ChatError>,
    onDismissError: (Uuid) -> Unit,
    onClearAllErrors: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val toaster = LocalToaster.current
    val workspaceRepository: WorkspaceRepository = koinInject()
    val sessionActivity by vm.sessionActivity.collectAsStateWithLifecycle()
    val showWelcome by vm.showWelcome.collectAsStateWithLifecycle()
    val recentConversations by vm.recentConversations.collectAsStateWithLifecycle()
    val selectModelFirst = stringResource(R.string.chat_select_model_first)

    var previewMode by rememberSaveable { mutableStateOf(false) }
    val selectionState = rememberChatSelectionState()
    var showDeleteConfirm by remember { mutableStateOf(false) }
    val hazeState = rememberHazeState()
    var showFilesSheet by remember { mutableStateOf(false) }
    val attachmentPickerActions = rememberChatAttachmentPickerActions(
        inputState = inputState,
        setting = setting,
        onAttachmentAdded = { showFilesSheet = false },
    )
    val allowAudioVideoAttachments =
        currentChatModel?.findProvider(setting.providers) is ProviderSetting.Google

    val completionProviders = remember(assistant.workspaceId, conversation.workspaceCwd, workspaceRepository) {
        assistant.workspaceId?.let { workspaceId ->
            listOf(
                WorkspaceCompletionProvider(
                    workspaceId = workspaceId.toString(),
                    repository = workspaceRepository,
                    currentCwd = conversation.workspaceCwd,
                )
            )
        }.orEmpty()
    }

    // 列表滚到标题栏下面时才显示胶囊背景，空页面或在顶部时按钮直接浮在背景上
    // 概览页有自己的列表，切过去后跟着它判断
    val previewListState = rememberLazyListState()
    val chatScrollAnchor = remember(setting.displaySetting.chatScrollMode) {
        ChatScrollAnchorState(followReply = setting.displaySetting.chatScrollMode == ChatScrollMode.FOLLOW_REPLY)
    }
    val listScrolledUnderTopBar by remember(chatListState, previewListState) {
        derivedStateOf {
            if (previewMode) previewListState.canScrollBackward else chatListState.canScrollBackward
        }
    }

    TTSAutoPlay(vm = vm, setting = setting, conversation = conversation)

    BackHandler(previewMode) {
        previewMode = false
    }

    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxSize()
    ) {
        AssistantBackground(setting = setting, modifier = Modifier.hazeSource(hazeState))
        Scaffold(
            topBar = {
                TopBar(
                    settings = setting,
                    assistant = assistant,
                    chatModel = currentChatModel,
                    conversation = conversation,
                    bigScreen = bigScreen,
                    drawerState = drawerState,
                    hazeState = hazeState,
                    showCapsuleBackground = listScrolledUnderTopBar,
                    onNewChat = {
                        navigateToChatPage(navController)
                    },
                    onShowOverview = {
                        selectionState.selecting = false
                        previewMode = true
                    },
                    onExport = {
                        // 跟消息上的分享一样进入多选，默认全选，用户可以再挑
                        previewMode = false
                        selectionState.start(conversation.messageNodes.map { it.id })
                    },
                    onDelete = {
                        showDeleteConfirm = true
                    },
                    onUpdateTitle = {
                        vm.updateTitle(it)
                    }
                )
            },
            bottomBar = {
                val messageQueue by vm.messageQueue.collectAsStateWithLifecycle()
                val voiceState by vm.voiceSession.state.collectAsStateWithLifecycle()
                val backgroundTasks by vm.backgroundTasks.collectAsStateWithLifecycle()
                var showBackgroundTasks by remember { mutableStateOf(false) }
                if (showBackgroundTasks) {
                    BackgroundTasksSheet(
                        tasks = backgroundTasks,
                        onStop = vm::stopBackgroundTask,
                        onDismiss = { showBackgroundTasks = false },
                    )
                }
                ChatInput(
                    onStartVoiceMode = onStartVoiceMode,
                    voiceState = voiceState,
                    onStopVoiceMode = vm.voiceSession::stop,
                    onSetupVoice = { navController.navigate(Screen.SettingSpeech) },
                    state = inputState,
                    messageQueue = messageQueue,
                    onRemoveQueuedMessage = vm::removeQueuedMessage,
                    onBeginEditQueuedMessage = vm::beginEditQueuedMessage,
                    onFinishEditQueuedMessage = vm::finishEditQueuedMessage,
                    onResumeMessageQueue = vm::resumeMessageQueue,
                    runningBackgroundTasks = backgroundTasks.count { it.status == BackgroundShellStatus.RUNNING },
                    onShowBackgroundTasks = { showBackgroundTasks = true },
                    loading = loadingJob != null,
                    settings = setting,
                    assistant = assistant,
                    chatModel = currentChatModel,
                    hazeState = hazeState,
                    completionProviders = completionProviders,
                    onCancelClick = {
                        vm.stopGeneration()
                    },
                    onSendClick = {
                        if (currentChatModel == null) {
                            toaster.show(selectModelFirst, type = ToastType.Error)
                            return@ChatInput
                        }
                        if (inputState.isEditing()) {
                            vm.handleMessageEdit(
                                parts = inputState.getContents(),
                                messageId = inputState.editingMessage!!,
                            )
                        } else {
                            chatScrollAnchor.anchorNextUserMessage(conversation.messageNodes)
                            vm.handleMessageSend(inputState.getContents())
                        }
                        inputState.clearInput()
                    },
                    onLongSendClick = {
                        if (inputState.isEditing()) {
                            vm.handleMessageEdit(
                                parts = inputState.getContents(),
                                messageId = inputState.editingMessage!!,
                            )
                        } else {
                            chatScrollAnchor.anchorNextUserMessage(conversation.messageNodes)
                            vm.handleMessageSend(content = inputState.getContents(), answer = false)
                        }
                        inputState.clearInput()
                    },
                    onUpdateChatModel = vm::setChatModel,
                    onUpdateAssistant = vm::updateAssistant,
                    onMoreClick = {
                        showFilesSheet = true
                    },
                )
            },
            containerColor = Color.Transparent,
        ) { innerPadding ->
            if (showWelcome) {
                AuroraHome(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    assistantName = assistant.name.ifBlank { stringResource(R.string.assistant_page_default_assistant) },
                    hasModel = currentChatModel != null,
                    recentConversations = recentConversations,
                    onConnectModel = { navController.navigate(Screen.SettingProvider) },
                    onQuickAction = { starter -> inputState.setMessageText(starter) },
                    onOpenConversation = { conv -> navigateToChatPage(navController, chatId = conv.id) },
                )
            } else {
                ChatList(
                innerPadding = innerPadding,
                conversation = conversation,
                state = chatListState,
                previewListState = previewListState,
                selectionState = selectionState,
                scrollAnchor = chatScrollAnchor,
                loading = loadingJob != null,
                compressing = sessionActivity == SessionActivity.Compressing,
                processingStatus = processingStatus,
                previewMode = previewMode,
                onPreviewModeChange = { previewMode = it },
                settings = setting,
                hazeState = hazeState,
                errors = errors,
                onDismissError = onDismissError,
                onClearAllErrors = onClearAllErrors,
                onRegenerate = {
                    chatScrollAnchor.anchorTurnOf(conversation.messageNodes, it.id)
                    vm.regenerateAtMessage(it)
                },
                onEdit = {
                    inputState.editingMessage = it.id
                    inputState.setContents(it.parts)
                },
                onForkMessage = {
                    scope.launch {
                        val fork = vm.forkMessage(message = it)
                        navigateToChatPage(navController, chatId = fork.id)
                    }
                },
                onDelete = {
                    if (loadingJob != null) {
                        vm.showDeleteBlockedWhileGeneratingError()
                    } else {
                        vm.deleteMessage(it)
                    }
                },
                onUpdateMessage = { newNode ->
                    vm.selectMessageNode(newNode.id, newNode.selectIndex)
                },
                onClickSuggestion = { suggestion ->
                    inputState.exitEditing()
                    inputState.setMessageText(suggestion)
                },
                onTranslate = { message, locale ->
                    vm.translateMessage(message, locale)
                },
                onClearTranslation = { message ->
                    vm.clearTranslationField(message.id)
                },
                onJumpToMessage = { index ->
                    previewMode = false
                    scope.launch {
                        chatListState.requestScrollToItem(index)
                    }
                },
                onToolApproval = { toolCallId, approved, reason ->
                    vm.handleToolApproval(toolCallId, approved, reason)
                },
                onToolAnswer = { toolCallId, answer ->
                    vm.handleToolAnswer(toolCallId, answer)
                },
                onToggleFavorite = { node ->
                    vm.toggleMessageFavorite(node)
                },
                onConversationSystemPromptChange = { newPrompt ->
                    vm.updateConversationSystemPrompt(newPrompt)
                },
                )
            }
        }

        MaginConfirmDialog(
            show = showDeleteConfirm,
            title = stringResource(R.string.confirm_delete),
            confirmText = stringResource(R.string.delete),
            dismissText = stringResource(R.string.cancel),
            onConfirm = {
                showDeleteConfirm = false
                scope.launch {
                    vm.deleteConversation(conversation).join()
                    navigateToChatPage(navController)
                }
            },
            onDismiss = { showDeleteConfirm = false },
            text = { Text(stringResource(R.string.chat_page_delete_conversation_confirm)) },
        )

        if (showFilesSheet) {
            ChatFilesPickerSheet(
                inputState = inputState,
                setting = setting,
                conversation = conversation,
                assistant = assistant,
                chatModel = currentChatModel,
                vm = vm,
                attachmentPickerActions = attachmentPickerActions,
                onStartVoiceMode = onStartVoiceMode,
                onDismiss = { showFilesSheet = false },
            )
        }
    }
}

/**
 * Phase B · AURORA X 首页空状态(替代旧的居中 WelcomeCard)。
 * 左对齐的编辑式布局:漂浮的 AURORA X 标识 + "What's on your mind?" 标题 +
 * 真实快捷操作(填充输入框)+ 真实最近会话,覆盖无模型 / 首次 / 有草稿 / 离线等状态。
 */
@Composable
private fun AuroraHome(
    modifier: Modifier = Modifier,
    assistantName: String,
    hasModel: Boolean,
    recentConversations: List<Conversation>,
    onConnectModel: () -> Unit,
    onQuickAction: (String) -> Unit,
    onOpenConversation: (Conversation) -> Unit,
) {
    val isOffline = !rememberNetworkOnline()
    // Keep the first-run composition centered and welcoming even after a model is configured.
    val intro = recentConversations.isEmpty()
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp),
        verticalArrangement = if (intro) Arrangement.Center else Arrangement.Top,
        horizontalAlignment = if (intro) Alignment.CenterHorizontally else Alignment.Start,
    ) {
        if (isOffline) {
            AuroraOfflineBanner()
            Spacer(Modifier.height(16.dp))
        }
        AuroraHomeHero(Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.home_title),
            style = MaterialTheme.typography.headlineMedium,
            textAlign = if (intro) TextAlign.Center else TextAlign.Start,
            fontWeight = FontWeight.Bold,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = if (hasModel) {
                stringResource(R.string.home_subtitle, assistantName)
            } else {
                stringResource(R.string.home_connect_model_hint)
            },
            textAlign = if (intro) TextAlign.Center else TextAlign.Start,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(20.dp))
        if (hasModel) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                AuroraQuickAction(
                    icon = "✍️",
                    label = stringResource(R.string.home_qa_write),
                    starter = stringResource(R.string.home_starter_write),
                    onClick = onQuickAction,
                    modifier = Modifier.weight(1f),
                )
                AuroraQuickAction(
                    icon = "💡",
                    label = stringResource(R.string.home_qa_create),
                    starter = stringResource(R.string.home_starter_create),
                    onClick = onQuickAction,
                    modifier = Modifier.weight(1f),
                )
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                AuroraQuickAction(
                    icon = "⌘",
                    label = stringResource(R.string.home_qa_code),
                    starter = stringResource(R.string.home_starter_code),
                    onClick = onQuickAction,
                    modifier = Modifier.weight(1f),
                )
                AuroraQuickAction(
                    icon = "✦",
                    label = stringResource(R.string.home_qa_explore),
                    starter = stringResource(R.string.home_starter_explore),
                    onClick = onQuickAction,
                    modifier = Modifier.weight(1f),
                )
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
            ) {
                TextButton(onClick = onConnectModel) {
                    Text(
                        text = stringResource(R.string.home_connect_model),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        val recent = recentConversations.take(3)
        if (recent.isNotEmpty()) {
            Spacer(Modifier.height(24.dp))
            Text(
                text = stringResource(R.string.home_recent),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(4.dp))
            recent.forEach { conv ->
                AuroraRecentRow(conversation = conv) { onOpenConversation(conv) }
            }
        } else if (hasModel) {
            Spacer(Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.home_empty_hint),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
            )
        }
    }
}

@Composable
private fun AuroraHomeHero(modifier: Modifier = Modifier) {
    val blue = MaterialTheme.colorScheme.primary
    val violet = Color(0xFF8B73FF)
    val cyan = Color(0xFF62D9FF)
    Box(
        modifier = modifier.height(164.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.fillMaxSize()) {
            // Quiet flowing strands add atmosphere without competing with the welcome copy.
            repeat(3) { index ->
                val offsetY = index * 5.dp.toPx()
                val wave = Path().apply {
                    moveTo(-size.width * 0.05f, size.height * 0.66f + offsetY)
                    cubicTo(
                        size.width * 0.20f, size.height * 0.34f + offsetY,
                        size.width * 0.35f, size.height * 0.82f + offsetY,
                        size.width * 0.54f, size.height * 0.60f + offsetY,
                    )
                    cubicTo(
                        size.width * 0.73f, size.height * 0.38f + offsetY,
                        size.width * 0.88f, size.height * 0.44f + offsetY,
                        size.width * 1.05f, size.height * 0.68f + offsetY,
                    )
                }
                drawPath(wave, blue.copy(alpha = 0.10f - index * 0.02f), style = Stroke(1.dp.toPx()))
            }
            drawCircle(blue.copy(alpha = 0.65f), radius = 2.dp.toPx(), center = Offset(size.width * 0.16f, size.height * 0.42f))
            drawCircle(cyan.copy(alpha = 0.55f), radius = 1.5.dp.toPx(), center = Offset(size.width * 0.83f, size.height * 0.38f))
        }

        Box(
            modifier = Modifier
                .size(140.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(blue.copy(alpha = 0.20f), violet.copy(alpha = 0.09f), Color.Transparent),
                    ),
                    CircleShape,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Canvas(Modifier.size(108.dp)) {
                val center = Offset(size.width / 2f, size.height / 2f)
                val radius = size.minDimension * 0.42f
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFF253C7D), Color(0xFF101A3B), Color(0xFF080D1E)),
                        center = Offset(size.width * 0.34f, size.height * 0.28f),
                        radius = size.minDimension * 0.78f,
                    ),
                    radius = radius,
                    center = center,
                )
                drawCircle(
                    brush = Brush.linearGradient(listOf(cyan.copy(alpha = 0.9f), blue.copy(alpha = 0.78f), violet.copy(alpha = 0.9f))),
                    radius = radius,
                    center = center,
                    style = Stroke(width = 2.dp.toPx()),
                )
                val reach = radius * 0.47f
                val startA = Offset(center.x - reach, center.y - reach)
                val endA = Offset(center.x + reach, center.y + reach)
                val startB = Offset(center.x + reach, center.y - reach)
                val endB = Offset(center.x - reach, center.y + reach)
                val width = size.minDimension * 0.105f
                drawLine(blue.copy(alpha = 0.24f), startA, endA, strokeWidth = width * 2.1f, cap = StrokeCap.Round)
                drawLine(violet.copy(alpha = 0.22f), startB, endB, strokeWidth = width * 2.1f, cap = StrokeCap.Round)
                drawLine(Brush.linearGradient(listOf(Color.White, cyan, blue), startA, endA), startA, endA, strokeWidth = width, cap = StrokeCap.Round)
                drawLine(Brush.linearGradient(listOf(violet, Color(0xFF87B6FF), Color.White), startB, endB), startB, endB, strokeWidth = width, cap = StrokeCap.Round)
                drawCircle(Color.White.copy(alpha = 0.70f), radius = 2.dp.toPx(), center = Offset(size.width * 0.36f, size.height * 0.28f))
            }
        }
    }
}

@Composable
private fun AuroraQuickAction(
    icon: String,
    label: String,
    starter: String,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val accent = MaterialTheme.colorScheme.primary
    Surface(
        onClick = { onClick(starter) },
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.64f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.28f)),
    ) {
        Box {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.075f),
                                accent.copy(alpha = 0.055f),
                                MaterialTheme.colorScheme.surface.copy(alpha = 0.06f),
                            ),
                        ),
                    ),
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 54.dp)
                    .padding(horizontal = 15.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = icon, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.width(9.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun AuroraRecentRow(
    conversation: Conversation,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = Color.Transparent,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(R.drawable.ic_aurex_diamond),
                contentDescription = null,
                modifier = Modifier.size(14.dp),
            )
            Spacer(Modifier.width(12.dp))
            Text(
                text = conversation.title.ifBlank { stringResource(R.string.chat_page_new_chat) },
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun AuroraOfflineBanner() {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.home_offline),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

/** 实时网络状态(ConnectivityManager 回调驱动;无网络时首页显示离线提示)。 */
@Composable
private fun rememberNetworkOnline(): Boolean {
    val context = LocalContext.current
    val online = remember { mutableStateOf(true) }
    DisposableEffect(context) {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
        var callback: ConnectivityManager.NetworkCallback? = null
        if (cm != null) {
            val conn = cm
            callback = object : ConnectivityManager.NetworkCallback() {
                override fun onAvailable(network: Network) = setNetworkOnline(conn, online)
                override fun onLost(network: Network) = setNetworkOnline(conn, online)
                override fun onCapabilitiesChanged(network: Network, nc: NetworkCapabilities) = setNetworkOnline(conn, online)
            }
            try {
                conn.registerDefaultNetworkCallback(callback)
                setNetworkOnline(conn, online)
            } catch (_: SecurityException) {
                // 无权限时忽略,保持默认 online
            } catch (_: IllegalArgumentException) {
                // 不支持默认网络回调时忽略
            }
        }
        // DisposableEffect 的最后一句必须是 onDispose(返回 DisposableEffectResult)
        onDispose {
            callback?.let { cb ->
                try {
                    cm?.unregisterNetworkCallback(cb)
                } catch (_: IllegalArgumentException) {
                    // no-op
                }
            }
        }
    }
    return online.value
}

private fun setNetworkOnline(cm: ConnectivityManager, online: MutableState<Boolean>) {
    val caps = cm.activeNetwork?.let { cm.getNetworkCapabilities(it) }
    online.value = caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) ?: false
}

@Composable
private fun ChatFilesPickerSheet(
    inputState: ChatInputState,
    setting: Settings,
    conversation: Conversation,
    assistant: Assistant,
    chatModel: Model?,
    vm: ChatVM,
    attachmentPickerActions: ChatAttachmentPickerActions,
    onStartVoiceMode: () -> Unit,
    onDismiss: () -> Unit,
) {
    val voiceState by vm.voiceSession.state.collectAsStateWithLifecycle()
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    var showCompressDialog by remember { mutableStateOf(false) }

    fun dismissAll() {
        showCompressDialog = false
        onDismiss()
    }

    val filesSheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded)
    )
    ModalBottomSheet(
        sheetState = filesSheetState,
        onDismissRequest = { dismissAll() },
    ) {
        FilesPicker(
            conversation = conversation,
            state = inputState,
            assistant = assistant,
            chatModel = chatModel,
            mcpManager = vm.mcpManager,
            onCompressContext = vm::handleCompressContext,
            onUpdateAssistant = vm::updateAssistant,
            onUpdateWorkspaceCwd = vm::updateWorkspaceCwd,
            onUpdateSearchMode = { mode ->
                vm.updateSearch(
                    enableWebSearch = mode == SearchMode.LOCAL,
                    builtInSearch = mode == SearchMode.BUILT_IN,
                )
            },
            onUpdateSearchService = { index ->
                vm.updateSettings { it.copy(searchServiceSelected = index) }
            },
            showCompressDialog = showCompressDialog,
            onShowCompressDialogChange = { showCompressDialog = it },
            onDismiss = { dismissAll() },
            onTakePic = attachmentPickerActions.onTakePicture,
            onPickImage = attachmentPickerActions.onPickImage,
            onPickVideo = attachmentPickerActions.onPickVideo,
            onPickAudio = attachmentPickerActions.onPickAudio,
            onPickFile = attachmentPickerActions.onPickFile,
            onSketch = attachmentPickerActions.onSketch,
            onStartVoiceMode = if (
                setting.getSelectedASRProvider()?.supportsServerVadVoiceMode == true &&
                voiceState.phase == VoicePhase.Off
            ) {
                {
                    dismissAll()
                    focusManager.clearFocus(force = true)
                    keyboardController?.hide()
                    onStartVoiceMode()
                }
            } else null,
        )
    }
}

@Composable
private fun TopBar(
    settings: Settings,
    assistant: Assistant,
    chatModel: Model?,
    conversation: Conversation,
    drawerState: DrawerState,
    bigScreen: Boolean,
    hazeState: HazeState,
    showCapsuleBackground: Boolean,
    onNewChat: () -> Unit,
    onShowOverview: () -> Unit,
    onExport: () -> Unit,
    onDelete: () -> Unit,
    onUpdateTitle: (String) -> Unit
) {
    val scope = rememberCoroutineScope()
    val toaster = LocalToaster.current
    val titleState = useEditState<String> {
        onUpdateTitle(it)
    }

    val navController = LocalNavController.current
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
        navigationIcon = {
            if (!bigScreen) {
                // 左上圆形按钮(对齐目标 app)
                Surface(
                    onClick = {
                        scope.launch { drawerState.open() }
                    },
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.padding(start = 8.dp),
                ) {
                    Icon(
                        imageVector = HugeIcons.Menu03,
                        contentDescription = stringResource(R.string.mx_menu),
                        modifier = Modifier
                            .padding(12.dp)
                            .size(24.dp),
                    )
                }
            }
        },
        title = {
            if (conversation.messageNodes.isEmpty()) {
                // Empty conversations keep the MaginX wordmark as the focal point.
                com.maginx.agent.ui.components.brand.MaginXWordmark()
            } else {
                val editTitleWarning = stringResource(R.string.chat_page_edit_title_warning)
                Surface(
                    onClick = {
                        if (conversation.messageNodes.isNotEmpty()) {
                            titleState.open(conversation.title)
                        } else {
                            toaster.show(editTitleWarning, type = ToastType.Warning)
                        }
                    },
                    color = Color.Transparent,
                ) {
                    Column {
                        val provider = chatModel?.findProvider(providers = settings.providers, checkOverwrite = false)
                        Text(
                            text = conversation.title.ifBlank { stringResource(R.string.chat_page_new_chat) },
                            maxLines = 1,
                            style = MaterialTheme.typography.titleMedium,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (chatModel != null && provider != null) {
                            Text(
                                text = "MaginX / ${chatModel.displayName} (${provider.name})",
                                overflow = TextOverflow.Ellipsis,
                                maxLines = 1,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }
            }
        },
        actions = {
            // 右上圆形按钮: 会话动作收进菜单(对齐目标 app 的单个圆形按钮)
            TopActionsMenu(
                enabled = conversation.messageNodes.isNotEmpty(),
                onNewChat = onNewChat,
                onShowOverview = onShowOverview,
                onExport = onExport,
                onDelete = onDelete,
            )
        },
    )
    titleState.EditStateContent { title, onUpdate ->
        AlertDialog(
            onDismissRequest = {
                titleState.dismiss()
            },
            title = {
                Text(stringResource(R.string.chat_page_edit_title))
            },
            text = {
                OutlinedTextField(
                    value = title,
                    onValueChange = onUpdate,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        titleState.confirm()
                    }
                ) {
                    Text(stringResource(R.string.chat_page_save))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        titleState.dismiss()
                    }
                ) {
                    Text(stringResource(R.string.chat_page_cancel))
                }
            }
        )
    }
}


// 顶栏右侧: 圆形按钮 + 菜单(新建 / 概览 / 导出 / 删除)
@Composable
private fun TopActionsMenu(
    enabled: Boolean,
    onNewChat: () -> Unit,
    onShowOverview: () -> Unit,
    onExport: () -> Unit,
    onDelete: () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        Surface(
            onClick = { expanded = true },
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            modifier = Modifier.padding(end = 8.dp),
        ) {
            Icon(
                imageVector = HugeIcons.MoreVertical,
                contentDescription = stringResource(R.string.more_options),
                modifier = Modifier
                    .padding(12.dp)
                    .size(24.dp),
            )
        }
        DropdownMenuPopup(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.align(Alignment.TopEnd),
        ) {
            DropdownMenuItem(
                text = { Text(stringResource(R.string.chat_page_new_chat)) },
                leadingIcon = { Icon(HugeIcons.MessageAdd01, null) },
                onClick = {
                    expanded = false
                    onNewChat()
                },
            )
            DropdownMenuGroup(shapes = MenuDefaults.groupShape(index = 0, count = 2)) {
                DropdownMenuItem(
                    text = { Text(stringResource(R.string.chat_page_conversation_map)) },
                    leadingIcon = { Icon(HugeIcons.LeftToRightListBullet, null) },
                    enabled = enabled,
                    onClick = {
                        expanded = false
                        onShowOverview()
                    },
                )
                DropdownMenuItem(
                    text = { Text(stringResource(R.string.export_title)) },
                    leadingIcon = { Icon(HugeIcons.Share04, null) },
                    enabled = enabled,
                    onClick = {
                        expanded = false
                        onExport()
                    },
                )
            }
            Spacer(Modifier.height(MenuDefaults.GroupSpacing))
            DropdownMenuItem(
                text = { Text(stringResource(R.string.delete)) },
                leadingIcon = { Icon(HugeIcons.Delete01, null) },
                enabled = enabled,
                colors = MenuDefaults.itemColors(
                    textColor = MaterialTheme.colorScheme.error,
                    leadingIconColor = MaterialTheme.colorScheme.error,
                ),
                onClick = {
                    expanded = false
                    onDelete()
                },
            )
        }
    }
}
