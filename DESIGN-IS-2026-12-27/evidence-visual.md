# Visual Evidence — Teldrive Android (STATIC / INFERRED)

Audit date: 2026-12-27. Repository: `/home/protik/projects/teldrive-android`, branch `chore/deps-gradle-9.9.4`.
Mode: STATIC REPOSITORY. No running instance, no emulator, no adb, no screenshots, no computed styles.
Every visual claim below is **INFERRED** from Android/Compose source literals. Contrast ratios were
computed from the literal `Color(0x...)` hex values with the WCAG 2.1 relative-luminance formula
(script: `/tmp/wcag.py`, `/tmp/wcag2.py`); they are arithmetic, not measured from rendered pixels.

Path legend (all citations are relative to
`app/src/main/kotlin/io/github/mndl27/teldrive/` unless prefixed `res/`):

| Short name | File |
|---|---|
| Color.kt | `core/ui/theme/Color.kt` |
| Theme.kt | `core/ui/theme/Theme.kt` |
| Type.kt | `core/ui/theme/Type.kt` |
| OledComponents.kt | `core/ui/OledComponents.kt` |
| ServerFlowLayout.kt | `core/ui/ServerFlowLayout.kt` |
| ServerSummary.kt | `core/ui/ServerSummary.kt` |
| FilesScreen.kt | `feature/files/FilesScreen.kt` |
| LoginScreen.kt | `feature/auth/LoginScreen.kt` |
| ServerSetupScreen.kt | `feature/setup/ServerSetupScreen.kt` |
| SettingsScreen.kt | `feature/settings/SettingsScreen.kt` |
| values/themes.xml | `res/values/themes.xml` |
| values-night/themes.xml | `res/values-night/themes.xml` |

---

## Sources consulted

Read in full:

1. `Color.kt` (209 lines) — OLED dark palette, grouped light palette, `TeldriveColors`, both M3 schemes.
2. `Theme.kt` (67 lines) — dynamic-color overlay, CompositionLocal provisioning, `MaterialTheme` wiring.
3. `Type.kt` (137 lines) — Inter / JetBrains Mono families, 6 semantic text styles, M3 `Typography` overrides.
4. `OledComponents.kt` (460 lines) — grouped card, divider, segmented control, iOS switch, icon badge, shimmer.
5. `ServerFlowLayout.kt` (59 lines) — scaffold shell, 560 dp width cap, safe-drawing insets.
6. `ServerSummary.kt` (142 lines) — server summary card, session notice, inline progress.
7. `FilesScreen.kt` (2095 lines) — browser list, filters, pills, floating search bar, action sheet, download states.
8. `LoginScreen.kt` (865 lines) — QR / phone / key sign-in forms.
9. `ServerSetupScreen.kt` (389 lines) — URL entry and decision cards.
10. `SettingsScreen.kt` (749 lines) — settings sections, hero card, confirmation dialog.
11. `values/themes.xml` (10 lines) and `values-night/themes.xml` (10 lines).

Sweep for scope completeness (option B): `find feature core/ui -name '*.kt'` returned only
`QrCodeEncoder.kt`, `ServerVersion.kt`, and four `*ViewModel.kt` files beyond the list above.
Grep for `[0-9]+(\.[0-9]+)?\.(dp|sp)`, `RoundedCornerShape|CircleShape|shadowElevation|.shadow(`,
and `Color(0x` across all of `feature/` and `core/ui/` found **no additional literals** in those files.
INFERRED: the eight UI files above contain the complete visual token usage of the app's screens.

---

## Field 1: Spacing

### 1a. Spacing scale used for padding / Spacer / Arrangement / contentPadding / indent

Deduplicated, sorted array (dp) of every literal used in a spacing role:

```
[2, 3, 4, 5, 6, 8, 10, 12, 14, 16, 20, 22, 24, 28, 48, 60, 96]
```

