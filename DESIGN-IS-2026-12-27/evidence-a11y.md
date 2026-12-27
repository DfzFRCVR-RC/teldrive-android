# Accessibility Evidence — Teldrive Android

Mode: static source reading only. No emulator, no adb, no accessibility-service (TalkBack/Switch Access) runtime measurement.
All contrast values are COMPUTED from hex literals using the WCAG 2.1 sRGB relative-luminance formula; they are not measured from rendered pixels.

## Sources consulted

Read in full:

| Short name | Path |
|---|---|
| Nav | `app/src/main/kotlin/io/github/mndl27/teldrive/navigation/TeldriveNavHost.kt` |
| Setup | `app/src/main/kotlin/io/github/mndl27/teldrive/feature/setup/ServerSetupScreen.kt` |
| Login | `app/src/main/kotlin/io/github/mndl27/teldrive/feature/auth/LoginScreen.kt` |
| Files | `app/src/main/kotlin/io/github/mndl27/teldrive/feature/files/FilesScreen.kt` |
| Settings | `app/src/main/kotlin/io/github/mndl27/teldrive/feature/settings/SettingsScreen.kt` |
| Oled | `app/src/main/kotlin/io/github/mndl27/teldrive/core/ui/OledComponents.kt` |
| Flow | `app/src/main/kotlin/io/github/mndl27/teldrive/core/ui/ServerFlowLayout.kt` |
| Summary | `app/src/main/kotlin/io/github/mndl27/teldrive/core/ui/ServerSummary.kt` |
| Color | `app/src/main/kotlin/io/github/mndl27/teldrive/core/ui/theme/Color.kt` |
| Theme | `app/src/main/kotlin/io/github/mndl27/teldrive/core/ui/theme/Theme.kt` |
| Type | `app/src/main/kotlin/io/github/mndl27/teldrive/core/ui/theme/Type.kt` |
| MainActivity | `app/src/main/kotlin/io/github/mndl27/teldrive/MainActivity.kt` |

Greps run over `app/src/main/kotlin/`:

- `FocusRequester|focusRequester|focusGroup|focusProperties|focusRestorer|focusable(` → **0 matches**
- `traversalGroup|traversalIndex|customActions|paneTitle|isTraversalGroup` → **0 matches**
- `minimumInteractiveComponentSize|LocalMinimumInteractiveComponentSize` → **0 matches**
- `testTag` → **0 matches**
- `contentDescription`, `semantics {`, `Role.`, `stateDescription`, `mergeDescendants`, `clearAndSetSemantics`, `heading()`, `liveRegion`, `TopAppBar`, `Scaffold(`

---

## Field 1: Contrast (COMPUTED)

Token definitions: `Color.kt` — OLED dark palette L10-22, `OledTeldriveColors` L74-104; light palette L25-36, `LightTeldriveColors` L106-136. Dynamic-color override: `Theme.kt` L49-56 replaces `accent`, `accentOnElevated`, `accentFill`, `onAccent`, `filterSelectedBg`, `filterSelectedFg` on API 31+ when `dynamicColor = true`. Every accent/filter ratio below is therefore wallpaper-dependent on API 31+; the static-token numbers apply only when dynamic color is off or SDK < 31.

Requirement: 4.5:1 body text, 3:1 large text (≥18.66sp regular or ≥24sp, per WCAG 1.4.3).

### 1a. Full token × background matrix — Light theme

