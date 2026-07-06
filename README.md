# nobodyPerfecZ Dark Icon Pack

A hand-crafted **dark icon pack** for Android — flat charcoal circles with soft periwinkle glyphs, designed to keep your home screen calm and consistent.

Every icon is drawn by hand as a vector, so it stays crisp at any size.

## Features

- **169+ hand-drawn icons**, with new ones added by request
- **Icon requests from inside the app** — missing an icon? Send a request in a few taps
- **Coverage stat on the start page** — shows what percentage of the apps on your device are themed
- **Dark, light, and Material You** theming
- **English and German** localization
- Works with all major launchers (Nova, Lawnchair, Niagara, Smart Launcher, and more)
- Supports Android 5.0 (API 21) and up

## Building

```sh
./gradlew assembleDebug
```

The APK lands in `app/build/outputs/apk/debug/`.

## Icon workflow

Icons are authored as SVGs and converted for the app with the scripts in `scripts/`:

1. `generate_svgs.py` — generates the icon SVGs into `icons/svg/`
   (note: a full regeneration overwrites hand-edited SVGs — see the script before running it)
2. `convert_icons.py` / `convert-icons.sh` — renders the SVGs to PNG drawables for the app (requires `cairosvg`)
3. `generate_xmls.py` — regenerates `drawable.xml`, `appfilter.xml`, and the launcher asset files in `app/src/main/res/xml/` and `app/src/main/assets/`

## License

The icon designs, wallpapers, branding, vector files, and custom configuration are **proprietary** — see [LICENSE](LICENSE). You may not redistribute or reuse the artwork.

The app is built on [CandyBar](https://github.com/zixpo/candybar), an open-source icon pack dashboard licensed under the [Apache License 2.0](http://www.apache.org/licenses/LICENSE-2.0).
