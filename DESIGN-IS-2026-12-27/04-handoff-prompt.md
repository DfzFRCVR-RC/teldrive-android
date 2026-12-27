# 04 — /make-plan Handoff

Verdict: **REDESIGN** (13/30). One fenced prompt below; self-contained — every placeholder filled, verdict paragraph and top moves inlined verbatim.

```text
/make-plan Redesign the Teldrive Android user-facing UI (Server Setup, Login, Files, Settings and ground shared shell) — one coherent design across all five screens. Current design failed a Dieter Rams audit at 13/30 with critical gaps in principles #9 (0/3), #8, #3, #4, #10 and #1 (all 1/3).

Verdict paragraph (quoted from 03-verdict.md):
> The Teldrive Android surface fails the Rams audit at 13/30 — below the 20 threshold — so the verdict is REDESIGN: rebuild the UI layer from purpose on one coherent system while preserving the working flow, token palette and accessibility semantics.

Why redesign and not refine: the total is 13/30, below the 20-row threshold, with five of ten principles at ≤1/3 and one at 0/3 (#9 environment); the defects are systemic (three overlapping radius families, orphan spacings, per-screen type overrides, undefined M3 type styles, 28 M3-default call sites, duplicated controls) and the weight failure (18,137,049 B measured debug APK, unshrunk release) is a build/packaging decision, not a restyle.

Preserve from current design (MUST be non-empty — at minimum, name the brand tokens):
- Palette: OLED-black + grouped-light token sets, contrast-verified 33/33 instantiated text pairs pass WCAG AA (worst rendered 4.55:1; dark primary 14.23:1). Evidence: Color.kt:10-36, :74-136.
- Type families: bundled Inter + JetBrains Mono; semantic TeldriveTextScale. Evidence: Type.kt:17-29, :48-134.
- Primary flow shape: first-run gate → server URL → probe → decision card; Files list → row → Download/Open/Share; Settings grouped sections. Evidence: ServerSetupScreen.kt:207-294; FilesScreen.kt:948-964, :206-236; SettingsScreen.kt:240,332,345.
- Accessibility semantics that already hold: 13/13 icon-only controls carry contentDescription; 6 heading() landmarks; all declared touch targets ≥48 dp; honest destructive-confirmation copy. Evidence: strings.xml:138,141,234; a11y evidence Fields 4 and 7.
- App identity: adaptive launcher icon, white checkmark on #006494, monochrome layer. Evidence: res/drawable/ic_launcher_background.xml, ic_launcher_foreground.xml, res/mipmap-anydpi-v26/ic_launcher.xml.
- Note: local builds are forbidden on this host (AGENTS.md); verification runs on GitHub Actions CI only, and on-device UAT is the user's manual step. The repo's current state has no redesign history; this prompt starts one.

Discard (MUST be non-empty — name the structural patterns causing the failures):
- Three overlapping radius families plus one-off radii, orphan spacings, per-screen type overrides and five undefined M3 type styles. Evidence: 01-evidence §#3 (radius literals [4,6,7,8,9,11,12,14,18] + CircleShape; orphans 3 at SettingsScreen.kt:499, 5 at :565, 96 at FilesScreen.kt:271; overrides OledComponents.kt:191-193, FilesScreen.kt:736-738, SettingsScreen.kt:579-581; Type.kt:94-137). Caused failure on principle #3.
- Duplicate sort menus and two surfaces for the same per-file actions. Evidence: FilesScreen.kt:546,601,1437,1474 and :1022,1032 vs :1654,1672. Caused failure on principle #10.
- Unshrunk packaging and unsubsetted fonts: release has isMinifyEnabled = false, no resource shrinking; 2,216,872 B of unbundled-subset TTFs. Evidence: app/build.gradle.kts:60; measured app-debug.apk 18,137,049 B. Caused failure on principle #9.
- M3 default-component look at 28 call sites where no explicit TeldriveColors are passed. Evidence: 01-evidence §#3 call-site list. Caused failure on principle #3.
- Credential jargon strings. Evidence: strings.xml:50,101-106. Caused failure on principle #4.

Top 3–5 moves from the audit (verbatim):
1. #9 Environmentally friendly — shrink the shipped artifact to the weight anchor. Enable R8/minify and resource shrinking in `release` (`app/build.gradle.kts:60` currently `isMinifyEnabled = false`; no `shrinkResources`, no baseline profile), subset or consolidate the six bundled TTFs (2,216,872 B measured, `app/src/main/res/font/`), and add reduced-motion handling for the one declared infinite animation (`OledShimmerList` `OledComponents.kt:372`; app-level reduced-motion reads currently 0). Success check: a measured release APK under 2 MB is the anchor's 0→3 target; at minimum land under the 2 MB ceiling. Evidence: `app/build.gradle.kts:60`, measured `app-debug.apk` 18,137,049 B (`0.2.0.149-debug`), font byte table in 01-evidence §#9.
2. #3 Aesthetic — collapse the visual system to one scale each for spacing, radius, type and colour. Choose one spacing scale (current spacing literals `[2,3,4,5,6,8,10,12,14,16,20,22,24,28,48,60,96]` with orphans `3` `SettingsScreen.kt:499`, `5` `:565`, `96` `FilesScreen.kt:271`); one radius family (current radii `[4,6,7,8,9,11,12,14,18]` + CircleShape); remove the three per-screen font overrides (`OledComponents.kt:191-193`, `FilesScreen.kt:736-738`, `SettingsScreen.kt:579-581`); define the five missing M3 typography styles (`Type.kt:94-137`) so `AlertDialog` (`SettingsScreen.kt:684-690`) renders in Inter; pass explicit `TeldriveColors` at the 28 M3-default-coloured call sites listed in 01-evidence §#3. Evidence: 01-evidence §#3, §Corrections C9.
3. #8 Thorough — design the missing states and focus treatment. Add explicit focus styling and focus order (`FocusRequester|focusable|focusGroup|focusProperties` = 0 matches; Focus states 0/4 in visual F5; indication overrides = 0, so only platform default exists) and empty states where absence is possible (Empty 1/4; only `files_empty_folder`, `strings.xml:145`); make the at-200 % font-scale branch not clip labels in fixed 32 dp tracks (`OledComponents.kt:157,195`, `FilesScreen.kt:725,739`); prune the 6 unreferenced strings and 3 dead props. Evidence: 01-evidence §#8, Dual D1/D4.
4. #4 Understandable — replace credential jargon with plain labels and one verb per action. Rewrite `login_key_or_token` "Key or Token" (`strings.xml:50`), `login_bearer_option` "Bearer JWT" (`:102`), `login_bearer_header` "Sent in the Authorization: Bearer header." (`:106`), `login_api_key_header` (`:105`) into task-language with a short helper; stop using "Verify" for session check (`SettingsScreen.kt:547`), password submit, and code submit. Evidence: 01-evidence §#4 jargon list.
5. #10 As little design as possible — remove duplicated affordances. Delete one of the two sort menus (`FilesScreen.kt:546,601` more-menu vs `:1437,1474` tune-menu), one of the two Open/Share surfaces (`:1022,1032` row vs `:1654,1672` sheet), collapse the two download-cancel control types (`:1167` vs `:1640`) into one, and reduce the three "edit server" entry points (`LoginScreen.kt:116`, `SettingsScreen.kt:348,674`) to one; also gate the "Dynamic color" row on API 31+ (`SettingsScreen.kt:292-305` vs `Theme.kt:38`) as the honesty companion. Evidence: 01-evidence §#10, §#6.

Redesign principles in priority order:
1. #9 Environmentally friendly — first render request ≤1 (already true), shipped artifact under 2 MB, motion gated by reduced-motion, dark mode honored (OLED black).
2. #3 Aesthetic — one spacing scale, one radius family, one type scale, one colour-token source; no orphan values.
3. #8 Thorough — all six states (empty, loading, error, success, focus, disabled) present and designed on every screen that can enter them.
4. #10 As little design as possible — one affordance per action; nothing removable.
5. #4 Understandable — no credential jargon in primary labels; one verb per action.

Deliverables for the plan:
- New information architecture (from purpose: set up once → open folder → find file → download/open; keep the three-line screen map but justify every element)
- New primary flow (low-fi, labeled, compared side-by-side to current, including the Files file-tap path)
- States checklist (empty, loading, error, success, focus, disabled) with the screen each state belongs to
- Token decisions (spacing scale, type scale, radius family, colour-token cap, M3 defaults rule) in one place
- Weight plan: R8/resource shrinking in release, font subsetting/consolidation, reduced-motion handling — with the measurable success check (APK size before/after)
- Migration path for users currently on the old design (no breaking data changes; settings/session intact)
- Cutover criteria (when is the old design retired)
- Verification plan: CI only (GitHub Actions), never local builds; on-device UAT items listed as unverified user steps

Anti-patterns to guard against (specific to REDESIGN):
- Porting old structure under new styling
- Keeping both designs behind a flag indefinitely
- Redesigning to follow a trend rather than the principles above
- Treating the Preserve list as optional — it must be filled before this handoff is valid
- Adding a new abstraction where a direct change suffices; adding token layers nobody consumes
- Shipping new design work that is not covered by the weight plan (same 17.3 MiB APK with a new coat of paint fails #9 again)
```

## Audit trail

- `00-scope.md` · `01-evidence.md` · `02-scorecard.md` (13/30) · `03-verdict.md` · appendices `evidence-structural.md`, `evidence-visual.md`, `evidence-a11y.md`, `evidence-weight.md`.
- All citations verified against `455ad44` except where the measurement is a live GitHub Pre-release (`0.2.0.149-debug`).