| Token (file:line) | Foreground | Background | Ratio | Req | Result |
|---|---|---|---|---|---|
| textPrimary (Color.kt:31) | #000000 | background #F2F2F7 (Color.kt:25) | 18.82 | 4.5 | PASS |
| textPrimary | #000000 | surfaceGrouped #FFFFFF (Color.kt:26) | 21.00 | 4.5 | PASS |
| textPrimary | #000000 | surfaceElevated #E5E5EA (Color.kt:27) | 16.73 | 4.5 | PASS |
| textSecondary (Color.kt:32) | #636368 | background #F2F2F7 | 5.35 | 4.5 | PASS |
| textSecondary | #636368 | surfaceGrouped #FFFFFF | 5.97 | 4.5 | PASS |
| textSecondary | #636368 | surfaceElevated #E5E5EA | 4.76 | 4.5 | PASS |
| accent (Color.kt:118) | #005BB8 | background #F2F2F7 | 5.90 | 4.5 | PASS |
| accent | #005BB8 | surfaceGrouped #FFFFFF | 6.59 | 4.5 | PASS |
| accent | #005BB8 | surfaceElevated #E5E5EA | 5.25 | 4.5 | PASS |
| accentOnElevated (Color.kt:119) | #005BB8 | surfaceElevated #E5E5EA | 5.25 | 4.5 | PASS |
| onAccent (Color.kt:121) | #FFFFFF | accentFill #005BB8 | 6.59 | 4.5 | PASS |
| green (Color.kt:34) | #1A752E | surfaceGrouped #FFFFFF | 5.79 | 4.5 | PASS |
| green | #1A752E | background #F2F2F7 | 5.19 | 4.5 | PASS |
| red (Color.kt:36) | #C40013 | surfaceGrouped #FFFFFF | 6.26 | 4.5 | PASS |
| red | #C40013 | surfaceElevated #E5E5EA (dialog) | 4.98 | 4.5 | PASS |
| onErrorContainer (Color.kt:126) | #9E000E | errorContainer #FFEAE8 (Color.kt:125) | 7.39 | 4.5 | PASS |
| filterSelectedFg (Color.kt:131-132) | #FFFFFF | filterSelectedBg #000000 | 21.00 | 4.5 | PASS |
| textSecondary | #636368 | segmentedTrack #E5E5EA (mapping inferred, see Known gaps) | 4.76 | 4.5 | PASS |
| textPrimary | #000000 | segmentedThumb #FFFFFF (mapping inferred) | 21.00 | 4.5 | PASS |

### 1b. Full token × background matrix — OLED dark theme

| Token (file:line) | Foreground | Background | Ratio | Req | Result |
|---|---|---|---|---|---|
| textPrimary (Color.kt:16) | #F5F5F7 | background #000000 (Color.kt:10) | 19.29 | 4.5 | PASS |
| textPrimary | #F5F5F7 | surfaceGrouped #161618 (Color.kt:11) | 16.60 | 4.5 | PASS |
| textPrimary | #F5F5F7 | surfaceElevated #242426 (Color.kt:12) | 14.23 | 4.5 | PASS |
| textSecondary (Color.kt:17) | #8E8E93 | background #000000 | 6.44 | 4.5 | PASS |
| textSecondary | #8E8E93 | surfaceGrouped #161618 | 5.54 | 4.5 | PASS |
| textSecondary | #8E8E93 | surfaceElevated #242426 | 4.75 | 4.5 | PASS |
| accent (Color.kt:18) | #0A84FF | background #000000 | 5.76 | 4.5 | PASS |
| accent | #0A84FF | surfaceGrouped #161618 | 4.95 | 4.5 | PASS |
| accent | #0A84FF | surfaceElevated #242426 | **4.25** | 4.5 | **FAIL** |
| accentOnElevated (Color.kt:87) | #389BFF | surfaceElevated #242426 | 5.39 | 4.5 | PASS |
| onAccent (Color.kt:89) | #FFFFFF | accentFill #006BE0 (Color.kt:19) | 5.02 | 4.5 | PASS |
| green (Color.kt:20) | #30D158 | surfaceGrouped #161618 | 8.94 | 4.5 | PASS |
| green | #30D158 | background #000000 | 10.39 | 4.5 | PASS |
| orange (Color.kt:21) | #FF9F0A | surfaceGrouped #161618 | 8.79 | 4.5 | PASS |
| red (Color.kt:22) | #FF453A | surfaceGrouped #161618 | 5.30 | 4.5 | PASS |
| red | #FF453A | surfaceElevated #242426 (dialog) | 4.55 | 4.5 | PASS |
| onErrorContainer (Color.kt:94) | #FFB4AB | errorContainer #2C1214 (Color.kt:93) | 10.28 | 4.5 | PASS |
| filterSelectedFg (Color.kt:99-100) | #000000 | filterSelectedBg #F5F5F7 | 19.29 | 4.5 | PASS |
| textSecondary | #8E8E93 | segmentedTrack #0D0D0F (Color.kt:95) | 5.95 | 4.5 | PASS |
| textPrimary | #F5F5F7 | segmentedThumb #242426 | 14.23 | 4.5 | PASS |

