# 02 — Scorecard (orchestrator-only; Dieter Rams ten principles)

Basis: `01-evidence.md` (consolidated) + appendices. Fixed anchors applied verbatim.
Tie-breaker: lower score. Score worst instance, not mean. Equal weights, 0–3 integers, max 30.
Dual-reading rule (user Option C): where strict and lenient arms differ, the **lower** score is recorded and the divergence is noted.

---

## 1. Good design is innovative — Score: 1/3
- **Evidence:** Standard M3/Navigation 3/PullToRefreshBox patterns (`FilesScreen.kt:755,824`, `Nav:100`); custom layer = iOS-style `IosSegmentedControl`/`IosSwitch` (`OledComponents.kt:126-311`), OLED-black palette (`Color.kt:10`), in-app QR canvas (`LoginScreen.kt:320-344`), version-probe decision card (`ServerSetupScreen.kt:207-294`).
- **Justification:** Imitates category patterns (file browser, client login) with minor variation; nothing beyond peers' vocabulary and no pattern not seen in 5+ peer products — so 1, not 2.

## 2. Good design is useful — Score: 2/3
- **Evidence:** Primary task completes: first-run gate forces Setup (`Nav` `initialRouteFor`), folder tap opens (`FilesScreen.kt:948-964`), file tap → action sheet Download/Open/Share (`:206-236`, corrected C1), search/tune/sort present (`:1305,1337,1360`), retry paths (`:359,910`). One extra tap for a file (row → sheet → action); no delete/rename dead ends.
- **Justification:** Task completes but an adjacent surface (the file action sheet) adds a step the row could own — anchor 2. Dual D1/D2 (focus/ripple) does not lower it: accessibility names are complete (13/13 icon-only controls) and platform feedback is not suppressed.

