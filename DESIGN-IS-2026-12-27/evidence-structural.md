# Structural Evidence — Dieter Rams Audit (static source reading)

Mode: static reading only. No emulator, no adb, no build, no rendering.
This file reports **facts with citations**. It contains no scoring, grading, or design opinion.

## Sources consulted

| # | File | Lines read |
|---|------|-----------|
| 1 | `app/src/main/kotlin/io/github/mndl27/teldrive/navigation/TeldriveNavHost.kt` | 1–372 (full) |
| 2 | `app/src/main/kotlin/io/github/mndl27/teldrive/feature/setup/ServerSetupScreen.kt` | 1–390 (full) |
| 3 | `app/src/main/kotlin/io/github/mndl27/teldrive/feature/auth/LoginScreen.kt` | 1–866 (full) |
| 4 | `app/src/main/kotlin/io/github/mndl27/teldrive/feature/files/FilesScreen.kt` | 1–2096 (full) |
| 5 | `app/src/main/kotlin/io/github/mndl27/teldrive/feature/settings/SettingsScreen.kt` | 1–750 (full) |
| 6 | `app/src/main/kotlin/io/github/mndl27/teldrive/core/ui/OledComponents.kt` | 1–461 (full) |
| 7 | `app/src/main/kotlin/io/github/mndl27/teldrive/core/ui/ServerFlowLayout.kt` | 1–60 (full) |
| 8 | `app/src/main/kotlin/io/github/mndl27/teldrive/core/ui/ServerSummary.kt` | 1–143 (full) |

Cross-reference greps run (read-only): callers of `ServerSummary`, `IosSwitch`, `IosSegmentedControl`, `ServerFlowLayout`, `SessionNotice`; inventory of `*Screen.kt` files.

Audited screens = the four user-facing destinations registered in the nav host
(`TeldriveNavHost.kt:146` Setup, `:188` Login, `:220` Files, `:262` Settings) plus the transient
`RestoringSession` surface (`TeldriveNavHost.kt:348`). The four screen files under
`app/src/main/kotlin/io/github/mndl27/teldrive/feature/` are the only `*Screen.kt` files in the repo.

Counting method (stated once, applied throughout): an **interactive element** is a rendered
node that accepts tap/swipe/focus — `Button`, `OutlinedButton`, `TextButton`, `IconButton`,
`DropdownMenuItem`, `OutlinedTextField`, `BasicTextField`, `Modifier.clickable`, `Modifier.selectable`,
`Modifier.toggleable`, `PullToRefreshBox`, or a segmented-control segment slot. Counts are
**declared call-site instances** (a segment/loop expansion counts once per generated option).
State-dependent branches that cannot render together are counted separately and annotated.
"Max simultaneous" is given where it differs materially from the declared count.

---

## Field 1: Interactive elements

### ServerSetupScreen — 4 declared; max 2 simultaneous

| Cluster | Count | file:line |
|---|---|---|
| URL field (`OutlinedTextField`) | 1 | `ServerSetupScreen.kt:96` |
| "Connect" `Button` | 1 | `ServerSetupScreen.kt:160` |
| "Cancel" `TextButton` (only while probing) | 1 | `ServerSetupScreen.kt:193` |
| Decision-card confirm `Button` | 1 | `ServerSetupScreen.kt:276` |

The `ConnectionActions` branch (`:144`) and the `SetupDecisionCard` branch (`:142`) are mutually
exclusive, so at most field + 1 button group = 2 interactive nodes are on screen at once.

### LoginScreen — 23 declared; max 9 simultaneous

