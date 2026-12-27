# 01 — Consolidated Evidence Base

Date: 2026-12-27 · Scope: `00-scope.md` · Branch `chore/deps-gradle-9.9.4` @ `455ad44`
Mode: **static repository**. Every visual claim is INFERRED from Compose source and token literals.
No emulator, adb, screenshot, or rendered-pixel measurement exists. Contrast ratios are WCAG 2.1
arithmetic on literal sRGB hex.

## Provenance

Five evidence roles were collected and are kept verbatim as appendices:

| Role | File | Bytes |
|---|---|---|
| Structural | `evidence-structural.md` | 21,935 |
| Visual | `evidence-visual.md` | 30,351 |
| Accessibility | `evidence-a11y.md` | 26,032 |
| Weight & Friction | `evidence-weight.md` | 21,726 |
| Copy & Honesty | **no standalone subagent report** — facts gathered first-hand this session (§8 below and Corrections) |

Four subagent reports are on disk. The fifth role (Copy & Honesty) and a
reconciliation pass over all four were done first-hand with read-only greps
and file reads in the orchestrator session; every fact coming from that pass is
marked **✔first-hand** and supersedes the appendix where they disagree
(§ Corrections). Scoring is orchestrator-only (this file contains no scores).

## Path legend

All paths relative to `app/src/main/kotlin/io/github/mndl27/teldrive/` unless prefixed `res/`:

`Color.kt` / `Theme.kt` / `Type.kt` = `core/ui/theme/` · `OledComponents.kt`, `ServerFlowLayout.kt`,
`ServerSummary.kt` = `core/ui/` · `FilesScreen.kt`, `LoginScreen.kt`, `ServerSetupScreen.kt`,
`SettingsScreen.kt` = `feature/*` · `Nav` = `navigation/TeldriveNavHost.kt`.

---

# Corrections & reconciliations (facts that supersede the appendices)