### 1c. Large-text rows (3:1)

| Pair | Ratio | Req | Result |
|---|---|---|---|
| LIGHT textPrimary #000000 / background #F2F2F7 (largeTitle 32sp, Type.kt:45-51) | 18.82 | 3.0 | PASS |
| DARK textPrimary #F5F5F7 / background #000000 (largeTitle 32sp) | 19.29 | 3.0 | PASS |

### 1d. Alpha-composited surfaces (COMPUTED with source-over compositing)

| Composite (file:line) | Resulting hex | Text token | Ratio | Result |
|---|---|---|---|---|
| LIGHT floating bar #EBFFFFFF over #F2F2F7 (Color.kt:28) | #FEFEFE | textSecondary #636368 | 5.92 | PASS |
| LIGHT floating bar | #FEFEFE | textPrimary #000000 | 20.82 | PASS |
| DARK floating bar #EB1C1C1E over #000000 (Color.kt:13) | #1A1A1C | textSecondary #8E8E93 | 5.33 | PASS |
| DARK floating bar | #1A1A1C | textPrimary #F5F5F7 | 15.96 | PASS |
| LIGHT green 16% chip: #1A752E@0.16 over #FFFFFF (Settings.kt:498) | #DAE9DE | green #1A752E (Settings.kt:525) | 4.60 | PASS |
| DARK green 16% chip: #30D158@0.16 over #161618 (Settings.kt:498) | #1A3422 | green #30D158 (Settings.kt:525) | 6.67 | PASS |
| LIGHT bottomScrim #E6F2F2F7 over #F2F2F7 (Color.kt:113) | #F2F2F7 | — (not a text background) | — | — |
| DARK bottomScrim #D9000000 over #000000 (Color.kt:81) | #000000 | — (not a text background) | — | — |

### 1e. Supplementary non-text contrast (WCAG 1.4.11), excluded from the 4.5:1 tally

| Pair | Ratio | Note |
|---|---|---|
| LIGHT switch unchecked track #E9E9EA vs thumb #FFFFFF | 1.21 | track hex assumed (not captured), see Known gaps |
| LIGHT switch border #8E8E93 vs surfaceGrouped #FFFFFF (Color.kt:130) | 3.26 | ≥3.0 |
| DARK switch unchecked track #39393D vs thumb #FFFFFF (Color.kt:97) | 11.50 | |
| DARK switch border #636366 vs surfaceGrouped #161618 (Color.kt:98) | 3.02 | ≥3.0 |
| DARK divider #14FFFFFF over #161618 → #28282A vs #161618 (Color.kt:15) | 1.23 | decorative divider |
| Focus indicator | — | No explicit focus-indicator color or `focusProperties` declared anywhere; grep 0 matches |

---

## Field 2: Focus order

No explicit focus management exists. Greps for `FocusRequester`, `focusRequester`, `focusGroup`, `focusProperties`, `focusRestorer`, `focusable(`, `traversalGroup`, `traversalIndex`, `customActions` over `app/src/main/kotlin/` all returned **0 matches**. Traversal is therefore Compose's default composition order within each scrolling container. The only explicit grouping is `Modifier.selectableGroup()` on the segmented-control overlay (Oled:206).

Declared order per screen:

**ServerSetupScreen** (inside verticalScroll Column, Flow.kt:43-48):
1. URL `OutlinedTextField` — Setup:96-120
2. Primary connect/continue `Button` — Setup:160-190 (within `ConnectionActions` FlowRow, Setup:156)
3. Cancel `TextButton` — Setup:193-202
4. Decision-card confirm `Button` — Setup:276-291 (card `SetupDecisionCard` Setup:207-294)

**LoginScreen** (inside verticalScroll Column):
1. Edit-server `OutlinedButton` — Login:105-117
2. Segmented method tabs (overlay slots, `selectableGroup`) — Login:135-142; overlay row Oled:206; per-option `selectable` Oled:217-230
3. Method body:
   - Telegram: sign-in `Button` (Login:164-221) / QR actions `TextButton`s (Login:741-757)
   - Phone: phone field (Login:427), code field (Login:477), resend (Login:518), different number (Login:532)
   - Personal: credential fields (Login:571-631), secret field + show/hide (Login:633-699)
4. Primary `SignInButton` — Login:715-739

**FilesScreen** (root is a bare `Surface`, Files:273-277; no Scaffold):
1. Status row (merged descendants, non-actionable) — Files:469-471
2. Back row (clickable, `Role.Button`) — Files:497-501
3. More-menu `CircularHeaderIconButton` — Files:524-528
4. Settings `CircularHeaderIconButton` — Files:627-631
5. Category pills (`LazyRow`, per-pill `selectable`) — Files:669-706; pill Files:717-720
6. Entry rows (`LazyColumn`; each row clickable + trailing `IconButton`s at Files:1167, 1181, 1194, 1208)
7. Bottom search-bar overlay (`FloatingBottomSearchBar`, Files:1226-1485): clear `IconButton` Files:1337, tune surface Files:1356; dropdown menus when expanded Files:1421-1425, 1460-1464, 1539-1543

The bottom bar is declared in a separate composable from the list; its traversal position relative to list rows is z-order/composition dependent and is not statically determinable from source.

**SettingsScreen** (Scaffold content Column, Settings:170-174):
1. Back bar — Settings:415-419
2. Theme segmented control — Settings:255-262 (large-font branch 278-285)
3. Dynamic-color row (`toggleable`, `Role.Switch`) — Settings:292-305
4. Copy-URL box (`clickable`) — Settings:476-484
5. Verify pill (`clickable`, `Role.Button`) — Settings:543-554
6. Section action rows (`SettingsActionRow`) — Settings:621-624
7. Reset-server row — Settings:~340-356
8. Sign-out row — Settings:358-366

**Navigation host**: no focus targets; `BackHandler(enabled = uiState.isSaving && route.isEdit) {}` at Nav:162 only intercepts Back.

---

## Field 3: Keyboard / switch-access reachability

Every primary action is reachable by name. Reason categories: visible text label, `contentDescription`, `onClickLabel`, or a field label.

