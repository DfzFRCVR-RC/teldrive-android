# Evidence: Weight & Friction (Rams #9 — environmentally friendly)

Date: 2026-12-27 · Branch `chore/deps-gradle-9.9.4` @ `455ad44`
Collector role: facts only. No scores, no design opinion.

> **No measurement exists for this audit.** Per `AGENTS.md`, no local gradle build
> is permitted and there is no device/emulator on this host. Every size and timing
> figure below is a **STATIC ESTIMATE** from source declarations, or a **MEASURED**
> raw file byte count taken with `du -b` / `wc -c`. Nothing here was measured
> on a running app, an APK, or a device.

---

## Sources consulted

| Source | Path | Status |
|---|---|---|
| Build script | `app/build.gradle.kts` | read in full (331 lines) |
| Version catalog | `gradle/libs.versions.toml` | read in full (109 lines) |
| Manifest | `app/src/main/AndroidManifest.xml` | read in full (69 lines) |
| Nav host | `app/src/main/kotlin/.../navigation/TeldriveNavHost.kt` | read in full (372 lines) |
| Shared components | `app/src/main/kotlin/.../core/ui/OledComponents.kt` | read in full (461 lines) |
| Files screen | `app/src/main/kotlin/.../feature/files/FilesScreen.kt` | read in full (2096 lines) |
| Files VM | `app/src/main/kotlin/.../feature/files/FilesViewModel.kt` | read in full (651 lines) |
| Login screen | `app/src/main/kotlin/.../feature/auth/LoginScreen.kt` | read in full (866 lines) |
| Login VM | `app/src/main/kotlin/.../feature/auth/LoginViewModel.kt` | read in full (844 lines) |
| Theme | `app/src/main/kotlin/.../core/ui/theme/Theme.kt` | read in full (67 lines) |
| Activity | `app/src/main/kotlin/.../MainActivity.kt` | read in full (73 lines) |
| App root | `app/src/main/kotlin/.../TeldriveApp.kt` | read in full (38 lines) |
| Session gate | `app/src/main/kotlin/.../core/session/SessionManager.kt` | read in full (207 lines) |
| Keep-alive FGS | `app/src/main/kotlin/.../core/keepalive/AuthKeepAliveService.kt` | read in full (83 lines) |
| Setup VM | `app/src/main/kotlin/.../feature/setup/ServerSetupViewModel.kt` | read (head + state init) |
| File repositories | `ModernFileRepository.kt`, `LegacyFileRepository.kt` | `listFolder` read in full |
| API interfaces | `data/remote/*Api.kt` | endpoint annotations enumerated |
| Night theme | `app/src/main/res/values-night/themes.xml` | read in full (11 lines) |
| Fonts | `app/src/main/res/font/` | 6 files, `du -b` |
| Drawables / mipmaps | `app/src/main/res/drawable/`, `mipmap-anydpi-v26/` | enumerated, `du -b` |

Pattern sweeps over `app/src/main`: animation APIs, `delay(`, polling / `while (true)`
/ WorkManager / AlarmManager / `postDelayed`, `ANIMATOR_DURATION_SCALE` /
`durationScale` / `MotionDurationScale`, `isSystemInDarkTheme`, baseline profiles.

---

## Field 1 — Bundle weight

"Initial JS bytes" is **NOT APPLICABLE** — native Kotlin/Compose Android app, no
web runtime, no JS bundle. Android equivalents below.

### 1a. Declared dependency count

| Metric | Count | Method | Confidence |
|---|---|---|---|
| Runtime `implementation` entries | **21** — 20 libraries + 1 BOM (`platform(...)`) | `app/build.gradle.kts:298–318`; BOM at `:300` | MEASURED (source) |
| Libraries declared in version catalog | **31** | grep `libs.versions.toml` | MEASURED (source) |
| Compose-family runtime libraries | **7** — compose-bom `:300`, compose-ui `:301`, ui-tooling-preview `:302`, material3 `:303`, lifecycle-runtime-compose `:304`, lifecycle-viewmodel-compose `:305`, lifecycle-viewmodel-navigation3 `:306` | `app/build.gradle.kts:298–318` | MEASURED (source) |
| Compose catalog entries incl. unused | **6** — bom `:60`, ui `:61`, ui-tooling `:62`, ui-tooling-preview `:63`, material3 `:64`, **`material-icons-extended :65` (declared, never referenced)** | `libs.versions.toml` | MEASURED (source) |
| Debug-only | 1 (`ui-tooling`, `app/build.gradle.kts:320`) — not in release APK | source | MEASURED |
| Test-only | 4 libs + 1 JVM okhttp jar (`:322–329`) — not in APK | source | MEASURED |

