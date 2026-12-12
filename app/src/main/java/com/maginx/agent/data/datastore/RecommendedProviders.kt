package com.maginx.agent.data.datastore

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import com.maginx.ai.provider.ProviderSetting
import kotlin.uuid.Uuid

/**
 * 推荐的提供商列表，在提供商设置页右上角的推荐 Sheet 中展示。
 *
 * 推荐 Sheet 和提供商列表展示 [ProviderSetting.shortDescription]，
 * 添加后的提供商详情页展示带链接的完整 [ProviderSetting.description]。
 */
val RECOMMENDED_PROVIDERS: List<ProviderSetting> = listOf(
    ProviderSetting.OpenAI(
        id = Uuid.parse("3de58b04-7ac6-4f25-8880-2e2638aeb1d6"),
        name = "STA1N API🍪",
        baseUrl = "https://sta1n.ai/v1",
        apiKey = "",
        enabled = true,
        description = {
            FullDescription(
                text = "A site mainly serving RP players",
                DescriptionLink(prefix = "Website: ", text = "https://sta1n.ai", url = "https://sta1n.ai"),
            )
        },
        shortDescription = {
            ShortDescription("A site mainly serving RP players")
        },
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("228e2443-f3bb-4222-970c-2c800aff514d"),
        name = "NaAPI",
        baseUrl = "https://naapi.cc/v1",
        apiKey = "",
        enabled = true,
        description = {
            FullDescription(
                text = "NaAPI (naapi.cc) is an OpenAI-compatible LLM gateway with 300+ models from OpenAI, Anthropic, Google and more at discounted prices",
                DescriptionLink(
                    prefix = "Website: ",
                    text = "https://naapi.cc",
                    url = "https://naapi.cc/register?aff=maginx"
                ),
                DescriptionLink(
                    prefix = "Top up: ",
                    text = "https://naapi.cc/console/topup",
                    url = "https://naapi.cc/console/topup"
                ),
            )
        },
        shortDescription = {
            ShortDescription("OpenAI-compatible gateway, 300+ models at discounted prices")
        },
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("2a05506f-3a59-450a-a493-33a82bc85a81"),
        name = "APIMart",
        baseUrl = "https://api.apimart.ai/v1",
        apiKey = "",
        enabled = true,
        description = {
            FullDescription(
                text = "APIMart is a low-cost API platform for AI image/video generation. GPT-Image-2 from $0.006 per image - 160+ images per dollar. One async API covers images and video: submit a job, get an ID, fetch results by callback. 10k+ image batches without timeouts; switch models without changing code. Pay as you go, no monthly fee.",
                DescriptionLink(text = "Register via this link to get started", url = "https://go.apimart.ai/gh-maginx"),
            )
        },
        shortDescription = {
            ShortDescription("AI image/video generation, GPT-Image-2 from $0.006/image")
        },
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("afbc54ad-807e-4455-9594-7d7a546356ad"),
        name = "MaruCode",
        baseUrl = "https://api.muteki.site/v1",
        apiKey = "",
        enabled = true,
        description = {
            FullDescription(
                text = "MaruCode is a small API shop that occasionally does charity. Own account pool, mainly offering mainstream models like Codex, Claude Code and GPT Image. Websocket protocol support, transparent pricing (Codex 0.25x, CC 1.5x) and a transparent rate (1:1).",
                DescriptionLink(
                    text = "New users get $2 free on signup",
                    url = "https://api.muteki.site/register?aff=Maginhub&promo=Maginhub"
                ),
                DescriptionLink(text = "Image workbench 🖼️", url = "https://images-2.muteki.site"),
            )
        },
        shortDescription = {
            ShortDescription("Own account pool - Codex 0.25x, CC 1.5x, rate 1:1")
        },
        useResponseApi = true,
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("66b91691-6ea3-43d5-9cbf-256adf719206"),
        name = "Xiaolihai Wenyu AI",
        baseUrl = "https://wen.ygxnhzy.cn/v1",
        apiKey = "",
        enabled = true,
        description = {
            FullDescription(
                text = "Features the DeepSeek series (v3.2 full; v4pro, 4.1, 1017 at all-day rock-bottom prices), built for roleplay and long stories",
                DescriptionLink(prefix = "Website: ", text = "https://wen.ygxnhzy.cn", url = "https://wen.ygxnhzy.cn"),
            )
        },
        shortDescription = {
            ShortDescription("DeepSeek series, built for roleplay and long stories")
        },
    ),
)

private data class DescriptionLink(
    val prefix: String = "",
    val text: String,
    val url: String,
)

@Composable
private fun FullDescription(text: String, vararg links: DescriptionLink) {
    val linkColor = MaterialTheme.colorScheme.primary
    Text(
        text = buildAnnotatedString {
            append(text)
            links.forEach { link ->
                appendLine()
                append(link.prefix)
                withLink(LinkAnnotation.Url(link.url)) {
                    withStyle(SpanStyle(linkColor)) {
                        append(link.text)
                    }
                }
            }
        }
    )
}

@Composable
private fun ShortDescription(text: String) {
    Text(
        text = text,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
    )
}