| dp | Representative cites (file:line) | Role notes (INFERRED) |
|---|---|---|
| 2 | `OledComponents.kt:142` | segmented-control inner padding |
| 3 | `SettingsScreen.kt:499` | **ORPHAN — single spacing use** (connected-pill vertical padding) |
| 4 | `OledComponents.kt:184`, `SettingsScreen.kt:534`, `FilesScreen.kt:313` | segment label, flow-row gap, title spacer |
| 5 | `SettingsScreen.kt:565` | **ORPHAN — single spacing use** (verify chip vertical padding) |
| 6 | `OledComponents.kt:440`, `SettingsScreen.kt:502` | shimmer row gap, pill gap |
| 8 | `FilesScreen.kt:473`, `LoginScreen.kt:252`, `SettingsScreen.kt:253` | status dot gap, flow gaps |
| 10 | `ServerSummary.kt:111`, `FilesScreen.kt:1279` | notice dot gap, floating bar gap |
| 12 | `ServerSummary.kt:87`, `FilesScreen.kt:1016`, `LoginScreen.kt:251` | card body padding, progress-block inset |
| 14 | `ServerSummary.kt:55`, `OledComponents.kt:433`, `FilesScreen.kt:964` | row leading padding, row horizontal padding |
| 16 | `ServerFlowLayout.kt:31`, `FilesScreen.kt:306`, `LoginScreen.kt:145`, `ServerSetupScreen.kt:219`, `SettingsScreen.kt:191` | dominant horizontal gutter and card padding |
| 20 | `ServerFlowLayout.kt:31`, `LoginScreen.kt:119` | screen vertical padding, pre-form spacer |
| 22 | `SettingsScreen.kt:599` | **ORPHAN as spacing** (section-header top); second `22.dp` is the switch-thumb travel at `OledComponents.kt:261` |
| 24 | `FilesScreen.kt:768`, `SettingsScreen.kt:394`, `ServerSetupScreen.kt:92` | empty-card horizontal, footer vertical, setup spacer |
| 28 | `SettingsScreen.kt:599` | single spacing use (section-header start indent); `28.dp` at `OledComponents.kt:152,183` is a min height, not spacing |
| 48 | `FilesScreen.kt:768` | single padding use (empty-card vertical); 48 dp otherwise appears only as a touch-target size |
| 60 | `FilesScreen.kt:864`, `FilesScreen.kt:1016`, `OledComponents.kt:415` | divider indent aligned to leading icon column |
| 96 | `FilesScreen.kt:271` | **ORPHAN — single use** (minimum list bottom padding above floating bar) |

Orphan summary (literal appears exactly once in the codebase): `3.dp` (SettingsScreen.kt:499),
`5.dp` (SettingsScreen.kt:565), `96.dp` (FilesScreen.kt:271), `1.5.dp` (OledComponents.kt:303,
elevation), `11.dp` (ServerSummary.kt:51, corner radius), `27.dp` (OledComponents.kt:302, switch-thumb
size), `36.dp` (FilesScreen.kt:653, header button disc), `44.dp` (ServerSummary.kt:50, badge size),
`240.dp` (LoginScreen.kt:324, QR max width). INFERRED: the scale is not a strict 4 dp grid — odd values
3, 5, 11, 27, 31, 36, 44 exist as one-off component geometry.

### 1b. Other dp literals (dimensions, strokes, constraints), for completeness

```
[0, 0.5, 1, 1.5, 6, 7, 8, 9, 11, 14, 16, 18, 20, 26, 27, 28, 30, 31, 32, 36, 44, 48, 51, 52, 58, 60, 240, 560]
```

- `0.dp` elevation: `OledComponents.kt:95`, `FilesScreen.kt:849,876,894`.
- `0.5.dp` hairline strokes/dividers: `OledComponents.kt:111` (divider thickness), `ServerSummary.kt:107`, `FilesScreen.kt:534,1286,1367`, `LoginScreen.kt:108,257,270,327`, `ServerSetupScreen.kt:217`, `SettingsScreen.kt` (dialog borders absent) — see Field 6.
- `1.dp`: `OledComponents.kt:295` (switch outline border).
- `1.5.dp`: `OledComponents.kt:303` (switch-thumb shadow).
- Touch targets 48 dp: `FilesScreen.kt:645,718,1196,1211,1342`, `LoginScreen.kt:114,263,276,283,518,532,674,726,752`, `ServerSetupScreen.kt:171,196,284`, `SettingsScreen.kt:415,545,655`.
- Row heights 52 dp: `SettingsScreen.kt:268,294,359,623`; 60 dp file/shimmer row: `FilesScreen.kt:951`, `OledComponents.kt:432`.
- Switch geometry 51x31 dp: `OledComponents.kt:290`; segment track min 32 dp `OledComponents.kt:157`.
- Content width cap 560 dp: `ServerFlowLayout.kt:46`, `SettingsScreen.kt:182`, `FilesScreen.kt:1567`.
- QR max width 240 dp: `LoginScreen.kt:324`.

---

## Field 2: Type

### 2a. Explicit size arrays

Sorted `fontSize` literals (sp):

```
[12, 13, 14, 15, 16, 17, 24, 32]
```

Sorted `lineHeight` literals (sp):

```
[16, 18, 20, 21, 22, 30, 38]
```

| Size | Cite | Style |
|---|---|---|
| 12 sp / 16 sp | `Type.kt:78-79` | sectionHeader (Medium, +0.6 letterSpacing) |
| 12 sp / 16 sp | `Type.kt:86-87` | monoMeta (JetBrains Mono) |
| 13 sp / 18 sp | `Type.kt:71-72` | bodySecondary |
| 13 sp / 18 sp | `Type.kt:133-134` | labelMedium |
| 14 sp / 20 sp | `Type.kt:118-119` | bodyMedium |
| 14 sp / 20 sp | `Type.kt:126-127` | labelLarge |
| 15 sp / 20 sp | `Type.kt:110-111` | titleSmall |
| 16 sp / 21 sp | `Type.kt:64-65` | bodyPrimary |
| 17 sp / 22 sp | `Type.kt:56-57` | titleMedium |
| 24 sp / 30 sp | `Type.kt:101-102` | headlineSmall |
| 32 sp / 38 sp | `Type.kt:48-49` | largeTitle |

