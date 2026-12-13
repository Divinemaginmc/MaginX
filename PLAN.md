# MaginX Roadmap — progress tracker

Positioning: AI hub for custom endpoints on 4 GB RAM phones. No subscriptions, no locked backends.
Working rule: 2 items at a time. Each item must be green in CI before the next pair starts.

| # | Item | Status |
|---|------|--------|
| 1 | English-default cleanup (kill hardcoded Chinese UI strings → string resources, EN default) | ✅ DONE (8dbf7db..46eab67, green 49017570063) |
| 2 | First-run experience (onboarding: provider → assistant → first chat) | ✅ DONE (welcome card in empty chat, green 49017570063) |
| 3 | Translate new strings into the 7 locale dirs (ar/de/ja/ko-rKR/ru/th/zh-rTW) | ✅ DONE + GREEN (38d04e1; 2022 strings/locale, green 49021231475) |
| 4 | Voice Mode (streaming ASR → LLM → TTS call screen) | ✅ DONE + GREEN (c83a80c; full-screen call overlay, green 49021231475) |
| 5 | Spending dashboard (token + cost per model/day, monthly totals) | ⏳ queued |
| 6 | Local/offline models (MediaPipe LLM API, 1–3B quants) | ⏳ queued |
| 7 | Assistant sharing (publish link/QR → one-tap install) | ⏳ queued |
| 8 | Cloud sync via Supabase (assistants + settings) | ⏳ queued |
| 9 | Home-screen widget + "Ask MaginX" share intent | ⏳ queued |
| 10 | Scheduled prompts (WorkManager) | ⏳ queued |
| 11 | Conversation share as image/HTML | ⏳ queued |

## Item 1 — English cleanup inventory (from full CJK scan 2026-12-12)

Fix (user-visible, EN resources + keep ZH originals in values-zh):
- [ ] SettingDonatePage 爱发电 → Aifadian
- [ ] SettingMcpPage: 需要 OAuth 授权 / OAuth 授权 / 正在授权… / 取消授权
- [ ] SettingMcpDetailPage: 启用
- [ ] SettingSpeechPage + TTSProviderConfigure: 火山引擎 → Volcengine
- [ ] ASRProviderConfigure: 热词 / DeepSeek / 请求地址 / 采样率 / 切段 hints
- [ ] SettingProviderPage: 已添加, 10% 优惠
- [ ] WorkspaceDetailPage/VM + WorkspaceFileEditorPage + WorkspaceRepository: export/save/preview strings
- [ ] ChatDrawer: 统计数据 → Statistics
- [ ] ChatPage toast 请先选择模型; ChatVM 请先停止生成再删除消息
- [ ] Markdown 表格 → Table (contentDescription)
- [ ] ShareSheet 共享你的LLM模型 → Share your LLM model
- [ ] OcrTransformer 正在识别图片…; UpdateChecker 正在下载更新包…; MaginXAgentApp backup toast
- [ ] McpOAuthCoordinator/DiscoveryClient error strings; McpSessionRegistry 连接断开…
- [ ] RouteActivity [开发模式] → [Dev mode]
- [ ] SettingPage QQ groups: 一群/二群/三群, 抖音一群, 群号已复制
- [ ] DefaultProviders/RecommendedProviders: CN provider descriptions → EN
- [ ] AssistantPromptPage sample 你好啊 → EN sample
- [ ] DebugPage/DebugVM: 测试/崩溃 → Test/Crash (debug-only)

Keep (intentional CN): comments, quote-parsing regexes (StringUtils), AIIconMatcher vendor
patterns, PhoneUseTool CN package names, Volcengine CN voice labels (冰糖/茉莉/苏打/白桦 =
actual Chinese-voice names), CardGroup/Tag/AIIcon preview() blocks.

## Branch/CI notes
- Branch: arena/238055f9-maginx. APK workflow: push→build, `gh workflow run debug-apk.yml` to publish.
- **2026-12-12 rebase incident**: main was re-imported as fresh upstream RikkaHub (f518b50,
  me.rerere packages, root commit). Platform re-based this branch onto it, leaving a mixed
  tree (new base + old app/src/main). Fixed by restoring the full MaginX tree from old tip
  e07aae5 (commit 3938b41) while keeping the new base's README/LICENSE/AGENTS/docs, and the
  MaginX .github workflows (upstream's workflow lacks the .debug google-services client,
  pnpm step, failure-log annotations, and publish job). Merging to main must re-apply the
  whole rebrand, not just the delta.
