package com.maginx.agent.di

import com.maginx.agent.ui.pages.assistant.AssistantVM
import com.maginx.agent.ui.pages.assistant.detail.AssistantDetailVM
import com.maginx.agent.ui.pages.backup.BackupVM
import com.maginx.agent.ui.pages.chat.ChatDrawerVM
import com.maginx.agent.ui.pages.chat.ChatVM
import com.maginx.agent.ui.pages.debug.DebugVM
import com.maginx.agent.ui.pages.extensions.PromptVM
import com.maginx.agent.ui.pages.extensions.QuickMessagesVM
import com.maginx.agent.ui.pages.extensions.skills.SkillDetailVM
import com.maginx.agent.ui.pages.extensions.skills.SkillsVM
import com.maginx.agent.ui.pages.extensions.workspace.WorkspaceDetailVM
import com.maginx.agent.ui.pages.extensions.workspace.WorkspaceSshEditorVM
import com.maginx.agent.ui.pages.extensions.workspace.WorkspaceVM
import com.maginx.agent.ui.pages.favorite.FavoriteVM
import com.maginx.agent.ui.pages.history.HistoryVM
import com.maginx.agent.ui.pages.imggen.ImgGenVM
import com.maginx.agent.ui.pages.mediacreation.MediaCreationSessionsVM
import com.maginx.agent.ui.pages.mediacreation.MediaCreationVM
import com.maginx.agent.ui.pages.memory.MemoryFileVM
import com.maginx.agent.ui.pages.quickstart.QuickStartVM
import com.maginx.agent.ui.pages.search.SearchVM
import com.maginx.agent.ui.pages.setting.SettingVM
import com.maginx.agent.ui.pages.share.handler.ShareHandlerVM
import com.maginx.agent.ui.pages.stats.StatsVM
import com.maginx.agent.ui.pages.translator.TranslatorVM
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModel<ChatVM> { params ->
        ChatVM(
            id = params.get(),
            context = get(),
            settingsStore = get(),
            chatService = get(),
            updateChecker = get(),
            analytics = get(),
            filesManager = get(),
            favoriteRepository = get(),
            backgroundShellManager = get(),
            draftStore = get(),
            appScope = get(),
            conversationRepository = get(),
        )
    }
    viewModelOf(::ChatDrawerVM)
    viewModelOf(::SettingVM)
    viewModelOf(::DebugVM)
    viewModelOf(::HistoryVM)
    viewModelOf(::AssistantVM)
    viewModel<AssistantDetailVM> {
        AssistantDetailVM(
            id = it.get(),
            settingsStore = get(),
            memoryRepository = get(),
            memoryConsolidationScheduler = get(),
            filesManager = get(),
            skillManager = get(),
            workspaceRepository = get(),
        )
    }
    viewModel<MemoryFileVM> {
        MemoryFileVM(
            memoryId = it[0],
            path = it[1],
            memoryRepository = get(),
        )
    }
    viewModelOf(::TranslatorVM)
    viewModel<ShareHandlerVM> {
        ShareHandlerVM(
            text = it.get(),
            settingsStore = get(),
        )
    }
    viewModelOf(::BackupVM)
    viewModelOf(::QuickStartVM)
    viewModelOf(::ImgGenVM)
    viewModelOf(::MediaCreationSessionsVM)
    viewModel<MediaCreationVM> {
        MediaCreationVM(
            id = it.get(),
            context = get(),
            settingsStore = get(),
            repository = get(),
            service = get(),
            remoteFileStore = get(),
            appScope = get(),
        )
    }
    viewModelOf(::PromptVM)
    viewModelOf(::QuickMessagesVM)
    viewModelOf(::SkillsVM)
    viewModelOf(::SkillDetailVM)
    viewModelOf(::WorkspaceVM)
    viewModel<WorkspaceDetailVM> {
        WorkspaceDetailVM(
            context = get(),
            id = it.get(),
            repository = get(),
            terminalSessionManager = get(),
            backgroundShellManager = get(),
        )
    }
    viewModel<WorkspaceSshEditorVM> {
        WorkspaceSshEditorVM(
            id = it.getOrNull(),
            repository = get(),
        )
    }
    viewModelOf(::FavoriteVM)
    viewModelOf(::SearchVM)
    viewModelOf(::StatsVM)
}