Letter-spacing literals: `-0.4.sp` (`Type.kt:50`), `-0.2.sp` (`Type.kt:58,103`), `0.6.sp` (`Type.kt:80`).

### 2b. Explicit per-screen overrides (bypassing the semantic scale)

- `fontSize = 13.sp`, `lineHeight = 16.sp`: segmented-control labels — `OledComponents.kt:191-193`.
- `fontSize = 13.sp`, `lineHeight = 18.sp`: category pills — `FilesScreen.kt:736-738`.
- `fontSize = 13.sp`, `lineHeight = 16.sp`: settings verify chip — `SettingsScreen.kt:579-581`.

### 2c. Where typography comes from

- Semantic styles via `TeldriveTheme.typography` (`Theme.kt:24-25`), provided by
  `LocalTeldriveTypography provides TeldriveTextScale` (`Theme.kt:63`). Used throughout, e.g.
  `FileScreen` largeTitle `FilesScreen.kt:308`, bodyPrimary `FilesScreen.kt:975`, bodySecondary
  `FilesScreen.kt:983`, monoMeta `FilesScreen.kt:483`, sectionHeader `FilesScreen.kt:1494`.
- M3 `MaterialTheme.typography` overrides (`Type.kt:94-137`): headlineLarge (=32/38), headlineSmall
  (24/30), titleMedium (=17/22), titleSmall (15/20), bodyLarge (=16/21), bodyMedium (14/20),
  bodySmall (=13/18), labelLarge (14/20), labelMedium (13/18), labelSmall (=12/16).
- **Inherited from M3 defaults (not overridden in Type.kt:94-137):** `displayLarge`, `displayMedium`,
  `displaySmall`, `headlineMedium`, `titleLarge`. INFERRED consequence: `AlertDialog` at
  `SettingsScreen.kt:684-690` supplies no `Text` style (`SettingsScreen.kt:689-690`), so its title/text
  use M3 `titleLarge`/`bodyMedium` defaults — the title is the one text run on the four screens not
  backed by Inter via `TeldriveTypography` (colors are overridden at `SettingsScreen.kt:687-688`).
- `MaterialTheme.typography.bodyMedium` (Inter 14/20) is used directly: `LoginScreen.kt:178,308,376,592`,
  `ServerSetupScreen.kt:89,307`. `labelLarge`: `LoginScreen.kt:308`, `ServerSetupScreen.kt:303`.

INFERRED: 8 font sizes and 7 line heights total; font family is always bundled Inter except
`monoMeta` (JetBrains Mono, `Type.kt:25-29,84`) and the non-overridden M3 defaults above.

---

## Field 3: Colors

### 3a. Counts

| Metric | Count | Basis |
|---|---|---|
| Raw `Color(0x...)` token literals in Color.kt | **62** | `grep -c 'Color(0x'` |
| Unique hex values in Color.kt | **54** | 8 literals repeat (e.g. `0x14000000` at `Color.kt:30,115`; `0x14FFFFFF` at `:15,83`; `0xFF2C1214` at `:93,206`; `0xFF8E8E93` at `:17,130`; `0xFFFFB4AB` at `:94,207`; `0xFFFFEAE8` at `:125,171`; `0xFF9E000E` at `:126,172`) |
| Hex literals outside Color.kt | **2** | `OledComponents.kt:305` `0x33000000` (new value); `LoginScreen.kt:327` `0x1F000000` (duplicate of `LightFloatingBarBorder`, Color.kt:29) |
| Named `Color` tokens referenced | **3** | `Color.White`, `Color.Black`, `Color.Transparent` |
| **Distinct color values referenced by UI** | **58** | 55 unique hex (54 + `0x33000000`) + 3 named |

Dead-token check: every one of the 62 literals is assigned either to a `TeldriveColors` field
(`Color.kt:74-136`) or to a Material 3 `ColorScheme` (`Color.kt:141-208`), and both are installed in
`MaterialTheme`/`LocalTeldriveColors` (`Theme.kt:34-35,61-65`). INFERRED: none are structurally dead;
however the M3 container/outline tokens (`primaryContainer`…`outlineVariant`) are never read directly
by the four screens — every M3 control gets explicit colors (`LoginScreen.kt:702-713`,
`ServerSetupScreen.kt:106-114`, `FilesScreen.kt:362-366,533`, `SettingsScreen.kt:684-690`).

Resource-level literals (duplicates of palette values, no new values): `values/themes.xml:4-5`
`#F2F2F7`; `values-night/themes.xml:4-5` `#000000`.

