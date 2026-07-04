#!/usr/bin/env python3
import os

script_dir = os.path.dirname(os.path.abspath(__file__))
xml_dir = os.path.abspath(os.path.join(script_dir, "..", "app", "src", "main", "res", "xml"))
assets_dir = os.path.abspath(os.path.join(script_dir, "..", "app", "src", "main", "assets"))
os.makedirs(xml_dir, exist_ok=True)
os.makedirs(assets_dir, exist_ok=True)

categories = {
    "Google": [
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.search.googleapp.activity.GoogleActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.googlequicksearchbox.SearchActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.gsa.queryentry.QueryEntryActivity"),
        ("ic_chrome", "com.android.chrome/com.google.android.apps.chrome.Main"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.ConversationListActivityGmail"),
        ("ic_google_maps", "com.google.android.apps.maps/com.google.android.maps.MapsActivity"),
        ("ic_youtube", "com.google.android.youtube/com.google.android.youtube.HomeActivity"),
        ("ic_play_store", "com.android.vending/com.google.android.finsky.activities.MainActivity"),
        ("ic_google_photos", "com.google.android.apps.photos/com.google.android.apps.photos.home.HomeActivity"),
        ("ic_google_drive", "com.google.android.apps.docs/com.google.android.apps.docs.drive.startup.StartupActivity"),
        ("ic_google_docs", "com.google.android.apps.docs.editors.docs/com.google.android.apps.docs.editors.homescreen.HomescreenActivity"),
        ("ic_google_fit", "com.google.android.apps.fitness/com.google.android.apps.fitness.MainActivity"),
        ("ic_google_fit", "com.google.android.apps.fitness/com.google.android.apps.fitness.home.HomeActivity"),
        ("ic_google_lens", "com.google.ar.lens/com.google.vr.apps.ornament.app.lens.LensLauncherActivity"),
        ("ic_google_meet", "com.google.android.apps.tachyon/com.google.android.apps.tachyon.ui.main.MainActivity"),
        ("ic_google_sheets", "com.google.android.apps.docs.editors.sheets/com.google.android.apps.docs.editors.homescreen.HomescreenActivity"),
        ("ic_google_calendar", "com.google.android.calendar/com.android.calendar.AllInOneActivity"),
        ("ic_google_keep", "com.google.android.keep/com.google.android.keep.activities.BrowseActivity"),
        ("ic_google_messages", "com.google.android.apps.messaging/com.google.android.apps.messaging.ui.ConversationListActivity"),
        ("ic_phone", "com.google.android.dialer/com.google.android.dialer.extensions.GoogleDialtactsActivity"),
        ("ic_contacts", "com.google.android.contacts/com.android.contacts.activities.PeopleActivity"),
        ("ic_clock", "com.google.android.deskclock/com.android.deskclock.DeskClock"),
        ("ic_google_translate", "com.google.android.apps.translate/com.google.android.apps.translate.TranslateActivity"),
        ("ic_google_wallet", "com.google.android.apps.walletnfcrel/com.google.android.apps.walletnfcrel.activity.MainActivity")
    ],
    "Lifestyle": [
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.MainActivity"),
        ("ic_booking", "com.booking/com.booking.startup.HomeActivity"),
        ("ic_booking", "com.booking/com.booking.MainActivity"),
        ("ic_chefkoch", "de.pixelhouse/de.pixelhouse.chefkoch.app.MainActivity"),
        ("ic_chefkoch", "de.pixelhouse/de.pixelhouse.MainActivity"),
        ("ic_doctolib", "fr.doctolib.www/fr.doctolib.www.MainActivity"),
        ("ic_doctolib", "fr.doctolib.www/fr.doctolib.main.MainActivity"),
        ("ic_fitx", "de.fitx.mobile/de.fitx.mobile.MainActivity"),
        ("ic_fitx", "de.fitx.mobile/de.fitx.mobile.ui.MainActivity"),
        ("ic_gwh_home", "com.gwh.home.saas/com.gwh.home.saas.MainActivity"),
        ("ic_gwh_home", "com.gwh.home.saas/com.google.androidbrowserhelper.trusted.LauncherActivity"),
        ("ic_mi_fitness", "com.xiaomi.wearable/com.xiaomi.wearable.home.HomeActivity"),
        ("ic_mi_fitness", "com.xiaomi.wearable/com.xiaomi.wearable.MainActivity"),
        ("ic_aok", "de.aoksystems.amg/de.aoksystems.amg.MainActivity"),
        ("ic_lieferando", "com.yopeso.lieferando/com.yopeso.lieferando.MainActivity"),
        ("ic_lieferando", "com.yopeso.lieferando/com.yopeso.lieferando.ui.MainActivity"),
        ("ic_samsung_health", "com.sec.android.app.shealth/com.samsung.android.app.shealth.home.HomeMainActivity"),
        ("ic_samsung_health", "com.sec.android.app.shealth/com.sec.android.app.shealth.SplashScreenActivity")
    ],
    "Education": [
        ("ic_ankidroid", "com.ichi2.anki/com.ichi2.anki.IntentHandler"),
        ("ic_brilliant", "org.brilliant.android/org.brilliant.android.MainActivity"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.LoginActivity"),
        ("ic_duolingo", "com.duolingo/com.duolingo.MainActivity"),
        ("ic_leetcode", "com.leetcode.android/com.leetcode.android.MainActivity"),
        ("ic_leetcode", "com.leetcode.android/com.lc.leetcode.MainActivity"),
        ("ic_programming_hub", "com.freeit.java/com.freeit.java.modules.onboarding.OnBoardingActivity"),
        ("ic_programming_hub", "com.freeit.java/com.freeit.java.MainActivity")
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
        ("ic_x", "com.twitter.android/com.twitter.app.main.MainActivity"),
        ("ic_tiktok", "com.zhiliaoapp.musically/com.ss.android.ugc.aweme.splash.SplashActivity"),
        ("ic_snapchat", "com.snapchat.android/com.snap.mushroom.MainActivity"),
        ("ic_reddit", "com.reddit.frontpage/com.reddit.frontpage.StartActivity"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.LaunchActivity"),
        ("ic_discord", "com.discord/com.discord.app.AppActivity$Main"),
        ("ic_pinterest", "com.pinterest/com.pinterest.activity.PinterestActivity"),
        ("ic_pinterest", "com.pinterest/com.pinterest.activity.MainActivity")
    ],
    "Messaging": [
        ("ic_whatsapp", "com.whatsapp/com.whatsapp.Main"),
        ("ic_whatsapp_business", "com.whatsapp.w4b/com.whatsapp.Main"),
        ("ic_whatsapp_business", "com.whatsapp.w4b/com.whatsapp.w4b.Main"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.ui.LaunchActivity"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivity")
    ],
    "Media": [
        ("ic_spotify", "com.spotify.music/com.spotify.music.SpotifyMainActivity"),
        ("ic_youtube_music", "com.google.android.apps.youtube.music/com.google.android.apps.youtube.music.activities.MusicActivity"),
        ("ic_netflix", "com.netflix.mediaclient/com.netflix.mediaclient.ui.launch.UIWebViewActivity"),
        ("ic_twitch", "tv.twitch.android.app/tv.twitch.android.app.core.LandingActivity"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.main.MainActivity"),
        ("ic_ard_mediathek", "de.swr.avp.ard/de.ard.ardmediathek.ui.main.MainActivity"),
        ("ic_audible", "com.audible.application/com.audible.application.SplashActivity"),
        ("ic_prime_video", "com.amazon.avod.thirdpartyclient/com.amazon.avod.client.activity.HomeScreenActivity"),
        ("ic_steam", "com.valvesoftware.android.steam.community/com.valvesoftware.android.steam.community.SteamActivity"),
        ("ic_crunchyroll", "com.crunchyroll.crunchyroid/com.ellation.crunchyroll.presentation.main.MainActivity"),
        ("ic_crunchyroll", "com.crunchyroll.crunchyroid/com.crunchyroll.crunchyroid.MainActivity"),
        ("ic_wikipedia", "org.wikipedia/org.wikipedia.main.MainActivity"),
        ("ic_zdf", "com.zdf.android.mediathek/com.zdf.android.mediathek.MainActivity"),
        ("ic_magentatv", "de.telekom.magentatv.mobile/de.telekom.magentatv.mobile.MainActivity"),
        ("ic_magentatv", "de.telekom.magentatv.mobile/de.telekom.magentatv.mobile.ui.MainActivity"),
        ("ic_joyn", "de.prosiebensat1digital.seventv/de.prosiebensat1digital.seventv.MainActivity"),
        ("ic_joyn", "de.prosiebensat1digital.seventv/de.prosiebensat1digital.seventv.view.SplashScreenActivity"),
        ("ic_hbo_max", "com.wbd.stream/com.wbd.stream.MainActivity"),
        ("ic_hbo_max", "com.wbd.stream/com.wbd.stream.SplashActivity"),
        ("ic_disney_plus", "com.disney.disneyplus/com.bamtechmedia.dominguez.main.MainActivity"),
        ("ic_disney_plus", "com.disney.disneyplus/com.disney.disneyplus.MainActivity"),
        ("ic_capcut", "com.lemon.lvoverseas/com.vega.launcher.SplashActivity"),
        ("ic_capcut", "com.lemon.lvoverseas/com.lemon.lvoverseas.MainActivity")
    ],
    "Browsers": [
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.fenix.HomeActivity"),
        ("ic_brave", "com.brave.browser/com.google.android.apps.chrome.Main"),
        ("ic_samsung_internet", "com.sec.android.app.sbrowser/com.sec.android.app.sbrowser.SBrowserMainActivity"),
        ("ic_samsung_internet", "com.sec.android.app.sbrowser/com.sec.android.app.sbrowser.SBrowserLauncherActivity")
    ],
    "System": [
        ("ic_settings", "com.android.settings/com.android.settings.Settings"),
        ("ic_camera", "com.google.android.GoogleCamera/com.android.camera.CameraLauncher"),
        ("ic_samsung_camera", "com.sec.android.app.camera/com.sec.android.app.camera.Camera"),
        ("ic_samsung_calculator", "com.sec.android.app.popupcalculator/com.sec.android.app.popupcalculator.Calculator"),
        ("ic_google_wallet", "com.google.android.apps.walletnfcrel/com.google.android.apps.walletnfcrel.activity.MainActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.PeopleActivity"),
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.MainActivity"),
        ("ic_aliexpress", "com.alibaba.aliexpresshd/com.alibaba.aliexpresshd.home.ui.MainActivity"),
        ("ic_alibaba", "com.alibaba.intl.android.apps.poseidon/com.alibaba.intl.android.poseidon.sdk.MainActivity"),
        ("ic_benefits", "de.corporatebenefits.app/de.corporatebenefits.app.MainActivity"),
        ("ic_benefits", "com.corporatebenefits.app/com.corporatebenefits.app.MainActivity"),
        ("ic_ankidroid", "com.ichi2.anki/com.ichi2.anki.IntentHandler"),
        ("ic_brilliant", "org.brilliant.android/org.brilliant.android.MainActivity"),
        ("ic_bzst_iban", "de.bzst.app/de.bzst.app.MainActivity"),
        ("ic_bzst_iban", "de.bzst.app/de.bzst.iban.MainActivity"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/com.deutschebahn.bahnbonus.MainActivity"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/de.bahn.bahnbonus.MainActivity"),
        ("ic_db_navigator", "de.hafas.android.db/de.hafas.android.db.Main"),
        ("ic_db_navigator", "de.hafas.android.db/de.hafas.android.db.MainActivity"),
        ("ic_flixbus", "de.flixbus.app/de.flixbus.app.MainActivity"),
        ("ic_flixbus", "de.flixbus.app/de.flixbus.app.ui.main.MainActivity"),
        ("ic_gboard", "com.google.android.inputmethod.latin/com.android.inputmethod.latin.setup.SetupActivity"),
        ("ic_geraet_finden", "com.google.android.apps.adm/com.google.android.apps.adm.MainActivity"),
        ("ic_microg", "com.google.android.gms/org.microg.gms.ui.SettingsActivity"),
        ("ic_meinelster", "de.elster.elsterapp.release/de.elster.elsterapp.MainActivity"),
        ("ic_meinelster", "de.elster.elsterapp.release/de.elster.elsterapp.release.MainActivity"),
        ("ic_meinmagenta", "de.telekom.android.customercenter/de.telekom.android.customercenter.MainActivity"),
        ("ic_meinmagenta", "de.telekom.android.customercenter/de.telekom.android.customercenter.ui.MainActivity"),
        ("ic_elstersecure", "de.elster.elstersecure.app/de.elster.elstersecure.app.MainActivity"),
        ("ic_elstersecure", "de.elster.elstersecure.app/de.elster.elstersecure.MainActivity"),
        ("ic_ausweisapp", "com.governikus.ausweisapp2/com.governikus.ausweisapp2.MainActivity"),
        ("ic_nina", "de.materna.bbk.mobile.app/de.materna.bbk.mobile.app.MainActivity"),
        ("ic_nina", "de.materna.bbk.mobile.app/de.materna.bbk.mobile.app.ui.MainActivity"),
        ("ic_recorder", "com.sec.android.app.voicenote/com.sec.android.app.voicenote.main.MainActivity"),
        ("ic_uestra", "de.gvh.app/de.gvh.app.MainActivity"),
        ("ic_uestra", "de.hafas.android.gvh/de.hafas.android.gvh.Main"),
        ("ic_uestra", "de.hafas.android.gvh/de.hafas.android.gvh.MainActivity"),
        ("ic_uestra", "de.hafas.android.gvh/de.hafas.android.gvh.StartActivity"),
        ("ic_uestra", "de.hafas.android.gvh/de.hafas.android.gvh.SplashActivity")
    ],
    "Productivity": [
        ("ic_outlook", "com.microsoft.office.outlook/com.microsoft.office.outlook.MainActivity"),
        ("ic_teams", "com.microsoft.teams/com.microsoft.teams.splash.SplashActivity"),
        ("ic_notion", "notion.id/notion.id.MainActivity"),
        ("ic_indeed", "com.indeed.android.jobsearch/com.indeed.android.jobsearch.MainActivity"),
        ("ic_indeed", "com.indeed.android.jobsearch/com.indeed.android.jobsearch.ui.MainActivity")
    ],
    "Shopping": [
        ("ic_amazon", "com.amazon.mShop.android.shopping/com.amazon.mShop.home.HomeActivity"),
        ("ic_paypal", "com.paypal.android.p2pmobile/com.paypal.android.p2pmobile.activity.ActivityLogin"),
        ("ic_klarna", "com.myklarnamobile/com.myklarnamobile.MainActivity"),
        ("ic_klarna", "com.myklarnamobile/com.myklarnamobile.ui.MainActivity"),
        ("ic_ebay", "com.ebay.mobile/com.ebay.mobile.activities.MainActivity"),
        ("ic_expert", "de.expert.brntgs.app.twa/com.google.androidbrowserhelper.trusted.LauncherActivity"),
        ("ic_expert", "de.expert.brntgs.app.twa/de.expert.brntgs.app.twa.LauncherActivity"),
        ("ic_kaufland", "com.kaufland.Kaufland/com.kaufland.Kaufland.MainActivity"),
        ("ic_kaufland", "com.kaufland.Kaufland/com.kaufland.kaufland.MainActivity"),
        ("ic_kleinanzeigen", "com.ebay.kleinanzeigen/com.ebay.kleinanzeigen.home.HomeActivity"),
        ("ic_kleinanzeigen", "com.ebay.kleinanzeigen/com.ebay.kleinanzeigen.MainActivity"),
        ("ic_vinted", "fr.vinted/fr.vinted.MainActivity"),
        ("ic_vinted", "fr.vinted/fr.vinted.ui.MainActivity"),
        ("ic_lidl_plus", "com.lidl.eci.lidlplus/com.lidl.eci.lidlplus.MainActivity"),
        ("ic_mediamarkt", "com.media.markt/com.media.markt.MainActivity"),
        ("ic_mydealz", "com.tippingcanoe.mydealz/com.pepper.presentation.dispatch.DispatchActivity"),
        ("ic_mydealz", "com.tippingcanoe.mydealz/com.pepper.apps.android.presentation.MainActivity"),
        ("ic_mein_dm", "de.dm.meindm.android/de.dm.meindm.android.MainActivity"),
        ("ic_penny", "de.penny.app/de.penny.app.MainActivity"),
        ("ic_penny", "de.penny.app/de.penny.app.ui.MainActivity"),
        ("ic_rewe", "de.rewe.app.mobile/de.rewe.app.mobile.MainActivity"),
        ("ic_rossmann", "de.rossmann.app.android/de.rossmann.app.android.MainActivity"),
        ("ic_action", "com.action.consumerapp/com.action.consumerapp.MainActivity"),
        ("ic_edeka", "de.edeka.genuss/de.edeka.genuss.MainActivity"),
        ("ic_netto_plus", "com.valuephone.vpnetto/com.valuephone.vpnetto.MainActivity"),
        ("ic_netto_plus", "com.valuephone.vpnetto/com.valuephone.android.MainActivity"),
        ("ic_temu", "com.einnovation.temu/com.einnovation.temu.MainActivity"),
        ("ic_temu", "com.einnovation.temu/com.einnovation.temu.HomeActivity"),
        ("ic_otto", "de.cellular.ottohybrid/de.cellular.ottohybrid.MainActivity"),
        ("ic_otto", "de.cellular.ottohybrid/de.cellular.ottohybrid.ui.MainActivity"),
        ("ic_bauhaus", "info.bauhaus.bauhaus/info.bauhaus.bauhaus.MainActivity"),
        ("ic_bauhaus", "info.bauhaus.bauhaus/info.bauhaus.bauhaus.ui.MainActivity"),
        ("ic_sparkasse", "com.starfinanz.smob.android.sfinanzstatus/com.starfinanz.smob.android.sfinanzstatus.MainActivity"),
        ("ic_s_pushtan", "com.starfinanz.mobile.android.pushtan/com.starfinanz.mobile.android.pushtan.MainActivity"),
        ("ic_too_good_to_go", "com.app.tgtg/com.app.tgtg.activities.MainActivity"),
        ("ic_bison", "de.bisonapp/de.bisonapp.MainActivity"),
        ("ic_bison", "de.bisonapp/de.bisonapp.ui.main.MainActivity"),
        ("ic_bison", "de.bisonapp/de.bisonapp.ui.MainActivity"),
        ("ic_trade_republic", "de.traderepublic.app/de.traderepublic.app.MainActivity"),
        ("ic_trade_republic", "de.traderepublic.app/de.traderepublic.app.ui.MainActivity"),
        ("ic_check24", "de.check24.check24/de.check24.check24.MainActivity"),
        ("ic_check24", "de.check24.check24/de.check24.check24.ui.MainActivity"),
        ("ic_finanzfluss", "de.finanzfluss.copilot/de.finanzfluss.copilot.MainActivity"),
        ("ic_finanzfluss", "de.finanzfluss.copilot/de.finanzfluss.copilot.ui.MainActivity")
    ],
    "Tools": [
        ("ic_google_authenticator", "com.google.android.apps.authenticator2/com.google.android.apps.authenticator.AuthenticatorActivity"),
        ("ic_github", "com.github.android/com.github.android.activities.MainActivity"),
        ("ic_github", "com.github.android/com.github.android.activities.SplashScreenActivity"),
        ("ic_ledger", "com.ledger.live/com.ledger.live.MainActivity"),
        ("ic_nfc_tools", "com.wakdev.wdnfc/com.wakdev.wdnfc.MainActivity"),
        ("ic_post_dhl", "de.dhl.paket/de.dhl.paket.MainActivity"),
        ("ic_post_dhl", "de.dhl.paket/de.dhl.paket.ui.main.MainActivity"),
        ("ic_roboform", "com.siber.roboform/com.siber.roboform.RoboFormActivity"),
        ("ic_roboform", "com.siber.roboform/com.siber.roboform.MainActivity"),
        ("ic_fritz_smart_home", "de.avm.android.smarthome/de.avm.android.smarthome.MainActivity"),
        ("ic_spritpreise", "tech.pertiller.spritpreise.de/tech.pertiller.spritpreise.MainActivity"),
        ("ic_sim_de", "de.sim.servicewelt/de.sim.servicewelt.MainActivity"),
        ("ic_blitzer_de_pro", "de.blitzer.plus/de.blitzer.activity.SplashScreen"),
        ("ic_blitzer_de_pro", "de.blitzer.plus/de.blitzer.plus.activity.SplashScreen"),
        ("ic_dott", "com.ridedott.rider/com.ridedott.rider.MainActivity"),
        ("ic_dott", "com.ridedott.rider/com.ridedott.rider.ui.MainActivity"),
        ("ic_bolt", "ee.mtakso.client/ee.mtakso.client.activity.SplashHomeActivity"),
        ("ic_bolt", "ee.mtakso.client/ee.mtakso.client.activity.SplashActivity"),
        ("ic_bolt", "ee.mtakso.client/ee.mtakso.client.activity.MainActivity"),
        ("ic_uber", "com.ubercab/com.ubercab.presidio.app.core.root.RootActivity"),
        ("ic_uber", "com.ubercab/com.ubercab.UberActivity"),
        ("ic_easypark", "net.easypark.android/net.easypark.android.MainActivity"),
        ("ic_easypark", "net.easypark.android/net.easypark.android.ui.main.MainActivity"),
        ("ic_amazon_alexa", "com.amazon.dee.app/com.amazon.dee.app.Launcher"),
        ("ic_amazon_alexa", "com.amazon.dee.app/com.amazon.dee.app.ui.main.MainActivity"),
        ("ic_meta_ai", "com.meta.ai/com.meta.ai.MainActivity"),
        ("ic_smartthings", "com.samsung.android.oneconnect/com.samsung.android.oneconnect.ui.SCMainActivity"),
        ("ic_smartthings", "com.samsung.android.oneconnect/com.samsung.android.oneconnect.ui.launcher.LauncherActivity"),
        ("ic_samsung_creative_studio", "com.samsung.android.app.sketchbook/com.samsung.android.app.sketchbook.MainActivity"),
        ("ic_samsung_creative_studio", "com.samsung.android.app.sketchbook/com.samsung.android.app.sketchbook.ui.MainActivity"),
        ("ic_samsung_smart_tutor", "com.rsupport.rs.activity.rsupport.aas2/com.rsupport.rs.activity.edit.IntroActivity")
    ],
    "Launchers": [
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.teslacoilsw.launcher.NovaLauncher"),
        ("ic_nova_launcher_prime", "com.teslacoilsw.launcher.prime/com.teslacoilsw.launcher.NovaLauncher"),
        ("ic_nova_launcher_prime", "com.teslacoilsw.launcher.prime/com.teslacoilsw.launcher.prime.PrimeActivity")
    ]
}

# Drawable-only icons (shown in the icon list, no app component mapping)
drawable_only = {
    "Ordner": [
        "ic_folder_bildung",
        "ic_folder_chatbots",
        "ic_folder_finanzen",
        "ic_folder_gesundheit",
        "ic_folder_gaming",
        "ic_folder_tools",
        "ic_folder_reisen",
        "ic_folder_shopping",
        "ic_folder_social",
    ],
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
    seen = set()
    for drawable, _ in items:
        if drawable in seen:
            continue
        seen.add(drawable)
        drawable_content += f'    <item drawable="{drawable}" />\n'
    drawable_content += "\n"
for cat, drawables in drawable_only.items():
    drawable_content += f'    <category title="{cat}" />\n'
    for drawable in drawables:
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
