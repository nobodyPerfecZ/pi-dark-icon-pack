# AGENTS.md

This file provides guidance to AI systems when working on the code in this repository.

## Project Overview

**pi-dark-icon-pack** is an Android icon pack: flat charcoal circles with soft periwinkle
glyphs, Android 7.0+ (API 24), targeting SDK 36.

## Project Structure

```text
.
├── app/
│   ├── build.gradle            # SDK levels and dependencies
│   └── src/main/
│       ├── AndroidManifest.xml # One activity, launcher filters, load-bearing <queries>
│       ├── assets/             # Launcher-readable copies
│       │   ├── appfilter.xml, drawable.xml, theme_resources.xml  # GENERATED
│       │   ├── themecfg.xml, desk.xml, app_func_theme.xml        # GO Launcher placeholders
│       │   └── READ_ME_IMPORTANT.txt
│       ├── java/com/nobodyperfecz/pidarkiconpack/
│       │   ├── IconPackApplication.kt, AppContainer.kt  # Application, repository holder
│       │   ├── activities/MainActivity.kt               # The ONLY activity
│       │   ├── ui/             # AppRoot, navigation, theme, components, one package per screen
│       │   ├── data/           # Repositories, LauncherCatalog
│       │   ├── domain/         # GitHub issue URL builders, LauncherApplier, ReapplyReminder
│       │   ├── receivers/      # PackageReplacedReceiver, reminds to re-apply after an update
│       │   └── util/           # Drawable lookup, HTML text, icon mask shapes
│       └── res/
│           ├── xml/            # appfilter, drawable, theme_resources GENERATED, rest hand-kept
│           ├── drawable-nodpi/ # ic_*.png GENERATED, plus dashboard art
│           ├── drawable/       # Nav, shortcut and donate vectors
│           ├── values/
│           │   ├── strings.xml           # ALL user-facing text
│           │   ├── arrays_changelog.xml  # Changelog entries
│           │   ├── themes.xml            # Splash and window themes only
│           │   ├── colors.xml            # Only colours XML needs
│           │   └── apex_settings.xml, dashboard_icon_pack.xml  # Launcher protocol
│           ├── values-de/      # German, covers de, de-AT, de-CH
│           ├── values-night/   # Dark splash and glyph colour
│           └── font/, mipmap-*/
├── scripts/
│   ├── icon_defs.py            # Loads and validates icons/src/, holds CATEGORIES
│   ├── generate_svgs.py        # icons/src/ → icons/svg/
│   ├── generate_xmls.py        # icons/src/ → all six XMLs in res/xml/ and assets/
│   ├── convert_icons.py        # icons/svg/ → PNGs
│   └── banner.py               # Startup banner for the scripts
├── icons/
│   ├── src/                    # SOURCE OF TRUTH, one ic_<app>.toml per icon
│   ├── svg/                    # GENERATED
│   ├── brand/                  # Hand-authored dashboard artwork
│   └── ic_launcher.svg
├── docs/
│   ├── images/                 # README logo and preview
│   └── fonts/                  # Space Grotesk licence
├── .github/
│   ├── ISSUE_TEMPLATE/         # Issue templates, headings are a contract with the app
│   ├── workflows/              # CI pipelines
│   └── pull_request_template.md
├── build.gradle                # Spotless config, shared SDK levels
├── settings.gradle
├── gradle.properties
├── pyproject.toml, uv.lock     # Python environment for scripts/
├── tox.ini                     # Runs every Python check
├── README.md
├── CLAUDE.md                   # Points at this file
└── AGENTS.md
```

## Commands

- **Verify components on a device:** `adb shell cmd package query-activities --brief -a android.intent.action.MAIN -c android.intent.category.LAUNCHER`
- **Look a component up when the app is not installed:** `curl -sL https://raw.githubusercontent.com/Donnnno/Arcticons/main/app/src/main/assets/appfilter.xml | grep -i '<pkg>'`

### Java (Gradle)

- **Build:** `./gradlew assembleDebug`
- **Release:** `./gradlew :app:assembleRelease :app:bundleRelease`
- **Format:** `./gradlew spotlessApply`
- **Check:** `./gradlew spotlessCheck`
- **Lint:** `./gradlew lint`
- **JVM tests:** `./gradlew :app:testDebugUnitTest`
- **Device tests (emulator):** `./gradlew :app:connectedDebugAndroidTest`
  - **Device tests (real device):**
  1. `./gradlew :app:installDebug :app:installDebugAndroidTest`
  2. `adb shell am instrument -w com.nobodyperfecz.pidarkiconpack.test/androidx.test.runner.AndroidJUnitRunner`
  3. `adb uninstall com.nobodyperfecz.pidarkiconpack.test`

### Python

- **Setup:** `uv sync`
- **All Checks:** `uv run tox`
- **Lint:** `uv run ruff check scripts`
- **Format:** `uv run ruff format scripts`
- **Type check:** `uv run ty check`
- **Security audit:** `uv run bandit -q -r scripts`
- **Dependency check:** `uv run deptry scripts`
- **Markdown lint:** `uv run rumdl check .`
- **Regenerate mappings:** `uv run python scripts/generate_xmls.py`
- **Regenerate icons:** `uv run python scripts/generate_svgs.py ic_foo ic_bar`
- **Render PNGs:** `uv run python scripts/convert_icons.py ic_foo ic_bar`