## 3. Good design is aesthetic — Score: 1/3
- **Evidence:** Coherent base: token palette (`Color.kt` 62 literals), semantic type scale (`Type.kt:48-134`), grouped-card radii 18 / fields 14 / segmented 7–9. Inconsistencies: orphan spacings `3` (`SettingsScreen.kt:499`), `5` (`:565`), `96` (`FilesScreen.kt:271`); 9 radii literals + CircleShape across three overlapping families; 3 per-screen type overrides bypass the scale; 5 M3 type styles unoverridden so the confirmation dialog title/text are M3 defaults, not Inter (`SettingsScreen.kt:684-690`, `Type.kt:94-137`); 28 M3-default-colored call sites (§#3 of 01-evidence).
- **Justification:** More than two minor inconsistencies across the audited surface → anchor 1. Static contrast passes (worst rendered 4.55:1), so not 0.

## 4. Good design is understandable — Score: 1/3
- **Evidence:** Jargon in user-facing strings: `login_key_or_token` "Key or Token" (`strings.xml:50`), `login_api_key_option` "API Key" (`:101`), `login_bearer_option` "Bearer JWT" (`:102`), `login_bearer_header` "Sent in the Authorization: Bearer header." (`:106`), `login_api_key_header` (`:105`), `settings_dynamic_color` "Dynamic color" (`:231`). One verb "Verify" for three actions (session check `SettingsScreen.kt:547`, password submit, phone-code submit). Structure is otherwise clear: 6 `heading()` landmarks, grouped sections, back affordances on Settings/Files (`SettingsScreen.kt:405-436`, `FilesScreen.kt:489-519`).
- **Justification:** 2–3 controls unclear and jargon present → anchor 1. Primary action remains identifiable (so not 0).

## 5. Good design is unobtrusive — Score: 2/3
- **Evidence:** OLED-black flat surfaces, 0 dp dark elevation, hairline borders (`Color.kt:10-15`, `OledComponents.kt:111`); 0 idle animations once settled (weight F4); 0 initial-load interruptions (weight F5); modal UI only on user action, both modals explicitly themed (`SettingsScreen.kt:686-688`, `FilesScreen.kt:212-214`). Chrome visible: utility row, 7-pill filter row, floating search pill (`FilesScreen.kt:288-404`).
- **Justification:** Chrome visible but quiet → anchor 2; decoration does not compete with content (no 1 or 3).

## 6. Good design is honest — Score: 2/3
- **Evidence:** No superlatives, no dark patterns; destructive actions confirm with precise copy (`files_sign_out_body` `strings.xml:138`, `files_change_server_body` `:141`, `settings_clear_download_records_body` `:234`); neutral cancel labels; confirm colour accent vs `colors.red` (`SettingsScreen.kt:697`); version-mismatch copy names exact versions; footer "Open Source" true (`:224`). One mismatch: "Dynamic color" row not SDK-gated, inert on API 26–30 (`SettingsScreen.kt:292-305` vs `Theme.kt:38`).
- **Justification:** ≤1 minor label↔behaviour mismatch, no deception → anchor 2. Not 3 because the inert toggle is a real (if small) promise/behaviour gap.

## 7. Good design is long-lasting — Score: 2/3
- **Evidence:** Token-based palette + semantic type scale; flat hairline surfaces; no skeuomorph; bundled Inter + JetBrains Mono (`Type.kt:17-29`); one dated marker: wallpaper-driven dynamic colour default-on (`Theme.kt:38-55`) makes the accent change per device/OS. iOS-style switch/segmented are long-lived patterns; M3 is the current platform language.
- **Justification:** One dated marker → anchor 2; not 1 (no fad gradients/trend typography/skeuomorph residue).

## 8. Good design is thorough — Score: 1/3 (carried lower arm)
- **Evidence:** States: Empty 1/4 (only Files has one + filtered-empty), Loading 4/4, Error 4/4, Success 3/4, Disabled 4/4, **Focus 0/4 strict** (no focus APIs; `indication` overrides 0 → platform default counts lenient). Cuts: 6 unreferenced strings, 3 dead props, text-scale clipping/ellipsis in fixed 32 dp tracks (`OledComponents.kt:157,195`), dialog title not Inter (`SettingsScreen.kt:689-690`).
- **Dual reading:** strict = 1 (focus absent as designed); lenient = 2 (Compose default focus state layer present since `indication` is never suppressed — verified 0 matches). **Carried: 1.**
- **Justification:** 2–3 states missing/rough under strict → anchor 1; error/loading/disabled complete prevents 0.

## 9. Good design is environmentally friendly — Score: 0/3 (both arms)
- **Evidence:** Shipped artifact measured: `app-debug.apk` **18,137,049 B (17.3 MiB)** (Pre-release `0.2.0.149-debug`); `isMinifyEnabled = false` in release too (`app/build.gradle.kts:60`), no shrinking, no baseline profile; 21 runtime deps; 2,216,872 B unsubsetted fonts (6 TTFs); 1 declared infinite animation (`OledShimmerList` `OledComponents.kt:372`, only while loading); reduced motion not read by app (0 matches for animator scale / `MotionDurationScale`); dark mode honored (OLED black, `Theme.kt:30`, `values-night`); 0 idle wakeups, FGS scoped to active sign-in; 1 network request on first Files render.
- **Dual reading:** strict = 0 (app-level reduced-motion absent; weight >2 MB). lenient = 0 (platform honours `MotionDurationScale`, but weight anchor still >2 MB). **Carried: 0** (same both arms).
- **Justification:** The anchor's size signal (>2 MB) is exceeded by an order of magnitude on the measured shipped APK; the platform-default motion leniency cannot lift a weight-driven 0.

## 10. Good design is as little design as possible — Score: 1/3
- **Evidence:** 81 declared interactive call sites (Files 42 of them); duplicated affordances: sort controls in two menus (`FilesScreen.kt:546,601` + `:1437,1474`), Open/Share on two surfaces (`:1022,1032` + `:1654,1672`), download-cancel as two control types (`:1167` + `:1640`), "edit server" in 3 places (`LoginScreen.kt:116`, `SettingsScreen.kt:348,674`), 7 category pills always visible; 6 dead strings, 3 dead props.
- **Justification:** 3–5 removable elements → anchor 1; page not dominated by decoration and primary flow has one step, so not 0.

---

## Total: **13 / 30**

| # | Principle | Score |
|---|---|---|
| 1 | Innovative | 1 |
| 2 | Useful | 2 |
| 3 | Aesthetic | 1 |
| 4 | Understandable | 1 |
| 5 | Unobtrusive | 2 |
| 6 | Honest | 2 |
| 7 | Long-lasting | 2 |
| 8 | Thorough | 1 (strict; lenient 2 — carried 1) |
| 9 | Environmentally friendly | 0 (both arms) |
| 10 | As little design as possible | 1 |
| | **Total** | **13** |

**Dual-reading divergences recorded:** #8 only (strict 1 vs lenient 2; carried 1). #9 identical in both arms. #3's dynamic-colour caveat (D5) is unverifiable, not divergent.