### 3b. Every hex token

| # | Literal | Token / field | Cite |
|---|---|---|---|
| 1 | 0xFF000000 | OledBackground | Color.kt:10 |
| 2 | 0xFF161618 | OledSurfaceGrouped | Color.kt:11 |
| 3 | 0xFF242426 | OledSurfaceElevated | Color.kt:12 |
| 4 | 0xEB1C1C1E | OledFloatingBar (92% alpha) | Color.kt:13 |
| 5 | 0x1FFFFFFF | OledFloatingBarBorder | Color.kt:14 |
| 6 | 0x14FFFFFF | OledDivider (8% alpha) | Color.kt:15 |
| 7 | 0xFFF5F5F7 | OledTextPrimary | Color.kt:16 |
| 8 | 0xFF8E8E93 | OledTextSecondary | Color.kt:17 |
| 9 | 0xFF0A84FF | IosBlue | Color.kt:18 |
| 10 | 0xFF006BE0 | IosBlueFillDark | Color.kt:19 |
| 11 | 0xFF30D158 | IosGreen | Color.kt:20 |
| 12 | 0xFFFF9F0A | IosOrange | Color.kt:21 |
| 13 | 0xFFFF453A | IosRed | Color.kt:22 |
| 14 | 0xFFF2F2F7 | LightBackground | Color.kt:25 |
| 15 | 0xFFFFFFFF | LightSurfaceGrouped | Color.kt:26 |
| 16 | 0xFFE5E5EA | LightSurfaceElevated | Color.kt:27 |
| 17 | 0xEBFFFFFF | LightFloatingBar | Color.kt:28 |
| 18 | 0x1F000000 | LightFloatingBarBorder | Color.kt:29 |
| 19 | 0x14000000 | LightDivider | Color.kt:30 |
| 20 | 0xFF000000 | LightTextPrimary | Color.kt:31 |
| 21 | 0xFF636368 | LightTextSecondary | Color.kt:32 |
| 22 | 0xFF005BB8 | IosBlueLight | Color.kt:33 |
| 23 | 0xFF1A752E | IosGreenLight | Color.kt:34 |
| 24 | 0xFFD97706 | IosOrangeLight | Color.kt:35 |
| 25 | 0xFFC40013 | IosRedLight | Color.kt:36 |
| 26 | 0xD9000000 | bottomScrim (dark, 85% alpha) | Color.kt:81 |
| 27 | 0x14FFFFFF | buttonBorder (dark) | Color.kt:83 |
| 28 | 0xFF389BFF | accentOnElevated (dark) | Color.kt:87 |
| 29 | 0xFF2C1214 | errorContainer (dark) | Color.kt:93 |
| 30 | 0xFFFFB4AB | onErrorContainer (dark) | Color.kt:94 |
| 31 | 0xFF0D0D0F | segmentedTrack (dark) | Color.kt:95 |
| 32 | 0xFF39393D | switchTrackUnchecked (dark) | Color.kt:97 |
| 33 | 0xFF636366 | switchBorderUnchecked (dark) | Color.kt:98 |
| 34 | 0xFF343438 | shimmerHighlight (dark) | Color.kt:102 |
| 35 | 0xE6F2F2F7 | bottomScrim (light, 90% alpha) | Color.kt:113 |
| 36 | 0x14000000 | buttonBorder (light) | Color.kt:115 |
| 37 | 0xFFFFEAE8 | errorContainer (light) | Color.kt:125 |
| 38 | 0xFF9E000E | onErrorContainer (light) | Color.kt:126 |
| 39 | 0xFFE9E9EA | switchTrackUnchecked (light) | Color.kt:129 |
| 40 | 0xFF8E8E93 | switchBorderUnchecked (light) | Color.kt:130 |
| 41 | 0xFFF5F5FA | shimmerHighlight (light) | Color.kt:134 |
| 42 | 0xFFE0F0FF | primaryContainer (Light scheme) | Color.kt:145 |
| 43 | 0xFF003266 | onPrimaryContainer (Light) | Color.kt:146 |
| 44 | 0xFFDDF5E4 | secondaryContainer (Light) | Color.kt:149 |
| 45 | 0xFF0B3B17 | onSecondaryContainer (Light) | Color.kt:150 |
| 46 | 0xFFFFEED9 | tertiaryContainer (Light) | Color.kt:153 |
| 47 | 0xFF452400 | onTertiaryContainer (Light) | Color.kt:154 |
| 48 | 0xFFC7C7CC | outline (Light) | Color.kt:166 |
| 49 | 0xFFD1D1D6 | outlineVariant (Light) | Color.kt:167 |
| 50 | 0xFFFFEAE8 | errorContainer (Light scheme) | Color.kt:171 |
| 51 | 0xFF9E000E | onErrorContainer (Light scheme) | Color.kt:172 |
| 52 | 0xFF0D2847 | primaryContainer (Dark) | Color.kt:180 |
| 53 | 0xFF99C8FF | onPrimaryContainer (Dark) | Color.kt:181 |
| 54 | 0xFF0F361A | secondaryContainer (Dark) | Color.kt:184 |
| 55 | 0xFF8EF0A6 | onSecondaryContainer (Dark) | Color.kt:185 |
| 56 | 0xFF3E2600 | tertiaryContainer (Dark) | Color.kt:188 |
| 57 | 0xFFFFD085 | onTertiaryContainer (Dark) | Color.kt:189 |
| 58 | 0xFF1C1C1E | surfaceContainerHigh (Dark) | Color.kt:199 |
| 59 | 0xFF3A3A3C | outline (Dark) | Color.kt:201 |
| 60 | 0xFF2C2C2E | outlineVariant (Dark) | Color.kt:202 |
| 61 | 0xFF2C1214 | errorContainer (Dark scheme) | Color.kt:206 |
| 62 | 0xFFFFB4AB | onErrorContainer (Dark scheme) | Color.kt:207 |
| — | 0x33000000 | switch-thumb border (20% black) | OledComponents.kt:305 |
| — | 0x1F000000 | QR-code card border | LoginScreen.kt:327 |
| — | Color.White | onAccent (`Color.kt:89,121`), thumb (`OledComponents.kt:304`), badge tint (`:320,341`), QR card (`LoginScreen.kt:326`), default badge tint (`SettingsScreen.kt:616`), warning badge (`ServerSetupScreen.kt:214`) | as cited |
| — | Color.Black | `onSecondary`/`onTertiary` Dark scheme (`Color.kt:183,187`), QR modules (`LoginScreen.kt:344`) | as cited |
| — | Color.Transparent | `surfaceTint` both schemes (`Color.kt:168,203`), search-bar gradient start (`FilesScreen.kt:1265`) | as cited |

