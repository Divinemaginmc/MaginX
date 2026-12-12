package com.maginx.agent.ui.pages.setting

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LargeFlexibleTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.maginx.agent.R
import com.maginx.agent.data.model.Sponsor
import com.maginx.agent.ui.components.nav.BackButton
import com.maginx.agent.ui.components.ui.CardGroup
import com.maginx.agent.ui.theme.CustomColors
import com.maginx.agent.utils.openUrl

@Composable
fun SettingDonatePage() {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        topBar = {
            LargeFlexibleTopAppBar(
                title = {
                    Text(text = stringResource(R.string.donate_page_title))
                },
                navigationIcon = {
                    BackButton()
                },
                scrollBehavior = scrollBehavior,
                colors = CustomColors.topBarColors,
            )
        },
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = CustomColors.topBarColors.containerColor,
    ) { paddings ->
        Column(
            modifier = Modifier
                .padding(paddings)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            DonateMethodsCardGroup()

            Text(
                text = stringResource(R.string.donate_page_sponsor_list),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
            )

            Sponsors(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
        }
    }
}

@Composable
private fun DonateMethodsCardGroup() {
    val context = LocalContext.current
    CardGroup(
        modifier = Modifier.fillMaxWidth(),
        title = { Text(stringResource(R.string.donate_page_donation_methods)) },
    ) {
        item(
            onClick = { context.openUrl("https://ko-fi.com/reovodev") },
            leadingContent = {
                AsyncImage(
                    model = R.drawable.kofi,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp),
                )
            },
            supportingContent = { Text(stringResource(R.string.donate_page_kofi_desc)) },
            headlineContent = { Text("Kofi") },
        )
        item(
            onClick = { context.openUrl("https://afdian.com/a/reovo") },
            leadingContent = {
                Icon(
                    painter = painterResource(R.drawable.afdian),
                    contentDescription = null,
                )
            },
            supportingContent = { Text(stringResource(R.string.donate_page_afdian_desc)) },
            headlineContent = { Text(stringResource(R.string.donate_aifadian)) },
        )
    }
}

@Composable
private fun Sponsors(modifier: Modifier = Modifier) {
    // MaginX 刚刚从零开始，赞助者名单由仓库维护，发布前为空。
    val sponsors = remember { emptyList<Sponsor>() }
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 48.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier.fillMaxSize()
    ) {
        items(sponsors) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AsyncImage(
                    model = it.avatar,
                    contentDescription = null,
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(48.dp)
                )
                Text(
                    text = it.userName,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                )
            }
        }
    }
}
