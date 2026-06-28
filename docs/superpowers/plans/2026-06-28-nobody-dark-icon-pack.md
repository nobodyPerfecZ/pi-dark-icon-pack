# Nobody Dark Icon Pack — Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build a working Android icon pack app using CandyBar, with ~60 hand-crafted dark circular icons with cornflower blue filled glyphs.

**Architecture:** Clone `zixpo/candybar-sample` as the project template. Customize branding, theming, and configuration. Hand-craft SVG icons, convert to PNG via shell script, and wire them into CandyBar's XML configuration files.

**Tech Stack:** Android (Java), CandyBar 3.23.0 (via JitPack), SVG icons, `rsvg-convert` for SVG→PNG conversion, Bash scripting.

**Design Spec:** `docs/superpowers/specs/2026-06-28-nobody-dark-icon-pack-design.md`

---

### Task 1: Initialize Project from candybar-sample

**Files:**
- Clone: entire project from `zixpo/candybar-sample`
- Modify: directory structure for nobody-dark

- [ ] **Step 1: Clone candybar-sample into a temporary location**

```bash
cd /home/dennis/Projekte/android
git clone https://github.com/zixpo/candybar-sample.git nobody-dark-temp
```

- [ ] **Step 2: Copy sample project files into nobody-dark**

Copy the Android project files from the cloned sample into the existing `nobody-dark` repo, excluding `.git`:

```bash
cd /home/dennis/Projekte/android
cp -r nobody-dark-temp/app nobody-dark/
cp -r nobody-dark-temp/gradle nobody-dark/
cp nobody-dark-temp/build.gradle nobody-dark/
cp nobody-dark-temp/settings.gradle nobody-dark/
cp nobody-dark-temp/gradlew nobody-dark/
cp nobody-dark-temp/gradlew.bat nobody-dark/
cp nobody-dark-temp/gradle.properties nobody-dark/ 2>/dev/null || true
cp nobody-dark-temp/proguard-rules.pro nobody-dark/ 2>/dev/null || true
chmod +x nobody-dark/gradlew
```

- [ ] **Step 3: Clean up temp directory**

```bash
rm -rf /home/dennis/Projekte/android/nobody-dark-temp
```

- [ ] **Step 4: Create icon source directories**

```bash
mkdir -p /home/dennis/Projekte/android/nobody-dark/icons/svg
mkdir -p /home/dennis/Projekte/android/nobody-dark/scripts
```

- [ ] **Step 5: Commit initial project structure**

```bash
cd /home/dennis/Projekte/android/nobody-dark
git add -A
git commit -m "feat: initialize project from candybar-sample template"
```

---

### Task 2: Configure Gradle Build Files

**Files:**
- Modify: `settings.gradle`
- Modify: `app/build.gradle`

- [ ] **Step 1: Update `settings.gradle`**

Replace the contents of `settings.gradle` with:

```gradle
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}

rootProject.name = 'NobodyDark'
include ':app'
```

- [ ] **Step 2: Update `app/build.gradle`**

Update the module-level build file. Key changes: package name, namespace, and CandyBar dependency version.

```gradle
plugins {
    id 'com.android.application'
}

android {
    namespace 'com.nobodyperfecz.nobodydark'
    compileSdk 34

    defaultConfig {
        applicationId "com.nobodyperfecz.nobodydark"
        minSdk 21
        targetSdk 34
        versionCode 1
        versionName "1.0.0"
    }

    buildTypes {
        release {
            minifyEnabled true
            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
        }
    }

    compileOptions {
        sourceCompatibility JavaVersion.VERSION_1_8
        targetCompatibility JavaVersion.VERSION_1_8
    }

    lint {
        abortOnError false
    }
}

dependencies {
    implementation 'com.github.zixpo:candybar:3.23.0'
}
```

- [ ] **Step 3: Verify Gradle wrapper version**

Check `gradle/wrapper/gradle-wrapper.properties` and ensure the Gradle version is compatible with AGP. For AGP 8.2.x, use Gradle 8.5:

```properties
distributionBase=GRADLE_USER_HOME
distributionPath=wrapper/dists
distributionUrl=https\://services.gradle.org/distributions/gradle-8.5-all.zip
networkTimeout=10000
validateDistributionUrl=true
zipStoreBase=GRADLE_USER_HOME
zipStorePath=wrapper/dists
```

- [ ] **Step 4: Commit Gradle configuration**

```bash
cd /home/dennis/Projekte/android/nobody-dark
git add settings.gradle app/build.gradle gradle/
git commit -m "build: configure Gradle for Nobody Dark with CandyBar 3.23.0"
```