INFERRED dynamic-color caveat: with `dynamicColor = true` (default, `Theme.kt:31`) on Android 12+,
`accent`, `accentOnElevated`, `accentFill`, `onAccent`, `filterSelectedBg`, `filterSelectedFg` are
replaced by wallpaper-derived colors (`Theme.kt:38-59`). Every accent pair in Field 4 holds only for
`dynamicColor = false` or API < 31.

---

## Field 4: Contrast (computed, WCAG 2.1)

### 4a. Primary text (`textPrimary`) against its actual surfaces

| Theme | Pair | Ratio |
|---|---|---|
| Dark | `#F5F5F7` (Color.kt:16) on `#000000` (Color.kt:10) | 19.29:1 |
| Dark | `#F5F5F7` on `#161618` (Color.kt:11) | 16.60:1 |
| Dark | `#F5F5F7` on `#242426` (Color.kt:12) | **14.23:1** (dark worst primary) |
| Light | `#000000` (Color.kt:31) on `#FFFFFF` (Color.kt:26) | 21.00:1 |
| Light | `#000000` on `#F2F2F7` (Color.kt:25) | 18.82:1 |
| Light | `#000000` on `#E5E5EA` (Color.kt:27) | **16.73:1** (light worst primary) |

### 4b. Secondary/body text (`textSecondary`) against its actual surfaces

| Theme | Pair | Ratio |
|---|---|---|
| Dark | `#8E8E93` (Color.kt:17) on `#000000` | 6.44:1 |
| Dark | `#8E8E93` on `#161618` | 5.54:1 |
| Dark | `#8E8E93` on `#242426` | **4.75:1** |
| Dark | `#8E8E93` on `#0D0D0F` segmented track (Color.kt:95) | 5.95:1 |
| Dark | `#8E8E93` on floating bar composited `#1A1A1C` (`0xEB1C1C1E` over black) | 5.33:1 |
| Light | `#636368` (Color.kt:32) on `#F2F2F7` | 5.35:1 |
| Light | `#636368` on `#FFFFFF` | 5.97:1 |
| Light | `#636368` on `#E5E5EA` | **4.76:1** |
| Light | `#636368` on floating bar composited `#FEFEFE` (`0xEBFFFFFF` over `#F2F2F7`) | 5.92:1 |

### 4c. Accent / status / error text