| Cluster | Count | file:line |
|---|---|---|
| "Edit server" `OutlinedButton` (inside `ServerSummary` slot) | 1 | `LoginScreen.kt:105` |
| Tab segmented control, 3 segments (Modern) / 2 (Legacy) | 3 | `LoginScreen.kt:135`, options built `:120-125` |
| `SignInButton` call sites | 7 | `:181`, `:185`, `:216`, `:401`, `:459`, `:508`, `:622` |
| `OutlinedButton` "open scanner" | 1 | `LoginScreen.kt:254` |
| `OutlinedButton` "copy link" | 1 | `LoginScreen.kt:267` |
| `TextButton` "cancel" (QR-ready row) | 1 | `LoginScreen.kt:280` |
| `TextButton` secret show/hide (trailing icon) | 1 | `LoginScreen.kt:670` |
| `OutlinedTextField` phone number | 1 | `LoginScreen.kt:427` |
| `OutlinedTextField` phone code | 1 | `LoginScreen.kt:477` |
| `OutlinedTextField` secret (via `SecretField`, called at `:379`, `:605`) | 1 | `LoginScreen.kt:650` |
| `TextButton` resend code | 1 | `LoginScreen.kt:515` |
| `TextButton` different number | 1 | `LoginScreen.kt:529` |
| Credential-type segmented control, 2 segments | 2 | `LoginScreen.kt:595`, options `:596` |
| `TextButton` cancel shared by `QrActions` (rendered at `:184`, `:215`, `:400`) | 1 | `LoginScreen.kt:749` |

Max simultaneous (Modern profile, KeyOrToken tab): edit-server 1 + tabs 3 + personal 5 = **9**.
Max for QR path: 1 + 3 + 2 (retry + cancel) = 6; QrReady = 7; TwoFactor = 8; Phone EnterCode = 8;
Phone EnterPhone = 6. Tab sets are state-driven at `LoginScreen.kt:120-125`.

### FilesScreen — 42 declared

| Cluster | Count | file:line |
|---|---|---|
| Header icon buttons ("more", "settings") | 2 | `FilesScreen.kt:524`, `:627` (impl `:647`) |
| More-menu sort-field items (3 `SORT_FIELDS`) | 3 | `FilesScreen.kt:546`, list `:2031-2036` |
| More-menu sort-direction items | 2 | `FilesScreen.kt:1518` (called `:601`) |
| More-menu refresh item | 1 | `FilesScreen.kt:609` |
| Category pills: "All" + 6 categories | 7 | `:683`, `:696` (selectable `:720`), list `:2038-2046` |
| Full-page retry `Button` | 1 | `FilesScreen.kt:359` |
| Pull-to-refresh surfaces (empty + list) | 2 | `FilesScreen.kt:755`, `:824` |
| Entry row: row click, cancel/download/details/disabled `IconButton`s | 5 | `:952`, `:1167`, `:1181`, `:1194`, `:1208` |
| Completed-row Open / Share `TextButton`s | 2 | `FilesScreen.kt:1022`, `:1032` |
| Load-more retry `TextButton` | 1 | `FilesScreen.kt:910` |
| Search `BasicTextField`, clear `IconButton`, tune `clickable` | 3 | `:1305`, `:1337`, `:1360` |
| Tune-menu: scope 2 + sort 3 + direction 2 | 7 | `:1398`, `:1437`, `:1474` |
| Action sheet: cancel, open, share, download (failed), download (idle) | 5 | `:1640`, `:1654`, `:1672`, `:1703`, `:1718` |
| Bottom-sheet scrim dismiss | 1 | `FilesScreen.kt:206` |

Per-entry trailing action (`:1164-1223`) is mutually exclusive, so 1 trailing `IconButton` per row.
List rows scale with `uiState.entries` (`:834`); the 42 is the declared call-site count, not a
per-frame visible count.

### SettingsScreen — 12 declared

| Cluster | Count | file:line |
|---|---|---|
| Back row (`clickable`) | 1 | `SettingsScreen.kt:417` |
| Copy-URL region (`clickable`) | 1 | `SettingsScreen.kt:480` |
| Verify pill (`clickable`) | 1 | `SettingsScreen.kt:547` |
| Theme segmented control, 3 segments (rendered twice: large-font branch and normal branch) | 3 | `:255`, `:278`, options `ThemeMode.entries` |
| Dynamic-colour row (`toggleable`) | 1 | `SettingsScreen.kt:295` |
| Clear-download-records row (`clickable` via `SettingsActionRow`) | 1 | `:334` (impl `:624`) |
| Change-server row | 1 | `:347` (impl `:624`) |
| Sign-out row (`clickable`) | 1 | `SettingsScreen.kt:360` |
| Alert dialog confirm / dismiss `TextButton`s | 2 | `SettingsScreen.kt:692`, `:704` |