| Screen | Action | Reachable | Citation | Basis |
|---|---|---|---|---|
| Setup | Server URL entry | yes | Setup:96-120 | `OutlinedTextField` with label + `KeyboardActions(onDone)` Setup:119 |
| Setup | Connect / continue | yes | Setup:160-190 (min 48dp Setup:171) | `Button` with text |
| Setup | Cancel | yes | Setup:193-202 | `TextButton` text + `clearAndSetSemantics { contentDescription }` Setup:200 |
| Setup | Confirm redirect decision | yes | Setup:276-291 | `Button` with text |
| Login | Edit server | yes | Login:105-117 | `OutlinedButton` with text |
| Login | Method tabs | yes | Oled:217-230 | `selectable`, `Role.RadioButton`, `contentDescription = optionLabel` |
| Login | Telegram / QR / phone / personal actions | yes | Login:164-221, 741-757, 518, 532, 726 | text buttons / labelled fields |
| Login | Show/hide secret | yes | Login:670-685 | `contentDescription` Login:673-676 (width caveat Field 7) |
| Files | Back to parent | yes | Files:497-501 | `contentDescription = backCd` + `Role.Button` |
| Files | More / Settings header icons | yes | Files:645-648 | `contentDescription` in `CircularHeaderIconButton` |
| Files | Category filters | yes | Files:717-720 | `selectable`, `Role.Checkbox`, visible label Files:733-740 |
| Files | Open entry / folder | yes | Files:948-964 | clickable with `onClickLabel`; `stateDescription` Files:959 |
| Files | Cancel / details / download per row | yes | Files:1167-1221 | `IconButton` with `contentDescription` on child Icon |
| Files | Search field | yes | Files:1305-1331 | `BasicTextField` + `hintText = searchHint` |
| Files | Clear search / tune | yes | Files:1337-1350, 1356-1364 | `contentDescription = clearSearchCd` / `tuneCd` + `stateDescription` |
| Files | Sort / filter dropdown items | yes | Files:1421-1425, 1460-1464, 1539-1543 | `Role.RadioButton`, `selected`, text labels |
| Files | Action sheet (open/share/delete/rename…) | yes | Files:1549-1736 | buttons with visible text (min 48dp Files:1560) |
| Settings | Back | yes | Settings:415-419 | `contentDescription = backDescription` |
| Settings | Theme / dynamic color | yes | Settings:255-262, 292-305 | `Role.RadioButton` / `Role.Switch` + text |
| Settings | Copy server URL | yes | Settings:476-484 | text is the accessible name; `onClickLabel` |
| Settings | Verify connection | yes | Settings:543-554 | `contentDescription` |
| Settings | Action rows, reset, sign out | yes | Settings:621-624, ~340-356, 358-366 | `Role.Button` + visible text |
| Settings | Confirm/cancel dialogs | yes | Settings:655, 684-712 | text buttons, min 48dp |

No action was found that lacks an accessible name. Icon-only clickable elements always carry `contentDescription` on the semantics owner (Field 4).

---

## Field 4: contentDescription coverage

Source of truth: every `Icon(` call and `painterResource`/`ImageVector` icon, plus `semantics { contentDescription }`.

### WITH contentDescription — icon-only interactive controls (13 total)

| Screen | Count | Sites |
|---|---|---|
| Files | 9 | back row Files:501; more Files:646-648; settings Files:646-648 (via 524/627); cancel Files:1167-1177; details Files:1181-1191; needs-permission Files:1194-1205; download Files:1208-1221; clear-search Files:1337-1350; tune Files:1356-1364 |
| Login | 2 | QR `Canvas` `Role.Image` Login:330-333; secret toggle Login:673-676 |
| Settings | 2 | back bar Settings:417-419; verify pill Settings:549-554 |
| Setup | 0 | — (icon badge is non-interactive, Oled:344-349) |
| Oled / Summary / Flow / Nav | 0 | — |

### WITHOUT contentDescription — icon-only interactive controls (0 total)

None. There is no icon-only clickable control lacking an accessible name.

### Decorative icons with `contentDescription = null` (17 sites)

All are paired with `clearAndSetSemantics` and/or a sibling/parent accessible name: Settings:376, 424, 641; Oled:354; Files:506, 577, 661, 774, 994, 1119, 1300, 1373, 1413, 1452, 1531, 1666, 1685.

Additional semantics present: `mergeDescendants` at Files:469, Settings:500, Oled:403; `announceChanges()` (`liveRegion = LiveRegionMode.Polite`) defined once at Flow:56 and used at Setup:134, Login:694, Summary:103, Oled:403, Nav:365.

---

## Field 5: Landmarks (ARIA-equivalent)

`semantics { heading() }` — **6 usages**:

| Site | Role |
|---|---|
| Login:95 | screen title |
| Setup:82 | screen title |
| Settings:192 | screen title |
| Settings:601 | section header (`SettingsSectionHeader`) |
| Files:307 | screen title |
| Files:1498 | menu section title (`MenuSectionTitle`) |

Container/landmark structures:

