package com.maginx.agent.ui.components.ui

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.maginx.agent.BuildConfig
import com.maginx.agent.R
import com.maginx.agent.Screen
import com.maginx.agent.ui.context.LocalNavController
import com.maginx.agent.ui.context.LocalSettings
import com.maginx.agent.utils.MaginReleaseFeed
import com.maginx.agent.utils.ReleaseFailure
import com.maginx.agent.utils.ReleaseIssue
import com.maginx.agent.utils.UiState
import com.maginx.agent.utils.UpdateChecker
import com.maginx.agent.utils.UpdateInfo
import com.maginx.agent.utils.Version
import com.maginx.agent.utils.openUrl
import java.time.Instant
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.koin.compose.koinInject

@Composable
internal fun MaginUpdateStatus() {
    val settings = LocalSettings.current
    if (BuildConfig.IS_PLAY_STORE || settings.init) return
    val nav = LocalNavController.current
    if (settings.displaySetting.updateCheckDisabledUntilEpochMillis > System.currentTimeMillis()) {
        TextButton(onClick = { nav.navigate(Screen.SettingPreferencesNotification) }) {
            Text(stringResource(R.string.mx_paused))
        }
        return
    }
    val checker: UpdateChecker = koinInject()
    val channel = checker.feed ?: return
    val state by checker.updateState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var wait by remember(state) { mutableLongStateOf(checker.waitSeconds()) }
    LaunchedEffect(state) {
        wait = checker.waitSeconds()
        while (wait > 0L) {
            delay(1_000L)
            wait = checker.waitSeconds()
        }
    }
    val status = when (val result = state) {
        UiState.Idle -> stringResource(R.string.mx_no_build)
        UiState.Loading -> stringResource(R.string.mx_checking)
        is UiState.Error -> when ((result.error as? ReleaseFailure)?.reason) {
            ReleaseIssue.Limited -> stringResource(R.string.mx_rate)
            ReleaseIssue.Denied -> stringResource(R.string.mx_denied)
            ReleaseIssue.Unavailable -> stringResource(R.string.mx_unavailable)
            null -> stringResource(R.string.mx_network)
        }
        is UiState.Success -> {
            val info = result.data
            if (channel.rollingTag != null) {
                val date = runCatching { Instant.parse(info.publishedAt).toString().take(10) }.getOrNull()
                listOfNotNull(stringResource(R.string.mx_rolling), date).joinToString(" · ")
            } else if (Version(info.version) > Version(BuildConfig.VERSION_NAME)) {
                stringResource(R.string.update_card_new_version_found, info.version)
            } else {
                stringResource(R.string.mx_current)
            }
        }
    }
    Surface(color = MaterialTheme.colorScheme.surfaceContainer, shape = MaterialTheme.shapes.large) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(stringResource(when (channel) {
                MaginReleaseFeed.Performance -> R.string.mx_perf
                MaginReleaseFeed.Debug -> R.string.mx_debug
                MaginReleaseFeed.Stable -> R.string.mx_stable
            }), style = MaterialTheme.typography.titleMedium)
            Text(status, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
            TextButton(onClick = { checker.retry() }, enabled = state !is UiState.Loading && wait == 0L) {
                Text(if (wait > 0L) stringResource(R.string.mx_wait, wait) else stringResource(R.string.mx_check))
            }
            TextButton(onClick = { context.openUrl(channel.page) }) { Text(stringResource(R.string.mx_build_page)) }
        }
    }
}

@Suppress("DEPRECATION")
private fun installedAt(context: Context): Long? = try {
    context.packageManager.getPackageInfo(context.packageName, 0).lastUpdateTime.takeIf { it > 0L }
} catch (_: android.content.pm.PackageManager.NameNotFoundException) {
    null
}

/** A rolling tag cannot establish an upgrade. Only report a later upload and let the user compare. */
@Composable
internal fun RollingBuildNotice(info: UpdateInfo, channel: MaginReleaseFeed) {
    val context = LocalContext.current
    val install by produceState<Long?>(null, context) {
        value = withContext(Dispatchers.IO) { installedAt(context) }
    }
    val posted = remember(info.publishedAt) { runCatching { Instant.parse(info.publishedAt).toEpochMilli() }.getOrNull() }
    var dismissed by rememberSaveable(info.publishedAt) { mutableStateOf(false) }
    val whenInstalled = install ?: return
    if (dismissed || posted == null || posted <= whenInstalled) return
    CardGroup {
        item(
            onClick = { context.openUrl(channel.page) },
            headlineContent = { Text(stringResource(R.string.mx_posted), style = MaterialTheme.typography.bodyMedium) },
            trailingContent = {
                TextButton(onClick = { dismissed = true }) { Text(stringResource(R.string.update_card_close)) }
            },
        )
    }
}