---

### Task 3: Configure MainActivity and AndroidManifest

**Files:**
- Create: `app/src/main/java/com/nobodyperfecz/nobodydark/MainActivity.java`
- Modify: `app/src/main/AndroidManifest.xml`
- Delete: old sample package directory (if exists)

- [ ] **Step 1: Create the package directory and MainActivity**

```bash
mkdir -p /home/dennis/Projekte/android/nobody-dark/app/src/main/java/com/nobodyperfecz/nobodydark
```

Create `app/src/main/java/com/nobodyperfecz/nobodydark/MainActivity.java`:

```java
package com.nobodyperfecz.nobodydark;

import candybar.lib.activities.CandyBarMainActivity;

public class MainActivity extends CandyBarMainActivity {
    // CandyBar handles all dashboard functionality.
    // Configuration is done via XML resource files.
}
```

- [ ] **Step 2: Remove old sample package directory**

```bash
rm -rf /home/dennis/Projekte/android/nobody-dark/app/src/main/java/com/candybar
```

- [ ] **Step 3: Update AndroidManifest.xml**

Replace `app/src/main/AndroidManifest.xml` with:

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:supportsRtl="true"
        android:theme="@style/CandyBar.Theme.DayNight">

        <activity
            android:name=".MainActivity"
            android:exported="true">

            <!-- Standard launcher entry -->
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>

            <!-- ADW Launcher -->
            <intent-filter>
                <action android:name="org.adw.launcher.THEMES" />
                <category android:name="android.intent.category.DEFAULT" />
            </intent-filter>

            <!-- Nova Launcher -->
            <intent-filter>
                <action android:name="com.novalauncher.THEME" />
            </intent-filter>

            <!-- GO Launcher -->
            <intent-filter>
                <action android:name="com.gau.go.launcherex.theme" />
            </intent-filter>

            <!-- ADW Icon Picker -->
            <intent-filter>
                <action android:name="org.adw.launcher.icons.ACTION_PICK_ICON" />
            </intent-filter>

        </activity>

    </application>

</manifest>
```

- [ ] **Step 4: Commit**

```bash
cd /home/dennis/Projekte/android/nobody-dark
git add -A
git commit -m "feat: configure MainActivity and AndroidManifest for Nobody Dark"
```

---

### Task 4: Configure Dashboard Theming and Branding

**Files:**
- Modify: `app/src/main/res/values/colors.xml`
- Modify: `app/src/main/res/values/strings.xml`
- Modify or Create: `app/src/main/res/values/dashboard_configurations.xml`

- [ ] **Step 1: Update `colors.xml`**

Replace `app/src/main/res/values/colors.xml` with dark theme colors matching the icon aesthetic:

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="colorPrimary">#6495ED</color>
    <color name="colorPrimaryDark">#4A7BD4</color>
    <color name="colorAccent">#6495ED</color>
</resources>
```

- [ ] **Step 2: Update `strings.xml`**

Update `app/src/main/res/values/strings.xml`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="app_name">Nobody Dark Icon Pack</string>
</resources>
```

- [ ] **Step 3: Configure `dashboard_configurations.xml`**

Update or create `app/src/main/res/values/dashboard_configurations.xml`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Developer email for icon requests -->
    <string name="email_id" translatable="false">your-email@example.com</string>

    <!-- Wallpapers JSON URL (empty to disable) -->
    <string name="walls_url" translatable="false"></string>

    <!-- Feature toggles -->
    <bool name="premium_request_enabled">false</bool>
    <bool name="enable_icon_request">true</bool>
    <bool name="enable_wallpapers">false</bool>
</resources>
```

Note: Update `email_id` with your actual email address if you want icon request functionality.

- [ ] **Step 4: Commit**

```bash
cd /home/dennis/Projekte/android/nobody-dark
git add app/src/main/res/values/
git commit -m "style: configure dark theme with cornflower blue accents"
```

---

### Task 5: Create SVG → PNG Conversion Script

**Files:**
- Create: `scripts/convert-icons.sh`

- [ ] **Step 1: Create the conversion script**

Create `scripts/convert-icons.sh`:

```bash
#!/usr/bin/env bash
#
# Convert all SVG icons in icons/svg/ to 192x192 PNG files
# in app/src/main/res/drawable-nodpi/
#
# Requires: rsvg-convert (from librsvg2-bin on Debian/Ubuntu)
#   Install: sudo apt install librsvg2-bin
#
# Usage: ./scripts/convert-icons.sh

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"
SVG_DIR="$PROJECT_DIR/icons/svg"
OUT_DIR="$PROJECT_DIR/app/src/main/res/drawable-nodpi"

# Check for rsvg-convert
if ! command -v rsvg-convert &>/dev/null; then
    echo "Error: rsvg-convert not found."
    echo "Install it with: sudo apt install librsvg2-bin"
    exit 1
fi

# Ensure output directory exists
mkdir -p "$OUT_DIR"

# Count files
svg_count=$(find "$SVG_DIR" -name '*.svg' 2>/dev/null | wc -l)
if [ "$svg_count" -eq 0 ]; then
    echo "No SVG files found in $SVG_DIR"
    exit 0
fi

echo "Converting $svg_count SVG icons to 192x192 PNG..."
echo ""

converted=0
failed=0

for svg_file in "$SVG_DIR"/*.svg; do
    filename=$(basename "$svg_file" .svg)
    png_file="$OUT_DIR/${filename}.png"

    if rsvg-convert -w 192 -h 192 "$svg_file" -o "$png_file" 2>/dev/null; then
        echo "  ✓ $filename"
        ((converted++))
    else
        echo "  ✗ $filename (conversion failed)"
        ((failed++))
    fi
done

echo ""
echo "Done: $converted converted, $failed failed."
echo "Output: $OUT_DIR"
```

- [ ] **Step 2: Make the script executable**

```bash
chmod +x /home/dennis/Projekte/android/nobody-dark/scripts/convert-icons.sh
```

- [ ] **Step 3: Verify rsvg-convert is installed**

```bash
which rsvg-convert || echo "NOT INSTALLED - run: sudo apt install librsvg2-bin"
```

If not installed, install it:

```bash
sudo apt install librsvg2-bin
```

- [ ] **Step 4: Commit**

```bash
cd /home/dennis/Projekte/android/nobody-dark
git add scripts/
git commit -m "feat: add SVG to PNG conversion script"
```

---

### Task 6: Create SVG Icons — Google Apps (15 icons)

**Files:**
- Create: `icons/svg/ic_chrome.svg`
- Create: `icons/svg/ic_gmail.svg`
- Create: `icons/svg/ic_google_maps.svg`
- Create: `icons/svg/ic_youtube.svg`
- Create: `icons/svg/ic_play_store.svg`
- Create: `icons/svg/ic_google_photos.svg`
- Create: `icons/svg/ic_google_drive.svg`
- Create: `icons/svg/ic_google_calendar.svg`
- Create: `icons/svg/ic_google_keep.svg`
- Create: `icons/svg/ic_google_messages.svg`
- Create: `icons/svg/ic_phone.svg`
- Create: `icons/svg/ic_contacts.svg`
- Create: `icons/svg/ic_files.svg`
- Create: `icons/svg/ic_clock.svg`
- Create: `icons/svg/ic_calculator.svg`

Each SVG must follow this template structure:
- `viewBox="0 0 192 192"`
- Dark circle: `<circle cx="96" cy="96" r="84" fill="#1A1A1A"/>`
- Glyph: Filled shapes in `#6495ED`, rounded corners (large rx values), no sharp angles
- Cutouts use `#1A1A1A` fill

- [ ] **Step 1: Create all 15 Google app SVG icons**

Create each SVG file in `icons/svg/`. Each icon is a hand-crafted SVG with a dark circle background and cornflower blue filled glyph. Design each glyph as a simplified, rounded representation of the app's logo.

- [ ] **Step 2: Run conversion to verify SVGs render correctly**

```bash
cd /home/dennis/Projekte/android/nobody-dark
./scripts/convert-icons.sh
```

Expected: 15 icons converted, 0 failed.

- [ ] **Step 3: Visually verify PNG output**

Open a few PNGs from `app/src/main/res/drawable-nodpi/` to confirm they look correct — dark circles with cornflower blue glyphs, no rendering artifacts.

- [ ] **Step 4: Commit**

```bash
cd /home/dennis/Projekte/android/nobody-dark
git add icons/svg/ app/src/main/res/drawable-nodpi/
git commit -m "feat: add Google app icons (15 icons)"
```

---

### Task 7: Create SVG Icons — Social & Messaging (13 icons)

