<p align="center">
  <img src="brand/logo.png" width="160" height="160" alt="MaginX-Agent 圖示" />
</p>

# MaginX-Agent

**MaginX-Agent** 是一款為「自帶介面」用戶打造的快速、原生 Android AI 智慧體，專為 **4 GB 記憶體**的手機設計。大多數行動端聊天應用把你鎖死在單一服務商裡、用訂閱等級淹沒簡單任務，或者在對話一長就變成緩慢的網頁套殼。MaginX-Agent 選擇更鋒利的路線：原生 Compose 速度、自帶介面、以及不打擾你的專注模式。

## 與眾不同之處

- **你的介面，你的規則：** 連接 OpenAI、Anthropic 或 Gemini 相容的 URL 與自訂請求頭，無供應商鎖定。
- **是智慧體，不只是聊天框：** 本機工具、MCP 伺服器、按工作區劃分的沙箱 shell、Phone Use 與網頁搜尋，全部接入同一個對話循環。
- **原生且快：** 純 Jetpack Compose，基線設定檔加持，關鍵路徑無 WebView，低記憶體裝置也流暢。
- **模式而非雜亂：** 在 `app/src/main/assets/maginx/modes/` 內建的 `story`、`companion`、`compare`、`playground`、`code` 提示詞模式間切換。
- **小上下文應對緊記憶體：** 用緊湊的 JSON 筆記（`story-bible.json` 與 `pinned-memory.json`）保持連續性，而不是每輪粘貼海量日誌。
- **在聊天裡起草，在 Termux 裡應用：** code 模式要求簡短計畫、精確檔案路徑與最小 unified diff，保持儲存庫完整。
- **MD3 Expressive 介面：** Material 3 Expressive 主題、富有表現力的動效、品牌標誌變形動畫，以及 Android 12+ 品牌開屏。

## 品牌

**Spark X** 標誌：白色筆畫與紫→青色能量臂交叉，能量臂的末端迸發出火花——智慧體完成運行的瞬間。所有啟動器資源（自適應圖層、傳統圖示、單色主題圖示、網頁 favicon）均由同一份母版產生：

```
brand/src/*.svg        母版向量
brand/build_icons.py   格線化腳本 (python, pillow+numpy) -> app/src/main/res/mipmap-*/
```

## 模組一覽

| 模組        | 職責 |
|-------------|------|
| `app`       | 主應用模組：UI、ViewModel、核心邏輯 |
| `ai`        | AI SDK 抽象層（OpenAI、Google、Anthropic 等） |
| `common`    | 共用工具與擴充 |
| `document`  | PDF / DOCX / PPTX / EPUB 解析 |
| `material3` | Material 顏色工具 |
| `ui`        | 可重用 Compose 元件 |
| `search`    | 搜尋 SDK（Exa、Tavily、Zhipu、Bing、Brave、SearXNG 等） |
| `speech`    | TTS / ASR |
| `web`       | 內嵌 Ktor 伺服器 + 靜態 Web 客戶端（由 `web-ui/` 構建） |
| `workspace` | AI 工具用的按工作區沙箱檔案系統 + shell |
| `terminal`  | Termux `terminal-emulator` 核心（二元相容） |
| `mediagen`  | 媒體產生提供商 |
| `oauth`     | 模型帳戶 OAuth 流程 |

## 開發

```bash
./gradlew assembleGithubDebug    # GitHub 渠道 Debug APK
./gradlew assembleGithubRelease  # Release APK
./gradlew bundlePlayRelease      # Play AAB
./gradlew test                   # JVM 單元測試
./gradlew lint                   # Android Lint
```

Debug 建置透過 GitHub Actions（`.github/workflows/debug-apk.yml`）雲端編譯，本地零建置。Release 流水線會建立 GitHub 草稿 Release——應用內更新檢查器讀取本儲存庫的最新 Release。

> **注意：** release/daily 建置透過儲存庫密鑰注入 `GOOGLE_SERVICES_JSON`，其中必須包含 `com.maginx.agent` 的 Firebase 客戶端。

## 專案狀態

MaginX-Agent 處於早期活躍建置階段：先鎖定綠色 Debug APK 基線，然後逐個小提交接入模式欄、固定上下文檔案、沙箱 HTML/JSON 預覽與雙端點對比。

## 授權

MIT —— 見 [LICENSE](LICENSE)。