| # | Contradiction in appendices | Resolved fact | Anchor |
|---|---|---|---|
| C1 | action sheet lists "open/share/**delete/rename**…" (a11y F3) vs. structural table missing them | Action sheet actions are **Download / Cancel download / Open / Share** only. `delete` and `rename` do not exist anywhere in `feature/files/` | `FilesScreen.kt:1550-1736`, wired `:206-236`; grep ✔first-hand |
| C2 | light `segmentedTrack` / `segmentedThumb` / switch track "mapping inferred" (a11y, visual gaps) | Light tokens exist literally: `segmentedTrack = LightSurfaceElevated`, `segmentedThumb = LightSurfaceGrouped`, `switchTrackUnchecked #E9E9EA`, `switchBorderUnchecked #8E8E93`, `shimmerHighlight #F5F5FA` (dark counterpart `:95-102`) | `Color.kt:127-134` ✔first-hand |
| C3 | `OledComponents.kt` 460 vs 461 lines | **460 lines** | `wc -l` ✔first-hand |
| C4 | dynamic-color overlay cited `:49-56` / `:38-59` | Overlay block = **lines 38–55**; `dynamicColor: Boolean = true` at `:38` (default param `:31`), `SDK_INT >= S` gate `:38`, material roles `:43-47`, `accent`/`accentOnElevated`/`accentFill`/`onAccent`/`filterSelectedBg`/`filterSelectedFg` `:50-55` | `Theme.kt:30-55` ✔first-hand |
| C5 | weight report: "No installed-APK size exists" | **MEASURED**: latest GH Pre-release `0.2.0.149-debug` ("@ fb0d352", 2026-12-26) asset `app-debug.apk` = **18,137,049 bytes (17.3 MiB)**. Debug build (applicationIdSuffix `.debug`, unit-test coverage on), unshrunk (`isMinifyEnabled = false`, `app/build.gradle.kts:60`) | `gh release view 0.2.0.149-debug --json assets` ✔first-hand |
| C6 | "0 interactions below 48 dp" (a11y) | Holds as **declared** size; one exception of **undeclared width**: `SecretField` show/hide `TextButton` declares `minHeight = 48.dp` only, text-driven width inside a `trailingIcon` slot | `LoginScreen.kt:670-676` |
| C7 | `IosSwitch(onCheckedChange)` listed as dead prop #3 (structural) | The single call site passes `decorative = true` and the **parent row owns `toggleable` + `Role.Switch`** — correct a11y pattern, not dead code. The callback prop is genuinely never invoked. | `SettingsScreen.kt:292-305`, `:322-326`; `OledComponents.kt:267-281` |
| C8 | "Repeated-pattern groups: 14" header vs. 18 table rows | 18 rows, 14 distinct purposes; the extra 4 are sub-variants of the same affordance families (structural's own gloss) | `evidence-structural.md:155-180` |
| C9 | "Dead-token check: none structurally dead; M3 container/outline tokens never read" | Partly superseded: **M3 default colors DO reach the surface** at many call sites that pass no explicit colors (see §3). The scheme itself is the app's palette (`Color.kt:141-208`), so defaults stay on-palette | listed §3 ✔first-hand |
| C10 | `files_verify_session` cited as a label (a11y) | **Unreferenced** — one of 6 defined-but-unreferenced strings (§8) | grep ✔first-hand |

---

# Per-principle evidence base

## #1 Innovative — feeds: all evidence (judgment)

- Applies standard platform patterns: Material 3 components (`Scaffold`, `OutlinedTextField`, `AlertDialog`, `ModalBottomSheet`), Compose `PullToRefreshBox` (`FilesScreen.kt:755,824`), Navigation 3 (`TeldriveNavHost.kt:100`), adaptive icon with monochrome layer (`res/mipmap-anydpi-v26/ic_launcher.xml`).
- Custom layer on top: iOS-like `IosSegmentedControl` (`OledComponents.kt:126-231`) and `IosSwitch` (`:246-311`), OLED-black palette (dark `background #000000`, `Color.kt:10`), grouped-card surfaces (`OledGroupedCard` `:89`), 560 dp centred content column (`ServerFlowLayout.kt:46`), translucent floating search bar (`FilesScreen.kt:1282-1368`).
- Behavioural patterns: Telegram QR login with in-app QR canvas (`LoginScreen.kt:320-344`), server version probe with legacy/modern detection (`ServerSetupScreen.kt:207-294`), category pills (`FilesScreen.kt:670-743`), in-list download progress (`:1051-1086`).
- No pattern found that is unique versus the peer category (Nextcloud, Material Files, etc. — peer artifacts not inspected, per `00-scope.md`). Gesture vocabulary is minimal: only `BackHandler` (`Nav:162`, `FilesScreen.kt:168`) and `PullToRefreshBox`; zero `pointerInput`/custom gestures/swipe-to-dismiss/composed long-press ✔first-hand.

## #2 Useful — feeds: Structural, Accessibility

- Primary task "set up once, then open folder → find file → download/open":
  - Setup: URL field (`ServerSetupScreen.kt:96`) → Connect → decision card (`:207-294`) → into app. First-run routing forces Setup until a server exists (`Nav` `initialRouteFor` → `AppRoute.Setup()`); Files/Settings unreachable without one ✔first-hand.
  - Browse: entry row tap on a **folder** opens it; tap on a **file** opens the action sheet where Download / Open / Share live (`FilesScreen.kt:948-964`, `:206-236`). One extra tap for a file vs. an "open on tap" row.
  - Entry points: search field, clear, tune (`FilesScreen.kt:1305,1337,1360`); sort/filter via two menus (duplicated — see Structural rows 13).
- Interactive surface: 81 declared interactive call sites / max-simultaneous 2 (Setup), 9 (Login), 12 fixed chrome + 2 per row (Files), 10 (Settings) (Structural Field 1). Regex-only lower count of `.clickable|Button(|.toggleable|.selectable(|IconButton(`: ServerSetup 3, Login 17, Files 23, Settings 10, OledComponents 3 ✔first-hand.
- Full-page retry on load failure (`FilesScreen.kt:359`), load-more retry (`:910`), per-download cancel (`:1167`, `:1640`), read-only file model — no file delete/rename exists (C1) ✔first-hand.
- No decoys found: no ads/analytics/upsell (weight F5, grep); the unreferenced string `files_verify_session` is dead, not a control.
- Every primary action reachable by accessible name: 13/13 icon-only interactive controls carry `contentDescription`; 0 icon-only controls without one (a11y Field 4). 0 declared interactive sizes < 48 dp; 1 undeclared-width exception (C6).

## #3 Aesthetic — feeds: Visual

- Spacing (dp, literal, spacing roles): `[2,3,4,5,6,8,10,12,14,16,20,22,24,28,48,60,96]`. Orphans used once: `3` (`SettingsScreen.kt:499`), `5` (`:565`), `96` (`FilesScreen.kt:271`). Not a strict 4 dp grid.
- Type (sp): sizes `[12,13,14,15,16,17,24,32]`, line heights `[16,18,20,21,22,30,38]`; semantic `TeldriveTextScale` (`Type.kt:48-134`); 3 per-screen overrides bypass the scale (`OledComponents.kt:191-193`, `FilesScreen.kt:736-738`, `SettingsScreen.kt:579-581`); 5 M3 styles unoverridden (`display*`, `headlineMedium`, `titleLarge`) → the confirmation `AlertDialog` title/text render in **M3 defaults, not Inter** (`SettingsScreen.kt:684-690` passes no `Text` style).
- Colour: 62 `Color(0x` literals / 54 unique hex in `Color.kt`; 2 literals outside `Color.kt` (`OledComponents.kt:305`, `LoginScreen.kt:327`); 58 distinct colour values referenced; both themes complete; dynamic-color overlay replaces 6 accent roles on API 31+ (C4).
- Contrast (computed, static tokens; dynamic color unverifiable — see Dual):
  - worst primary text: dark 14.23:1 (`#F5F5F7` on `#242426`), light 16.73:1
  - worst secondary: dark 4.75:1 (`#8E8E93` on `#242426`), light 4.76:1
  - worst rendered text anywhere: 4.55:1 dark red confirm `#FF453A` on `#242426` (`SettingsScreen.kt:686,697`)
  - 33/33 instantiated pairs PASS; 1 non-instantiated defined pair fails (white on `#0A84FF` 3.65:1)
  - non-text: white icon on orange gradient badge 2.06:1 dark, 3.19:1 light (below 3:1); chevron 75% alpha ≈3.7:1
  - disabled (exempt): 2.58:1
- Shape: radii `[4,6,7,8,9,11,12,14,18]` + CircleShape; three overlapping families (18 grouped surfaces, 14 notices/fields/menus, 7–9 segmented internals) + one-offs 6/11/12.
- Elevation: dark = flat (0 dp) + 0.5 dp hairline borders (`OledComponents.kt:111`); light = `4.dp` floating bar (`FilesScreen.kt:1287,1368`), 1–1.5 dp thumb shadows (`OledComponents.kt:170,303`). No tonalElevation anywhere.
- M3 default-color call sites that render scheme defaults rather than explicit token colors (`Scaffold`, `OutlinedTextField`, `Button`, `TextButton`, `DropdownMenu`, `Surface` without explicit colors): `ServerFlowLayout.kt:34`; `OledComponents.kt:89`; `LoginScreen.kt:105,254,267,280,427,477,515,529,650,670,724,749`; `Nav:349`; `ServerSetupScreen.kt:96,160,193,276`; `SettingsScreen.kt:170,692,704`; `FilesScreen.kt:273,359,529,844,871,889` ✔first-hand. (Scheme is the app palette → not foreign colours, but not the custom `TeldriveColors` tokens either.) The two most consequential modals **are** explicitly themed: `AlertDialog` `SettingsScreen.kt:686-688`, `ModalBottomSheet` `FilesScreen.kt:212-214`.
- Launcher identity ✔first-hand: adaptive icon = white checkmark (`#FFFFFF`, path `M32,58 L50,76 L76,37 L68,32 L50,61 L40,51 Z`) on deep blue `#006494`; monochrome layer = same checkmark (`res/drawable/ic_launcher_foreground.xml`, `ic_launcher_background.xml`, `mipmap-anydpi-v26/ic_launcher.xml`). Blue `#006494` is not a palette token (palette dark accent `#0A84FF` / light `#005BB8`) — no separate brand-token link.
- Window theme minimal: only window/status/nav colors (`res/values/themes.xml:3-9`, `values-night/themes.xml:3-9`); no splash screen anywhere (`windowSplashScreen|Theme.SplashScreen|postSplashScreen` → 0) ✔first-hand.

## #4 Understandable — feeds: Structural, Copy, Accessibility

- Structure: Setup = icon/title/helper/field/primary button; Login = title, server summary card with Edit-server, method tabs, one grouped card with the method body, primary `SignInButton`; Files = utility row (status/back + more + settings), title, category pills, list, floating search bar, action sheet on file tap; Settings = back bar, title, server hero card, "Appearance"/"Local data"/"Account" sections, footer (`SettingsScreen.kt:240,332,345,390`). No `TopAppBar` anywhere (grep 0); custom utility rows only.
- Landmarks: 6 `semantics { heading() }` sites (`LoginScreen.kt:95`, `ServerSetupScreen.kt:82`, `SettingsScreen.kt:192`, `:601`, `FilesScreen.kt:307`, `:1498`); `liveRegion` via `announceChanges()` (`ServerFlowLayout.kt:56`); `mergeDescendants` in 3 places; `selectableGroup` on segmented control (`OledComponents.kt:206`).
- Back affordance: Settings has an explicit back bar (`SettingsScreen.kt:405-436`); Files has a parent chevron row when nested (`FilesScreen.kt:489-519`) and a `BackHandler` (`:168`); Setup and Login are system-back only (and Setup blocks back while saving in edit mode, `Nav:162`).
- Jargon present in user-facing strings (`res/values/strings.xml`): `login_key_or_token` "Key or Token" (:50), `login_api_key_option` "API Key" (:101), `login_bearer_option` "Bearer JWT" (:102), `login_api_key` (:103), `login_bearer` "Bearer token" (:104), `login_api_key_header` "Sent in the X-Api-Key header." (:105), `login_bearer_header` "Sent in the Authorization: Bearer header." (:106), `login_verify_password` "Verify password", `login_phone_verify` "Verify code", `files_auth_api_key`/`files_auth_bearer`, `settings_dynamic_color` "Dynamic color" (:231).
- Plain clear controls: `files_search_hint` "Search files and folders" (:174), `files_search_options` "Search scope and sort" (:176), `files_search_scope_folder` "This folder" (:179), `files_search_scope_drive` "Whole drive" (:180), `files_sort_*` (:180-187), `files_no_results` "No files match" (:205), `files_empty_folder` "No files in this folder" (:145), `setup_cancel_cd` "Cancel connection check" (:13), `files_clear_search` "Clear search" (:175), `files_status_connected_cd` (:197).
- First-run clarity: correct default route by session state; `reconcileNavigationStack` resets stack when gate root changes ✔first-hand.
- Focus order: default composition order; no explicit grouping except segmented control; bottom search overlay traversal position not statically determinable (a11y F2).
- Ambiguity candidates: "Key or Token" vs "API Key"/"Bearer token" dual naming inside the same tab; "Verify" used for session check (`SettingsScreen.kt:547`), password submission, and phone-code submission — one verb, three meanings.

## #5 Unobtrusive — feeds: Structural, Visual

- Dark surface model: pure `#000000` background, flat cards `#161618`, elevated `#242426`, no shadows, hairline dividers (`Color.kt:10-15`, `OledComponents.kt:111`).
- Chrome at rest: Files keeps a 4-item utility row, title, a 7-pill filter row, and a translucent floating search pill + tune button over the list (`FilesScreen.kt:288-404`). Settings/Login/Setup are single-column, ≤560 dp wide.
- Content priority: files list rows `heightIn(min = 60.dp)` (`FilesScreen.kt:948`); icon badges 44–48 dp (`ServerSummary.kt:50-51`).
- Motion: 0 animations once idle (weight F4); the one infinite animation is the loading shimmer and only while loading (see #9). No splash animation, no animated visibility transitions except nav slide/fade (`Nav:108-143`).
- Interruptions on initial load: 0 (weight F5); no dialogs, snackbars, permission prompts or badges without a tap; only the `RestoringSession` gate.
- Modal UI only on user action (`AlertDialog` after Settings tap; `ModalBottomSheet` after file tap) — both explicitly themed (see #3).

## #6 Honest — feeds: Copy (first-hand)

- No marketing superlative found in `strings.xml`; no dark patterns: sign-out, server change, and clear-download-records all confirm first (`SettingsConfirmationAlert` `SettingsScreen.kt:649-712`, wired `:340,353,364`), body copy precise:
  - `files_sign_out_body` (:138) "You will need to sign in again… Your saved server URL will be kept."
  - `files_change_server_body` (:141) "Changing servers signs you out and returns you to server setup."
  - `settings_clear_download_records_body` (:234) "Clears “Downloaded” markers in this folder view. Files in Downloads are not deleted."
  - cancel labels neutral (`files_keep_signed_in`, `files_stay_signed_in`, `setup_cancel`); confirm colour accent for the non-destructive clear, `colors.red` for destructive sign-out/reset (`SettingsScreen.kt:697`).
- Error copy states what happened + what to do; version mismatch names the exact versions (`setup_error_version`, `setup_legacy_version`, `setup_unknown_title` "Version could not be verified").
- Footer claim true: `settings_footer` "Teldrive · v%1$s · Open Source" (:224); FOSS tree, no analytics/ads.
- Label→behaviour: label "Dynamic color" exists (`settings_dynamic_color`, :231) and its row is **not gated by an SDK check** in Settings — on API 26–30 the `Theme.kt` overlay is SDK-gated off (`Theme.kt:38`), so the toggle is inert there ✔first-hand. (Honesty-adjacent: the control is offered where the platform cannot honour it; label is not false, the affordance is.)
- `files_verify_session` (:string) unreferenced — no label mismatch, just dead copy.
- 6 unreferenced strings total (see #8): `files_checking_session`, `files_placeholder`, `files_root_label`, `files_sort_current`, `files_verify_session`, `login_version`; 0 referenced-but-missing ✔first-hand.

## #7 Long-lasting — feeds: all (judgment)

- Visual language facts: 12/14/18 dp radius families, 13/14/16/17/24/32 sp scale, Inter + JetBrains Mono (bundled TTFs, `Type.kt:17-29`), iOS-style grouped cards/segmented/switch, Material 3 Expressive components, dynamic colour default-on (`Theme.kt:38`).
- Dated-trend candidates: iOS-mimicry of switch/segmented controls; Material 3 Expressive defaults (core M3 components used in `Scaffold`/`TextField`/`AlertDialog`); wallpaper-driven dynamic colour changes the accent year-to-year and per device.
- Long-lived signals: OLED-black palette, flat hairline borders, no skeuomorphism, no gradients except one status badge (`SettingsScreen.kt:312-315`).

## #8 Thorough — feeds: Visual (states), Accessibility

States (from Visual F5 / a11y):
| Screen | Empty | Loading | Error | Success | Focus | Disabled |
|---|---|---|---|---|---|---|
| Files | PRESENT (incl. filtered-empty, `FilesScreen.kt:780-784`) | PRESENT (shimmer, load-more, pull) | PRESENT (4 kinds) | PRESENT | MISSING (strict) | PRESENT |
| Login | MISSING | PRESENT | PRESENT | MISSING (leaves screen) | MISSING (strict) | PRESENT |
| ServerSetup | MISSING | PRESENT | PRESENT | decision card only (`:207-294`) | MISSING (strict) | PRESENT |
| Settings | MISSING (static screen) | PRESENT | PRESENT | PRESENT | MISSING (strict) | PRESENT |
Totals: Empty 1/4, Loading 4/4, Error 4/4, Success 3/4, Focus 0/4 (strict), Disabled 4/4. Only 1 "empty"-family string exists (`files_empty_folder`).

- Focus/indication: `FocusRequester|focusRequester|focusGroup|focusProperties|focusRestorer|focusable(` → 0; `indication` overrides (`indication = null`, `LocalIndication`) → **0 matches** → Compose's default indication/focus state layer is not suppressed ✔first-hand. Text fields have focus border/cursor (`LoginScreen.kt:708,711`).
- Touch targets: all declared ≥48 dp bar one undeclared width (C6). Undersized visuals with ≥48 dp hit area: header icon 36 dp visual inside 48 dp (`FilesScreen.kt:653`), category pill 32 dp visual (`:725`), segmented track 32 dp visual (`OledComponents.kt:157`), switch 51×31 (`:290`), verify chip 30 dp (`SettingsScreen.kt:559`).
- Text scaling: fontScale ≥1.3 branches at `FilesScreen.kt:268,423,940,1794`, `SettingsScreen.kt:168`; fixed visual heights with `maxLines` caps (pill 1 line in 32 dp, segmented 2 lines in 32 dp, ellipsis at `OledComponents.kt:195`) → at 200% labels ellipsize/clip rather than containers grow.
- Copy hygiene: 6 orphan strings (above); dead props confirmed: `ServerSummary(description)` (`ServerSummary.kt:35,80-82`), `SignInButton(modifier)` (`LoginScreen.kt:719,726`), `IosSwitch(onCheckedChange)` in practice (C7). `ServerFlowLayout(contentPadding)` always default (soft). Unused imports: 0.
- Structural residue: duplicated sort controls in two menus (`FilesScreen.kt:546,601` and `:1437,1474`); same Open/Share pair on two surfaces (row + sheet); Files max nesting depth **18** (`FilesScreen.kt:242→1213`), Login 13, Settings 11, Setup 10, Restoring 3.
- `@OptIn(ExperimentalMaterial3Api)` at 4 sites only, all `FilesScreen.kt:141,240,745,795` ✔first-hand.
- Empty-state render is honest: icon + text with `clearAndSetSemantics{}` on the icon duplicating a decorative purpose (`FilesScreen.kt:770-778`).

## #9 Environmentally friendly — feeds: Weight (measured bundle facts first-hand)

- **Measured** shipped artifact: `app-debug.apk` 18,137,049 B (17.3 MiB) for Pre-release `0.2.0.149-debug` (C5). It is a **debug** build → unshrunk; `isMinifyEnabled = false` also in `release` (`app/build.gradle.kts:60`), no `shrinkResources`, no R8 rules, no baseline profile. Raw pre-AAPT assets total 2,242,281 B, of which **fonts 2,216,872 B** (6 TTFs: 4 Inter weights + 2 JetBrains Mono weights, unsubsetted), drawables 24,721 B, mipmaps 688 B; 0 native libs, no assets dir.
- Dependencies: 21 runtime entries (20 libs + Compose BOM), 31 catalog entries; `material-icons-extended`, `work-runtime`, `coil` catalog-only, not in APK. No analytics/ads.
- Network: Files cold first render = **1** request (`GET /api/files`); Login = 0; Setup = 0; app launch = 0. No telemetry, no prefetch.
- Idle animations: **0** on a settled screen; infinite animations in app code = 1 (`OledShimmerList` `OledComponents.kt:372`, only while `isLoading && entries.isEmpty()`, stops on resolve, hard swap). Framework indeterminate indicators only during load (RestoringSession gate `Nav:359`, loading, QR wait).
- Reduced motion: app-level reads = 0 (`ANIMATOR_DURATION_SCALE`, `MotionDurationScale`, `reduceMotion` → 0 matches) — strict arm: not honored by app; lenient arm: Compose animations follow the platform `MotionDurationScale` → see Dual.
- Dark mode honored: `isSystemInDarkTheme()` default + System/Light/Dark override (`Theme.kt:30`, `TailscaleMode`→ `ThemeMode` in Settings) + `values-night` window colours + OLED-black. Dynamic colour default-on.
- Battery/background: FGS `AuthKeepAliveService` only while an interactive sign-in attempt is live (`START_NOT_STICKY`, low-importance ongoing notification, stopped on completion/cancel/clear); no WorkManager, no AlarmManager, no BOOT receiver, no wakelocks, no periodic refresh; 2 poll loops both gated to active sign-in. Background wakeups while idle: 0.
- Dark surface choice (`#000000` background) is the lowest-power OLED state; there is no light/dark auto dimming beyond that.

## #10 As little design as possible — feeds: Structural

- Inventory: 81 declared interactive call sites (Setup 4 → 2 simultaneous; Login 23 → max 9; Files 42 declared / 12 fixed + 2 per row visible; Settings 12 → 10; Restoring 0). Files alone is ~52% of declared interactive sites.
- Duplicated affordances (removable candidates): sort controls in **two** menus (`FilesScreen.kt:546,601` more-menu; `:1437,1474` tune-menu); Open/Share pair on two surfaces (row `:1022,1032`; sheet `:1654,1672`); download-cancel as two control types (`:1167` icon, `:1640` text); "edit server" entry point appears in 3 places (Login, Settings, confirm dialog); files action sheet adds a second surface for the same per-file actions the row already exposes.
- Decorative / empty-weight elements: 6 dead strings, 3 dead props, icon-only `thumbHeight` segmented internals; 7 category pills always on screen.
- Every remaining element has a named job; the primary flow itself has no decoy step other than the file-tap → sheet → Download/Open (see #2).
- Structural counts: repeated-pattern families 14 (18 rows, C8); max nesting 18 on Files; 0 unused imports; 3 confirmed dead props; 2 soft unused customisation points.

---

# Dual-reading table — runtime-only facts (strict vs lenient)

User-selected methodology (Option C): for facts only a running device could confirm, record
two readings — **strict** = source-proven only; **lenient** = Compose/platform defaults count as
present unless the app suppresses them. The scorecard carries the **lower-scoring** reading into
the verdict and notes divergence.

| # | Fact | Strict reading (source-proven) | Lenient reading (platform default counted) | Principles affected | Divergence effect |
|---|---|---|---|---|---|
| D1 | Focus visibility on clickable rows/buttons/pills | **Absent as designed**: no `FocusRequester`/`focusable`/`onFocusChanged`/focus style anywhere (0 matches); Visual F5 Focus 0/4 | **Present via platform default**: `indication` overrides = 0 → Compose `Modifier.clickable` default interaction source paints ripple + focus state layer; M3 fields show focus border | #8 (main), #2 | #8 strict lower; lenient would raise by up to 1 |
| D2 | Press / touch feedback | Unverified rendered; no explicit feedback styling | Default ripple/state layer present (same grep: 0 suppressions) | #2, #8 | none expected on scores |
| D3 | Reduced motion | **Not honored by app**: 0 reads of animator scale / `MotionDurationScale` / reduce-motion token; shimmer `infiniteRepeatable` runs at system scale | **Honored by platform default**: Compose animations consume the system `MotionDurationScale`; Android "Remove animations" shortens clock-driven tween/spring; infinite shimmer still declared but 0-duration | #9 | #9 strict lower; lenient could raise |
| D4 | Font-scale reflow at 200 % | Static: 1-line pill in 32 dp track and 2-line segmented label in 32 dp track ellipsize (`OledComponents.kt:195`, `FilesScreen.kt:739`); branch at fontScale ≥1.3 exists | Platform text-scale applies; `isLargeFontScale` branches widen allowance to 2 lines (Files/Settings); actual clip not measured | #8, #4 | none expected; stays a "rough" edge |
| D5 | Dynamic-colour contrast on API 31+ | Unverifiable: accent roles come from wallpaper (`Theme.kt:38-55`); static ratio tables hold only when dynamic off / API <31 | Platform dynamic scheme is tonal by construction; treat as passing | #3, #8 | Static palette still passes both arms (worst 4.55:1); no score divergence |
| D6 | On-device behaviour (launch, rotation, edge-to-edge, IME, system back) | Unverified — no device (AGENTS.md) | Platform defaults only; app calls `enableEdgeToEdge` (`MainActivity`) | none (not scored) | always reported unverified |

---

# Known gaps (union of the four appendix gap lists, deduplicated)

1. No rendered evidence of any kind (device, emulator, screenshot, pixel, TalkBack); `AGENTS.md` forbids local builds and device access. On-device UAT is the user's manual step.
2. All contrast figures are arithmetic on literals; alpha composites were computed over assumed backgrounds; real compositing depends on scroll content.
3. Dynamic colour can invalidate every accent ratio on API 31+ (D5).
4. Time-to-interactive has no measurement and no baseline profile; only a static estimate (~0.4–1.5 s skeleton, ~0.5–2.5 s populated row).
5. Traversal order of the bottom search overlay vs. list rows is z-order dependent, not statically determinable.
6. Resource themes cover window colours only; no XML design tokens exist outside Compose.
7. `stateDescription`/`onClickLabel` string values were not exhaustively expanded (except the spot-listed ones).
8. APK size measured only for the **debug** Pre-release asset; a release APK does not exist yet and both configs ship unshrunk.
9. Files row counts are data-dependent (100-entry page); per-frame visible interactive counts cannot be fixed.
10. Peer-product reference artifacts were not inspected for #1/#7 comparison.

---

# Appendix — original evidence files (verbatim, unchanged)

- `evidence-structural.md` — Structural (81 interactive call sites, depth, patterns, dead props)
- `evidence-visual.md` — Visual (spacing/type/colour/contrast/states/radius, all INFERRED)
- `evidence-a11y.md` — Accessibility (contrast matrices, focus, landmarks, touch targets, text scale)
- `evidence-weight.md` — Weight & Friction (deps, assets, network, idle animation, polling)
- Copy & Honesty evidence = §#6 above + Corrections rows C1, C9, C10 (first-hand, no separate file).

Where an appendix conflicts with a Corrections row, the Corrections row wins.
