# Design Is — Scope

Date: 2026-12-27
Branch: `chore/deps-gradle-9.9.4` at `455ad44` (main `454f3af` merged via PR #6)

## What is audited

The whole user-facing surface of the Teldrive Android client — every Compose
screen and shared component that ships in the debug APK:

| Screen / surface | File |
|---|---|
| Navigation host | `app/src/main/kotlin/io/github/mndl27/teldrive/navigation/TeldriveNavHost.kt` |
| Server setup | `.../feature/setup/ServerSetupScreen.kt` |
| Sign-in | `.../feature/auth/LoginScreen.kt` |
| Files (browser, search, detail sheet) | `.../feature/files/FilesScreen.kt` |
| Settings | `.../feature/settings/SettingsScreen.kt` |
| Shared components | `.../core/ui/OledComponents.kt`, `ServerFlowLayout.kt`, `ServerSummary.kt` |
| Theme tokens | `.../core/ui/theme/Color.kt`, `Theme.kt`, `Type.kt` |
| Strings | `app/src/main/res/values/strings.xml` |
| App identity | `app/src/main/res/drawable/ic_launcher_*`, `mipmap-anydpi-v26/`, `values/themes.xml` |

Not audited: `data/`, `core/network`, `core/storage`, `di/` (no user-facing
surface), `AuthKeepAliveService` notification (one string pair only).

## Mode

**Static repository — no running instance.** No device, emulator, or `adb` on
this host (AGENTS.md "No device access"). All visual facts are read from
Compose source and theme tokens and marked **INFERRED**. No screenshot,
computed-style, or measured contrast value exists for this audit. On-device
UAT is the user's manual step and is reported as unverified.

## Primary user

Someone who self-hosts a Teldrive server (1.8.3 or 2.0.14+) and wants to reach
their files from an Android phone. Technical enough to know their own server
address; not expected to know API families, cursors, or JWT headers.

## Primary task

Set up once, then: open a folder, find a file, download or open it.

Secondary: sign in (Telegram QR / phone code / API key / Bearer), change or
reset the server, sign out, pick a theme.

## Constraints

- Brand: none beyond the name "Teldrive". Material 3 (Expressive), OLED-leaning
  dark surfaces, Inter + JetBrains Mono bundled.
- Stack: Kotlin, Jetpack Compose, Navigation 3, single `:app` module.
- Distribution: GitHub Pre-releases → Obtainium / F-Droid. 100% FOSS tree.
- `minSdk 26`, `targetSdk 36`. No Play Services, no analytics.
- No build or test may run locally; CI only (AGENTS.md).
- Accessibility floor: none written down. Platform defaults (Compose M3) apply.

## Reference designs / competitors

None supplied by the user. For principle #1 (innovative) the peer set is the
generic category: Nextcloud Android, Syncthing clients, Material Files,
official Telegram, Google Drive. No artifact from those was inspected.

## Input materials

- Source tree at `455ad44`.
- `.planning/PROJECT.md`, `.planning/REQUIREMENTS.md` — stated intent.
- `.planning/phases/01-UI-SPEC.md` — the phase-1 UI contract (search, sort,
  detail sheet, settings).
- No screenshots, no Figma, no user-supplied critique.