`material-icons-extended` is catalog-only; the app does not bundle the
multi-MB icon font. `work-runtime-ktx` (`libs.versions.toml:98`) and
`coil-compose` / `coil-network-okhttp` (`:100–101`) are catalog-only too —
**no WorkManager, no Coil in the APK.**

### 1b. Bundled font files (MEASURED bytes)

| File | Bytes |
|---|---|
| `app/src/main/res/font/inter_bold.ttf` | 420,428 |
| `app/src/main/res/font/inter_medium.ttf` | 417,300 |
| `app/src/main/res/font/inter_regular.ttf` | 411,640 |
| `app/src/main/res/font/inter_semibold.ttf` | 419,744 |
| `app/src/main/res/font/jetbrains_mono_medium.ttf` | 273,860 |
| `app/src/main/res/font/jetbrains_mono_regular.ttf` | 273,900 |
| **Font total** | **2,216,872** |

6 TTFs, no subsetting, no variable-font consolidation — four Inter weights plus
two JetBrains Mono weights, full binaries.

### 1c. Drawable / mipmap weight (MEASURED bytes)

| Group | Files | Bytes |
|---|---|---|
| `res/drawable/` vector XML (incl. `ic_launcher_background`, `ic_launcher_foreground`) | 29 | 24,721 |
| `res/mipmap-anydpi-v26/ic_launcher.xml` + `ic_launcher_round.xml` | 2 | 688 |
| **Drawable total** | **31** | **25,409** |

No density-specific mipmap dirs — adaptive-icon XML only. No `.png` / `.webp` /
`.jpg` / `.otf` anywhere under `app/src/main`.

### 1d. Bundled asset weight

**Total bundled raw asset weight = 2,242,281 bytes**
(2,216,872 fonts + 24,721 drawables + 688 mipmaps).

Method: `du -b` / `wc -c` on the packed source files. This is the **pre-AAPT**
figure; TTFs can compress inside the APK zip and vector XML compiles to binary
XML, so the packaged weight is ESTIMATED to sit in the same order of magnitude
but is not equal to this number. Strings, dimens, styles, colors compiled into
`resources.arsc` are **not** included.

No `app/src/main/assets/` directory exists — **zero** bundled model files, zero
seed databases, zero JSON payloads, zero offline caches.

### 1e. APK-influencing build facts

| Fact | Value | File:line |
|---|---|---|
| R8 / minify on release | **`isMinifyEnabled = false`** — no shrink, no obfuscate | `app/build.gradle.kts:60` |
| Resource shrinking | **absent** — no `isShrinkResources` | — (grep) |
| `proguardFiles` / R8 rules | **absent** — the `"proguard-rules.pro"` string at `:143` sits inside `openapiGeneratorIgnoreList` (a codegen ignore), not an R8 config | `app/build.gradle.kts:143` |
| `dependenciesInfo` in APK / bundle | **disabled** — `includeInApk = false`, `includeInBundle = false` | `:68–71` |
| `resourceConfigurations` locale filter | **absent** | — (grep) |
| `ndk.abiFilters` / `packaging.noCompress` | **absent** — no app-owned native libs | — (grep) |
| Baseline profile | **absent** — no `baseline-prof*`, `*.prof`, `*.profm` in tree | — (find) |
| Debug build | `.debug` suffix, no minify | `:55–58` |

Release APK is an **unshrunk** build: every reachable/unreachable class from all
21 runtime libs stays in dex, and unused `values`/drawable XML stays in
`resources.arsc`.

---

## Field 2 — Network requests