| Pair | Ratio |
|---|---|
| Dark accent `#0A84FF` (Color.kt:18) on `#000000` | 5.76:1 |
| Dark accent on `#161618` (TextButton accent on grouped card, `FilesScreen.kt:913,1024`) | 4.95:1 |
| Dark accent on floating bar `#1A1A1C` (`FilesScreen.kt:1374`) | 4.76:1 |
| Dark `accentOnElevated #389BFF` on `#242426` (`FilesScreen.kt:555,1403`) | 5.39:1 |
| Light accent `#005BB8` on `#FFFFFF` | 6.59:1 |
| Light accent on `#E5E5EA` | 5.25:1 |
| `onAccent #FFFFFF` on `accentFill #006BE0` dark (`FilesScreen.kt:364`) | 5.02:1 |
| `onAccent #FFFFFF` on `accentFill #005BB8` light | 6.59:1 |
| Dark green `#30D158` on `#161618` (`ServerSummary.kt:78`) | 8.94:1 |
| Light green `#1A752E` on `#FFFFFF` | 5.79:1 |
| Dark red `#FF453A` on `#161618` (`FilesScreen.kt:906`) | 5.30:1 |
| Dark red on `#242426` (`SettingsScreen.kt:697` confirm button) | **4.55:1** |
| Light red `#C40013` on `#FFFFFF` | 6.26:1 |
| Dark `onErrorContainer #FFB4AB` on `errorContainer #2C1214` (`ServerSummary.kt:98-99`) | 10.28:1 |
| Light `#9E000E` on `#FFEAE8` | 7.39:1 |
| Defined scheme pair `onPrimary #FFFFFF` on `primary #0A84FF` (Color.kt:179/178) | **3.65:1** |

### 4d. Worst pair

**Mandated body/primary-text pair (single worst enabled, primary/body semantics):**
`#8E8E93` (`OledTextSecondary`, Color.kt:17) on `#242426` (`OledSurfaceElevated`, Color.kt:12) =
**4.75:1**. Rendered at `SettingsScreen.kt:688` (`textContentColor = colors.textSecondary`) inside the
dialog container `SettingsScreen.kt:686` (`containerColor = colors.surfaceElevated`); also
`SettingsScreen.kt:578` on the busy chip background `SettingsScreen.kt:559-563`. Light counterpart:
`#636368` on `#E5E5EA` = 4.76:1 (same call sites via `LightTeldriveColors`).
Both pass WCAG AA normal text (4.5:1) narrowly and fail AAA (7:1). INFERRED.

**Lowest enabled text pair anywhere:** `#FF453A` (Color.kt:22) on `#242426` (Color.kt:12) = **4.55:1**
— `SettingsScreen.kt:697` confirm `contentColor = colors.red` on `SettingsScreen.kt:686`
`containerColor = colors.surfaceElevated`.

**Lowest defined pairing not demonstrably rendered:** `#FFFFFF` on `#0A84FF` = **3.65:1**
(Color.kt:179 on Color.kt:178). INFERRED unreferenced because all Buttons/controls pass explicit colors
(`LoginScreen.kt:729-733`, `FilesScreen.kt:363-366`, `SettingsScreen.kt:696-697`).

**Lowest including disabled text:** composited `#545458` on `#0D0D0F` = **2.58:1** — segmented label
`#8E8E93` at `alpha(0.55f)` (`OledComponents.kt:138,190`) on `segmentedTrack` (`OledComponents.kt:160`).
WCAG exempts disabled controls (1.4.3 exception).

**Non-text graphical contrast (not text):** white icon on `#FF9F0A` orange badge = 2.06:1
(`SettingsScreen.kt:312-315` gradient includes `IosOrange`; tint White `OledComponents.kt:320`), below
the 3:1 non-text minimum; light variant white on `#D97706` = 3.19:1 (`SettingsScreen.kt:337`).
Switch thumb `#FFFFFF` on unchecked track `#39393D` ≈ 10:1; chevron `#8E8E93@75%` (`FilesScreen.kt:995`,
`SettingsScreen.kt:642`) composited over `#161618` ≈ 3.7:1 (INFERRED, arithmetic).

---

## Field 5: States checklist

Legend: PRESENT = a code branch/renderer exists; MISSING = no branch found.
All entries INFERRED from control flow; runtime reachability not executed.

### FilesScreen (`FilesScreen.kt`)

| State | Status | Evidence |
|---|---|---|
| Empty | PRESENT | `EmptyFolderContainer` branch `FilesScreen.kt:372-378`; renderer `:747-793` (distinct copy for active query `:779-783`) |
| Loading | PRESENT | first-load shimmer `:340-347` (`OledShimmerList` `OledComponents.kt:366-419`); load-more `InlineProgress` `:869-886`; pull-to-refresh `:824-828` |
| Error | PRESENT | first-load `SessionNotice(isError = true)` + Retry `:348-371`; transient notice `:332-336`; load-more error `:887-921`; download failure text `:1088-1098` |
| Success | PRESENT | completed-download notice `:321-331`; completed row actions Open/Share `:1013-1042`; list render is implicit load success `:379-392` |
| Focus | MISSING — no branch found. No `FocusRequester`/`onFocusChanged`/`focusable`/`focusTarget` in `feature/` or `core/ui/` (repo grep); only `LocalFocusManager.clearFocus()` (`FilesScreen.kt:1237,1320`). Rows, pills, and header buttons (`:637-667`, `:709-743`) define no focus styling. |
| Disabled | PRESENT | download IconButton `enabled = !downloadBusy` `:1210`, busy tint `alpha = 0.45f` `:1217`; needs-permission disabled `:1194-1205`; refresh item `enabled = !isRefreshing` `:618`; its label uses `textSecondary` `:612-615` |

