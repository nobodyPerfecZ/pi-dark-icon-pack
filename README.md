<div align="center">
  <img src="docs/images/logo.png" alt="Logo" height="300" />
  <h3>Pi Dark - Icon Pack 🌑</h3>
</div>

---

<div align="center">
    <h4>A dark icon pack for Android</h4>
    <a href="https://github.com/nobodyPerfecZ/pi-dark-icon-pack/actions/workflows/build.yaml">
        <img src="https://github.com/nobodyPerfecZ/pi-dark-icon-pack/actions/workflows/build.yaml/badge.svg" alt="Build">
    </a>
    <a href="https://github.com/nobodyPerfecZ/pi-dark-icon-pack/actions/workflows/lint.yaml">
        <img src="https://github.com/nobodyPerfecZ/pi-dark-icon-pack/actions/workflows/lint.yaml/badge.svg" alt="Lint">
    </a>
    <a href="https://codecov.io/gh/nobodyPerfecZ/pi-dark-icon-pack">
        <img src="https://codecov.io/gh/nobodyPerfecZ/pi-dark-icon-pack/graph/badge.svg?token=Bxhyf4lpXM" alt="Coverage">
    </a>
    <img src="https://img.shields.io/badge/android-7.0%2B%20(API%2024)-3DDC84?logo=android&logoColor=white" alt="Android Version">
    <img src="https://img.shields.io/badge/icons-492-d6def8" alt="Icon Count">
    <img src="https://img.shields.io/badge/built%20with-Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white" alt="Built with Jetpack Compose">
</div>
<div align="center">
  <img src="docs/images/preview.png" alt="Icon Preview" width="700" />
</div>

---

<div align="center">
  <p>Flat charcoal circles with soft periwinkle glyphs, each traced by hand from the app's own icon.</p>
</div>

## Features ✨

- **480+ icons** covering 1,800+ app activities, with new ones added on request
- **Icon browser** with search and a full-size preview
- **One-tap apply** for Nova, Apex, Action, ADW, Solo, Smart and Niagara Launcher, and step-by-step
  instructions for Lawnchair, Microsoft Launcher, One UI Home and POCO Launcher
- **Icon and change requests** as prefilled GitHub issues or emails, for a missing app or an outdated icon
- **English and German**, independent of the phone's language

## Installation ⚙️

Download the signed APK from the
[latest release](https://github.com/nobodyPerfecZ/pi-dark-icon-pack/releases/latest).

Or build it yourself with JDK 21 and the Android SDK (target SDK 36):

```bash
./gradlew assembleDebug
```

The APK lands in `app/build/outputs/apk/debug/`.

## Usage 🚀

1. Install the APK on your device.
2. Open your launcher's settings and select **Pi Dark - Icon Pack** as the icon pack.
3. To request missing icons, open the app, pick the apps under **Request**, and send the prefilled
   [icon request issue](https://github.com/nobodyPerfecZ/pi-dark-icon-pack/issues/new?template=icon_request.md)
   or email.

## Icon Workflow 🎨

Each icon is one file in `icons/src/`, holding its glyph, category, launcher components and trace
notes. The scripts in `scripts/` build everything else from those files. They need Python 3.12+ and
[uv](https://docs.astral.sh/uv/):

```bash
uv sync
uv run python scripts/generate_svgs.py ic_foo
uv run python scripts/convert_icons.py ic_foo
uv run python scripts/generate_xmls.py
```

| Script             | Purpose                                                                                        |
| ------------------ | ---------------------------------------------------------------------------------------------- |
| `generate_svgs.py` | Generates the icon SVGs into `icons/svg/`                                                      |
| `convert_icons.py` | Renders the SVGs to PNG drawables for the app                                                  |
| `generate_xmls.py` | Regenerates `drawable.xml`, `appfilter.xml` and the launcher files in `res/xml/` and `assets/` |

## Development 🔧

Fork the repository and open a pull request. Follow the coding standards in [AGENTS.md](AGENTS.md)
and test on a device or emulator. The checks from the
[pull request template](.github/pull_request_template.md) run with:

```bash
make check
```

To run the formatters, linters and security scans before every commit, install the
[prek](https://prek.j178.dev/) git hooks:

```bash
make install hooks
```

## License 📜

The app, source code, icon designs, vector files, PNGs, and branding are licensed under [CC BY-NC-SA 4.0](LICENSE).
You may use, share, and fork this project, including its icons, as long as you credit nobodyPerfecZ, do not use it commercially, and release your version under the same license.
See [NOTICE](NOTICE) for attribution details and exclusions.
App names and logos shown in the icons belong to their respective owners and are not covered by this license.

The app is built with [Jetpack Compose](https://developer.android.com/jetpack/compose) and [Material 3](https://m3.material.io), licensed under the [Apache License 2.0](http://www.apache.org/licenses/LICENSE-2.0).
It uses [M PLUS Rounded 1c](https://fonts.google.com/specimen/M+PLUS+Rounded+1c) and [Sofia Sans Extra Condensed](https://github.com/lettersoup/Sofia-Sans), licensed under the [SIL Open Font License 1.1](docs/fonts), and [Material Symbols](https://fonts.google.com/icons), licensed under the Apache License 2.0.