### 2a. First render — Files screen (primary view)

Trace: `TeldriveNavHost.kt:224–247` constructs `FilesViewModel` → `FilesScreen.kt:157`
`LaunchedEffect(Unit) { model.start() }` → `FilesViewModel.kt:147–151` `start()` →
`:150` `loadCurrentPage(append = false, isRefresh = false)` → `:509–515`
`fileRepository.listFolder(...)`.

| # | Endpoint | Call site | Count on first render |
|---|---|---|---|
| 1 | `GET /api/files` — legacy `operation=list`, `path=/` (`LegacyFilesApi.kt:27`) | `FilesViewModel.kt:509–515` → `LegacyFileRepository.kt:75–94` | **1** |
| 1′ | `GET` modern `listFiles`, `limit=100` (generated `FilesApi`) | `FilesViewModel.kt:509–515` → `ModernFileRepository.kt:76–87` | **1** (same slot; only one API family is active per server) |
| 2 | Conditional legacy root-id probe `listFolder(folderId = null, FolderQuery())` | `FilesViewModel.kt:486–505` | **0** on cold first render — guarded by `needsLegacyRootFolderId` (`:456–461`), which requires a non-blank `ThisFolder` search; **1** extra only on that path |

**Distinct network calls on cold first render of Files: 1** (`GET /api/files`).
No session verify from `start()` (`verifySession()`, `:566`, is user-tap only),
no avatar fetch, no prefetch, no telemetry, no second parallel listing.
`PAGE_LIMIT = 100` for both families (`ModernFileRepository.kt:204`,
`LegacyFileRepository.kt:198`).

### 2b. First render — Login

`LoginViewModel` `init { }` (`LoginViewModel.kt:142–144`) only consumes the
session-expired flag — **no network**. `startQrSignIn()` (`:171–222`),
`submitPhoneNumber()` (`:352`), `submitPersonalCredential()` (`:709`) are all
user-initiated. **Distinct network calls on first render of Login: 0.**
After a Telegram sign-in starts: QR start `POST` then repeated
`POST v1/auth/telegram/qr/poll` (`ModernAuthManualApi.kt:16`) — see Field 7.

### 2c. First render — Server setup

`ServerSetupViewModel` state init (`ServerSetupViewModel.kt:76–84`) computes a URL
preview string only; the version probe (`GET version`, `LegacyVersionApi.kt:8`) fires
from input handling, not `init`. **Distinct network calls on first render: 0.**

### 2d. App launch, before any screen

`TeldriveApp.onCreate()` (`TeldriveApp.kt:26–37`) builds `DefaultAppContainer`
only — no network. `SessionManager` `init` (`SessionManager.kt:50–57`) reads
DataStore snapshots on the IO dispatcher. `TeldriveNavHost` shows `RestoringSession`
(`:71–74`, `:347–371`) while `SessionState.Loading`. **App-launch requests = 0**
until the Files screen composes.

**Primary-view summary: 1 network request on cold first render.**

---

## Field 3 — Time-to-interactive

**ESTIMATED. No measurement exists.** No instrumentation, no macrobenchmark module,
no baseline profile, no device on this host; the figure below is static reasoning,
not a stopwatch.

Method: sum synchronous work from `Application.onCreate` to the first painted Files
frame, plus the async gate before `listFolder` can issue.

| Phase | Work | Estimate |
|---|---|---|
| `TeldriveApp.onCreate` | `DefaultAppContainer(this)` builds OkHttp/Retrofit/DataStore/Tink handles; Tink vault init reads a keyset | ~80–200 ms (ESTIMATED) |
| `MainActivity.onCreate` | `enableEdgeToEdge`, `setContent`, first composition of `TeldriveTheme` + `TeldriveNavHost` | ~150–450 ms cold (ESTIMATED) |
| Session-restore gate | `combine(profileStore.snapshot, credentialStore.snapshot)` must emit → `refresh()` → `SessionState` leaves `Loading`; DataStore first read + Tink key decrypt of the credential | **~50–300 ms** (ESTIMATED) — dominant variable; user sees `RestoringSession` + spinner (`TeldriveNavHost.kt:347–371`) for its duration |
| Files first frame | `FilesViewModel` constructed, `start()` issued, shimmer branch renders (`FilesScreen.kt:340–347`) | ~0 ms to skeleton, network RTT to first row |
| Network RTT | One `GET /api/files`, `limit=100`; payload scales with 100 entries | **network-bound**, ~100–800 ms LAN/WAN (ESTIMATED, server-dependent) |