### LoginScreen (`LoginScreen.kt`)

| State | Status | Evidence |
|---|---|---|
| Empty | MISSING — no branch found; screen always renders title + server card + tabs/form (`LoginScreen.kt:92-161`) |
| Loading | PRESENT | `QrLoginUiState.Connecting` `:183-190`; `SignInButton(busyLabel)` renders `InlineProgress` `:735-738`; scanning `InlineProgress` `:244`; `isVerifying` disables tabs `:140,602` |
| Error | PRESENT | `QrLoginUiState.Failed` + `SessionNotice(isError = true)` `:209-218`; inline field errors `:445-450`, `:495-501`, `:692-695`; missing-client panel `:296-317` |
| Success | MISSING — no in-screen success branch; auth success leaves the screen (no success composable). Clipboard success only: `linkCopied` notice `:288-295` |
| Focus | MISSING — no branch found (no focus APIs in file). Only implicit M3 field focus border `focusedBorderColor = accent` `:708` and cursor `:711` |
| Disabled | PRESENT | `SignInButton` disabled colors `:732-733`, `enabled = enabled && busyLabel == null` `:735`; fields `enabled` `:431,481,654`; tabs `enabled` `:140,602`; segmented fade `OledComponents.kt:138` |

### ServerSetupScreen (`ServerSetupScreen.kt`)

| State | Status | Evidence |
|---|---|---|
| Empty | MISSING — no branch found; the screen always renders icon/title/field/actions (`ServerSetupScreen.kt:69-146`). Blank input is a validation error, not an empty state (`:94`, `:318`) |
| Loading | PRESENT | `isProbing` inline spinner `:173-180`; label switch Checking/Connect `:182-189`; cancel appears while probing `:191-203` |
| Error | PRESENT | `errorText` below field `:130-137`; `isError` field state `:103`; semantic `error(errorText)` `:100`; message mapping `:312-366` |
| Success | PRESENT (decision), MISSING (plain) | `pendingDecision` renders `SetupDecisionCard` `:140-145`, `:208-294`; no plain "connected" success panel exists — success navigates |
| Focus | MISSING — no branch found (no focus APIs). Only implicit field focus border `:110` and cursor `:113` |
| Disabled | PRESENT | field `enabled = !uiState.isSaving` `:101`; Connect `enabled = state.isConnectEnabled` `:162` with disabled colors `:168-169` |

### SettingsScreen (`SettingsScreen.kt`)

| State | Status | Evidence |
|---|---|---|
| Empty | MISSING — no branch found; all sections render unconditionally (`SettingsScreen.kt:180-399`) |
| Loading | PRESENT | `isVerifying` spinner `:568-573`; verify chip background swap while busy `:559-565` |
| Error | PRESENT | `VerifyFailed`/`StorageFailed` → `SessionNotice(isError = true)` `:215-228` |
| Success | PRESENT | `SessionActive` feedback `:211-214`, `:224-229`; copied-URL notice `:230-238` |
| Focus | MISSING — no branch found (no focus APIs). Rows (`:610-646`) and chips (`:543-585`) define no focus state; only implicit field focus in other screens |
| Disabled | PRESENT | rows `clickable(enabled = !uiState.isBusy)` `:362,548`; actions `enabled` `:338,352`; tabs `:260,283`; switch `:297,325`; `IosSwitch` alpha `OledComponents.kt:285`; chip color swap `:561,578` |

Summary: Empty 1/4 PRESENT, Loading 4/4, Error 4/4, Success 3/4 (LoginScreen missing), Focus 0/4,
Disabled 4/4.

---

## Field 6: Shape / elevation / corner radius

### 6a. Corner radii (distinct literal set)

```
[4, 6, 7, 8, 9, 11, 12, 14, 18]  + CircleShape
```

| Radius | Cite | Applied to |
|---|---|---|
| 4 dp | `OledComponents.kt:446,453` | shimmer placeholder bars |
| 6 dp | `SettingsScreen.kt:479` | server-URL copy hit area |
| 7 dp | `OledComponents.kt:170,172` | segmented thumb |
| 8 dp | `OledComponents.kt:318` (default badge), `:437` (shimmer icon), `FilesScreen.kt:498` (back cluster), `SettingsScreen.kt:416` (back bar) | icon badges / small controls |
| 9 dp | `OledComponents.kt:159,216` | segmented track and segment hit slot |
| 11 dp | `ServerSummary.kt:51` | 44 dp server badge |
| 12 dp | `ServerSetupScreen.kt:77`, `SettingsScreen.kt:467` | 48 dp hero badge |
| 14 dp | `ServerSummary.kt:106` (notice), `LoginScreen.kt:300,435,485,658` (field/notice), `FilesScreen.kt:532,1383` (menus), `ServerSetupScreen.kt:104` (field) | notices, text fields, dropdown menus |
| 18 dp | `OledComponents.kt:85` (default grouped card), `LoginScreen.kt:325` (QR card), `FilesScreen.kt:837-843` (first/last list row), `:873,891` (list footer) | cards and grouped-list rows |
| CircleShape | `OledComponents.kt:272,291,303,458`; `ServerSummary.kt:116`; `FilesScreen.kt:361,478,646,654,718,727,1284,1365,1657,1674,1721`; `LoginScreen.kt:107,256,269,727`; `ServerSetupScreen.kt:163,278`; `SettingsScreen.kt:498,546,563` | pills, buttons, dots, switch, badges |