**Files:**
- Create: `icons/svg/ic_instagram.svg`
- Create: `icons/svg/ic_facebook.svg`
- Create: `icons/svg/ic_twitter.svg`
- Create: `icons/svg/ic_tiktok.svg`
- Create: `icons/svg/ic_snapchat.svg`
- Create: `icons/svg/ic_reddit.svg`
- Create: `icons/svg/ic_linkedin.svg`
- Create: `icons/svg/ic_discord.svg`
- Create: `icons/svg/ic_whatsapp.svg`
- Create: `icons/svg/ic_telegram.svg`
- Create: `icons/svg/ic_signal.svg`
- Create: `icons/svg/ic_messenger.svg`
- Create: `icons/svg/ic_slack.svg`

- [ ] **Step 1: Create all 13 social & messaging SVG icons**

Same design rules as Task 6. Each glyph is a simplified, rounded representation of the app's logo.

- [ ] **Step 2: Run conversion and verify**

```bash
cd /home/dennis/Projekte/android/nobody-dark
./scripts/convert-icons.sh
```

Expected: 28 icons converted (15 + 13), 0 failed.

- [ ] **Step 3: Commit**

```bash
cd /home/dennis/Projekte/android/nobody-dark
git add icons/svg/ app/src/main/res/drawable-nodpi/
git commit -m "feat: add social and messaging app icons (13 icons)"
```

---

### Task 8: Create SVG Icons — Media, Browsers, System (16 icons)

**Files:**
- Create: `icons/svg/ic_spotify.svg`
- Create: `icons/svg/ic_youtube_music.svg`
- Create: `icons/svg/ic_netflix.svg`
- Create: `icons/svg/ic_twitch.svg`
- Create: `icons/svg/ic_podcasts.svg`
- Create: `icons/svg/ic_firefox.svg`
- Create: `icons/svg/ic_brave.svg`
- Create: `icons/svg/ic_samsung_internet.svg`
- Create: `icons/svg/ic_settings.svg`
- Create: `icons/svg/ic_camera.svg`
- Create: `icons/svg/ic_gallery.svg`
- Create: `icons/svg/ic_contacts_system.svg`
- Create: `icons/svg/ic_calendar_system.svg`
- Create: `icons/svg/ic_weather.svg`
- Create: `icons/svg/ic_flashlight.svg`
- Create: `icons/svg/ic_recorder.svg`

- [ ] **Step 1: Create all 16 media, browser, and system SVG icons**

Same design rules. Simplified, rounded glyphs.

- [ ] **Step 2: Run conversion and verify**

```bash
cd /home/dennis/Projekte/android/nobody-dark
./scripts/convert-icons.sh
```

Expected: 44 icons converted (28 + 16), 0 failed.

- [ ] **Step 3: Commit**

```bash
cd /home/dennis/Projekte/android/nobody-dark
git add icons/svg/ app/src/main/res/drawable-nodpi/
git commit -m "feat: add media, browser, and system icons (16 icons)"
```

---

### Task 9: Create SVG Icons — Productivity, Shopping, Tools, Launchers (16 icons)

**Files:**
- Create: `icons/svg/ic_outlook.svg`
- Create: `icons/svg/ic_teams.svg`
- Create: `icons/svg/ic_notion.svg`
- Create: `icons/svg/ic_todoist.svg`
- Create: `icons/svg/ic_onenote.svg`
- Create: `icons/svg/ic_amazon.svg`
- Create: `icons/svg/ic_paypal.svg`
- Create: `icons/svg/ic_ebay.svg`
- Create: `icons/svg/ic_banking.svg`
- Create: `icons/svg/ic_authenticator.svg`
- Create: `icons/svg/ic_bitwarden.svg`
- Create: `icons/svg/ic_uber.svg`
- Create: `icons/svg/ic_shazam.svg`
- Create: `icons/svg/ic_nova_launcher.svg`
- Create: `icons/svg/ic_lawnchair.svg`
- Create: `icons/svg/ic_niagara.svg`

- [ ] **Step 1: Create all 16 remaining SVG icons**

Same design rules. Simplified, rounded glyphs.

- [ ] **Step 2: Run conversion and verify all 60 icons**

```bash
cd /home/dennis/Projekte/android/nobody-dark
./scripts/convert-icons.sh
```

Expected: 60 icons converted, 0 failed.

- [ ] **Step 3: Commit**

```bash
cd /home/dennis/Projekte/android/nobody-dark
git add icons/svg/ app/src/main/res/drawable-nodpi/
git commit -m "feat: add productivity, shopping, tools, and launcher icons (16 icons)"
```

---

### Task 10: Configure Icon Mapping XML Files

**Files:**
- Create/Modify: `app/src/main/assets/appfilter.xml`
- Create/Modify: `app/src/main/assets/drawable.xml`
- Create/Modify: `app/src/main/assets/theme_resources.xml`
- Create/Modify: `app/src/main/res/xml/appfilter.xml`
- Create/Modify: `app/src/main/res/xml/drawable.xml`