| Screen | Container | Citation |
|---|---|---|
| Setup, Login | `Scaffold` (via `ServerFlowLayout`) | Flow:34 |
| Settings | `Scaffold` | Settings:170 |
| Files | bare `Surface` (no Scaffold) | Files:273-277 |
| Nav host | no container, no `TopAppBar` | Nav (grep `TopAppBar` → 0 matches) |

No `TopAppBar` / `CenterAlignedTopAppBar` / `SmallTopAppBar` exists anywhere. The nearest app-bar equivalents are custom rows: `FilesTopUtilityRow` (Files:409-634) and `SettingsTopBackBar` (Settings:404-436). They carry no landmark/navigation semantics.

---

## Field 6: Skip-link equivalent

**No.** Evidence: grep for `traversalGroup`, `traversalIndex`, `customActions`, `paneTitle`, `isTraversalGroup` → 0 matches; `FocusRequester`/`focusGroup`/`focusable(` → 0 matches. Every screen body is a single `verticalScroll`/`LazyColumn` with no jump target; Files repeats chrome (`FilesTopUtilityRow` Files:409-634 plus the `FloatingBottomSearchBar` overlay Files:1226-1485) with no declared mechanism to bypass it. Neither `Scaffold` declares a landmark that a screen reader can jump to.

---

## Field 7: Touch targets

Declared interactive sizes (dp):

| Element | Declared size | Citation |
|---|---|---|
| All `Button` / `TextButton` / `OutlinedButton` | `defaultMinSize(minHeight = 48.dp)` | Setup:171, 196, 284; Login:114, 518, 532, 673, 726, 752; Files:1560; Settings:655 |
| `CircularHeaderIconButton` hit area | `size(48.dp)` | Files:645 |
| Per-row `IconButton`s | `size(48.dp)` | Files:1169, 1183, 1197, 1211 |
| Search clear `IconButton` | `size(48.dp)` | Files:1342 |
| Tune button surface | `size(48.dp)` | Files:1358 |
| Category pill hit area | `defaultMinSize(48.dp × 48.dp)` | Files:717-720 |
| Files back row | `defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)` | Files:497-499 |
| Entry row | `heightIn(min = 60.dp)` | Files:948 |
| Search field surface | `heightIn(min = 48.dp)` | Files:1283 |
| Settings back bar | `defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)` | Settings:415-417 |
| Settings action row | `heightIn(min = 52.dp)` | Settings:621-623 |
| Sign-out row | `heightIn(min = 52.dp)` | Settings:358-360 |
| Dynamic-color row | `heightIn(min = 52.dp)` | Settings:292-294 |
| Copy-URL box | `heightIn(min = 48.dp)` | Settings:476-478 |
| Verify pill | `defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)` | Settings:543-546 |
| `IosSwitch` toggle | `defaultMinSize(minWidth = 51.dp, minHeight = 48.dp)` | Oled:270-281 |
| Segmented control hit height | `hitHeight = trackHeightDp.coerceAtLeast(48.dp)` | Oled:151, 206 |

**Explicit interactive sizes below 48dp: 0.**

Undersized *visual* surfaces whose hit area is ≥48dp (hit area governs): `CircularHeaderIconButton` inner 36dp (Files:653); CategoryPill visual `heightIn(min = 32.dp)` (Files:725); segmented track `heightIn(min = 32.dp)` (Oled:157); `IosSwitch` visual `51dp × 31dp` (Oled:290); verify pill visual `heightIn(min = 30.dp)` (Settings:559); logout icon box 30dp (Settings:374) inside a 52dp row.

One undeclared dimension: the `SecretField` show/hide `TextButton` declares only `minHeight = 48.dp` (Login:673-674); its width is text-driven inside a `trailingIcon` slot with no `minWidth`. Reachable by name, but its width is not guaranteed ≥48dp by declaration.