- CI logs: results-receiver.actions.githubusercontent.com is NOT reachable from the sandbox
  egress; use check-run annotations (the MaginX workflow emits e:/error lines as CILOG
  annotations) to read compile errors.
- BOM 2026.12.00 gotchas: ListItem no onClick (use content lambda), rememberSaveable in
  runtime.saveable, no composables inside onClick lambdas (hoist vals), R import needed in
  every file using R.string (no wildcard).

## Item 3 — locale translations (f2cc5d6 + 38d04e1)
- Scope is the 7 locale dirs present in the tree: ar, de, ja, ko-rKR, ru, th, zh-rTW
  (there is NO values-ni in this repo; zh/zh-rTW are the Simplified/Traditional pair, both
  already had the strings). 82 new MaginX strings (item 1+2 marker block + welcome_*/workspace_*
  etc.) added to each dir. Each dir now has 2022 <string> entries, matching values/ (EN default).
- **Duplicate gotcha**: the first pass (f2cc5d6) appended all 82 blindly and broke aapt on
  `values-th` — 2 of the 82 (`assistant_page_local_tools_phone_use_restart_service` + one more)
  already existed in th. Fix (38d04e1): restore locale files to 46eab67, re-run with a
  per-name "skip if already present" guard (th got +80, others +82). Verified: 0 dups, 0 missing,
  XML well-formed in all 7 dirs.
- No new string NAMES were introduced, so no EN-default churn and no further translation surface.

## Item 4 — voice call screen (c83a80c, green 49021231475)
- **HugeIcons gotcha**: `HugeIcons.StopCircle` is unresolved unless you ALSO import the specific
  icon (`import me.rerere.hugeicons.stroke.StopCircle`). The `HugeIcons` object's members are
  per-icon properties in the `stroke` package — each used icon needs its own import.
- The full-duplex audio engine ALREADY existed and was untouched: VoiceSessionController
  (ASR → LLM enqueue → TTS, full-duplex with exclusive mic pause) driven by the chat VM, started
  by rememberVoiceModeStarter (needs OpenAI Realtime / DashScope / Volcengine ASR = server-side
  endpointing). It previously rendered only as a small inline VoiceModeRow in the chat input.
- New: ui/pages/chat/VoiceCallScreen.kt — a read-only full-screen overlay (ChatGPT voice-call
  look) mounted in ChatPage on top of the drawer when voiceState.isActive. Shows: a CallOrb
  (Canvas, 36 radial bars + breathing radial glow, cadence follows VoicePhase), the assistant
  name, a phase label, a live transcript/status card, and a red circular end-call button.
  BackHandler ends the call. Engine stays owned by the VM, so the overlay never restarts/cancels
  the session. Uses only EXISTING chat_page_voice_* strings (no new resources, CI-safe) +
  assistant.name. Icons: StopCircle (end), reuses existing imports.

## AURORA TITANIUM redesign (2026-12-12) — new mandate
Goal: original product identity (NOT a RikkaHub reskin). Full visual + interaction rebuild,
keeping functionality/user-data/Android architecture. Phases (2-ish at a time, each green):