- [ ] **Step 1: Create `assets/appfilter.xml`**

This maps each icon to the app's ComponentInfo. Create `app/src/main/assets/appfilter.xml`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Google -->
    <item component="ComponentInfo{com.android.chrome/com.google.android.apps.chrome.Main}" drawable="ic_chrome" />
    <item component="ComponentInfo{com.google.android.gm/com.google.android.gm.ConversationListActivityGmail}" drawable="ic_gmail" />
    <item component="ComponentInfo{com.google.android.apps.maps/com.google.android.maps.MapsActivity}" drawable="ic_google_maps" />
    <item component="ComponentInfo{com.google.android.youtube/com.google.android.youtube.HomeActivity}" drawable="ic_youtube" />
    <item component="ComponentInfo{com.android.vending/com.google.android.finsky.activities.MainActivity}" drawable="ic_play_store" />
    <item component="ComponentInfo{com.google.android.apps.photos/com.google.android.apps.photos.home.HomeActivity}" drawable="ic_google_photos" />
    <item component="ComponentInfo{com.google.android.apps.docs/com.google.android.apps.docs.drive.startup.StartupActivity}" drawable="ic_google_drive" />
    <item component="ComponentInfo{com.google.android.calendar/com.android.calendar.AllInOneActivity}" drawable="ic_google_calendar" />
    <item component="ComponentInfo{com.google.android.keep/com.google.android.keep.activities.BrowseActivity}" drawable="ic_google_keep" />
    <item component="ComponentInfo{com.google.android.apps.messaging/com.google.android.apps.messaging.ui.ConversationListActivity}" drawable="ic_google_messages" />
    <item component="ComponentInfo{com.google.android.dialer/com.google.android.dialer.extensions.GoogleDialtactsActivity}" drawable="ic_phone" />
    <item component="ComponentInfo{com.google.android.contacts/com.android.contacts.activities.PeopleActivity}" drawable="ic_contacts" />
    <item component="ComponentInfo{com.google.android.apps.nbu.files/com.google.android.apps.nbu.files.home.HomeActivity}" drawable="ic_files" />
    <item component="ComponentInfo{com.google.android.deskclock/com.android.deskclock.DeskClock}" drawable="ic_clock" />
    <item component="ComponentInfo{com.google.android.calculator/com.android.calculator2.Calculator}" drawable="ic_calculator" />

    <!-- Social -->
    <item component="ComponentInfo{com.instagram.android/com.instagram.mainactivity.InstagramMainActivity}" drawable="ic_instagram" />
    <item component="ComponentInfo{com.facebook.katana/com.facebook.katana.LoginActivity}" drawable="ic_facebook" />
    <item component="ComponentInfo{com.twitter.android/com.twitter.app.main.MainActivity}" drawable="ic_twitter" />
    <item component="ComponentInfo{com.zhiliaoapp.musically/com.ss.android.ugc.aweme.splash.SplashActivity}" drawable="ic_tiktok" />
    <item component="ComponentInfo{com.snapchat.android/com.snap.mushroom.MainActivity}" drawable="ic_snapchat" />
    <item component="ComponentInfo{com.reddit.frontpage/com.reddit.frontpage.StartActivity}" drawable="ic_reddit" />
    <item component="ComponentInfo{com.linkedin.android/com.linkedin.android.authenticator.LaunchActivity}" drawable="ic_linkedin" />
    <item component="ComponentInfo{com.discord/com.discord.app.AppActivity$Main}" drawable="ic_discord" />

    <!-- Messaging -->
    <item component="ComponentInfo{com.whatsapp/com.whatsapp.Main}" drawable="ic_whatsapp" />
    <item component="ComponentInfo{org.telegram.messenger/org.telegram.ui.LaunchActivity}" drawable="ic_telegram" />
    <item component="ComponentInfo{org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivity}" drawable="ic_signal" />
    <item component="ComponentInfo{com.facebook.orca/com.facebook.orca.auth.StartScreenActivity}" drawable="ic_messenger" />
    <item component="ComponentInfo{com.Slack/com.Slack.ui.HomeActivity}" drawable="ic_slack" />

    <!-- Media -->
    <item component="ComponentInfo{com.spotify.music/com.spotify.music.SpotifyMainActivity}" drawable="ic_spotify" />
    <item component="ComponentInfo{com.google.android.apps.youtube.music/com.google.android.apps.youtube.music.activities.MusicActivity}" drawable="ic_youtube_music" />
    <item component="ComponentInfo{com.netflix.mediaclient/com.netflix.mediaclient.ui.launch.UIWebViewActivity}" drawable="ic_netflix" />
    <item component="ComponentInfo{tv.twitch.android.app/tv.twitch.android.app.core.LandingActivity}" drawable="ic_twitch" />
    <item component="ComponentInfo{com.google.android.apps.podcasts/com.google.android.apps.podcasts.activity.MainActivity}" drawable="ic_podcasts" />

    <!-- Browsers -->
    <item component="ComponentInfo{org.mozilla.firefox/org.mozilla.fenix.HomeActivity}" drawable="ic_firefox" />
    <item component="ComponentInfo{com.brave.browser/com.google.android.apps.chrome.Main}" drawable="ic_brave" />
    <item component="ComponentInfo{com.sec.android.app.sbrowser/com.sec.android.app.sbrowser.SBrowserMainActivity}" drawable="ic_samsung_internet" />

    <!-- System -->
    <item component="ComponentInfo{com.android.settings/com.android.settings.Settings}" drawable="ic_settings" />
    <item component="ComponentInfo{com.google.android.GoogleCamera/com.android.camera.CameraLauncher}" drawable="ic_camera" />
    <item component="ComponentInfo{com.google.android.apps.walletnfcrel/com.google.android.apps.walletnfcrel.activity.MainActivity}" drawable="ic_gallery" />

    <!-- Productivity -->
    <item component="ComponentInfo{com.microsoft.office.outlook/com.microsoft.office.outlook.MainActivity}" drawable="ic_outlook" />
    <item component="ComponentInfo{com.microsoft.teams/com.microsoft.teams.splash.SplashActivity}" drawable="ic_teams" />
    <item component="ComponentInfo{notion.id/notion.id.MainActivity}" drawable="ic_notion" />
    <item component="ComponentInfo{com.todoist/com.todoist.activity.HomeActivity}" drawable="ic_todoist" />
    <item component="ComponentInfo{com.microsoft.office.onenote/com.microsoft.office.onenote.MainActivity}" drawable="ic_onenote" />

    <!-- Shopping/Finance -->
    <item component="ComponentInfo{com.amazon.mShop.android.shopping/com.amazon.mShop.home.HomeActivity}" drawable="ic_amazon" />
    <item component="ComponentInfo{com.paypal.android.p2pmobile/com.paypal.android.p2pmobile.activity.ActivityLogin}" drawable="ic_paypal" />
    <item component="ComponentInfo{com.ebay.mobile/com.ebay.mobile.activities.MainActivity}" drawable="ic_ebay" />

    <!-- Tools -->
    <item component="ComponentInfo{com.google.android.apps.authenticator2/com.google.android.apps.authenticator.AuthenticatorActivity}" drawable="ic_authenticator" />
    <item component="ComponentInfo{com.x8bit.bitwarden/com.x8bit.bitwarden.MainActivity}" drawable="ic_bitwarden" />
    <item component="ComponentInfo{com.ubercab/com.ubercab.presidio.app.core.root.RootActivity}" drawable="ic_uber" />
    <item component="ComponentInfo{com.shazam.android/com.shazam.android.activities.SplashActivity}" drawable="ic_shazam" />

    <!-- Launchers -->
    <item component="ComponentInfo{com.teslacoilsw.launcher/com.teslacoilsw.launcher.NovaLauncher}" drawable="ic_nova_launcher" />
    <item component="ComponentInfo{ch.deletescape.lawnchair.plah/ch.deletescape.lawnchair.Launcher}" drawable="ic_lawnchair" />
    <item component="ComponentInfo{bitpit.launcher/bitpit.launcher.ui.LauncherActivity}" drawable="ic_niagara" />