INFERRED: three overlapping radii families coexist — 18 dp for grouped surfaces, 14 dp for
notices/fields/menus, 7-9 dp for segmented internals — plus one-off 6/11/12 and CircleShape.

### 6b. Elevation / shadow

| Value | Cite | Context |
|---|---|---|
| `shadowElevation = 0.dp` | `OledComponents.kt:95`; `FilesScreen.kt:849,876,894` | grouped card, all list rows/footers |
| `shadowElevation = if (colors.isDark) 0.dp else 4.dp` | `FilesScreen.kt:1287,1368` | floating search bar, tune button (light-only elevation) |
| `Modifier.shadow(1.dp, RoundedCornerShape(7.dp), clip = false)` | `OledComponents.kt:170` | segmented thumb, light theme only |
| `Modifier.shadow(1.5.dp, CircleShape, clip = false)` | `OledComponents.kt:303` | switch thumb |
| `tonalElevation` | none found (repo grep) | not used |

### 6c. Borders / strokes

| Value | Cite | Context |
|---|---|---|
| 0.5 dp hairline | `OledComponents.kt:111` (divider thickness); `ServerSummary.kt:107`; `FilesScreen.kt:534,1286,1367,1675`; `LoginScreen.kt:108,257,270,327`; `ServerSetupScreen.kt:217` | dividers, floating-bar border, outlined buttons, QR border, decision-card border |
| 1 dp | `OledComponents.kt:295` | unchecked switch outline |
| 0.5 dp thumb border `0x33000000` | `OledComponents.kt:305` | switch thumb |

INFERRED: the visual model is flat, border-separated, zero-elevation surfaces in dark mode; elevation
appears only in light mode (4 dp floating bar, 1-1.5 dp thumbs).

---

## Known gaps

1. **No rendered evidence.** Nothing here is a screenshot, pixel measurement, or computed style. All
   claims are INFERRED from source. On-device UAT (launch, rotation, edge-to-edge, IME, system Back)
   was not and cannot be run on this host (no emulator/adb per `AGENTS.md`).
2. **Contrast is arithmetic, not measured.** Ratios use WCAG 2.1 relative luminance on literal sRGB
   hex values. Alpha-composited surfaces (`OledFloatingBar` 0xEB, dividers 0x14, disabled 0.55/0.5
   fades, chevron `alpha = 0.75f`) were composited over assumed backgrounds (`#000000`, `#161618`,
   `#F2F2F7`); real compositing depends on what scrolls beneath.
3. **Dynamic Color can invalidate every accent ratio.** `dynamicColor` defaults to true (`Theme.kt:31`);
   on API 31+ `accent`/`accentFill`/`onAccent`/`accentOnElevated`/filter colors come from wallpaper
   (`Theme.kt:38-59`). Accent contrasts listed are conditional on `dynamicColor = false` or API < 31.
4. **M3 scheme tokens may be visually unreachable.** Buttons, menus, fields, dialogs all pass explicit
   colors, so `primary`/`onPrimary`/containers/outlines from `Color.kt:141-208` are INFERRED to be
   largely unrendered; no runtime trace proves which M3 internals consume them.
5. **State detection is branch-based.** PRESENT means a conditional renderer exists; it does not prove
   reachability (e.g. first-load `loadFailure` only renders when `entries.isEmpty()`,
   `FilesScreen.kt:348`).
6. **Focus states for clickable rows/buttons cannot be confirmed.** No focus APIs were found (repo
   grep). Compose's default indication may still draw a ripple/state layer at runtime; that is
   unmeasured here.
7. **Fonts not inspected.** Inter/JetBrains Mono binaries (`Type.kt:17-29`) were not opened; metric
   data (x-height, weight rendering) is unknown. Five M3 styles (display\*, headlineMedium,
   titleLarge) are unoverridden (Type.kt:94-137) and inherit platform defaults.
8. **Typography scale at large font scale.** Layout branches key off `fontScale >= 1.3f`
   (`FilesScreen.kt:268`, `SettingsScreen.kt:168`); rendered reflow was not verified.
9. **Resource themes are minimal.** `values/themes.xml:3` and `values-night/themes.xml:3` only set
   window/status/nav colors; no XML typography or shape tokens exist, so Compose is the sole visual
   source of truth.
