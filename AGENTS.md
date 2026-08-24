# AGENTS.md

This file provides guidance to AI systems when working on the code in this repository.

## Project Overview

**nobodyPerfecZ Dark Icon Pack** — an Android icon pack: flat charcoal circles with soft periwinkle
glyphs, Android 5.0+ (API 21), targeting SDK 36.

The app itself is a thin reskin of the [CandyBar](https://github.com/zixpo/candybar) dashboard
library. Only ~600 lines of Java exist; the library supplies every screen. Customisation happens by
**overriding library resources** (a local `res/` file with the same name wins) and by subclassing
four CandyBar entry points.

The icons are the actual product. They are **not drawn in a vector editor** — every glyph is a path
literal inside `scripts/generate_svgs.py`, and the launcher mapping files are emitted from a table in
`scripts/generate_xmls.py`. The Python scripts are the source of truth; the SVGs, PNGs and XMLs in
`app/` are build output that happens to be committed.

## Project Structure

```text
.
├── app/
│   ├── build.gradle            # SDK levels, CandyBar dep, and the `copyXMLs` task —
│   │                           #   copies appfilter/drawable into assets/ on assemble.
│   │                           #   NOT theme_resources.xml; the generator does that one.
│   └── src/main/
│       ├── AndroidManifest.xml # One activity + ~40 launcher intent filters (Nova, ADW,
│       │                       #   Lawnchair, Solo, Sony …). Widget + Muzei services.
│       ├── assets/             # Launcher-readable copies. See READ_ME_IMPORTANT.txt.
│       │   ├── appfilter.xml, drawable.xml, theme_resources.xml  # GENERATED — see scripts/
│       │   ├── themecfg.xml, desk.xml, app_func_theme.xml    # CandyBar stock, still
│       │   └── READ_ME_IMPORTANT.txt                         #   placeholder values
│       ├── java/com/nobodyperfecz/nobodydark/
│       │   ├── applications/CandyBar.java      # onInit() config; getDrawableClass() points
│       │   │                                   #   the library at R.drawable
│       │   ├── activities/MainActivity.java    # Swaps the drawer for a BottomNavigationView
│       │   │                                   #   and adds the custom Start tab
│       │   ├── fragments/StartFragment.java    # The Start page: parses appfilter.xml against
│       │   │                                   #   installed launcher activities for coverage %
│       │   ├── licenses/License.java           # Licence/donation config — ALL PLACEHOLDERS,
│       │   │                                   #   checker disabled
│       │   ├── services/                       # Empty subclasses the manifest requires
│       │   │   └── ClockWidget.java, MuzeiService.java
│       │   └── utils/SystemLanguage.java       # Resolves the zz_SYS "System" language sentinel
│       └── res/
│           ├── xml/            # appfilter/drawable/theme_resources GENERATED; themecfg,
│           │                   #   themeinfo, shortcuts, contributors hand-kept
│           ├── drawable-nodpi/ # ic_*.png — GENERATED from icons/svg/ (192×192)
│           │                   #   plus dashboard art (home_image, nav_head, about_image,
│           │                   #   profile_picture) and CandyBar's clock_*/icon_1..10
│           ├── drawable/       # The few real vector drawables (ripples, tiles, shadow)
│           ├── layout/         # OVERRIDES of CandyBar layouts — view IDs are load-bearing
│           ├── values/
│           │   ├── dashboard_configurations.xml    # CandyBar's config file, copied and edited
│           │   ├── strings_overrides.xml           # Library string overrides + Start page copy
│           │   ├── arrays_language.xml             # Adds the "System" entry (zz_SYS sentinel);
│           │   │                                   #   both arrays MUST stay index-aligned
│           │   ├── themes.xml, colors.xml, dimens.xml
│           │   └── launchers.xml, apex_settings.xml, changelog.xml,
│           │       dashboard_icon_pack.xml, dashboard_icon_name_replacer.xml
│           ├── values-de-rDE/  # German — THE one that ships (language code is de_DE)
│           ├── values-de/      # Fallback for other German regions; currently lags
│           ├── values-night/, values-v31/, values-night-v31/   # Dark + Material You
│           └── color/, font/, menu/, mipmap-*/
├── scripts/                    # THE SOURCE OF TRUTH for every icon and mapping
│   ├── generate_svgs.py        # `icons` dict: drawable name → glyph markup. Emits icons/svg/.
│   │                           #   ⚠️ No args = full regeneration = clobbers hand-edited SVGs
│   ├── generate_xmls.py        # `categories` dict of (drawable, component) pairs, plus
│   │                           #   `drawable_only` for picker-only icons (folders).
│   │                           #   Emits all six XMLs, into res/xml/ AND assets/.
│   ├── convert_icons.py        # ALL svg → png via cairosvg (usually not installed)
│   └── convert-icons.sh        # ALL svg → png via Inkscape (/usr/bin/inkscape)
├── icons/
│   ├── svg/                    # GENERATED by generate_svgs.py — do not hand-edit
│   │                           #   (except the three already divergent, see below)
│   ├── brand/                  # HAND-AUTHORED dashboard artwork, no generator:
│   │                           #   home_image, nav_head, about_image, profile_picture,
│   │                           #   ic_splash_screen
│   └── ic_launcher.svg
├── docs/
│   ├── superpowers/specs/      # Original design spec — colours are HISTORICAL, see below
│   ├── superpowers/plans/
│   ├── images/                 # README logo + preview
│   └── fonts/                  # Space Grotesk licence
├── .github/
│   └── workflows/              # build.yml, lint.yml
├── build.gradle                # Spotless config + shared SDK levels (ext block)
├── settings.gradle
├── gradle.properties
├── README.md
├── CLAUDE.md                   # Points at this file
└── AGENTS.md
```

## Commands

- **Build:** `./gradlew assembleDebug` → `app/build/outputs/apk/debug/` · **Release:** `./gradlew :app:assembleRelease` (what CI builds)
- **Format:** `./gradlew spotlessApply` · **Check:** `./gradlew spotlessCheck` (Java = google-java-format AOSP, plus `*.gradle` whitespace)
- **Python lint:** `ruff check scripts` · **Format:** `ruff format scripts`
- **Android lint:** `./gradlew lint` (`abortOnError = false` — it does not gate the build)
- **Regenerate mappings:** `python3 scripts/generate_xmls.py`
- **Regenerate icons:** `python3 scripts/generate_svgs.py ic_foo ic_bar` — **ALWAYS pass explicit names**
- **Render one PNG:** `inkscape -w 192 -h 192 icons/svg/ic_foo.svg -o app/src/main/res/drawable-nodpi/ic_foo.png`
- **Verify components on a device:** `adb shell cmd package query-activities --brief -a android.intent.action.MAIN -c android.intent.category.LAUNCHER`

Requires **JDK 17** and the Android SDK. There are no tests — `app/src/test` and `app/src/androidTest`
do not exist, so there is no test command; changes are verified by building and installing.

## CI/CD Pipelines

Both run on JDK 17 (Temurin) and trigger on push/PR against `main` and `develop`.

- [Building](.github/workflows/build.yml) — `./gradlew clean :app:assembleRelease`
- [Linting](.github/workflows/lint.yml) — `spotlessCheck`, then `ruff check` and `ruff format --check` over `scripts/`

## Templates

No issue or pull request templates exist yet. Add them under `.github/ISSUE_TEMPLATE/` and
`.github/pull_request_template.md` if wanted.

## Coding Standards

- **Generated Code:** NEVER hand-edit `icons/svg/*.svg`, `res/drawable-nodpi/ic_*.png`, or the six
  `appfilter.xml` / `drawable.xml` / `theme_resources.xml` files. ALWAYS edit the script in
  `scripts/` and re-run it — an edit to the output is silently reverted by the next run.
- **SVG regeneration:** ALWAYS pass explicit icon names to `generate_svgs.py`. A bare run regenerates
  everything and overwrites `ic_gmail`, `ic_google_calendar` and `ic_settings`, which have been
  hand-edited away from the generator.
- **PNG regeneration:** For a one-icon change, run Inkscape on that single file. NEVER run the bulk
  converters for one icon — they rewrite 200+ PNGs and bury the change.
- **Both directories:** `appfilter.xml` and `drawable.xml` live in BOTH `res/xml/` and `assets/`, and
  `theme_resources.xml` too. `generate_xmls.py` writes all of them; the Gradle `copyXMLs` task only
  covers the first two. NEVER sync them by hand.
- **Components:** Component names MUST be read off a real device with `adb ... query-activities`,
  never guessed or inferred from a package name. One app usually needs SEVERAL launcher activities —
  missing one means the icon silently does not apply.
- **Resource overrides:** When overriding a CandyBar layout, KEEP every view ID and widget type — the
  library's adapters look them up by ID and cast them. ALWAYS leave a header comment saying what the
  file overrides and why, as the existing ones do.
- **Localization:** German strings go in `values-de-rDE/`. NEVER add a user-facing string without its
  German counterpart. `languages_name` and `languages_code` in `arrays_language.xml` MUST stay
  index-aligned.
- **Java:** Formatted by Spotless (google-java-format, AOSP style). ALWAYS run `./gradlew
  spotlessApply` before committing — `spotlessCheck` gates CI.
- **Python:** Linted and formatted by ruff. The big data tables in `scripts/` are wrapped in
  `# fmt: off` — KEEP one `(icon, component)` entry per line and leave that guard in place.
- **Comments:** An icon entry MUST carry a comment recording what was measured off the source artwork
  and why its scale was chosen. This is the only record of the trace; it is what makes a later
  retrace possible.
- **Secrets:** `License.java` holds placeholders and the licence checker is off. NEVER commit a real
  licence key or product ID here; `local.properties` is untracked and stays that way.

## Icon Style Guide

The composition is fixed by `make_svg()` in `generate_svgs.py` and is not negotiable per icon:

| Property | Value |
| --- | --- |
| Canvas | 192 × 192, transparent |
| Circle | Flat `#313133`, centred, r = 84 |
| Glyph | Flat `#D6DDF7`, filled shapes |
| Cutouts | Drawn in `#313133`, the background colour |
| Effects | None — no gradients, shadows or strokes-as-decoration |

### Tracing

Trace from the app's **Play Store artwork on its 512 tile**, not from memory and not from a
third-party icon set — brands rebrand, and the pack has already had to retrace several icons that
were drawn from retired logos. Measure the real geometry off the PNG (edge positions, slopes, corner
radii) rather than eyeballing it. Place the result with:

```
transform="translate(96, 96) scale(S) translate(-255.5, -255.5)"
```

Older glyphs derived from simple-icons use the 24-unit form `translate(42, 42) scale(4.5)`; both are
fine, but new traces should use the 512 form.

### Sizing

Size by **visual weight, not bounding box**. Choose `S` so the glyph's furthest point lands at about
the same radius from centre as comparable icons already in the pack — most sit at r ≈ 58–66 in the
192 tile. Shape matters: a square or an X throws its corners much further than a disc throws its
edge, so angular marks need a smaller `S` than round ones to read at the same weight.

### Monochrome

The source artwork usually separates its parts by colour, which a one-colour glyph cannot do. Where
shapes would merge, hold them apart by drawing one as an outline and the other filled, or by a cutout
in the background colour. Check that the result still reads at 48 px, not just at 192.

> ⚠️ `docs/superpowers/specs/2026-06-28-*-design.md` is the ORIGINAL spec. Its colours
> (`#1A1A1A` / `#6495ED`) and its "no sharp corners, rounded shape language" rule are historical and
> no longer describe the pack. Follow the table above.

## Repo Conventions

- Branch off `develop`; PRs target `develop`. `main` is the release branch. Icon work uses
  `feature/icon-<app>`.
- Commits: `feat: added <App> app icon` for a new icon, `fix: ...` for a retrace or tweak.
- Adding an icon: glyph into `generate_svgs.py` → `(drawable, component)` rows into the right
  category in `generate_xmls.py` → run both generators → render the PNG.
- The icon-count badge in `README.md` should equal the `<item drawable=` count in
  `app/src/main/res/xml/drawable.xml`. It is updated in a separate batched sync PR, so it normally
  lags — do NOT "fix" it as a drive-by in an icon PR.

## Resources

### Core Stack

- [CandyBar dashboard](https://github.com/zixpo/candybar)
- [Android Gradle Plugin](https://developer.android.com/build)
- [Material Components for Android](https://m3.material.io/develop/android/mdc-android)
- [AndroidX](https://developer.android.com/jetpack/androidx)

### Icon Pack Formats

- [Adding icons and making them work](https://github.com/zixpo/candybar-sample/wiki/Adding-icons-and-making-them-work)
- [Advanced dashboard configurations](https://github.com/zixpo/candybar-sample/wiki/Advanced-dashboard-configurations)
- [Adaptive icons](https://developer.android.com/develop/ui/views/launch/icon_design_adaptive)
- [SVG paths](https://developer.mozilla.org/en-US/docs/Web/SVG/Reference/Attribute/d)

### Code Quality & Tooling

- [Spotless](https://github.com/diffplug/spotless/tree/main/plugin-gradle) · [google-java-format](https://github.com/google/google-java-format)
- [ruff](https://docs.astral.sh/ruff/)
- [Inkscape CLI](https://inkscape.org/doc/inkscape-man.html) · [cairosvg](https://cairosvg.org/documentation/)