</resources>
```

- [ ] **Step 2: Create `assets/drawable.xml`**

Create `app/src/main/assets/drawable.xml`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <version>1</version>

    <category title="Google" />
    <item drawable="ic_chrome" />
    <item drawable="ic_gmail" />
    <item drawable="ic_google_maps" />
    <item drawable="ic_youtube" />
    <item drawable="ic_play_store" />
    <item drawable="ic_google_photos" />
    <item drawable="ic_google_drive" />
    <item drawable="ic_google_calendar" />
    <item drawable="ic_google_keep" />
    <item drawable="ic_google_messages" />
    <item drawable="ic_phone" />
    <item drawable="ic_contacts" />
    <item drawable="ic_files" />
    <item drawable="ic_clock" />
    <item drawable="ic_calculator" />

    <category title="Social" />
    <item drawable="ic_instagram" />
    <item drawable="ic_facebook" />
    <item drawable="ic_twitter" />
    <item drawable="ic_tiktok" />
    <item drawable="ic_snapchat" />
    <item drawable="ic_reddit" />
    <item drawable="ic_linkedin" />
    <item drawable="ic_discord" />

    <category title="Messaging" />
    <item drawable="ic_whatsapp" />
    <item drawable="ic_telegram" />
    <item drawable="ic_signal" />
    <item drawable="ic_messenger" />
    <item drawable="ic_slack" />

    <category title="Media" />
    <item drawable="ic_spotify" />
    <item drawable="ic_youtube_music" />
    <item drawable="ic_netflix" />
    <item drawable="ic_twitch" />
    <item drawable="ic_podcasts" />

    <category title="Browsers" />
    <item drawable="ic_firefox" />
    <item drawable="ic_brave" />
    <item drawable="ic_samsung_internet" />

    <category title="System" />
    <item drawable="ic_settings" />
    <item drawable="ic_camera" />
    <item drawable="ic_gallery" />
    <item drawable="ic_contacts_system" />
    <item drawable="ic_calendar_system" />
    <item drawable="ic_weather" />
    <item drawable="ic_flashlight" />
    <item drawable="ic_recorder" />

    <category title="Productivity" />
    <item drawable="ic_outlook" />
    <item drawable="ic_teams" />
    <item drawable="ic_notion" />
    <item drawable="ic_todoist" />
    <item drawable="ic_onenote" />

    <category title="Shopping" />
    <item drawable="ic_amazon" />
    <item drawable="ic_paypal" />
    <item drawable="ic_ebay" />
    <item drawable="ic_banking" />

    <category title="Tools" />
    <item drawable="ic_authenticator" />
    <item drawable="ic_bitwarden" />
    <item drawable="ic_uber" />
    <item drawable="ic_shazam" />

    <category title="Launchers" />
    <item drawable="ic_nova_launcher" />
    <item drawable="ic_lawnchair" />
    <item drawable="ic_niagara" />
</resources>
```