**Composite TTIT ESTIMATE: ~0.4–1.5 s to first painted skeleton; ~0.5–2.5 s to
first populated row** on a mid-range device. Both ends are ESTIMATES from static
reasoning. No systrace, no Macrobenchmark `StartupTimingMetric`, no baseline profile.

One measurable constant near the path: `MainActivity` retries a failed settings
read with `delay(1_000L)` per `IOException` (`MainActivity.kt:37–45`) — an
ESTIMATED +1 s per failed read, not on the happy path.

---

## Field 4 — Idle animations

Sweep: `rememberInfiniteTransition`, `animateFloatAsState`, `animateDpAsState`,
`animateColorAsState`, `AnimatedVisibility`, `Crossfade`, `AnimatedContent`,
`animateContentSize`, `tween(repeatCount)`, shimmer, splash.

### Runs with no user action

| # | Type | What | File:line | When |
|---|---|---|---|---|
| 1 | `rememberInfiniteTransition` + `infiniteRepeatable(tween 1200 ms, Restart)` + `animateFloat` 0→1 + linear-gradient brush | **`OledShimmerList`** — 6 placeholder rows (`rowCount = 6`) sweeping indefinitely | `OledComponents.kt:372`, `:374–383`, `:384–389`, `:407–417`, `:422–460` | Files first render while `isLoading && entries.isEmpty()` (`FilesScreen.kt:340–347`, call `:346`); stops on resolve |
| 2 | `CircularProgressIndicator` (framework indeterminate) | **`RestoringSession`** gate | `TeldriveNavHost.kt:359–362` | Session-restore window only |

**Idle-animation count on a fully loaded, settled screen: 0.** Once entries arrive
the shimmer branch condition fails (`FilesScreen.kt:340`) and nothing animates;
there is no `AnimatedVisibility` fade-out, the shimmer is a hard swap.

### State-change only (not idle)

| Type | Where | File:line |
|---|---|---|
| `animateDpAsState` spring | `IosSegmentedControl` thumb | `OledComponents.kt:145–149` |
| `animateColorAsState` tween 180 + `animateDpAsState` spring | `IosSwitch` | `OledComponents.kt:254–258`, `:260–264` |
| slide tween 280 ms + `fadeIn`/`fadeOut` 220 ms | Nav transitions | `TeldriveNavHost.kt:108–143`, constants `:306–307` |
| determinate / indeterminate `LinearProgressIndicator` | download + load-more | `FilesScreen.kt:1051–1061`, `:1074–1078`, `:1604–1614`, `:1627–1631` |
| indeterminate `InlineProgress` | QR wait, button busy | `LoginScreen.kt:244`, `:737` |

**Infinite/idle animations in app code: 1** (`OledShimmerList`,
`OledComponents.kt:372`) plus framework indeterminate indicators that run only
during load. No `AnimatedVisibility`, `Crossfade`, `AnimatedContent`,
`animateContentSize`, or splash animation anywhere in app source.

---

## Field 5 — Interruptions on initial load

Audited launch path: `Application.onCreate` → `MainActivity.onCreate` → `setContent`
→ `TeldriveNavHost` session gate (`:71–98`) → `initialRouteFor` (`:319–325`).

