# 03 — Verdict

**Total: 13 / 30** (`02-scorecard.md`)

## Verdict: **REDESIGN**

**The Teldrive Android surface fails the Rams audit at 13/30 — below the 20 threshold — so the verdict is REDESIGN: rebuild the UI layer from purpose on one coherent system while preserving the working flow, token palette and accessibility semantics.**

Rule applied mechanically (Phase 3): total < 20 → REDESIGN. No load-bearing principle (#2 useful, #4 understandable, #6 honest) scored 0, but the total alone decides; #9 environmentally friendly also scored 0 of 3 (measured shipped artifact is 17.3 MiB and unshrunk).

Dual-reading note: only #8 varies between strict and lenient readings (strict 1, lenient 2); the carried score is the lower — 1. #9 is 0 in both arms. The verdict is unchanged either way (total 14 at best, still < 20).

## Why not REFINE

- 13/30 is far from the 20 threshold; five of ten principles scored ≤1 and one scored 0.
- The defects are systemic, not local: three overlapping radius families plus nine distinct radii literals, orphan spacings, three per-screen type overrides, five M3 type styles left undefined so the confirmation dialog renders in platform defaults, 28 call sites that render M3 scheme defaults instead of the app's `TeldriveColors`, duplicate sort controls in two menus, duplicate Open/Share surfaces, 1/4 empty states and 0/4 designed focus states.
- Weight is structural: `isMinifyEnabled = false` and no shrinking in release, 2.2 MB of unsubsetted fonts, measured 18,137,049 B debug APK. That needs a build/packaging decision, not a restyle.

## Highest-leverage moves (top 5)

1. **#9 Environmentally friendly — shrink the shipped artifact to the weight anchor.** Enable R8/minify and resource shrinking in `release` (`app/build.gradle.kts:60` currently `isMinifyEnabled = false`; no `shrinkResources`, no baseline profile), subset or consolidate the six bundled TTFs (2,216,872 B measured, `app/src/main/res/font/`), and add reduced-motion handling for the one declared infinite animation (`OledShimmerList` `OledComponents.kt:372`; app-level reduced-motion reads currently 0). Success check: a measured release APK under 2 MB is the anchor's 0→3 target; at minimum land under the 2 MB ceiling. Evidence: `app/build.gradle.kts:60`, measured `app-debug.apk` 18,137,049 B (`0.2.0.149-debug`), font byte table in 01-evidence §#9.
2. **#3 Aesthetic — collapse the visual system to one scale each for spacing, radius, type and colour.** Choose one spacing scale (current spacing literals `[2,3,4,5,6,8,10,12,14,16,20,22,24,28,48,60,96]` with orphans `3` `SettingsScreen.kt:499`, `5` `:565`, `96` `FilesScreen.kt:271`); one radius family (current radii `[4,6,7,8,9,11,12,14,18]` + CircleShape); remove the three per-screen font overrides (`OledComponents.kt:191-193`, `FilesScreen.kt:736-738`, `SettingsScreen.kt:579-581`); define the five missing M3 typography styles (`Type.kt:94-137`) so `AlertDialog` (`SettingsScreen.kt:684-690`) renders in Inter; pass explicit `TeldriveColors` at the 28 M3-default-coloured call sites listed in 01-evidence §#3. Evidence: 01-evidence §#3, §Corrections C9.
3. **#8 Thorough — design the missing states and focus treatment.** Add explicit focus styling and focus order (`FocusRequester|focusable|focusGroup|focusProperties` = 0 matches; Focus states 0/4 in visual F5; indication overrides = 0, so only platform default exists) and empty states where absence is possible (Empty 1/4; only `files_empty_folder`, `strings.xml:145`); make the at-200 % font-scale branch not clip labels in fixed 32 dp tracks (`OledComponents.kt:157,195`, `FilesScreen.kt:725,739`); prune the 6 unreferenced strings and 3 dead props. Evidence: 01-evidence §#8, Dual D1/D4.
4. **#4 Understandable — replace credential jargon with plain labels and one verb per action.** Rewrite `login_key_or_token` "Key or Token" (`strings.xml:50`), `login_bearer_option` "Bearer JWT" (`:102`), `login_bearer_header` "Sent in the Authorization: Bearer header." (`:106`), `login_api_key_header` (`:105`) into task-language with a short helper; stop using "Verify" for session check (`SettingsScreen.kt:547`), password submit, and code submit. Evidence: 01-evidence §#4 jargon list.
5. **#10 As little design as possible — remove duplicated affordances.** Delete one of the two sort menus (`FilesScreen.kt:546,601` more-menu vs `:1437,1474` tune-menu), one of the two Open/Share surfaces (`:1022,1032` row vs `:1654,1672` sheet), collapse the two download-cancel control types (`:1167` vs `:1640`) into one, and reduce the three "edit server" entry points (`LoginScreen.kt:116`, `SettingsScreen.kt:348,674`) to one; also gate the "Dynamic color" row on API 31+ (`SettingsScreen.kt:292-305` vs `Theme.kt:38`) as the honesty companion. Evidence: 01-evidence §#10, §#6.

## Preserve (non-empty — must carry into redesign)

- **Palette**: OLED-black + grouped-light token sets (`Color.kt:10-36`, `:74-136`), contrast-verified — 33/33 instantiated text pairs pass WCAG AA (worst rendered 4.55:1), dark primary 14.23:1 (`Color.kt:16` on `:12`).
- **Type families**: bundled Inter + JetBrains Mono (`Type.kt:17-29`); semantic `TeldriveTextScale` (`Type.kt:48-134`).
- **Primary flow shape**: first-run gate → server URL → probe → decision card (`ServerSetupScreen.kt:207-294`); Files list → row → Download/Open/Share (`FilesScreen.kt:948-964`, `:206-236`); Settings grouped sections (`SettingsScreen.kt:240,332,345`).
- **Accessibility semantics that already hold**: 13/13 icon-only controls carry `contentDescription` (a11y F4); 6 `heading()` landmarks; all declared touch targets ≥48 dp (a11y F7); honest destructive-confirmation copy (`strings.xml:138,141,234`).
- **App identity**: adaptive launcher icon, white checkmark on `#006494`, with monochrome layer (`res/drawable/ic_launcher_*.xml`, `res/mipmap-anydpi-v26/ic_launcher.xml`).

## Discard (structural patterns causing the failures)

- Three overlapping radius families + one-off radii; orphan spacings; per-screen type overrides; five undefined M3 type styles. Evidence: 01-evidence §#3.
- Duplicate sort menus and two surfaces for the same per-file actions. Evidence: `FilesScreen.kt:546,601,1437,1474,1022,1032,1654,1672`. Caused failure on #10.
- Unshrunk packaging and unsubsetted fonts. Evidence: `app/build.gradle.kts:60`, 2,216,872 B font total. Caused failure on #9.
- M3 default-component look (explicit-token gaps) at the 28 listed call sites. Evidence: 01-evidence §#3. Caused failure on #3.
- Credential jargon strings. Evidence: `strings.xml:50,101-106`. Caused failure on #4.