## CI/CD Pipelines

- [Building](.github/workflows/build.yml)
- [Linting](.github/workflows/lint.yml)
- [Release](.github/workflows/release.yml)

## Templates

- [Bug report](.github/ISSUE_TEMPLATE/bug.md)
- [Feature request](.github/ISSUE_TEMPLATE/feature.md) 
- [Icon request](.github/ISSUE_TEMPLATE/icon_request.md) 
- [Icon change](.github/ISSUE_TEMPLATE/icon_change.md)
- [Chore](.github/ISSUE_TEMPLATE/chore.md)
- [Question](.github/ISSUE_TEMPLATE/question.md)
- [Pull request](.github/pull_request_template.md)

## Coding Standards

### Repository

- **Conventional Commits:** ALWAYS write commits as `<type>: <summary>` in the past tense:
  - `<type>`: `feat`, `fix`, `refactor`, `chore` or `minor`
  - `<summary>`: one-line text which summarizes the commit changes.
- **Copyright Headers:** ALWAYS start a new source file with the CC BY-NC-SA 4.0 header.

### Kotlin

- **Formatting:** ALWAYS run `./gradlew spotlessApply` before committing.
- **Kotlin Plugin:** ALWAYS use AGP's built-in Kotlin support. NEVER add `org.jetbrains.kotlin.android`.
- **Compose:** ALWAYS build UI in Compose. NEVER add `res/layout/` or `res/menu/`.
- **Colours:** ALWAYS add colours to `ui/theme/Color.kt`, NEVER to `colors.xml`.
- **Localization:** ALWAYS add every user-facing string to `values/` and `values-de/`.
- **App ID:** NEVER change `applicationId` or `@string/iconpack`.
- **Launcher Filters:** NEVER remove or move the launcher `<intent-filter>` blocks in `AndroidManifest.xml`.
- **Main Activity:** NEVER rename or move `activities.MainActivity`.
- **Queries:** NEVER remove the MAIN/LAUNCHER entry of `<queries>` in `AndroidManifest.xml`.

### Python

- **Type Hints:** All functions and methods MUST include complete type hints for arguments and return values.
- **Function Docstrings:** All functions and methods MUST include `Google Python Style Guide` docstring format. Keep them concise, short and human-readable.
- **Module Docstrings:** NEVER write module docstrings.
- **Logging:** ALWAYS use `loguru` for logging.
- **Logging Message:** ALWAYS use f-strings for the logging message.
- **Modern Python:** ALWAYS use modern Python features and best practices, e.g. `pathlib` over `os` for file operations.
- **Comments:** Good code is self-documenting, avoid comments unless absolutely necessary. Keep them concise, short and human-readable.

### Icons

- **Generated Files:** NEVER hand-edit generated SVGs, PNGs or XMLs. ALWAYS edit `icons/src/` and re-run the generators.
- **Icon Sources:** ALWAYS add a new icon as a new `icons/src/ic_<app>.toml`. NEVER put per-icon data in a shared file.
- **Icon Regeneration:** ALWAYS pass the names of the changed icons to `generate_svgs.py` and `convert_icons.py`. NEVER regenerate every SVG or PNG.

## Icon Style Guide

The composition is fixed by `make_svg()` in `generate_svgs.py` and is not negotiable per icon:

| Property | Value                                                 |
|----------|-------------------------------------------------------|
| Canvas   | 192 × 192, transparent                                |
| Circle   | Flat `#313133`, centred, r = 84                       |
| Glyph    | Flat `#D6DDF7`, filled shapes                         |
| Cutouts  | Drawn in `#313133`, the background colour             |
| Effects  | None — no gradients, shadows or strokes-as-decoration |

### Tracing

Trace from the app's **current Play Store artwork on its 512 tile**, NEVER from memory or a
third-party icon set. Measure edges, slopes and corner radii off the PNG. Place the result with:

```text
transform="translate(96, 96) scale(S) translate(-255.5, -255.5)"
```

Older glyphs use the 24-unit form `translate(42, 42) scale(4.5)`. New traces MUST use the 512 form.

### Size

Size by **visual weight, not bounding box**. Choose `S` so the glyph's furthest point sits at
r ≈ 58–66 in the 192 tile. Angular marks need a smaller `S` than round ones, their corners reach
further out.

### Monochrome

Where shapes would merge in one colour, draw one as an outline and the other filled, or separate
them with a cutout. ALWAYS check that the result still reads at 48 px.

## Resources

### Core Stack

- [Jetpack Compose](https://developer.android.com/jetpack/compose) · [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
- [Android Gradle Plugin](https://developer.android.com/build)
- [Material 3 for Compose](https://developer.android.com/jetpack/compose/designsystems/material3)
- [AndroidX](https://developer.android.com/jetpack/androidx)

### Icon Pack Formats

- [Adaptive icons](https://developer.android.com/develop/ui/views/launch/icon_design_adaptive)
- [SVG paths](https://developer.mozilla.org/en-US/docs/Web/SVG/Reference/Attribute/d)

### Code Quality & Tooling

- [Spotless](https://github.com/diffplug/spotless/tree/main/plugin-gradle)
- [ktfmt](https://github.com/facebook/ktfmt)
- [ruff](https://docs.astral.sh/ruff/)
- [cairosvg](https://cairosvg.org/documentation/)