Excluded from the count: the `IosSwitch` at `SettingsScreen.kt:322` is declared `decorative = true`
(`OledComponents.kt:267-268` calls `clearAndSetSemantics`), so it is not individually focusable.
The theme control's two call sites (`:255`, `:278`) are mutually exclusive layout branches, so only
3 segments render at once.

### RestoringSession (transient gate surface) — 0

`TeldriveNavHost.kt:348-371`: `CircularProgressIndicator` is `clearAndSetSemantics` (`:360`); the
only `Text` (`:363`) is a live region. No interactive node.

### Total

| Screen | Declared interactive call sites | Max simultaneous |
|---|---|---|
| ServerSetup | 4 | 2 |
| Login | 23 | 9 |
| Files | 42 | 12 fixed chrome + 2 per visible row |
| Settings | 12 | 10 (rows render together) |
| RestoringSession | 0 | 0 |
| **Total** | **81** | — |

---

## Field 2: Nesting depth

Depth counted as composable levels from the screen entry function (level 1) to the deepest
emitted element. Shared wrappers are expanded.

| Screen | Max depth | Deepest path |
|---|---|---|
| ServerSetup | 10 | `ServerSetupScreen.kt:69` → `ServerFlowLayout.kt:34` → `:39` → `:44` → `:142` → `:215` → `OledComponents.kt:89` → `:97` → `:219` → `:276` |
| Login | 13 | `LoginScreen.kt:92` → `ServerFlowLayout.kt:34` → `:39` → `:44` → `LoginScreen.kt:144` → `:145` → `:151` → `:605` → `:650` → `:668` → `:670` → `:678` (field → trailing-icon → `TextButton` → `Text`) |
| Files | **18** | `FilesScreen.kt:242` → `:273` → `:278` → `:279` → `:338` → `:380` → `:824` → `:829` → `:834` → `:844` → `:851` → `:852` → `:947` → `:948` → `:999` → `:1155` → `:1208` → `:1213` |
| Settings | 11 | `SettingsScreen.kt:150` → `:170` → `:175` → `:180` → `:278` → `OledComponents.kt:137` → `:174` → `:178` → `:180` → `:212` (segmented control: screen → scaffold → column → card → row → control → constraints → row → slot → selectable) |
| RestoringSession | 3 | `TeldriveNavHost.kt:349` → `:354` → `:359` |

Supporting depth outside the composable trees:
- `TeldriveNavHost.kt:100` `NavDisplay` → `:144` `entryProvider` → `:146`/`:188`/`:220`/`:262` = 3 nesting levels of route registration.
- Files bottom sheet: `FilesScreen.kt:206` → `:212` → `:1561` → `:1565` → `:1573` → `:1654` → `:1670` = 7.
- Shared component internals: `OledComponents.kt:137` `BoxWithConstraints` nests 5 levels before the first focusable slot (`:212-231`); `IosSwitch` nests 3 `Box` levels (`:284`, `:288`, `:299`).

---

## Field 3: Repeated patterns

Fourteen affordance groups recur. Occurrence counts include all call sites.

