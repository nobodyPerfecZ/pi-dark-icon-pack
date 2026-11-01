<div align="center">
  <img src="docs/images/logo.png" alt="Logo" height="300" />
  <h3>nobodyPerfecZ Dark Icon Pack 🌑</h3>
</div>

---

<div align="center">
    <h4> A hand-crafted dark icon pack for Android </h4>
    <a href="https://github.com/nobodyPerfecZ/nobodyperfecz-dark-icon-pack/actions/workflows/build.yml">
        <img src="https://github.com/nobodyPerfecZ/nobodyperfecz-dark-icon-pack/actions/workflows/build.yml/badge.svg" alt="Build">
    </a>
    <a href="https://github.com/nobodyPerfecZ/nobodyperfecz-dark-icon-pack/actions/workflows/lint.yml">
        <img src="https://github.com/nobodyPerfecZ/nobodyperfecz-dark-icon-pack/actions/workflows/lint.yml/badge.svg" alt="Lint">
    </a>
    <img src="https://img.shields.io/badge/android-7.0%2B%20(API%2024)-3DDC84?logo=android&logoColor=white" alt="Android Version">
    <img src="https://img.shields.io/badge/icons-444-d6def8" alt="Icon Count">
    <img src="https://img.shields.io/badge/built%20with-Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white" alt="Built with Jetpack Compose">
</div>
<div align="center">
  <img src="docs/images/preview.png" alt="Icon Preview" width="700" />
</div>

---

<div align="center">
  <p>Flat charcoal circles with soft periwinkle glyphs, designed to keep your home screen calm and consistent.
Every icon is drawn by hand as a vector, so it stays crisp at any size.</p>
</div>

## Features ✨

- **440+ hand-drawn icons** covering 1,600+ app activities, with new ones added by request
- **Searchable icon browser** — every icon sorted into 15 categories (Google, AI, Social, Finance,
  Tools, …), with a full-size preview
- **One-tap apply** for Nova, Apex, Action, ADW, Solo, Smart and Niagara Launcher, and step-by-step
  instructions for Lawnchair, Microsoft Launcher, One UI Home and others
- **Icon requests from inside the app** — missing an icon? Pick the apps and the app opens a
  prefilled GitHub issue for you
- **Change requests** — not happy with an icon? Its preview opens a prefilled issue for a redraw
- **Device stats on the start page** — what percentage of your apps are themed, and how many are
  still missing
- **Light, dark or follow-system** theming, plus an icon-shape preview (circle, squircle, rounded
  square, square, teardrop)
- **App shortcuts** — long-press the app icon to jump straight to Apply or Request
- **English and German** localization
- Supports Android 7.0 (API 24) and up

## Installation ⚙️

Build the APK with Gradle:

```bash
./gradlew assembleDebug
```

The APK lands in `app/build/outputs/apk/debug/`.

> ⚠️ **Important**: Requires JDK 21 and the Android SDK (target SDK 36).

## Usage 🚀

1. Install the APK on your device
2. Open your launcher's settings and select **nobodyPerfecZ Dark** as the icon pack —
   or open the app and apply it directly from the **Apply** section
3. Missing an icon? Open the app, pick the apps under **Request**, and it opens a prefilled
   [icon request issue](https://github.com/nobodyPerfecZ/nobodyperfecz-dark-icon-pack/issues/new?template=icon_request.md) for you

## Icon Workflow 🎨

Each icon is one file in `icons/src/`, holding its glyph, category, launcher components and trace
notes. The scripts in `scripts/` build everything else from those files:

| Script                                | Purpose                                                                                                          |
| ------------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `generate_svgs.py`                    | Generates the icon SVGs into `icons/svg/`                                                                        |
| `convert_icons.py`                    | Renders the SVGs to PNG drawables for the app (requires `cairosvg`)                                              |
| `generate_xmls.py`                    | Regenerates `drawable.xml`, `appfilter.xml`, and the launcher asset files in `res/xml/` and `assets/`            |

## Development 🔧

Contributions are welcome!

Please fork the repository and submit a pull request.

Make sure to follow the coding standards and test your changes on a real device or
emulator before submitting.

## License 📜

The app, source code, icon designs, vector files, PNGs, and branding are licensed under [CC BY-NC-SA 4.0](LICENSE). You may use, share, and fork this project, including its icons, as long as you credit nobodyPerfecZ, do not use it commercially, and release your version under the same license. See [NOTICE](NOTICE) for attribution details and exclusions. App names and logos shown in the icons belong to their respective owners and are not covered by this license.

The app is built with [Jetpack Compose](https://developer.android.com/jetpack/compose) and [Material 3](https://m3.material.io), licensed under the [Apache License 2.0](http://www.apache.org/licenses/LICENSE-2.0). It uses [Space Grotesk](https://floriankarsten.github.io/space-grotesk/), licensed under the [SIL Open Font License 1.1](docs/fonts).
