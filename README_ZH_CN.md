<p align="center">
  <img src="brand/logo.png" width="160" height="160" alt="MaginX-Agent 图标" />
</p>

# MaginX-Agent

**MaginX-Agent** 是一款为「自带接口」用户打造的快速、原生 Android AI 智能体，专为 **4 GB 内存**的手机设计。大多数移动端聊天应用把你锁死在单一服务商里、用订阅等级淹没简单任务，或者在对话一长就变成缓慢的网页套壳。MaginX-Agent 选择更锋利的路线：原生 Compose 速度、自带接口、以及不打扰你的专注模式。

## 与众不同之处

- **你的接口，你的规则：** 连接 OpenAI、Anthropic 或 Gemini 兼容的 URL 与自定义请求头，无供应商锁定。
- **是智能体，不只是聊天框：** 本地工具、MCP 服务器、按工作区划分的沙箱 shell、Phone Use 与网页搜索，全部接入同一个对话循环。
- **原生且快：** 纯 Jetpack Compose，基线配置文件加持，关键路径无 WebView，低内存设备也流畅。
- **模式而非杂乱：** 在 `app/src/main/assets/maginx/modes/` 内置的 `story`、`companion`、`compare`、`playground`、`code` 提示词模式间切换。
- **小上下文应对紧内存：** 用紧凑的 JSON 笔记（`story-bible.json` 与 `pinned-memory.json`）保持连续性，而不是每轮粘贴海量日志。
- **在聊天里起草，在 Termux 里应用：** code 模式要求简短计划、精确文件路径与最小 unified diff，保持仓库完整。
- **MD3 Expressive 界面：** Material 3 Expressive 主题、富有表现力的动效、品牌标志变形动画，以及 Android 12+ 品牌开屏。

## 品牌

**Spark X** 标志：白色笔画与紫→青色能量臂交叉，能量臂的末端迸发出火花——智能体完成运行的瞬间。所有启动器资源（自适应图层、传统图标、单色主题图标、网页 favicon）均由同一份母版生成：

```
brand/src/*.svg        母版矢量
brand/build_icons.py   栅格化脚本 (python, pillow+numpy) -> app/src/main/res/mipmap-*/
```

## 模块一览

| 模块        | 职责 |
|-------------|------|
| `app`       | 主应用模块：UI、ViewModel、核心逻辑 |
| `ai`        | AI SDK 抽象层（OpenAI、Google、Anthropic 等） |
| `common`    | 公共工具与扩展 |
| `document`  | PDF / DOCX / PPTX / EPUB 解析 |
| `material3` | Material 颜色工具 |
| `ui`        | 可复用 Compose 组件 |
| `search`    | 搜索 SDK（Exa、Tavily、Zhipu、Bing、Brave、SearXNG 等） |
| `speech`    | TTS / ASR |
| `web`       | 内嵌 Ktor 服务器 + 静态 Web 客户端（由 `web-ui/` 构建） |
| `workspace` | AI 工具用的按工作区沙箱文件系统 + shell |
| `terminal`  | Termux `terminal-emulator` 核心（二进制兼容） |
| `mediagen`  | 媒体生成提供商 |
| `oauth`     | 模型账户 OAuth 流程 |

## 开发

```bash
./gradlew assembleGithubDebug    # GitHub 渠道 Debug APK
./gradlew assembleGithubRelease  # Release APK
./gradlew bundlePlayRelease      # Play AAB
./gradlew test                   # JVM 单元测试
./gradlew lint                   # Android Lint
```

Debug 构建通过 GitHub Actions（`.github/workflows/debug-apk.yml`）云端编译，本地零构建。Release 流水线会建立 GitHub 草稿 Release——应用内更新检查器读取本仓库的最新 Release。

> **注意：** release/daily 构建通过仓库密钥注入 `GOOGLE_SERVICES_JSON`，其中必须包含 `com.maginx.agent` 的 Firebase 客户端。

## 项目状态

MaginX-Agent 处于早期活跃构建阶段：先锁定绿色 Debug APK 基线，然后逐个小提交接入模式栏、固定上下文文件、沙箱 HTML/JSON 预览与双端点对比。

## 许可证

MIT —— 见 [LICENSE](LICENSE)。