- **Phase A — Design foundation** (dfec669, pending green):
  - Color system (AURORA TITANIUM) in presets/MaginXTheme.kt (default preset, id "maginx"):
    dark bg #090D12 / surface #161E28 / raised #202B36 / primary mint #72E5D0 (dark fg on it) /
    glacier blue #79AEFF / titanium #DBE9F3; light porcelain bg #F8FAFC / surface #FFFFFF /
    primary teal #006C62 / border #DFE8EC. Full M3 role set + surfaceContainer ramp.
  - Typography (Type.kt): bundled **Manrope** (OFL variable) UI font + JetBrains Mono code;
    re-tuned all M3 roles to the scale (hero 32-38 / page 24-28 / section 18-21 / body 16 /
    supporting 13-14 / code 14-15); semantic aliases AuroraHero/PageTitle/Section/Body/
    Supporting/Code. AuroraTokens.kt = spacing (4..48) + radius + 48dp touch.
  - **AURORA X** original mark: two intertwined ribbons (satin-silver titanium + mint/glacier
    glass) crossing with a diamond negative space + luminous crossing. Vector drawables:
    ic_aurex (colored), ic_aurex_monochrome (themed), ic_aurex_background, ic_aurex_diamond
    (reusable). Rewired adaptive launcher icon (mipmap-anydpi-v26) to the vectors; splash via
    native windowSplashScreen* (values[-night][-v31]/themes.xml) + windowBackground. app_name
    -> "Magin X"; theme name -> "Aurora Titanium". Premium 3D hero + wordmark in brand/.
  - Fonts: added res/font/manrope.ttf (fetched from google/fonts, OFL).
- **Phase B — Home (05)** ✅ DONE & GREEN (49a7e8e -> 0248100 -> 32f39f4; CI 49032118239; rolling
  debug-apk republished). Replaced centered WelcomeCard with `AuroraHome` (ChatPage.kt): editorial,
  left-aligned, top-anchored (NOT a centered hero, not a card grid) + floating AURORA X vector
  (`R.drawable.ic_aurex`) over a theme-adaptive radial halo (no neon). "What's on your mind?"
  headline + real context line. Real quick actions (Write/Create/Code/Explore) prefill the input
  (`inputState.setMessageText`). Real recent conversations via `ChatVM.recentConversations`
  (new `ConversationRepository` dep, injected in di/ViewModelModule.kt; filtered by assistant,
  takes 3, opens via navigateToChatPage). States: no-model -> "Connect a model" CTA (SettingProvider);
  first-run/empty-history -> hint; offline -> live ConnectivityManager banner; draft -> input retains
  text. `showWelcome` is now a pure empty-state (removed the `welcomeDismissed` one-time gate).
  Removed the empty-conversation "Support" pill from the chat TopBar (donate stays in Settings,
  SettingPage L214). Learnings: Koin `viewModel<ChatVM>{ ChatVM(...) }` needs the new ctor arg;
  `DisposableEffect { }` block's LAST expression must be `onDispose` (returns DisposableEffectResult)
  or Kotlin emits RETURN_TYPE_MISMATCH; CI logs are unreachable from the sandbox (results-receiver
  host blocked) -> read build errors from check-run annotations via api.github.com.
- **Phase C — Conversation (06)** ACTIVE: message hierarchy in progress. `ChatMessage.kt` now
  renders assistant prose as an editorial reading surface (no assistant bubble), keeps the restrained
  tinted user bubble, and removes whole-layout size animation from streamed text. `ChatMessageAvatar.kt`
  adds the AURORA diamond identity beside assistant/model labels. Existing rich message parts/actions
  remain wired (copy/translate/regenerate/branch/fork/favorite/citations/reasoning/tools/code/math/errors).
  Assistant text now gets a restrained fade/short-rise on first composition only (stream updates reuse
  that composition; no whole-size animation). Existing scroll-follow logic follows only when already
  at bottom and yields when a user message is anchored. Existing action controls remain wired; visual
  styling audit is still open. Local validation is blocked because this sandbox has no Java/JAVA_HOME;
  GitHub Actions validated commit a5c3bf9 in Debug APK run 49055784358 (build job succeeded).
- **Phase D — polish**: remaining 02/06 specifics, brand/ docs updated to AURORA X (old Spark X
  SVGs/build_icons.py now obsolete; launcher uses vectors).

### Git-recovery note (this session)
Sandbox was re-cloned: local branch pointer had reset to base f518b50 while the remote tip was
c83a80c (all prior work, CI-green) and the persisted working tree held the full rebrand + Phase A.
Recovery: `git fetch` + `git reset --soft` (index got confused with spurious renames) -> backed up
the Phase A files to /tmp/aurora_backup -> `git reset --hard c83a80c` -> restored Phase A files.
Result: clean `c83a80c + AURORA foundation` = dfec669. Lesson: always confirm local HEAD vs
`git ls-remote origin <branch>` before committing after a sandbox re-clone.