| Surface | Fires on load? | File:line |
|---|---|---|
| Dialogs (`AlertDialog` / `ModalBottomSheet`) | **No.** `activeDialog` defaults `null`; only a user menu tap calls `requestDialog(...)`; sheet opens on file tap | `FilesViewModel.kt:97`, `:591`; `FilesScreen.kt:206–236` |
| Snackbars | **No.** Inline transient card with one-shot `delay(4_000)` clear, only after a user action | `FilesScreen.kt:1833–1848` (`:1839`) |
| Permission prompts | **No at launch.** `WRITE_EXTERNAL_STORAGE` (`AndroidManifest.xml:9–11`, `maxSdkVersion=28`) requested only on download attempt, API≤28, state `NeedsPermission` | `FilesScreen.kt:158–166`; `FilesViewModel.kt:336–338` |
| `POST_NOTIFICATIONS` prompt | **Not declared, not requested** | `AndroidManifest.xml` (grep) |
| Badges without user action | **None.** `SettingsIconBadge` is a glyph container, not a count badge | `OledComponents.kt:313–359` |
| Session-expired notice | Inline non-modal `SessionNotice`, appears without a tap **only after a 401-triggered sign-out** | `LoginScreen.kt:100–103`; `LoginViewModel.kt:142–144` |
| Blocking load state | `RestoringSession` full-screen `Surface` + spinner during session restore — a gate, not a dismissible modal | `TeldriveNavHost.kt:347–371` |

**Initial-load interruption count (dialogs + snackbars + permission prompts +
badges shown without user action): 0.**

The only launch-time UI imposed without a tap is the `RestoringSession` gate.

---

## Field 6 — Resource conservation

### 6a. System dark mode honored? **YES**

| Mechanism | Present | File:line |
|---|---|---|
| `isSystemInDarkTheme()` | Yes | `Theme.kt:30`, `MainActivity.kt:48` |
| `values-night/` qualifier | Yes — `res/values-night/themes.xml` sets window/`colorBackground` `#000000`, `windowLightStatusBar=false` | `values-night/themes.xml:3–9` |
| User override System / Light / Dark | Yes — `ThemeMode` | `MainActivity.kt:49–54`; `SettingsStore.kt` `themeMode` |
| Android 12+ dynamic color | Yes — default `true`, `dynamicDarkColorScheme` / `dynamicLightColorScheme` | `Theme.kt:31`, `:38–41`; toggle `SettingsScreen.kt:290,296,317,323` |
| Dark scheme branch | `if (darkTheme) OledTeldriveColors/DarkColorScheme else Light…` | `Theme.kt:34–35` |

Default `ThemeMode.System` → `isSystemInDarkTheme()`. The OLED-black dark
background (`values-night/themes.xml:4–5`) is the lowest-power dark state an OLED
panel can render. `ThemeMode` is user-overridable from Settings.

### 6b. Reduced-motion equivalent respected? **NO**

| Check | Result |
|---|---|
| `Settings.Global.ANIMATOR_DURATION_SCALE` read | **zero matches** |
| `Settings.Global.TRANSITION_ANIMATION_SCALE` read | **zero matches** |
| Compose `MotionDurationScale` / `LocalMotionDurationScale` read | **zero matches** |
| `reduceMotion` / `reducedMotion` / `prefers` token | **zero matches** |
| App-level "reduce animations" setting | **absent** in `SettingsStore` / `SettingsScreen` |

No app code reads any platform animator-duration-scale setting in
`app/src/main/kotlin` or `app/src/main/res`. **App-authored reduced-motion
support = none. Reduced-motion honored: NO.**

### 6c. Battery / background restrictions

| Fact | Value | File:line |
|---|---|---|
| Foreground service declared | **Yes** — `.core.keepalive.AuthKeepAliveService`, `foregroundServiceType="dataSync"`, `exported="false"` | `AndroidManifest.xml:40–43` |
| FGS permissions | `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_DATA_SYNC` | `AndroidManifest.xml:13–14` |
| FGS lifetime | **Only while an auth attempt is live** — started from `keepAwake` lambda wired at `TeldriveNavHost.kt:201–204`, invoked from `LoginViewModel.startQrSignIn` (`:200`) / `requestPhoneCode` (`:552`); stopped in `onCleared` (`:147`), cancel (`:677`), completion (`:802`) | — |
| FGS restart mode | `START_NOT_STICKY` | `AuthKeepAliveService.kt:44` |
| FGS notification | Ongoing, `IMPORTANCE_LOW`, `setOnlyAlertOnce(true)` | `AuthKeepAliveService.kt:29–33`, `:64–65` |
| Boot receiver | **None** (no `BOOT_COMPLETED`) | `AndroidManifest.xml` (grep) |
| WorkManager / JobScheduler | **None** | grep |
| Wakelocks | **None** | grep |
| Battery-optimization exemption request | **None** (no `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`) | `AndroidManifest.xml` |

