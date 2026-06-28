#!/usr/bin/env python3
import os

xml_dir = "/home/dennis/Projekte/android/nobody-dark/app/src/main/res/xml"
assets_dir = "/home/dennis/Projekte/android/nobody-dark/app/src/main/assets"
os.makedirs(xml_dir, exist_ok=True)
os.makedirs(assets_dir, exist_ok=True)

categories = {
    "Google": [
        ("ic_chrome", "com.android.chrome/com.google.android.apps.chrome.Main"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.ConversationListActivityGmail"),
        ("ic_google_maps", "com.google.android.apps.maps/com.google.android.maps.MapsActivity"),
        ("ic_youtube", "com.google.android.youtube/com.google.android.youtube.HomeActivity"),
        ("ic_play_store", "com.android.vending/com.google.android.finsky.activities.MainActivity"),
        ("ic_google_photos", "com.google.android.apps.photos/com.google.android.apps.photos.home.HomeActivity"),
        ("ic_google_drive", "com.google.android.apps.docs/com.google.android.apps.docs.drive.startup.StartupActivity"),
        ("ic_google_calendar", "com.google.android.calendar/com.android.calendar.AllInOneActivity"),
        ("ic_google_keep", "com.google.android.keep/com.google.android.keep.activities.BrowseActivity"),
        ("ic_google_messages", "com.google.android.apps.messaging/com.google.android.apps.messaging.ui.ConversationListActivity"),
        ("ic_phone", "com.google.android.dialer/com.google.android.dialer.extensions.GoogleDialtactsActivity"),
        ("ic_contacts", "com.google.android.contacts/com.android.contacts.activities.PeopleActivity"),
        ("ic_files", "com.google.android.apps.nbu.files/com.google.android.apps.nbu.files.home.HomeActivity"),
        ("ic_clock", "com.google.android.deskclock/com.android.deskclock.DeskClock"),
        ("ic_calculator", "com.google.android.calculator/com.android.calculator2.Calculator")
    ],
    "Lifestyle": [
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.MainActivity")
    ],
    "Education": [
        ("ic_ankidroid", "com.ichi2.anki/com.ichi2.anki.IntentHandler"),
        ("ic_brilliant", "org.brilliant.android/org.brilliant.android.MainActivity")
    ],
    "AI": [
        ("ic_claude", "com.anthropic.claude/com.anthropic.claude.MainActivity"),
        ("ic_gemini", "com.google.android.apps.bard/com.google.android.apps.bard.MainActivity"),
        ("ic_openai", "com.openai.chatgpt/com.openai.chatgpt.MainActivity"),
        ("ic_mistral", "ai.mistral.chat/ai.mistral.chat.MainActivity"),
        ("ic_notebooklm", "com.google.android.apps.labs.language.tailwind/com.google.android.apps.labs.language.tailwind.MainActivity"),
        ("ic_grok", "ai.x.grok/ai.x.grok.MainActivity")
    ],
    "Social": [
        ("ic_instagram", "com.instagram.android/com.instagram.mainactivity.InstagramMainActivity"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.LoginActivity"),
        ("ic_twitter", "com.twitter.android/com.twitter.app.main.MainActivity"),
        ("ic_tiktok", "com.zhiliaoapp.musically/com.ss.android.ugc.aweme.splash.SplashActivity"),
        ("ic_snapchat", "com.snapchat.android/com.snap.mushroom.MainActivity"),
        ("ic_reddit", "com.reddit.frontpage/com.reddit.frontpage.StartActivity"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.LaunchActivity"),
        ("ic_discord", "com.discord/com.discord.app.AppActivity$Main"),
        ("ic_behance", "com.behance.behance/com.behance.behance.ui.LaunchActivity"),
        ("ic_vk", "com.vkontakte.android/com.vkontakte.android.MainActivity")
    ],
    "Messaging": [
        ("ic_whatsapp", "com.whatsapp/com.whatsapp.Main"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.ui.LaunchActivity"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivity"),
        ("ic_messenger", "com.facebook.orca/com.facebook.orca.auth.StartScreenActivity"),
        ("ic_slack", "com.Slack/com.Slack.ui.HomeActivity")
    ],
    "Media": [
        ("ic_spotify", "com.spotify.music/com.spotify.music.SpotifyMainActivity"),
        ("ic_youtube_music", "com.google.android.apps.youtube.music/com.google.android.apps.youtube.music.activities.MusicActivity"),
        ("ic_netflix", "com.netflix.mediaclient/com.netflix.mediaclient.ui.launch.UIWebViewActivity"),
        ("ic_twitch", "tv.twitch.android.app/tv.twitch.android.app.core.LandingActivity"),
        ("ic_podcasts", "com.google.android.apps.podcasts/com.google.android.apps.podcasts.activity.MainActivity"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.main.MainActivity"),
        ("ic_vimeo", "com.vimeo.android.videoapp/com.vimeo.android.videoapp.activity.MainActivity"),
        ("ic_ard_mediathek", "de.swr.ardardmediathek/de.swr.ardardmediathek.MainActivity"),
        ("ic_audible", "com.audible.application/com.audible.application.SplashActivity")
    ],
    "Browsers": [
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.fenix.HomeActivity"),
        ("ic_brave", "com.brave.browser/com.google.android.apps.chrome.Main"),
        ("ic_samsung_internet", "com.sec.android.app.sbrowser/com.sec.android.app.sbrowser.SBrowserMainActivity")
    ],
    "System": [
        ("ic_settings", "com.android.settings/com.android.settings.Settings"),
        ("ic_camera", "com.google.android.GoogleCamera/com.android.camera.CameraLauncher"),
        ("ic_gallery", "com.google.android.apps.walletnfcrel/com.google.android.apps.walletnfcrel.activity.MainActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.PeopleActivity"),
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.MainActivity"),
        ("ic_aliexpress", "com.alibaba.aliexpresshd/com.alibaba.aliexpresshd.home.ui.MainActivity"),
        ("ic_alibaba", "com.alibaba.intl.android.apps.poseidon/com.alibaba.intl.android.poseidon.sdk.MainActivity"),
        ("ic_benefits", "com.corporatebenefits.app/com.corporatebenefits.app.MainActivity"),
        ("ic_ankidroid", "com.ichi2.anki/com.ichi2.anki.IntentHandler"),
        ("ic_brilliant", "org.brilliant.android/org.brilliant.android.MainActivity"),
        ("ic_bzst_iban", "de.bzst.iban/de.bzst.iban.MainActivity"),
        ("ic_bahnbonus", "de.bahn.bahnbonus/de.bahn.bahnbonus.MainActivity"),
        ("ic_ausweisapp", "com.governikus.ausweisapp2/com.governikus.ausweisapp2.MainActivity"),
        ("ic_calendar_system", "com.android.calendar/com.android.calendar.AllInOneActivity"),
        ("ic_weather", "com.sec.android.app.shealth/com.sec.android.app.shealth.Launcher"),
        ("ic_flashlight", "com.android.settings/com.android.settings.Settings$FlashlightActivity"),
        ("ic_recorder", "com.sec.android.app.voicenote/com.sec.android.app.voicenote.main.MainActivity")
    ],
    "Productivity": [
        ("ic_outlook", "com.microsoft.office.outlook/com.microsoft.office.outlook.MainActivity"),
        ("ic_teams", "com.microsoft.teams/com.microsoft.teams.splash.SplashActivity"),
        ("ic_notion", "notion.id/notion.id.MainActivity"),
        ("ic_todoist", "com.todoist/com.todoist.activity.HomeActivity"),
        ("ic_onenote", "com.microsoft.office.onenote/com.microsoft.office.onenote.MainActivity")
    ],
    "Shopping": [
        ("ic_amazon", "com.amazon.mShop.android.shopping/com.amazon.mShop.home.HomeActivity"),
        ("ic_paypal", "com.paypal.android.p2pmobile/com.paypal.android.p2pmobile.activity.ActivityLogin"),
        ("ic_ebay", "com.ebay.mobile/com.ebay.mobile.activities.MainActivity"),
        ("ic_banking", "com.target.coins/com.target.coins.MainActivity"),
        ("ic_bison", "de.bisonapp/de.bisonapp.MainActivity"),
        ("ic_bison", "de.bisonapp/de.bisonapp.ui.main.MainActivity"),
        ("ic_bison", "de.bisonapp/de.bisonapp.ui.MainActivity"),
        ("ic_trade_republic", "de.traderepublic.app/de.traderepublic.app.MainActivity"),
        ("ic_trade_republic", "de.traderepublic.app/de.traderepublic.app.ui.MainActivity")
    ],
    "Tools": [
        ("ic_authenticator", "com.google.android.apps.authenticator2/com.google.android.apps.authenticator.AuthenticatorActivity"),
        ("ic_bitwarden", "com.x8bit.bitwarden/com.x8bit.bitwarden.MainActivity"),
        ("ic_uber", "com.ubercab/com.ubercab.presidio.app.core.root.RootActivity"),
        ("ic_shazam", "com.shazam.android/com.shazam.android.activities.SplashActivity"),
        ("ic_blitzer_de_pro", "de.blitzer.plus/de.blitzer.activity.SplashScreen"),
        ("ic_blitzer_de_pro", "de.blitzer.plus/de.blitzer.plus.activity.SplashScreen"),
        ("ic_dott", "com.ridedott.rider/com.ridedott.rider.MainActivity"),
        ("ic_dott", "com.ridedott.rider/com.ridedott.rider.ui.MainActivity")
    ],
    "Launchers": [
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.teslacoilsw.launcher.NovaLauncher"),
        ("ic_lawnchair", "ch.deletescape.lawnchair.plah/ch.deletescape.lawnchair.Launcher"),
        ("ic_niagara", "bitpit.launcher/bitpit.launcher.ui.LauncherActivity")
    ]
}

# 1. Generate appfilter.xml
appfilter_content = """<?xml version="1.0" encoding="UTF-8"?>
<resources>

    <iconback img1="iconback" />
    <iconmask img1="iconmask" />
    <scale factor="0.64" />

"""
for cat, items in categories.items():
    appfilter_content += f"    <!-- {cat} -->\n"
    for drawable, component in items:
        appfilter_content += f'    <item component="ComponentInfo{{{component}}}" drawable="{drawable}" />\n'
    appfilter_content += "\n"
appfilter_content += "</resources>\n"

# Write appfilter.xml to both locations
with open(os.path.join(xml_dir, "appfilter.xml"), "w") as f:
    f.write(appfilter_content)
with open(os.path.join(assets_dir, "appfilter.xml"), "w") as f:
    f.write(appfilter_content)

# 2. Generate drawable.xml
drawable_content = """<?xml version="1.0" encoding="utf-8"?>
<resources>
    <version>1</version>

"""
for cat, items in categories.items():
    drawable_content += f'    <category title="{cat}" />\n'
    for drawable, _ in items:
        drawable_content += f'    <item drawable="{drawable}" />\n'
    drawable_content += "\n"
drawable_content += "</resources>\n"

# Write drawable.xml to both locations
with open(os.path.join(xml_dir, "drawable.xml"), "w") as f:
    f.write(drawable_content)
with open(os.path.join(assets_dir, "drawable.xml"), "w") as f:
    f.write(drawable_content)

# 3. Generate theme_resources.xml
theme_resources_content = """<?xml version="1.0" encoding="utf-8"?>
<Theme version="1">
    <Label value="Nobody Dark Icon Pack" />

"""
for cat, items in categories.items():
    theme_resources_content += f"    <!-- {cat} -->\n"
    for drawable, component in items:
        theme_resources_content += f'    <AppIcon name="{component}" image="{drawable}" />\n'
    theme_resources_content += "\n"
theme_resources_content += "</Theme>\n"

# Write theme_resources.xml to both locations
with open(os.path.join(xml_dir, "theme_resources.xml"), "w") as f:
    f.write(theme_resources_content)
with open(os.path.join(assets_dir, "theme_resources.xml"), "w") as f:
    f.write(theme_resources_content)

print("Successfully generated appfilter.xml, drawable.xml, and theme_resources.xml!")