Material defaults relied on: no `minimumInteractiveComponentSize` / `LocalMinimumInteractiveComponentSize` is referenced anywhere (grep 0 matches); the Material 3 components above get their 48dp minimum from Material defaults plus the explicit `defaultMinSize` calls listed.

---

## Field 8: Text scaling risk

Adaptive branches keyed on `LocalConfiguration.current.fontScale >= 1.3f`: Files:268, 423, 940, 1794; Settings:168.

Fixed heights / clamps on text-containing containers:

| Site | Constraint | Text |
|---|---|---|
| Files:725 + 739 | `heightIn(min = 32.dp)` visual; label `maxLines = 1` (13sp, Files:733-740) | category pill label |
| Oled:157 + 195 | track `heightIn(min = 32.dp)`; label `maxLines = 2` + `TextOverflow.Ellipsis` (13sp, Oled:191) | segmented-control label |
| Files:515 | `maxLines = 1` | status/utility-row text |
| Files:310-311, 485-486, 977-978, 985 | `maxLines = if (isLargeFontScale) 2 else 1` | titles, status, entry title/subtitle |
| Files:1328 | `maxLines = 2` | search input |
| Files:1805, 1825 | `maxLines = 3` / `maxLines = 2` | detail values |
| Settings:491 | `maxLines = 2` | server URL |
| Summary:67 | `maxLines = 2` | base URL (`monoMeta` 12sp) |
| Oled:167, 206 | fixed `thumbHeight` / `hitHeight` — control does not grow with font scale | segmented thumb/slots |
| Oled:290 | fixed `51dp × 31dp` switch — contains no text | decoration |
| Oled:432 | fixed `height(60.dp)` shimmer row — placeholder only, no real text | decoration |
| Text fields | `singleLine = true` (e.g. secret field Login:633-699) | input text |
| QR | `widthIn(max = 240.dp).aspectRatio(1f)` (Login:320-333) — image, no text | — |

At 200% font scale the pill/segment labels above remain constrained to 1–2 lines inside a 32dp visual track (Oled:157, Files:725); the label is ellipsized (Oled:195) or clipped rather than the container growing.

---

## Instantiated pairs only (separated tally)

Only pairs with a source call site are counted here; backgrounds marked "mapping inferred" are noted.