The FGS is scoped to the interactive Telegram sign-in and tears down after it;
it is not a standing worker. `allowBackup="false"` (`AndroidManifest.xml:30`)
keeps the credential vault out of cloud backup.

---

## Field 7 — Polling / interval timers / background wakeups

| # | Mechanism | Where | Interval | Runs when |
|---|---|---|---|---|
| 1 | **Telegram QR poll loop** `while (true)` | `ModernAuthRepository.kt:301–339`; interval `:95` (`2_000L`); loop `:304`; failure cap `:335`; backoff `:339`; `MAX_TRANSIENT_POLL_FAILURES = 30` / `MAX_TRANSIENT_POLL_DELAY_MS = 10_000L` `:523–524`; endpoint `POST v1/auth/telegram/qr/poll` `ModernAuthManualApi.kt:16` | **2 s** base, backoff to **10 s** | Only while a QR sign-in attempt is active (`LoginViewModel.kt:208–211`); cancelled on success/failure/cancel/tab-switch |
| 2 | **Legacy phone-code poll loop** `while (true)` | `LegacyAuthRepository.kt:176` | server/backoff driven | Only during an active legacy phone sign-in |
| 3 | Streaming download copy `while (true)` | `StreamDownloader.kt:58` | none — reads to EOF | Only during a user download; not a timer |
| 4 | Search debounce — one-shot `delay(400L)` | `FilesViewModel.kt:179–184`, `SEARCH_DEBOUNCE_MS` `:648` | once per keystroke burst | User typing only |
| 5 | Transient notice auto-clear — one-shot `delay(4_000)` | `FilesScreen.kt:1839` | once | User action aftermath |
| 6 | Settings-read retry — `delay(1_000L)` per `IOException` | `MainActivity.kt:37–45` | until non-IO error | Only on settings-read failure |
| 7 | UI feedback dismiss `delay` | `SettingsScreen.kt:112` | once | User action aftermath |

**Repeating polling loops: 2** (QR poll `ModernAuthRepository.kt:304`; legacy phone
poll `LegacyAuthRepository.kt:176`), **both gated to an active interactive sign-in
and cancelled when it ends**. No interval timer, no periodic refresh, no WorkManager
periodic work, no `AlarmManager`, no `Handler.postDelayed`, no
`scheduleAtFixedRate`, no BOOT receiver, no background sync.

**Background wakeups while idle (signed in, foreground, no interaction): 0.**

---

## Known gaps

1. **No installed-APK size exists.** Field 1 is raw source-file bytes. The real
   debug/release APK size was not measured (no local build per `AGENTS.md`, no
   CI-artifact download in this pass). An unshrunk release APK with 21 runtime libs
   will be materially larger than 2.24 MB; the delta is dex + framework code, not assets.
2. **No TTIT measurement.** Field 3 is static reasoning; no profiler, macrobenchmark,
   or baseline profile in the tree.
3. **`values-night` covers only the Android window theme**, not Compose colors.
   Compose re-derives dark colors from `isSystemInDarkTheme()` in `Theme.kt`, so the
   night resource is not the sole dark-mode mechanism (verified, not a gap).
4. **`SettingsStore` / `SettingsScreen` theme lines** were verified in the
   pre-compaction pass, not re-read here.
5. **Legacy vs modern:** both emit one list call on first render, but only one API
   family is active per configured server (`ServerApiFamily`), so the count is 1.
6. **Framework indeterminate indicators** animate on Compose's own motion clock; no
   app-level reduced-motion check exists to suppress them.
7. **`resources.arsc`-bound weight** (strings, styles, dims) is outside the 2.24 MB
   asset total.
8. **Network byte volume not estimated.** Field 2 counts requests, not payloads;
   the single 100-entry Files payload dominates the first-screen transfer but its
   byte size depends on server data and was not modeled.
