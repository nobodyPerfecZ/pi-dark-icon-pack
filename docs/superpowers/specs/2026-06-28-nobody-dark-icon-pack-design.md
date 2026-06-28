# Nobody Dark Icon Pack — Design Specification

**Date:** 2026-06-28
**Project:** nobody-dark
**Developer:** nobodyPerfecZ

## Overview

An Android icon pack app called **"Nobody Dark Icon Pack"** built on the CandyBar dashboard library. The pack features dark circular icons with cornflower blue filled glyphs, inspired by the "Pix You Cornflower Dark" icon pack aesthetic. Icons are hand-crafted as SVGs and batch-converted to PNG for the CandyBar build.

## Visual Design

### Icon Composition

| Property | Value |
|----------|-------|
| Canvas size | 192 × 192 px |
| Output format | PNG-32 (alpha transparency) |
| Canvas background | Transparent |

### Circle Background

| Property | Value |
|----------|-------|
| Shape | Perfect circle |
| Fill color | `#1A1A1A` (near-black) |
| Diameter | ~88% of canvas (~168px) |
| Border | None |
| Effects | None — pure flat |

### Glyph

| Property | Value |
|----------|-------|
| Color | `#6495ED` (Cornflower Blue) |
| Style | Filled (solid shapes) |
| Max size | ~60% of circle diameter (~100px) |
| Shape language | Rounded — generous corner radii, pill shapes, circular elements, soft Bézier curves |
| Effects | None — pure flat |
| Cutouts | Use background color (`#1A1A1A`) for inner details (e.g., camera lens hole, phone screen) |

### Design Principles

- **No sharp corners or hard angles** — all rectangles use large border-radius (rx=14-16), gear teeth are circles, play buttons use curved paths
- **Consistent visual weight** — glyphs should feel equally "heavy" across all icons
- **Centered within circle** — optically centered, not just mathematically
- **Simplified app logos** — reduce each app to its most recognizable silhouette
- **Each icon is unique** — no template; every SVG is hand-crafted for optimal proportions

## Icon Workflow

### Source Files

- Hand-crafted SVG files stored in `icons/svg/`
- Each SVG is a complete icon: dark circle background + cornflower blue glyph
- SVG viewBox: `0 0 192 192`
- Naming convention: `ic_<appname>.svg` (lowercase, underscores, a-z/0-9 only)

### Conversion Pipeline

- `scripts/convert-icons.sh` batch-converts all SVGs in `icons/svg/` to 192×192 PNGs
- Uses `rsvg-convert` (from `librsvg`) or `inkscape` CLI as conversion tool
- Output PNGs go to `app/src/main/res/drawable-nodpi/`
- PNG naming matches SVG naming: `ic_<appname>.png`

### Adding a New Icon

1. Create `icons/svg/ic_newapp.svg` following the design spec
2. Run `scripts/convert-icons.sh`
3. Add entry to `assets/appfilter.xml` with the app's ComponentInfo
4. Add entry to `assets/drawable.xml` under the appropriate category
5. Build and test

## Project Structure

```
nobody-dark/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/nobodyperfecz/nobodydark/
│       │   └── MainActivity.java
│       ├── assets/
│       │   ├── appfilter.xml
│       │   ├── drawable.xml
│       │   └── theme_resources.xml
│       └── res/
│           ├── drawable-nodpi/          # Generated PNGs
│           ├── values/
│           │   ├── strings.xml
│           │   ├── colors.xml
│           │   └── arrays.xml
│           └── xml/
│               └── appfilter.xml
├── icons/
│   └── svg/                             # Source SVG files
├── build.gradle                         # Root Gradle config
├── settings.gradle                      # JitPack + module setup
├── scripts/
│   └── convert-icons.sh
└── gradle/wrapper/
```

## CandyBar Integration

### Library

- **CandyBar version:** 3.23.0
- **Source:** JitPack (`com.github.zixpo:candybar:3.23.0`)
- **Base project:** Clone from `zixpo/candybar-sample`, then customize

### Dashboard Theming

The CandyBar dashboard UI should match the icon aesthetic:

| Element | Color |
|---------|-------|
| Primary color | `#6495ED` (Cornflower Blue) |
| Primary dark | `#4A7BD4` |
| Accent color | `#6495ED` |
| Background | `#121212` |
| Surface | `#1E1E1E` |
| Text primary | `#EEEEEE` |
| Text secondary | `#888888` |

### App Identity

| Property | Value |
|----------|-------|
| App name | Nobody Dark Icon Pack |
| Package name | `com.nobodyperfecz.nobodydark` |
| Developer name | nobodyPerfecZ |
| Min SDK | 21 |
| Target SDK | 34 |
| Compile SDK | 34 |

### Key Manifest Intent Filters

The app must register for launcher icon pack discovery:
- `android.intent.action.MAIN` / `LAUNCHER`
- `org.adw.launcher.THEMES`
- `com.gau.go.launcherex.theme`
- `com.novalauncher.THEME`

### Configuration Files

**`appfilter.xml`** — Maps icons to app components:
```xml
<resources>
    <item component="ComponentInfo{com.android.chrome/com.google.android.apps.chrome.Main}"
          drawable="ic_chrome" />
</resources>
```

**`drawable.xml`** — Lists icons for the dashboard browser:
```xml
<resources>
    <category title="Google">
        <item drawable="ic_chrome" />
        <item drawable="ic_gmail" />
    </category>
</resources>
```

**`theme_resources.xml`** — Categorization for launcher theming (mirrors drawable.xml structure).

## Starter Icon Set (~60 icons)

### Google (~15)
Chrome, Gmail, Maps, YouTube, Play Store, Photos, Drive, Calendar, Keep, Messages, Phone, Contacts, Files, Clock, Calculator

### Social (~8)
Instagram, Facebook, X (Twitter), TikTok, Snapchat, Reddit, LinkedIn, Discord

### Messaging (~5)
WhatsApp, Telegram, Signal, Messenger, Slack

### Media (~5)
Spotify, YouTube Music, Netflix, Twitch, Podcasts

### Browsers (~3)
Firefox, Brave, Samsung Internet

### System (~8)
Settings, Camera, Gallery, Contacts, Calendar (system), Weather, Flashlight, Recorder

### Productivity (~5)
Outlook, Teams, Notion, Todoist, OneNote

### Shopping/Finance (~4)
Amazon, PayPal, eBay, Banking

### Tools (~4)
Authenticator, Bitwarden, Uber, Shazam

### Launchers (~3)
Nova, Lawnchair, Niagara

## Out of Scope (for v1)

- Wallpapers (CandyBar supports cloud wallpapers — can be added later)
- Kustom/KWGT widgets
- Muzei live wallpaper integration
- Play Store listing / publishing
- Paid icon requests
- Adaptive icon support (using legacy circular icons)