| # | Theme | Pair | Ratio | Result | Call site |
|---|---|---|---|---|---|
| 1 | Light | textPrimary / background | 18.82 | PASS | Files:307-311, Settings:192 |
| 2 | Light | textSecondary / background | 5.35 | PASS | Setup:87-91, Settings:390-398 |
| 3 | Light | textPrimary / surfaceGrouped | 21.00 | PASS | Summary:58-62 |
| 4 | Light | textSecondary / surfaceGrouped | 5.97 | PASS | Summary:80-82 |
| 5 | Light | accent / background | 5.90 | PASS | Login:282, Files:913 |
| 6 | Light | accent / surfaceGrouped | 6.59 | PASS | Login:672, Files:1024 |
| 7 | Light | onAccent / accentFill | 6.59 | PASS | Login:730, Setup:166 |
| 8 | Light | green / surfaceGrouped | 5.79 | PASS | Summary:77 |
| 9 | Light | red / surfaceGrouped | 6.26 | PASS | Login:449 |
| 10 | Light | red / surfaceElevated (dialog) | 4.98 | PASS | Settings:697 |
| 11 | Light | onErrorContainer / errorContainer | 7.39 | PASS | Summary:98-100 |
| 12 | Light | filterSelectedFg / filterSelectedBg | 21.00 | PASS | Files:733-740 |
| 13 | Light | textSecondary / segmentedTrack | 4.76 | PASS | Oled:187-197 (mapping inferred) |
| 14 | Light | textPrimary / segmentedThumb | 21.00 | PASS | Oled selected label (mapping inferred) |
| 15 | Light | green / green-16% chip | 4.60 | PASS | Settings:498 + 525 |
| 16 | Light | textSecondary / floatingBar | 5.92 | PASS | Files:1305-1331 (placeholder color assumed) |
| 17 | Dark | textPrimary / background | 19.29 | PASS | Files:307-311, Settings:192 |
| 18 | Dark | textSecondary / background | 6.44 | PASS | Setup:87-91, Settings:390-398 |
| 19 | Dark | textPrimary / surfaceGrouped | 16.60 | PASS | Summary:58-62 |
| 20 | Dark | textSecondary / surfaceGrouped | 5.54 | PASS | Summary:80-82 |
| 21 | Dark | accent / background | 5.76 | PASS | Login:282, Files:913 |
| 22 | Dark | accent / surfaceGrouped | 4.95 | PASS | Login:672, Files:1024 |
| 23 | Dark | accentOnElevated / surfaceElevated | 5.39 | PASS | Files:555, 566, 578 |
| 24 | Dark | onAccent / accentFill | 5.02 | PASS | Login:730, Setup:166, 281 |
| 25 | Dark | green / surfaceGrouped | 8.94 | PASS | Summary:77 |
| 26 | Dark | red / surfaceGrouped | 5.30 | PASS | Login:449 |
| 27 | Dark | red / surfaceElevated (dialog) | 4.55 | PASS | Settings:697 |
| 28 | Dark | onErrorContainer / errorContainer | 10.28 | PASS | Summary:98-100 |
| 29 | Dark | filterSelectedFg / filterSelectedBg | 19.29 | PASS | Files:733-740 |
| 30 | Dark | textSecondary / segmentedTrack | 5.95 | PASS | Oled:187-197 |
| 31 | Dark | textPrimary / segmentedThumb | 14.23 | PASS | Oled selected label |
| 32 | Dark | green / green-16% chip | 6.67 | PASS | Settings:498 + 525 |
| 33 | Dark | textSecondary / floatingBar | 5.33 | PASS | Files:1305-1331 (placeholder color assumed) |

**Instantiated tally: 33 PASS / 0 FAIL.**

The single full-matrix failure — DARK `accent` #0A84FF on `surfaceElevated` #242426, 4.25:1 — is not directly instantiated: the only accent-on-elevated text found uses `accentOnElevated` #389BFF instead (Files:555/566/578, 5.39:1 PASS). Full-matrix tally including non-instantiated pairs: 39 PASS / 1 FAIL across 40 text rows; alpha composites 6 PASS / 0 FAIL.

---

## Known gaps

- No runtime or accessibility-service measurement exists in this evidence: no TalkBack/Switch Access session, no emulator, no adb, no rendered-pixel contrast sampling. All findings are static-source inferences.
- All contrast ratios are COMPUTED from hex literals; Material 3 component defaults may tint or elevate (shadow/surface tint) the actual rendered background, which is not modeled.
- Dynamic color (`Theme.kt` L49-56, API 31+) overrides `accent`, `accentOnElevated`, `accentFill`, `onAccent`, `filterSelectedBg`, `filterSelectedFg` with wallpaper-derived colors; those ratios are unverifiable statically and can differ from every accent figure above.
- Segmented-control backgrounds for the light theme (`segmentedTrack`, `segmentedThumb`) and the light switch unchecked track were not captured as literal hex in this pass; the light `segmentedTrack`/`segmentedThumb` pairs are computed against `LightSurfaceElevated` #E5E5EA / `#FFFFFF` and the light switch track against #E9E9EA as inferred mappings.
- Dialog backgrounds are approximated as `surfaceElevated` (#E5E5EA light / #242426 dark); Material `AlertDialog` actually uses a container color role that is not exactly this token.
- Search-bar placeholder color assumed `textSecondary` for the floating-bar rows.
- Focus traversal order is Compose default composition order; the exact traversal position of the bottom-search-bar overlay relative to list rows is z-order dependent and not statically determinable.
- `stateDescription`/`onClickLabel` values are string resources not expanded here; their text content was not read.
- No `testTag` exists anywhere, so no instrumentation-test hook confirms any of the above node properties at runtime.
