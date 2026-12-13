package com.maginx.agent.data.datastore

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import com.maginx.ai.provider.ProviderSetting
import com.maginx.ai.provider.QuotaQuery
import com.maginx.agent.R
import com.maginx.agent.ui.components.richtext.MarkdownBlock
import kotlin.uuid.Uuid

val DEFAULT_AUTO_MODEL_ID = Uuid.parse("b7055fb4-39f9-4042-a88a-0d80ed76cf08")

/** 内置 DeepSeek 提供商，快速入门页的迁移流程会直接跳到它 */
val DEEPSEEK_PROVIDER_ID = Uuid.parse("f099ad5b-ef03-446d-8e78-7e36787f780b")

val DEFAULT_PROVIDERS = listOf(
    ProviderSetting.OpenAI(
        id = Uuid.parse("1eeea727-9ee5-4cae-93e6-6fb01a4d051e"),
        name = "OpenAI",
        baseUrl = "https://api.openai.com/v1",
        apiKey = "",
        builtIn = true
    ),
    ProviderSetting.Google(
        id = Uuid.parse("6ab18148-c138-4394-a46f-1cd8c8ceaa6d"),
        name = "Gemini",
        apiKey = "",
        enabled = true,
        builtIn = true
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("1b1395ed-b702-4aeb-8bc1-b681c4456953"),
        name = "AiHubMix",
        baseUrl = "https://aihubmix.com/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        description = {
            Text(
                text = buildAnnotatedString {
                    append("High-concurrency, stable access to mainstream models like OpenAI, Claude and Google Gemini")
                    appendLine()
                    append("Website: ")
                    withLink(LinkAnnotation.Url("https://aihubmix.com?aff=pG7r")) {
                        withStyle(SpanStyle(MaterialTheme.colorScheme.primary)) {
                            append("https://aihubmix.com")
                        }
                    }
                    appendLine()
                    append("Top up: ")
                    withLink(LinkAnnotation.Url("https://console.aihubmix.com/topup")) {
                        withStyle(SpanStyle(MaterialTheme.colorScheme.primary)) {
                            append("https://console.aihubmix.com/topup")
                        }
                    }
                }
            )
        },
        shortDescription = {
            Text(
                text = "200+ models including GPT, Claude and Gemini"
            )
        },
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("2a05506f-3a59-450a-a493-33a82bc85a81"),
        name = "APIMart",
        baseUrl = "https://api.apimart.ai/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        description = {
            Text(
                text = buildAnnotatedString {
                    append(
                        "APIMart is a low-cost API platform for AI image/video generation. GPT-Image-2 from $0.006 per image - 160+ images per dollar. One async API covers images and video: submit a job, get an ID, fetch results by callback. 10k+ image batches without timeouts; switch models without changing code. Pay as you go, no monthly fee."
                    )
                    appendLine()
                    withLink(LinkAnnotation.Url("https://go.apimart.ai/gh-maginx")) {
                        withStyle(SpanStyle(MaterialTheme.colorScheme.primary)) {
                            append("Register via this link to get started")
                        }
                    }
                }
            )
        },
        shortDescription = {
            Text("AI image/video generation, GPT-Image-2 from $0.006/image")
        },
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("56a94d29-c88b-41c5-8e09-38a7612d6cf8"),
        name = "SiliconFlow",
        baseUrl = "https://api.siliconflow.cn/v1",
        apiKey = "",
        builtIn = true,
        description = {
            MarkdownBlock(
                content = """
                    ${stringResource(R.string.silicon_flow_description)}
                    ${stringResource(R.string.silicon_flow_website)}
                """.trimIndent()
            )
        },
    ),
    ProviderSetting.OpenAI(
        id = DEEPSEEK_PROVIDER_ID,
        name = "DeepSeek",
        baseUrl = "https://api.deepseek.com/v1",
        apiKey = "",
        builtIn = true,
        quotaQuery = QuotaQuery(
            enabled = true,
            url = "{{baseUrl}}/user/balance",
            resultPath = "balance_infos[0].total_balance"
        )
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("d6c4d8c6-3f62-4ca9-a6f3-7ade6b15ecc3"),
        name = "Moonshot",
        baseUrl = "https://api.moonshot.cn/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        quotaQuery = QuotaQuery(
            enabled = true,
            url = "{{baseUrl}}/users/me/balance",
            resultPath = "data.available_balance"
        )
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("d5734028-d39b-4d41-9841-fd648d65440e"),
        name = "OpenRouter",
        baseUrl = "https://openrouter.ai/api/v1",
        apiKey = "",
        builtIn = true,
        quotaQuery = QuotaQuery(
            enabled = true,
            url = "{{baseUrl}}/credits",
            resultPath = "data.total_credits - data.total_usage",
        )
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("386e0f29-8228-4512-affe-8fd8add82d88"),
        name = "Vercel AI Gateway",
        baseUrl = "https://ai-gateway.vercel.sh/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        quotaQuery = QuotaQuery(
            enabled = true,
            url = "{{baseUrl}}/credits",
            resultPath = "balance",
        )
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("f76cae46-069a-4334-ab8e-224e4979e58c"),
        name = "Alibaba Cloud Bailian",
        baseUrl = "https://dashscope.aliyuncs.com/compatible-mode/v1",
        apiKey = "",
        enabled = true,
        builtIn = true
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("3dfd6f9b-f9d9-417f-80c1-ff8d77184191"),
        name = "Volcengine",
        baseUrl = "https://ark.cn-beijing.volces.com/api/v3",
        apiKey = "",
        enabled = true,
        builtIn = true
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("3bc40dc1-b11a-46fa-863b-6306971223be"),
        name = "Zhipu AI",
        baseUrl = "https://open.bigmodel.cn/api/paas/v4",
        apiKey = "",
        enabled = true,
        builtIn = true
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("f4f8870e-82d3-495b-9b64-d58e508b3b2c"),
        name = "StepFun",
        baseUrl = "https://api.stepfun.com/v1",
        apiKey = "",
        enabled = true,
        builtIn = true
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("da93779f-3956-48cc-82ef-67bb482eaaf7"),
        name = "302.AI",
        baseUrl = "https://api.302.ai/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        description = {
            Text(
                text = buildAnnotatedString {
                    append("Enterprise-grade AI service, website: ")
                    withLink(LinkAnnotation.Url("https://302.ai/")) {
                        withStyle(SpanStyle(MaterialTheme.colorScheme.primary)) {
                            append("https://302.ai/")
                        }
                    }
                }
            )
        }
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("ef5d149b-8e34-404b-818c-6ec242e5c3c5"),
        name = "Tencent Hunyuan",
        baseUrl = "https://tokenhub.tencentmaas.com/v1",
        apiKey = "",
        enabled = true,
        builtIn = true
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("ff3cde7e-0f65-43d7-8fb2-6475c99f5990"),
        name = "xAI",
        baseUrl = "https://api.x.ai/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        useResponseApi = true,
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("afbc54ad-807e-4455-9594-7d7a546356ad"),
        name = "MaruCode",
        baseUrl = "https://api.muteki.site/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        description = {
            Text(
                text = buildAnnotatedString {
                    append(
                        "MaruCode is a small API shop that occasionally does charity. Own account pool, mainly offering mainstream models like Codex, Claude Code and GPT Image. Websocket protocol support, transparent pricing (Codex 0.25x, CC 1.5x) and a transparent rate (1:1)."
                    )
                    appendLine()
                    withLink(LinkAnnotation.Url("https://api.muteki.site/register?aff=Maginhub&promo=Maginhub")) {
                        withStyle(SpanStyle(MaterialTheme.colorScheme.primary)) {
                            append("New users get $2 free on signup")
                        }
                    }
                    appendLine()
                    withLink(LinkAnnotation.Url("https://images-2.muteki.site")) {
                        withStyle(SpanStyle(MaterialTheme.colorScheme.primary)) {
                            append("Image workbench 🖼️")
                        }
                    }
                }
            )
        },
        useResponseApi = true,
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("3de58b04-7ac6-4f25-8880-2e2638aeb1d6"),
        name = "STA1N API🍪",
        baseUrl = "https://sta1n.ai/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        description = {
            Text(
                text = buildAnnotatedString {
                    append("A site mainly serving RP players")
                    appendLine()
                    append("Website: ")
                    withLink(LinkAnnotation.Url("https://sta1n.ai")) {
                        withStyle(SpanStyle(MaterialTheme.colorScheme.primary)) {
                            append("https://sta1n.ai")
                        }
                    }
                }
            )
        },
        shortDescription = {
            Text("A site mainly serving RP players")
        },
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("66b91691-6ea3-43d5-9cbf-256adf719206"),
        name = "Xiaolihai Wenyu AI",
        baseUrl = "https://wen.ygxnhzy.cn/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        description = {
            Text(
                text = buildAnnotatedString {
                    append("Features the DeepSeek series (v3.2 full; v4pro, 4.1, 1017 at all-day rock-bottom prices), built for roleplay and long stories")
                    appendLine()
                    append("Website: ")
                    withLink(LinkAnnotation.Url("https://wen.ygxnhzy.cn")) {
                        withStyle(SpanStyle(MaterialTheme.colorScheme.primary)) {
                            append("https://wen.ygxnhzy.cn")
                        }
                    }
                }
            )
        },
        shortDescription = {
            Text("DeepSeek series, built for roleplay and long stories")
        },
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("228e2443-f3bb-4222-970c-2c800aff514d"),
        name = "NaAPI",
        baseUrl = "https://naapi.cc/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        description = {
            Text(
                text = buildAnnotatedString {
                    append("NaAPI (naapi.cc) is an OpenAI-compatible LLM gateway with 300+ models from OpenAI, Anthropic, Google and more at discounted prices")
                    appendLine()
                    append("Website: ")
                    withLink(LinkAnnotation.Url("https://naapi.cc/register?aff=maginx")) {
                        withStyle(SpanStyle(MaterialTheme.colorScheme.primary)) {
                            append("https://naapi.cc")
                        }
                    }
                    appendLine()
                    append("Top up: ")
                    withLink(LinkAnnotation.Url("https://naapi.cc/console/topup")) {
                        withStyle(SpanStyle(MaterialTheme.colorScheme.primary)) {
                            append("https://naapi.cc/console/topup")
                        }
                    }
                }
            )
        },
        shortDescription = {
            Text("OpenAI-compatible gateway, 300+ models at discounted prices")
        },
    ),
    ProviderSetting.Claude(
        id = Uuid.parse("b4deabea-20fb-4101-a74c-65679c7e4754"),
        name = "MiniMax",
        baseUrl = "https://api.minimaxi.com/anthropic/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("a2bafe83-eaf8-47bf-a8c7-3dd82d89f637"),
        name = "MIMO",
        baseUrl = "https://api.xiaomimimo.com/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        quotaQuery = QuotaQuery(
            enabled = true,
            url = "{{baseUrl}}/platform/balance",
            resultPath = "balance_infos[0].total_available",
        ),
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("7ca15f41-3f9b-47e9-a510-400000000001"),
        name = "Kilo AI Gateway (Free Models)",
        baseUrl = "https://ai-gateway.kilo.ai/api/v1",
        apiKey = "",
        enabled = true,
        builtIn = true,
        description = {
            Text("Kilo's OpenAI-compatible gateway. Free models can be used without an account or API key; anonymous usage is rate-limited by IP. Choose a currently free model from the live model list. Do not send confidential data to trial/free routes.")
        },
        shortDescription = {
            Text("Keyless access to currently free models; subject to IP rate limits")
        },
    ),
    ProviderSetting.OpenAI(
        id = Uuid.parse("7ca15f41-3f9b-47e9-a510-400000000002"),
        name = "AI Horde (Anonymous)",
        baseUrl = "https://oai.aihorde.net/v1",
        apiKey = "0000000000",
        enabled = true,
        builtIn = true,
        description = {
            Text("Community-run distributed text inference using volunteer workers. Anonymous access needs no registration but has lowest queue priority and may be restricted during high load. For better priority, use your own AI Horde key.")
        },
        shortDescription = {
            Text("Free community inference; anonymous requests may wait in a queue")
        },
    ),
)