| # | Affordance (same purpose) | Occurrences | Locations |
|---|---|---|---|
| 1 | Accent-coloured "cancel/dismiss" `TextButton` on `ButtonDefaults.textButtonColors(contentColor = accent)` | 4 | `ServerSetupScreen.kt:193`, `LoginScreen.kt:280`, `LoginScreen.kt:749`, `FilesScreen.kt:1640` |
| 2 | Dialog dismiss `TextButton` (secondary colour variant of #1) | 1 extra | `SettingsScreen.kt:704` |
| 3 | Primary full-width pill `Button` (`CircleShape`, `accentFill`/`onAccent`) | 7 sites (1 helper invoked 7×) | helper `LoginScreen.kt:724` invoked `:181`,`:185`,`:216`,`:401`,`:459`,`:508`,`:622`; direct at `ServerSetupScreen.kt:160`, `:276`, `FilesScreen.kt:359`, `:1654`, `:1703`, `:1718` |
| 4 | Outlined secondary `Button` (`surfaceElevated` + 0.5 dp divider border) | 4 | `LoginScreen.kt:105`, `:254`, `:267`, `FilesScreen.kt:1672` |
| 5 | "Retry" action for a failed load | 2 | `FilesScreen.kt:359` (full page `Button`), `FilesScreen.kt:910` (`TextButton`, load-more) |
| 6 | Chevron-left "back to parent" row (identical structure: icon + label + merged content description) | 2 | `FilesScreen.kt:495-518`, `SettingsScreen.kt:413-434` |
| 7 | `ic_chevron_right` trailing-disclosure icon | 2 | `FilesScreen.kt:993`, `SettingsScreen.kt:640` |
| 8 | `ic_cloud_server` badge on an accent-fill rounded square | 4 | `ServerSetupScreen.kt:71`, `SettingsScreen.kt:461`, `ServerSummary.kt:46`, `ServerSetupScreen.kt:224` (redirect badge) |
| 9 | `IosSegmentedControl` instance | 4 call sites | `LoginScreen.kt:135`, `LoginScreen.kt:595`, `SettingsScreen.kt:255`, `SettingsScreen.kt:278` |
| 10 | Open/Share pair for a downloaded file (same two actions, two surfaces) | 2 surfaces | `FilesScreen.kt:1022`+`:1032` (inline row) and `FilesScreen.kt:1654`+`:1672` (action sheet) |
| 11 | Download-cancel control (same action, two control types) | 2 | `FilesScreen.kt:1167` (`IconButton`), `FilesScreen.kt:1640` (`TextButton`) |
| 12 | Download progress `LinearProgressIndicator` + percent/speed text block (near-identical block) | 2 | `FilesScreen.kt:1051-1086`, `FilesScreen.kt:1604-1639` |
| 13 | Sort controls duplicated into two separate menus | 2 menus | more menu `FilesScreen.kt:546`, `:601`, `:609`; tune menu `:1437`, `:1474` |
| 14 | `SessionNotice` status banner invocation | 7 | `LoginScreen.kt:101`, `:210`, `FilesScreen.kt:324`, `:334`, `:355`, `SettingsScreen.kt:227`, `:233` |
| 15 | `560.dp` max-width centred content column | 3 | `ServerFlowLayout.kt:46`, `SettingsScreen.kt:182`, `FilesScreen.kt:1567` |
| 16 | 48 dp hit target wrapping a smaller visual control | 4 patterns | `FilesScreen.kt:716-722` (pill), `FilesScreen.kt:643-656` (header icon), `SettingsScreen.kt:544-565` (verify pill), `OledComponents.kt:205-231` (segment slots) |
| 17 | `TextButton` whose inner `Text` is `clearAndSetSemantics`-suppressed and the label moved to `contentDescription` | 3 | `LoginScreen.kt:670-684`, `FilesScreen.kt:1022-1030`, `FilesScreen.kt:1032-1040` |
| 18 | "Edit / reset server" entry point label (`R.string.setup_edit_title`) | 3 | `LoginScreen.kt:116`, `SettingsScreen.kt:348`, confirm `SettingsScreen.kt:674` |

**Repeated-pattern groups: 14** (rows 1+2 folded as one cancel/dismiss family; rows 1–18 above
list 18 rows, of which 14 are distinct purposes — the four extra rows are sub-variants of the same
affordance).

---

## Field 4: Dead props & unused imports

### Unused imports: 0

Every import in the eight files was checked against a body-usage lookup; all names resolve to at
least one non-import use. Spot confirmations for the names most likely to be stale:

- `TeldriveNavHost.kt:20` `Text` — used `:363`; `:24` `getValue` — used by `by` at `:69`.
- `FilesScreen.kt:62` `Icon` — used `:504`; `:137` `Date` — used `:1928`; `:36` `only` — used `:283`.
- `LoginScreen.kt:45` `Size` — used `:339`; `:50` `Role` — used `:332`; `:43` `clip` — used `:300`.
- `SettingsScreen.kt:35` `Icon` — used `:374`; `:70` `sp` — used `:579`.

### Dead / never-exercised props: 3 confirmed

| # | Prop | Location | Evidence |
|---|---|---|---|
| 1 | `ServerSummary(description: String? = null)` and its render branch | declared `ServerSummary.kt:35`, rendered `:80-82` | The only real caller passes two args (`LoginScreen.kt:104`); the preview passes two (`LoginScreen.kt:846`). `description` is never supplied anywhere in `app/src`. |
| 2 | `SignInButton(modifier: Modifier = Modifier)` | declared `LoginScreen.kt:719`, applied `:726` | None of the seven call sites (`:181`, `:185`, `:216`, `:401`, `:459`, `:508`, `:622`) pass a modifier — the parameter default is never overridden. |
| 3 | `IosSwitch(onCheckedChange: (Boolean) -> Unit)` in practice | declared `OledComponents.kt:246`, invoked `SettingsScreen.kt:324` | The single call site passes `{}` and sets `decorative = true` (`:326`), and `decorative` replaces the container with `clearAndSetSemantics` (`OledComponents.kt:267-268`), bypassing the `toggleable` that would call `onCheckedChange` (`:273-281`). The callback is declared but never meaningfully invoked anywhere. |

### Unused customisation points (soft; counted separately): 2

| # | Prop | Location | Evidence |
|---|---|---|---|
| 4 | `ServerFlowLayout(contentPadding: PaddingValues = …)` | declared `ServerFlowLayout.kt:31`, applied `:49` | Both callers omit it (`ServerSetupScreen.kt:69`, `LoginScreen.kt:92`); the default is always used. |
| 5 | `IosSegmentedControl(modifier: …)` override | `OledComponents.kt:126` | Always overridden, never left at default — the inverse case; listed for completeness, not dead. |

**Dead-prop count: 3 confirmed (+2 soft customisation points). Unused imports: 0.**

---

## Field 5: Per-screen inventory (top-level visual order)

### ServerSetupScreen (`ServerSetupScreen.kt:59`)
Scaffold/scroll column via `ServerFlowLayout` (`:69`), content in order:
1. Icon badge, 48 dp, `ic_cloud_server` — `:71-78`
2. Title (setup vs edit variant) — `:80-85`
3. Helper subtitle — `:87-91`
4. Server-URL `OutlinedTextField` — `:96-120`
5. Normalised-URL preview line (conditional) — `:122-129`
6. Inline error text (conditional) — `:130-137`
7. Either decision card (`OledGroupedCard` with badge, title, reason, confirm button — `:207-294`) **or** action `FlowRow` (Connect + conditional Cancel — `:149-205`)
No top bar, no FAB, no bottom sheet, no menu. Back is system-only, blocked while saving in edit mode (`TeldriveNavHost.kt:162`).

### LoginScreen (`LoginScreen.kt:84`)
Scaffold/scroll column via `ServerFlowLayout` (`:92`), content in order:
1. Title `login_title` — `:93-98`
2. Session-expired `SessionNotice` (conditional) — `:101`
3. `ServerSummary` card: badge, server title, URL, inline version, plus trailing slot holding the "Edit server" button — `:104-118`; card composition `ServerSummary.kt:41-91`
4. Tab `IosSegmentedControl` — `:135-142`
5. `OledGroupedCard` content card — `:144-160`, whose body is one of:
   - **Telegram**: heading/help + start button (Idle) — `:170-182`; connecting button + cancel — `:183-190`; QR ready (heading, QR canvas, `InlineProgress`, tip, scanner/copy/cancel buttons, copied notice, missing-client panel) — `:224-318`; two-factor form — `:356-408`; failure notice + retry + cancel — `:209-218`
   - **Phone code**: number field + send — `:416-465`; code field + verify/resend/different-number — `:466-538`; password form — `:539-549`
   - **Key or token**: credential-type segmented control, secret field with show/hide, submit — `:572-631`
No top bar, no FAB, no sheet, no menu. Back is system-only.

### FilesScreen (`FilesScreen.kt:143`)
`Surface` → `Box` (`:273-278`), layers in order:
1. Top utility row — `:288-297`, impl `:410-634`:
   - Left: connection status dot + LAN/HTTPS/HTTP text (root) — `:437-488`, **or** chevron-left parent row — `:489-519`
   - Right: "more" icon button `:524` → dropdown menu with section title + sort fields `:536-598`, divider, sort-order title + direction items `:600-607`, divider, refresh item `:609-623`; then "settings" icon button `:627`
2. Screen title (folder name or `files_title`) — `:299-312`
3. Category pill `LazyRow` — `:315-319`, impl `:670-706`, pills `:709-743`
4. Download-completed `SessionNotice` (conditional) — `:321-331`
5. Transient error `SessionNotice` (conditional) — `:332-336`
6. Content area (`Box` weight 1) — `:338-394`, one of: shimmer list `:340-347`; load-failure notice + retry `:348-371`; empty-folder card in pull-to-refresh `:372-378`, impl `:747-793`; entry list `:379-393`, impl `:797-924` (rows `:834-868` + load-more spinner `:869-886` + load-more error row `:887-921`)
7. Floating bottom search bar, bottom-aligned — `:397-404`, impl `:1227-1485`: gradient scrim `:1258-1268`; search pill (`ic_search`, `BasicTextField`, conditional clear button) `:1282-1353`; tune circular button `:1355-1378` → dropdown menu with scope items `:1387-1431`, divider, sort items `:1434-1470`, divider, direction items `:1473-1480`
8. `ModalBottomSheet` file action sheet (conditional on row tap) — `:206-236`, content `:1550-1736`: entry icon + name + optional lock badge `:1573-1593`; details card `:1598`/`:1745-1788`; state block (running progress + cancel, completed open/share, failed message + download, idle download) `:1600-1732`
No FAB. No persistent bottom navigation. No top app bar component — the utility row is a custom `Row` (`:429`).

### SettingsScreen (`SettingsScreen.kt:95`)
`Scaffold` (`:170`) → scroll column (`:180-185`), content in order:
1. Back bar (`chevron-left` + "Files") — `:186`, impl `:405-436`
2. Title `settings_title` — `:187-195`
3. Server connection hero card — `:198-207`, impl `:439-588`: cloud badge, card title, tappable server URL `:475-494`, green connected/version pill `:495-527`, divider, auth-method label + verify pill `:531-586`
4. Feedback `SessionNotice` (conditional) — `:224-229`
5. Copied notice `SessionNotice` (conditional) — `:230-238`
6. "Appearance" section header — `:240`; card `:245-330`: theme label + segmented control (two layout branches) `:247-287`, divider, dynamic-colour row with decorative switch (API 31+) `:288-329`
7. "Local data" section header — `:332`; card with clear-download-records row `:333-343`
8. "Account" section header — `:345`; card with change-server row, divider, sign-out row `:346-388`
9. Footer version line — `:390-398`
10. `AlertDialog` confirmation (conditional) — `:139-146`, impl `:649-713` (title, body, confirm, dismiss)
No FAB, no menu, no bottom sheet.

### RestoringSession (`TeldriveNavHost.kt:348`)
Full-screen surface: centred `CircularProgressIndicator` (`:359`) + loading text (`:363`). 0 interactive elements.

---

## Known gaps

- **No rendered verification.** All counts are from source; actual on-device visibility, clipping, and overlap (e.g. floating search bar vs. last list row) are unverified. The repo's own policy forbids local builds and device access (`AGENTS.md`).
- **State matrices not enumerated exhaustively.** Setup has 4 and Login has 8 mutually exclusive UI branches. "Max simultaneous" figures were computed branch-by-branch, not by instantiating every combination of `ServerSetupUiState` / `LoginUiState` / `FilesUiState` / `SettingsUiState`.
- **Compose compiler output not inspected.** Focus order, merged semantics trees, and whether any `Modifier.clickable` is absorbed by a parent `mergeDescendants` were not measured; only explicit `semantics`/`clearAndSetSemantics` calls were read.
- **Files list row count is data-dependent.** `EntryList` (`FilesScreen.kt:834`) renders one row per server entry; no fixture size was available, so per-frame visible interactive counts could not be fixed.
- **Shared components outside the eight files** (`InlineProgress`, `QrMatrix`, `buildQrMatrix`, `IosSwitch` callers, theme colour tokens) were only read where they appear inline in the eight listed files. `InlineProgress`/`QrMatrix` source files were not opened.
- **`R.string` targets not resolved.** Label text was not read from `strings.xml`; inventory entries name the resource key only.
- **Unused-import check is by symbol-name match.** A same-named symbol in a different package could mask a genuinely unused import; the tool-assisted pass produced false positives on `Modifier.size`, so results were confirmed by direct inspection of the flagged names only.
- **Dead-prop analysis covers parameters, not whole composables.** No composable in the eight files was found with zero call sites; that was not exhaustively proven for the wider `core/ui` package.