- [ ] **Step 3: Create `assets/theme_resources.xml`**

Create `app/src/main/assets/theme_resources.xml`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<Theme version="1">
    <Label value="Nobody Dark Icon Pack" />

    <!-- Google -->
    <AppIcon name="com.android.chrome/com.google.android.apps.chrome.Main" image="ic_chrome" />
    <AppIcon name="com.google.android.gm/com.google.android.gm.ConversationListActivityGmail" image="ic_gmail" />
    <AppIcon name="com.google.android.apps.maps/com.google.android.maps.MapsActivity" image="ic_google_maps" />
    <AppIcon name="com.google.android.youtube/com.google.android.youtube.HomeActivity" image="ic_youtube" />
    <AppIcon name="com.android.vending/com.google.android.finsky.activities.MainActivity" image="ic_play_store" />
    <AppIcon name="com.google.android.apps.photos/com.google.android.apps.photos.home.HomeActivity" image="ic_google_photos" />
    <AppIcon name="com.google.android.apps.docs/com.google.android.apps.docs.drive.startup.StartupActivity" image="ic_google_drive" />
    <AppIcon name="com.google.android.calendar/com.android.calendar.AllInOneActivity" image="ic_google_calendar" />
    <AppIcon name="com.google.android.keep/com.google.android.keep.activities.BrowseActivity" image="ic_google_keep" />
    <AppIcon name="com.google.android.apps.messaging/com.google.android.apps.messaging.ui.ConversationListActivity" image="ic_google_messages" />
    <AppIcon name="com.google.android.dialer/com.google.android.dialer.extensions.GoogleDialtactsActivity" image="ic_phone" />
    <AppIcon name="com.google.android.contacts/com.android.contacts.activities.PeopleActivity" image="ic_contacts" />
    <AppIcon name="com.google.android.apps.nbu.files/com.google.android.apps.nbu.files.home.HomeActivity" image="ic_files" />
    <AppIcon name="com.google.android.deskclock/com.android.deskclock.DeskClock" image="ic_clock" />
    <AppIcon name="com.google.android.calculator/com.android.calculator2.Calculator" image="ic_calculator" />

    <!-- Social -->
    <AppIcon name="com.instagram.android/com.instagram.mainactivity.InstagramMainActivity" image="ic_instagram" />
    <AppIcon name="com.facebook.katana/com.facebook.katana.LoginActivity" image="ic_facebook" />
    <AppIcon name="com.twitter.android/com.twitter.app.main.MainActivity" image="ic_twitter" />
    <AppIcon name="com.zhiliaoapp.musically/com.ss.android.ugc.aweme.splash.SplashActivity" image="ic_tiktok" />
    <AppIcon name="com.snapchat.android/com.snap.mushroom.MainActivity" image="ic_snapchat" />
    <AppIcon name="com.reddit.frontpage/com.reddit.frontpage.StartActivity" image="ic_reddit" />
    <AppIcon name="com.linkedin.android/com.linkedin.android.authenticator.LaunchActivity" image="ic_linkedin" />
    <AppIcon name="com.discord/com.discord.app.AppActivity$Main" image="ic_discord" />

    <!-- Messaging -->
    <AppIcon name="com.whatsapp/com.whatsapp.Main" image="ic_whatsapp" />
    <AppIcon name="org.telegram.messenger/org.telegram.ui.LaunchActivity" image="ic_telegram" />
    <AppIcon name="org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivity" image="ic_signal" />
    <AppIcon name="com.facebook.orca/com.facebook.orca.auth.StartScreenActivity" image="ic_messenger" />
    <AppIcon name="com.Slack/com.Slack.ui.HomeActivity" image="ic_slack" />

    <!-- Media -->
    <AppIcon name="com.spotify.music/com.spotify.music.SpotifyMainActivity" image="ic_spotify" />
    <AppIcon name="com.google.android.apps.youtube.music/com.google.android.apps.youtube.music.activities.MusicActivity" image="ic_youtube_music" />
    <AppIcon name="com.netflix.mediaclient/com.netflix.mediaclient.ui.launch.UIWebViewActivity" image="ic_netflix" />
    <AppIcon name="tv.twitch.android.app/tv.twitch.android.app.core.LandingActivity" image="ic_twitch" />
    <AppIcon name="com.google.android.apps.podcasts/com.google.android.apps.podcasts.activity.MainActivity" image="ic_podcasts" />

    <!-- Browsers -->
    <AppIcon name="org.mozilla.firefox/org.mozilla.fenix.HomeActivity" image="ic_firefox" />
    <AppIcon name="com.brave.browser/com.google.android.apps.chrome.Main" image="ic_brave" />
    <AppIcon name="com.sec.android.app.sbrowser/com.sec.android.app.sbrowser.SBrowserMainActivity" image="ic_samsung_internet" />
</Theme>
```

- [ ] **Step 4: Copy appfilter.xml and drawable.xml to `res/xml/`**

Some launchers read from `res/xml/` instead of `assets/`. Create synchronized copies:

```bash
mkdir -p app/src/main/res/xml
cp app/src/main/assets/appfilter.xml app/src/main/res/xml/appfilter.xml
cp app/src/main/assets/drawable.xml app/src/main/res/xml/drawable.xml
```

- [ ] **Step 5: Commit**

```bash
cd /home/dennis/Projekte/android/nobody-dark
git add app/src/main/assets/ app/src/main/res/xml/
git commit -m "feat: configure icon mapping XML files for all 60 icons"
```

---

### Task 11: Build and Verify

**Files:**
- No new files

- [ ] **Step 1: Attempt a Gradle build**

```bash
cd /home/dennis/Projekte/android/nobody-dark
./gradlew assembleDebug
```

Expected: Build succeeds. If there are errors, fix them based on the error output (common issues: missing resources, incorrect package references, AGP version mismatches).

- [ ] **Step 2: Verify the APK was generated**

```bash
ls -la app/build/outputs/apk/debug/
```

Expected: `app-debug.apk` exists.

- [ ] **Step 3: Final commit**

```bash
cd /home/dennis/Projekte/android/nobody-dark
git add -A
git commit -m "feat: Nobody Dark Icon Pack v1.0.0 - initial release with 60 icons"
```

---

## Summary

| Task | Description | Icon Count |
|------|-------------|------------|
| 1 | Initialize from candybar-sample | — |
| 2 | Configure Gradle build files | — |
| 3 | MainActivity + AndroidManifest | — |
| 4 | Dashboard theming + branding | — |
| 5 | SVG → PNG conversion script | — |
| 6 | Google app icons | 15 |
| 7 | Social & messaging icons | 13 |
| 8 | Media, browsers, system icons | 16 |
| 9 | Productivity, shopping, tools, launchers | 16 |
| 10 | Icon mapping XML files | — |
| 11 | Build and verify | — |
| **Total** | | **60 icons** |
