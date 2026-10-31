#!/usr/bin/env python3
import os

from banner import print_banner

print_banner(
    "~ DARK ICON PACK",
    subtitle="generate_xmls.py - appfilter, drawable, theme_resources",
)

script_dir = os.path.dirname(os.path.abspath(__file__))
xml_dir = os.path.abspath(
    os.path.join(script_dir, "..", "app", "src", "main", "res", "xml")
)
assets_dir = os.path.abspath(
    os.path.join(script_dir, "..", "app", "src", "main", "assets")
)
os.makedirs(xml_dir, exist_ok=True)
os.makedirs(assets_dir, exist_ok=True)

# fmt: off
# One (icon, component) entry per line — keep this table exempt from line wrapping.
categories = {
    "Google": [
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.search.googleapp.activity.GoogleActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.gsa.settingsui.VoiceSearchPreferences"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.gsa.staticplugins.opa.EnterOpaActivityFromLauncher"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.gsa.velour.DynamicActivityTrampoline"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.search.assistant.surfaces.settings.deeplink.AliasAssistantSettingsGatewayActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.search.assistant.surfaces.voice.robin.launcher.RobinEntryPointActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.search.googleapp.settingsui.SettingsActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.search.soundsearch.shortcut.AddShortcutActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.search.soundsearch.shortcut.AliasAddShortcutActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.search.weather.entrypoints.appicon.WeatherAppIconActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.googlequicksearchbox.GoogleSearch"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.googlequicksearchbox.MainActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.googlequicksearchbox.MainInfoGatewayInternal"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.googlequicksearchbox.VoiceSearchActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.googlequicksearchbox.VoiceSearchPreferences"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.handsfree.HandsFreeLauncherActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.search.clientui.SearchServiceClientActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.voicesearch.greco3.languagepack.InstallActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.googlequicksearchbox.SearchActivity"),
        ("ic_google", "com.google.android.googlequicksearchbox/com.google.android.apps.gsa.queryentry.QueryEntryActivity"),
        ("ic_chrome", "com.android.chrome/com.google.android.apps.chrome.Main"),
        ("ic_chrome", "com.android.chrome/com.android.chrome.Main"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.ConversationListActivityGmail"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.AutoSendActivity"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.ComposeActivityGmail"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.ConversationListActivityGoogleMail"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.GmailActivity"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.MailboxSelectionActivity"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.MailboxSelectionActivityGoogleMail"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.MailboxSelectionActivitygoogle_mail"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.Preference.GmailPreferenceActivity"),
        ("ic_gmail", "com.google.android.gm/com.google.android.gm.ui.MailActivityGmailSafeMode"),
        ("ic_google_maps", "com.google.android.apps.maps/com.google.android.maps.MapsActivity"),
        ("ic_google_maps", "com.google.android.apps.maps/com.google.android.maps.LatitudeActivity"),
        ("ic_google_maps", "com.google.android.apps.maps/com.google.android.maps.PlacesActivity"),
        ("ic_google_maps", "com.google.android.apps.maps/com.google.android.maps.TrafficHubActivity"),
        ("ic_google_maps", "com.google.android.apps.maps/com.google.android.maps.driveabout.app.DestinationActivity"),
        ("ic_google_maps", "com.google.android.apps.maps/com.google.android.maps.driveabout.app.NavigationActivity"),
        ("ic_google_maps", "com.google.android.apps.maps/com.google.android.maps.driveabout.app.SearchActivity"),
        ("ic_google_maps", "com.google.android.apps.maps/com.google.android.maps.driveabout.app.SettingsActivity"),
        ("ic_youtube", "com.google.android.youtube/com.google.android.youtube.app.honeycomb.Shell$HomeActivity"),
        ("ic_youtube", "com.google.android.youtube/com.google.android.youtube.HomeActivity"),
        ("ic_youtube", "com.google.android.youtube/com.google.android.youtube.HomePage"),
        ("ic_youtube", "com.google.android.youtube/com.google.android.youtube.app.froyo.phone.HomeActivity"),
        ("ic_youtube", "com.google.android.youtube/com.google.android.youtube.app.honeycomb.Shell"),
        ("ic_youtube", "com.google.android.youtube/com.google.android.youtube.app.tablet.HomeActivity"),
        ("ic_play_store", "com.android.vending/com.android.vending.AssetBrowserActivity"),
        ("ic_play_store", "com.android.vending/com.google.android.finsky.activities.PlayLauncherActivity"),
        ("ic_play_store", "com.android.vending/com.google.android.finsky.tvmainactivity.TvMainActivity"),
        ("ic_play_store", "com.android.vending/org.microg.vending.ui.MainActivity"),
        ("ic_google_photos", "com.google.android.apps.photos/com.google.android.apps.photos.home.HomeActivity"),
        ("ic_google_drive", "com.google.android.apps.docs/com.google.android.apps.docs.drive.startup.StartupActivity"),
        ("ic_google_drive", "com.google.android.apps.docs/com.google.android.apps.docs.app.HomeScreenActivity"),
        ("ic_google_drive", "com.google.android.apps.docs/com.google.android.apps.docs.app.MainProxyActivity"),
        ("ic_google_drive", "com.google.android.apps.docs/com.google.android.apps.docs.app.NewMainProxyActivity"),
        ("ic_google_docs", "com.google.android.apps.docs.editors.docs/com.google.android.apps.docs.editors.homescreen.HomescreenActivity"),
        ("ic_google_docs", "com.google.android.apps.docs.editors.docs/com.google.android.apps.docs.app.DocumentOpenerActivityProxy"),
        ("ic_google_docs", "com.google.android.apps.docs.editors.docs/com.google.android.apps.docs.app.NewMainProxyActivity"),
        ("ic_google_docs", "com.google.android.apps.docs.editors.docs/com.google.android.apps.docs.editors.kix.KixDocumentCreatorActivity"),
        ("ic_google_docs", "com.google.android.apps.docs.editors.docs/com.google.android.apps.docs.editors.kix.KixEditorActivity"),
        ("ic_google_fit", "com.google.android.apps.fitness/com.google.android.apps.fitness.welcome.WelcomeActivity"),
        ("ic_google_lens", "com.google.ar.lens/com.google.vr.apps.ornament.app.lens.LensLauncherActivity"),
        ("ic_google_meet", "com.google.android.apps.tachyon/com.google.android.apps.tachyon.ui.main.MainActivity"),
        ("ic_google_meet", "com.google.android.apps.tachyon/com.google.android.apps.tachyon.MainActivity"),
        ("ic_google_meet", "com.google.android.apps.tachyon/com.google.android.apps.tachyon.MainActivitySecondLauncher"),
        ("ic_google_sheets", "com.google.android.apps.docs.editors.sheets/com.google.android.apps.docs.editors.homescreen.HomescreenActivity"),
        ("ic_google_sheets", "com.google.android.apps.docs.editors.sheets/com.google.android.apps.docs.app.DocumentOpenerActivityProxy"),
        ("ic_google_sheets", "com.google.android.apps.docs.editors.sheets/com.google.android.apps.docs.app.NewMainProxyActivity"),
        ("ic_google_sheets", "com.google.android.apps.docs.editors.sheets/com.google.android.apps.docs.editors.kix.KixDocumentCreatorActivity"),
        ("ic_google_sheets", "com.google.android.apps.docs.editors.sheets/com.google.android.apps.docs.editors.kix.KixEditorActivity"),
        ("ic_google_calendar", "com.google.android.calendar/com.android.calendar.AllInOneActivity"),
        ("ic_google_calendar", "com.google.android.calendar/com.android.calendar.HtcCalendarProvider"),
        ("ic_google_calendar", "com.google.android.calendar/com.android.calendar.LaunchActivity"),
        ("ic_google_keep", "com.google.android.keep/com.google.android.keep.activities.BrowseActivity"),
        ("ic_google_keep", "com.google.android.keep/com.google.android.keep.activities.AnimatingListDetailsEditActivity"),
        ("ic_google_keep", "com.google.android.keep/com.google.android.keep.activities.Br"),
        ("ic_google_keep", "com.google.android.keep/com.google.android.keep.activities.IntentResolverActivity"),
        ("ic_google_keep", "com.google.android.keep/com.google.android.keep.activities.IntentResolverWithMimeTypeActivity"),
        ("ic_google_keep", "com.google.android.keep/com.google.android.keep.activities.ListDetailsActivity"),
        ("ic_google_keep", "com.google.android.keep/com.google.android.keep.activities.NoteToSelfActivity"),
        ("ic_google_keep", "com.google.android.keep/com.google.android.keep.homescreenwidget.WidgetIntentResolverActivity"),
        ("ic_google_messages", "com.google.android.apps.messaging/com.google.android.apps.messaging.ui.ConversationListActivity"),
        ("ic_google_messages", "com.google.android.apps.messaging/com.google.android.apps.messaging.dittosatellite.impl.DittoWebActivity"),
        ("ic_google_messages", "com.google.android.apps.messaging/com.google.android.apps.messaging.main.MainActivity"),
        ("ic_phone", "com.google.android.dialer/com.google.android.dialer.extensions.GoogleDialtactsActivity"),
        ("ic_phone", "com.google.android.dialer/com.android.contacts.common.dialog.CallSubjectDialog"),
        ("ic_phone", "com.google.android.dialer/com.android.dialer.CallDetailActivity"),
        ("ic_phone", "com.google.android.dialer/com.android.dialer.DialtactsActivity"),
        ("ic_phone", "com.google.android.dialer/com.android.dialer.RecentCallsListActivity"),
        ("ic_phone", "com.google.android.dialer/com.android.dialer.activities.CallLogActivity"),
        ("ic_phone", "com.google.android.dialer/com.android.dialer.app.CallDetailActivity"),
        ("ic_phone", "com.google.android.dialer/com.android.dialer.app.DialtactsActivity"),
        ("ic_phone", "com.google.android.dialer/com.android.dialer.main.impl.MainActivity"),
        ("ic_phone", "com.google.android.dialer/com.google.android.apps.dialer.calllog.GoogleCallDetailActivity"),
        ("ic_phone", "com.google.android.dialer/com.google.android.apps.dialer.extensions.GoogleDialtactsActivity"),
        ("ic_phone", "com.google.android.dialer/com.google.android.dialer.DialtactsActivity"),
        ("ic_phone", "com.google.android.dialer/com.google.android.dialer.RecentCallsListActivity"),
        ("ic_phone", "com.google.android.dialer/com.google.android.dialer.activities.CallLogActivity"),
        ("ic_phone", "com.google.android.dialer/com.google.android.dialer.calllog.GoogleCallDetailActiviy"),
        ("ic_phone", "com.google.android.dialer/com.google.android.libraries.social.licenses.LicenseMenuActivity"),
        ("ic_phone", "com.samsung.android.dialer/com.samsung.android.dialer.DialtactsActivity"),
        ("ic_contacts", "com.google.android.contacts/com.android.contacts.activities.PeopleActivity"),
        ("ic_contacts", "com.google.android.contacts/com.google.android.youtube.app.honeycomb.Shell"),
        ("ic_clock", "com.google.android.deskclock/com.android.deskclock.DeskClock"),
        ("ic_clock", "com.sec.android.app.clockpackage/com.sec.android.app.clockpackage.ClockPackage"),
        ("ic_google_translate", "com.google.android.apps.translate/com.google.android.apps.translate.TranslateActivity"),
        ("ic_google_translate", "com.google.android.apps.translate/com.google.android.apps.translate.HomeActivity"),
        ("ic_google_wallet", "com.google.android.apps.walletnfcrel/com.google.android.apps.wallet.WalletRootActivity"),
        ("ic_google_wallet", "com.google.android.apps.walletnfcrel/com.google.android.apps.wallet.GooglePayActivity"),
        ("ic_google_wallet", "com.google.android.apps.walletnfcrel/com.google.commerce.tapandpay.android.cardlist.CardListActivity"),
        ("ic_google_wallet", "com.google.android.apps.walletnfcrel/com.google.commerce.tapandpay.android.growth.migration.OldLauncherActivity"),
        ("ic_google_wallet", "com.google.android.apps.walletnfcrel/com.google.commerce.tapandpay.android.home.HomeActivity"),
        ("ic_google_wallet", "com.google.android.apps.walletnfcrel/com.google.commerce.tapandpay.android.wallet.WalletActivity"),
        ("ic_google_wallet", "com.google.android.apps.walletnfcrel/com.google.android.apps.wallet.entrypoint.WalletRootActivity"),
        ("ic_google_files", "com.google.android.apps.nbu.files/com.google.android.apps.nbu.files.home.HomeActivity"),
        ("ic_youtube_kids", "com.google.android.apps.youtube.kids/com.google.android.apps.youtube.kids.splash.SplashScreenActivity"),
        ("ic_youtube_kids", "com.google.android.apps.youtube.kids/com.google.android.apps.youtube.kids.activities.SplashScreenActivity"),
        ("ic_youtube_kids", "com.google.android.apps.youtube.kids/com.google.android.apps.youtube.kids.browse.BrowseActivity"),
    ],
    "Lifestyle": [
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.feat.homescreen.HomeActivity"),
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.activities.HomeActivityAlias"),
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.activities.MainActivity"),
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.activities.SplashActivity"),
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.feat.chinahomescreen.activity.ChinaLauncherActivity"),
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.feat.legacy.activities.HomeActivity"),
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.feat.splashscreen.SplashScreenActivity"),
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.feat.splashscreen.chinalauncher.ChinaLauncherActivity"),
        # HolidayCheck (com.holidaycheck): Hotel reviews and package-holiday booking.
        # No icon pack carries HolidayCheck (Arcticons, Delta-Icons, Lawnicons all miss it) and no
        # device was reachable, so the component comes from the decompiled APK manifest in a
        # security-research dataset (beerphilipp/taptrap, results 2025-05-20): of 54 activities exactly
        # one carries MAIN + LAUNCHER, no aliases. APK was the 2024-12-18 build; confirm on a device.
        ("ic_holidaycheck", "com.holidaycheck/com.holidaycheck.splash.SplashActivity"),
        # trivago (com.trivago): Hotel price comparison.
        # ft.main.frontend.MainActivity is observed from the real APK manifest (beerphilipp/taptrap
        # dump, results 2025-05-20): of 50 activities it is the only one with MAIN + LAUNCHER, no
        # aliases; all three packs carry it too. ft.splash.frontend.SplashActivity no longer exists in
        # that build at all -- the app dropped its splash activity -- so it is the older name, carried
        # by Arcticons and Lawnicons, and is mapped for older builds. Confirm on a device.
        ("ic_trivago", "com.trivago/com.trivago.ft.main.frontend.MainActivity"),
        ("ic_trivago", "com.trivago/com.trivago.ft.splash.frontend.SplashActivity"),
        # Ryanair (com.ryanair.cheapflights): Airline booking and boarding passes.
        # ui.SplashScreenActivity is observed from the real APK manifest (beerphilipp/taptrap dump,
        # results 2025-05-20): of 122 activities it is the only one with MAIN + LAUNCHER, no aliases;
        # all three packs carry it too. The second entry, whose class string equals the package, parses
        # as class "cheapflights" in package "com.ryanair" -- legal but unusual, absent from that build,
        # and carried only by Arcticons and Lawnicons. It is either a genuine legacy launcher or a
        # malformed icon request; mapped anyway, since a component that does not exist costs nothing
        # while omitting a real one loses the icon silently. Left out: the Play archived-app stub.
        # APK was the 2024-12-18 build; confirm on a device.
        ("ic_ryanair", "com.ryanair.cheapflights/com.ryanair.cheapflights.ui.SplashScreenActivity"),
        ("ic_ryanair", "com.ryanair.cheapflights/com.ryanair.cheapflights"),
        ("ic_airbnb", "com.airbnb.android/com.airbnb.android.flavor.full.activities.HomeActivity"),
        ("ic_booking", "com.booking/com.booking.startup.HomeActivity"),
        ("ic_booking", "com.booking/com.booking.CityListActivity-Launcher"),
        ("ic_booking", "com.booking/com.booking.activity.SplashActivity"),
        ("ic_booking", "com.booking/com.booking.activity.StartActivity"),
        ("ic_booking", "com.booking/com.booking.activity.StartActivity-default-name"),
        ("ic_booking", "com.booking/com.booking.startup.HomeActivityDefaultIcon"),
        ("ic_booking", "com.booking/com.booking.startup.HomeActivityMonochromeIcon"),
        ("ic_booking", "com.booking/com.booking.MainActivity"),
        # Omio (com.goeuro.rosie): Travel booking platform for trains, buses, flights & ferries.
        # Launcher components observed from maintained appfilters (Arcticons and Lawnicons:
        # com.goeuro.rosie.app.TopLevelActivity; legacy splash alias com.goeuro.rosie.activity.SplashScreenActivity).
        # Confirm on a device the next time Omio is installed.
        ("ic_omio", "com.goeuro.rosie/com.goeuro.rosie.app.TopLevelActivity"),
        ("ic_omio", "com.goeuro.rosie/com.goeuro.rosie.activity.SplashScreenActivity"),
        ("ic_chefkoch", "de.pixelhouse/de.pixelhouse.chefkoch.app.screen.MainActivity"),
        ("ic_chefkoch", "de.pixelhouse/de.pixelhouse.chefkoch.HomeActivity_"),
        ("ic_chefkoch", "de.pixelhouse/de.pixelhouse.chefkoch.app.HomeActivity"),
        ("ic_chefkoch", "de.pixelhouse/de.pixelhouse.chefkoch.app.screen.splash.SplashActivity"),
        ("ic_chefkoch", "de.pixelhouse/de.pixelhouse.chefkoch.app.splash.SplashActivity"),
        ("ic_doctolib", "fr.doctolib.www/fr.doctolib.www.MainActivity"),
        ("ic_doctolib", "fr.doctolib.www/fr.doctolib.main.MainActivity"),
        ("ic_fitx", "de.fitx.mobile/de.fitx.mobile.MainActivity"),
        ("ic_fitx", "de.fitx.mobile/io.noexcuse.android.MainActivity"),
        ("ic_fitx", "de.fitx.mobile/de.fitx.mobile.ui.MainActivity"),
        # Freeletics (com.freeletics.lite): AI-powered fitness workouts & bodyweight training.
        # Launcher components observed from official APK manifest and maintained appfilters
        # (Arcticons and Lawnicons: StartActivity activity-alias, plus targetActivity KhonshuAppMainUiActivity).
        ("ic_freeletics", "com.freeletics.lite/com.freeletics.activities.StartActivity"),
        ("ic_freeletics", "com.freeletics.lite/com.freeletics.feature.appmain.KhonshuAppMainUiActivity"),
        # GWH home: the app is built on immomio's white-label resident app, so the launcher
        # activity sits in immomio's namespace. Observed on a device (SM-S931B, Android 16) via
        # the app's own icon request (#344). The three earlier rows were guesses.
        ("ic_gwh_home", "com.gwh.home.saas/com.immomio.resident.saas.app.MainActivity"),
        ("ic_mi_fitness", "com.xiaomi.wearable/com.xiaomi.fitness.login.SplashActivity"),
        ("ic_mi_fitness", "com.xiaomi.wearable/com.xiaomi.wearable.start.privacy.PrivacyActivity"),
        ("ic_aok", "de.aoksystems.amg/de.aoksystems.amg.MainActivity"),
        ("ic_aok", "de.aoksystems.amg/de.aoksystems.amg.onboardingflow.OnboardingFlowActivity"),
        ("ic_aok", "de.aoksystems.amg/de.aoksystems.amg.splash.SplashActivity"),
        ("ic_lieferando", "com.yopeso.lieferando/com.yopeso.lieferando.MainActivity"),
        ("ic_lieferando", "com.yopeso.lieferando/com.jet.singleactivity.ui.MainActivity"),
        ("ic_lieferando", "com.yopeso.lieferando/com.justeat.splash.ui.SplashActivity"),
        ("ic_lieferando", "com.yopeso.lieferando/com.takeaway.android.Startup"),
        ("ic_lieferando", "com.yopeso.lieferando/com.takeaway.android.activity.Splash"),
        ("ic_lieferando", "com.yopeso.lieferando/com.yopeso.lieferando.SplashActivity"),
        ("ic_lieferando", "com.yopeso.lieferando/com.yopeso.lieferando.ui.MainActivity"),
        ("ic_mcdonalds", "de.mcdonalds.mcdonaldsinfoapp/com.mcdonalds.mcdcoreapp.common.activity.SplashActivity"),
        ("ic_mcdonalds", "de.mcdonalds.mcdonaldsinfoapp/com.mcdonalds.mcdcoreapp.common.activity.MainActivity"),
        ("ic_mcdonalds", "de.mcdonalds.mcdonaldsinfoapp/de.mcdonalds.mcdonaldsinfoapp.SplashActivity"),
        ("ic_mcdonalds", "de.mcdonalds.mcdonaldsinfoapp/de.mcdonalds.mcdonaldsinfoapp.MainActivity"),
        ("ic_burger_king", "de.burgerking.kingfinder/rbi.android.app.Launcher"),
        ("ic_burger_king", "de.burgerking.kingfinder/rbi.android.app.Launcher.bk_grandking"),
        ("ic_burger_king", "de.burgerking.kingfinder/rbi.android.app.BluecodeMainActivity"),
        ("ic_burger_king", "com.emn8.mobilem8.nativeapp.bk/com.emn8.mobilem8.nativeapp.bk.MainActivity"),
        ("ic_burger_king", "com.emn8.mobilem8.nativeapp.bk/com.emn8.mobilem8.nativeapp.bk.SplashActivity"),
        ("ic_burger_king", "com.burgerking.emea.germany/com.burgerking.emea.germany.MainActivity"),
        ("ic_kfc", "com.kfc.de.mobileapp/com.kfc.de.mobileapp.MainActivity"),
        ("ic_kfc", "com.kfc.de.mobileapp/com.kfc.de.mobileapp.WelcomeActivity"),
        ("ic_kfc", "com.yum.kfc/com.yum.kfc.MainActivity"),
        ("ic_kfc", "com.kfc.global/com.kfc.global.MainActivity"),
        ("ic_kfc", "com.kfc.uk.mobileapp/com.kfc.uk.mobileapp.MainActivity"),
        ("ic_subway", "com.subway.mobile.emea.germany/com.subway.mobile.emea.germany.MainActivity"),
        ("ic_subway", "com.subway.mobile.subwayapp03/com.subway.mobile.subwayapp03.MainActivity"),
        ("ic_subway", "com.subway.mobile.subwayapp03/com.subway.mobile.subwayapp03.activity.MainActivity"),
        ("ic_subway", "com.subway.mobile.subwayapp03/com.subway.mobile.subwayapp03.SplashActivity"),
        ("ic_samsung_health", "com.sec.android.app.shealth/com.samsung.android.app.shealth.home.HomeMainActivity"),
        ("ic_samsung_health", "com.sec.android.app.shealth/com.samsung.android.app.shealth.home.HomeDashboardActivity"),
        ("ic_samsung_health", "com.sec.android.app.shealth/com.sec.android.app.shealth.RootActivity"),
        ("ic_samsung_health", "com.sec.android.app.shealth/com.sec.android.app.shealth.SplashScreenActivity"),
        ("ic_lufthansa", "de.lufthansa.android.lufthansa/de.lufthansa.android.lufthansa.ui.activity.SplashActivity"),
        ("ic_lufthansa", "de.lufthansa.android.lufthansa/de.lufthansa.android.lufthansa.MainActivity"),
        ("ic_lufthansa", "de.lufthansa.android.lufthansa/de.lufthansa.android.lufthansa.ui.activity.MainActivity"),
        ("ic_lufthansa", "de.lufthansa.android.lufthansa/com.lufthansa.android.lufthansa.ui.activity.SplashActivity"),
        ("ic_tk", "de.tk.tkapp/de.tk.tkapp.start.StartActivity"),
        ("ic_tk", "de.tk.tkapp/de.tk.tkapp.StartActivity"),
        # Meine Barmer: not installed here and no device was reachable, so the component
        # comes from published appfilters (Arcticons) rather than `adb ... query-activities`.
        # Confirm on a device the next time Meine Barmer is installed.
        ("ic_barmer", "de.barmergek.serviceapp/de.barmer.serviceapp.viewlayer.activities.NativeSplashActivity"),
        # DAK App: component observed directly from the official APK's AndroidManifest.xml
        ("ic_dak", "de.dak.dak_app/de.dak.startup.StartUpActivity"),
        # DocMorris: MainActivity observed directly from the official APK's AndroidManifest.xml;
        # SplashActivity mapped as alias in case custom launchers look for it.
        ("ic_docmorris", "de.docmorris.pharmacyapp/de.comventure.commerce.MainActivity"),
        ("ic_docmorris", "de.docmorris.pharmacyapp/de.comventure.commerce.SplashActivity"),
        # gesund.de: component observed directly from the official APK's AndroidManifest.xml
        ("ic_gesund_de", "de.gesund.app/de.gesund.app.MainActivity"),
        ("ic_hellofresh", "com.hellofresh.androidapp/com.hellofresh.androidapp.ui.flows.main.MainActivity"),
        ("ic_hellofresh", "com.hellofresh.androidapp/com.hellofresh.androidapp.ui.flows.launch.LaunchActivity"),
        ("ic_hellofresh", "com.hellofresh.androidapp/com.hellofresh.androidapp.MainActivity"),
        ("ic_hellofresh", "com.hellofresh.androidapp/com.hellofresh.androidapp.SplashActivity"),
        ("ic_e_rezept", "de.gematik.ti.erp.app/de.gematik.ti.erp.app.MainActivity"),
        # Strava: not installed here and no device was reachable, so the components come
        # from published appfilters. SplashActivity is corroborated by Arcticons, snow and
        # frost. The seven below it are alternate-icon aliases -- Strava ships an in-app
        # icon picker and each choice is its own activity-alias carrying MAIN/LAUNCHER, so
        # the launcher resolves whichever one the user has enabled. All seven are mapped;
        # without them the pack fails silently for anyone who changed their Strava icon.
        # Same shape as the ic_blitzer_de_pro SplashActivityAlias entries in Tools. Only
        # Arcticons lists the aliases, so they are single-source. The Play archived-app
        # stub is left out. Confirm on a device the next time Strava is installed.
        ("ic_strava", "com.strava/com.strava.SplashActivity"),
        ("ic_strava", "com.strava/com.strava.SplashActivityBlackIcon"),
        ("ic_strava", "com.strava/com.strava.SplashActivityCyclingIcon"),
        ("ic_strava", "com.strava/com.strava.SplashActivityGravelIcon"),
        ("ic_strava", "com.strava/com.strava.SplashActivityLocalLegendIcon"),
        ("ic_strava", "com.strava/com.strava.SplashActivityRoadIcon"),
        ("ic_strava", "com.strava/com.strava.SplashActivityRunningIcon"),
        ("ic_strava", "com.strava/com.strava.SplashActivityTealIcon"),
        # bergfex: Wandern & Tracking (com.bergfex.tour): Hiking and outdoor-tour planner and tracker.
        # app.screen.main.MainActivity is observed from the official APK manifest (4.54.0): the only activity
        # with MAIN + LAUNCHER, no aliases. Issue #333's screen.main.MainActivity (TapTrap, Dec 2024 build) has
        # moved under .app. and no longer exists, so it is left out. Confirm on a device.
        ("ic_bergfex_tour", "com.bergfex.tour/com.bergfex.tour.app.screen.main.MainActivity"),
        # Nike Run Club (com.nike.plusgps): GPS running tracker, audio guided runs & training plans.
        # Launcher component observed from maintained appfilters (Arcticons and Lawnicons:
        # com.nike.plusgps.SplashActivity). Confirm on a device the next time Nike Run Club is installed.
        ("ic_nike_run_club", "com.nike.plusgps/com.nike.plusgps.SplashActivity"),
        # adidas Running (com.runtastic.android): GPS running & fitness tracker (formerly Runtastic).
        # Launcher components observed from maintained appfilters (Arcticons, Lawnicons, MaterialOS:
        # StartActivity and activities alias, plus legacy pro2 package alias). Confirm on a device the next time installed.
        ("ic_adidas_running", "com.runtastic.android/com.runtastic.android.activities.StartActivity"),
        ("ic_adidas_running", "com.runtastic.android/com.runtastic.android.activities"),
        ("ic_adidas_running", "com.runtastic.android.pro2/com.runtastic.android.activities.StartActivity"),
        # komoot (de.komoot.android): Cycling, hiking, and outdoor route planner & navigation.
        # Launcher components observed from maintained appfilters (Arcticons and Lawnicons:
        # RootActivity, alternate icon aliases RootActivityDefault/Classic/Inverted, and CardList/Inspiration activities).
        # Confirm on a device the next time komoot is installed.
        ("ic_komoot", "de.komoot.android/de.komoot.android.ui.RootActivity"),
        ("ic_komoot", "de.komoot.android/de.komoot.android.ui.RootActivityDefault"),
        ("ic_komoot", "de.komoot.android/de.komoot.android.ui.RootActivityClassic"),
        ("ic_komoot", "de.komoot.android/de.komoot.android.ui.RootActivityInverted"),
        ("ic_komoot", "de.komoot.android/de.komoot.android.app.CardListActivity"),
        ("ic_komoot", "de.komoot.android/de.komoot.android.app.InspirationActivity"),
        ("ic_komoot", "de.komoot.android/de.komoot.android.ui.inspiration.InspirationActivity"),
        # Uber Eats (com.ubercab.eats): Food-delivery marketplace.
        # core.activity.LauncherActivity is observed from the real APK manifest (beerphilipp/taptrap
        # dump, results 2025-05-20): of 146 activities it is the only one with MAIN + LAUNCHER, no
        # aliases. app.feature.launch.LauncherActivity is the other name for the same screen, carried by
        # Arcticons, Delta-Icons and Lawnicons, so it is mapped too. Left out: the Play archived-app
        # stub, on the ic_sketchbook/ic_waze precedent, and com.postmates.android, which Delta-Icons
        # lists against the same class -- Postmates is a separate Uber-owned brand with its own logo.
        # APK was the 2024-12-18 build; confirm on a device.
        ("ic_uber_eats", "com.ubercab.eats/com.ubercab.eats.core.activity.LauncherActivity"),
        ("ic_uber_eats", "com.ubercab.eats/com.ubercab.eats.app.feature.launch.LauncherActivity"),
        # Wolt (com.wolt.android): Food and retail delivery marketplace.
        # activities.LauncherActivity is observed from the real APK manifest (beerphilipp/taptrap dump,
        # results 2025-05-20): of 84 activities it is the only one with MAIN + LAUNCHER, no aliases.
        # activities.MainActivity still exists in that build but no longer declares a launcher filter;
        # Arcticons, Delta-Icons and Lawnicons all carry it, so it is mapped for older builds.
        # Not mapped: com.wolt.courierapp (Wolt Courier Partner), a separate app for couriers rather
        # than a variant of this one. APK was the 2024-12-18 build; confirm on a device.
        ("ic_wolt", "com.wolt.android/com.wolt.android.activities.LauncherActivity"),
        ("ic_wolt", "com.wolt.android/com.wolt.android.activities.MainActivity"),
        # FC Bayern München (de.fcbayern.android): Official app of the German football club.
        # FlavorSplashActivity is observed from the official APK manifest (5.11.1): the only activity with
        # MAIN + LAUNCHER (plus LEANBACK_LAUNCHER), no aliases; matches Arcticons (issue #324). Confirm on a
        # device the next time the app is installed.
        ("ic_fc_bayern", "de.fcbayern.android/com.omnigon.fcb.screens.splash.FlavorSplashActivity"),
    ],
    "Education": [
        ("ic_babbel", "com.babbel.mobile.android.en/com.babbel.mobile.android.core.presentation.mainactivity.screens.MainActivity"),
        ("ic_babbel", "com.babbel.mobile.android.en/com.babbel.mobile.android.core.presentation.MainActivity"),
        ("ic_babbel", "com.babbel.mobile.android.en/com.babbel.mobile.android.en.BabbelAppStartPage"),
        ("ic_babbel", "com.babbel.mobile.android.en/com.babbel.mobile.android.SplashScreen"),
        ("ic_ankidroid", "com.ichi2.anki/com.ichi2.anki.IntentHandler"),
        ("ic_ankidroid", "com.ichi2.anki/com.ichi2.anki.DeckPicker"),
        ("ic_ankidroid", "com.ichi2.anki/com.ichi2.anki.StudyOptions"),
        ("ic_brilliant", "org.brilliant.android/org.brilliant.android.ui.common.MainActivity"),
        ("ic_brilliant", "org.brilliant.android/org.brilliant.android.ui.common.BrActivity"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.LoginActivity"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.BackgroundedLauncher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.BackgroundedLauncherBrokenHeart"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.ExtendedLauncher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.FixedRetentionChallengeLauncher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.LaunchActivity"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.PreStreakSaver1Launcher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.PreStreakSaver2Launcher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.PreStreakSaver3Launcher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.PreStreakSaver4Launcher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.PreStreakSaver5Launcher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.PreStreakSaver6Launcher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.PreStreakSaver7Launcher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.PreStreakSaver8Launcher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.PreStreakSaver9Launcher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.SeasonalLauncher1"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.SeasonalLauncher2"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.SeasonalLauncher3"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.SeasonalLauncher4"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.SeasonalLauncher5"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher1"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher1FrozenFace"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher1Siren"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher1Snowflake"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher2"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher2ExclamationMarks"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher2FrozenFace"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher2IceCube"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher2Siren"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher2Snowflake"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher3"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher3IceCube"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher3Siren"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakFrozenLauncher3Snowflake"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher2"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher2EmojiQuestionMark"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher2ExclamationMarks"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher2ExclamationMarksPrefix"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher2Eyes"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher2Siren"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher3"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher3AlarmClock"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher3EmojiQuestionMark"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher3ExclamationMarks"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher3Eyes"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher3Hourglass"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher3Interrobang"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher3Siren"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher4"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher4AlarmClock"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher4EmojiQuestionMark"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher4Interrobang"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher5"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher5EmojiQuestionMark"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher5Eyes"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher5Hourglass"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher5Interrobang"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher6"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher6ExclamationMarksPrefix"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher7"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncher7Siren"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncherAlarmClock"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncherEmojiQuestionMark"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncherEyes"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncherHourglass"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSaverLauncherInterrobang"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.StreakSocietyLauncher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.UnhingedCryLauncher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.UnhingedCryLauncherBrokenHeart"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.UnhingedSickLauncher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.UnhingedSickLauncherThermometer"),
        ("ic_duolingo", "com.duolingo/com.duolingo.app.UnhingedStuffLauncher"),
        ("ic_duolingo", "com.duolingo/com.duolingo.MainActivity"),
        ("ic_leetcode", "com.leetcode.android/com.leetcode.android.MainActivity"),
        ("ic_leetcode", "com.leetcode.android/com.lc.leetcode.MainActivity"),
        ("ic_leetcode", "com.leetcode.android/com.leetcode.android.main.MainActivity"),
        ("ic_programming_hub", "com.freeit.java/com.freeit.java.modules.onboarding.SplashScreenActivity"),
        ("ic_programming_hub", "com.freeit.java/com.freeit.java.activity.ActivityLauncher"),
        ("ic_programming_hub", "com.freeit.java/com.freeit.java.modules.onboarding.LauncherActivity"),
        ("ic_programming_hub", "com.freeit.java/com.freeit.java.modules.onboarding.OnBoardingActivity"),
        ("ic_programming_hub", "com.freeit.java/com.freeit.java.modules.start.OnBoardingActivity"),
        ("ic_programming_hub", "com.freeit.java/com.freeit.java.onboarding.ActivityStart"),
        ("ic_studysmarter", "com.studysmarter/com.studysmarter.MainActivity"),
        ("ic_studysmarter", "com.studysmarter/com.studysmarter.ui.MainActivity"),
        # Moodle (com.moodle.moodlemobile): Open-source learning management system & course portal.
        # Launcher components observed from maintained appfilters (Arcticons and Lawnicons:
        # MainActivity and Moodle launcher alias). Confirm on a device the next time Moodle is installed.
        ("ic_moodle", "com.moodle.moodlemobile/com.moodle.moodlemobile.MainActivity"),
        ("ic_moodle", "com.moodle.moodlemobile/com.moodle.moodlemobile.Moodle"),
        # simpleclub (com.simpleclub.android): Learning platform for German school & vocational training.
        # Launcher component observed from maintained appfilters (Arcticons and Lawnicons:
        # com.simpleclub.android.Activity). Confirm on a device the next time simpleclub is installed.
        ("ic_simpleclub", "com.simpleclub.android/com.simpleclub.android.Activity"),
        # Untis Mobile: ui.activities.launcher.LauncherActivity from the app's own icon request
        # (#390, SM-S931B, Android 16). The other three are older names from Arcticons -- not
        # confirmed on a device.
        ("ic_untis_mobile", "com.grupet.web.app/com.untis.mobile.ui.activities.launcher.LauncherActivity"),
        ("ic_untis_mobile", "com.grupet.web.app/com.untis.mobile.activities.launcher.LauncherActivity"),
        ("ic_untis_mobile", "com.grupet.web.app/com.untis.mobile.activities.PreLoadDataActivity"),
        ("ic_untis_mobile", "com.grupet.web.app/com.grupet.web.app.gui.android.activities.TimetableActivity"),
        # ANTON: from the app's own icon request (#385, SM-S931B, Android 16); Arcticons
        # carries the same one and nothing else.
        ("ic_anton", "com.solocode.anton/com.solocode.anton.MainActivity"),
        # Aqua: Adobe's creative app for children. Component observed on the device (SM-S931B, Android 17)
        # by the icon request (#437): one launcher activity. Not in Arcticons yet, so the request is the
        # only source.
        ("ic_aqua", "com.adobe.aqua/com.adobe.aqua.LoginActivity"),
        # Adobe Learning Manager, still under the Captivate Prime package. Component observed on the device
        # (SM-S931B, Android 17) by the icon request (#439): one launcher activity. Not in Arcticons yet,
        # so the request is the only source.
        ("ic_learning_manager", "com.adobe.captivateprime/com.adobe.captivateprime.MainActivity"),
    ],
    "AI": [
        ("ic_claude", "com.anthropic.claude/com.anthropic.claude.mainactivity.MainActivity"),
        ("ic_gemini", "com.google.android.apps.bard/com.google.android.apps.bard.shellapp.BardEntryPointActivity"),
        ("ic_openai", "com.openai.chatgpt/com.openai.chatgpt.MainActivity"),
        ("ic_openai", "com.openai.chatgpt/com.openai.chatgpt.CodexLauncherActivity"),
        ("ic_mistral", "ai.mistral.chat/ai.mistral.chat.MainActivity"),
        ("ic_notebooklm", "com.google.android.apps.labs.language.tailwind/com.google.android.apps.labs.language.tailwind.MainActivity"),
        ("ic_notebooklm", "com.google.android.apps.labs.language.tailwind/com.google.android.apps.labs.language.tailwind.MainActivityDev"),
        ("ic_grok", "ai.x.grok/ai.x.grok.MainActivity"),
        ("ic_grok", "ai.x.grok/ai.x.grok.main.GrokActivity"),
        # Lumo: observed on a device (SM-S931B, Android 16) via query-activities and the
        # app's own icon request (#368).
        ("ic_lumo", "me.proton.android.lumo/me.proton.android.lumo.MainActivity"),
        # Suno: from the app's own icon request (#408, SM-S931B, Android 16); Arcticons
        # carries the same one and nothing else.
        ("ic_suno", "com.suno.android/com.suno.android.MainActivity"),
        # Copilot: Microsoft's app under the former Office package. Component observed on the device
        # (SM-S931B, Android 17) by the icon request (#421): one launcher activity. Arcticons also
        # lists the older officemobile.OfficeMobileActivity, which is not exposed now, so not mapped.
        ("ic_copilot", "com.microsoft.office.officehubrow/com.microsoft.office.officesuite.OfficeSuiteActivity"),
    ],
    "Social": [
        ("ic_instagram", "com.instagram.android/com.instagram.mainactivity.InstagramMainActivity"),
        ("ic_instagram", "com.instagram.android/com.instagram.android.InternalLauncher"),
        ("ic_instagram", "com.instagram.android/com.instagram.android.activity.MainTabActivity"),
        ("ic_instagram", "com.instagram.android/com.instagram.android.activity.MainTabActivity.felipe"),
        ("ic_instagram", "com.instagram.android/com.instagram.android.activity.MainTabActivity1"),
        ("ic_instagram", "com.instagram.android/com.instagram.android.activity.MainTabActivity13"),
        ("ic_instagram", "com.instagram.android/com.instagram.android.activity.MainTabActivity14"),
        ("ic_instagram", "com.instagram.android/com.instagram.android.activity.MainTabActivity2"),
        ("ic_instagram", "com.instagram.android/com.instagram.android.activity.MainTabActivity3"),
        ("ic_instagram", "com.instagram.android/com.instagram.android.iconone"),
        ("ic_instagram", "com.instagram.android/com.instagram.mainactivity.LauncherActivity"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.LoginActivity"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.activity.media.CameraLauncherActivity"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.orca.ThreadListLauncherActivity"),
        # Facebook's alternate-icon launcher aliases, from Arcticons' appfilter -- not confirmed
        # on a device. A launcher reports the alias, so each needs its own row.
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.LoginActivity.blue_fb"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.LoginActivity.dreamy_ic"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.LoginActivity.fab_ic"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.LoginActivity.fierce_ic"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.LoginActivity.katana"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.LoginActivity.loved_ic"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.LoginActivity.quiet_cool"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.LoginActivity.vaporwave_ic"),
        ("ic_facebook", "com.facebook.katana/com.facebook.katana.LoginActivity.worldcup_ic"),
        ("ic_x", "com.twitter.android/com.twitter.app.main.MainActivity"),
        ("ic_x", "com.twitter.android/com.twitter.android.LoginActivity"),
        ("ic_x", "com.twitter.android/com.twitter.android.MainActivity"),
        ("ic_x", "com.twitter.android/com.twitter.android.StartActivity"),
        ("ic_x", "com.twitter.android/com.twitter.android.stub.MainActivity"),
        ("ic_x", "com.twitter.android/com.twitter.applib.StartActivity"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon10"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon11"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon12"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon13"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon14"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon2"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon25"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon3"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon4"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon5"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon6"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon7"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.icon8"),
        ("ic_x", "com.twitter.android/com.twitter.subscriptions.appicon.implementation.seasonal_icon20"),
        ("ic_x", "com.twitter.android/com.x.android.main.MainActivity"),
        ("ic_tiktok", "com.zhiliaoapp.musically/com.ss.android.ugc.aweme.splash.SplashActivity"),
        ("ic_tiktok", "com.zhiliaoapp.musically/com.ss.android.ugc.trill.splash.I18nSplashActivity"),
        ("ic_tiktok", "com.zhiliaoapp.musically/com.zhiliaoapp.musically.MainActivity"),
        ("ic_tiktok", "com.zhiliaoapp.musically/com.zhiliaoapp.musically.activity.SplashActivity"),
        ("ic_tiktok_lite", "com.zhiliaoapp.musically.go/com.zhiliaoapp.musically.go.mini.MainActivity"),
        ("ic_tiktok_pro", "com.ss.android.ugc.tiktok.pro/com.ss.android.ugc.aweme.splash.SplashActivity"),
        ("ic_tiktok_studio", "com.ss.android.tt.creator/com.ss.android.ugc.aweme.splash.SplashActivity"),
        ("ic_snapchat", "com.snapchat.android/com.snap.mushroom.MainActivity"),
        ("ic_snapchat", "com.snapchat.android/com.snap.mushroom.MushroomMainActivity"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.AiWaveAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.AntiqueVintageAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.BlackMarbleAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.BlueDoodleAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.BluePrintAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.BlueSpectreAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.CherryBlossomAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.ChromeAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.ChromeDripAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.ClassicGhostAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.ColorRibbonsAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.CoquetteAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.CozyGradientAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.CrackedMirrorAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.CybersigilismAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.DeniseAbAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.DiwaliGoldFrameAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.DiwaliTypeAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.EasterBunnyAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.EdgyTextAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.FairyAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.Gold2Alias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.GoldBAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.GoldenAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.HomeActivity"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.Icon22Alias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.IridescentMarbleAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.JokerAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.LandingPageActivity"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.LatteArtAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.LauncherActivity"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.LavaAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.MappaBurlAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.MushroomAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.NeonAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.NeonGhostAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.NorthlightAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.NyeConfettiAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.NyeSnowAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.PicklesGhostAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.PixelAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.Plus2Alias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.Plus3Alias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.PlusBlackAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.PlusGoldAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.PlushAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.PrideAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.PurpleAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.RainbowBacklightAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.RetroCartoonAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.RosegoldBlackAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.RubberhoseAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.SharpieDoodleAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.ShinyBalloonAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.SilkAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.SilverOnLeatherAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.SnapBalloonAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.SnapBlueAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.SnapClonesAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.SnapTrippyAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.SnappyDoodleAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.SparkleShimmerAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.SprayPaintAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.TealAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.TextMeltAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.Us2Alias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.VDayChromeAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.VampIridescentAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.VaporwaveAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.VhsAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.WireframeAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.XrayGhostAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.Y2kSnapAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.YellowIridescentAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.YellowPinkAlias"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.deeplink.DeepLinkActivity"),
        ("ic_snapchat", "com.snapchat.android/com.snapchat.android.thanksgivingleafAlias"),
        ("ic_reddit", "com.reddit.frontpage/launcher.default"),
        ("ic_reddit", "com.reddit.frontpage/com.reddit.frontpage.StartActivity"),
        ("ic_reddit", "com.reddit.frontpage/launcher.alien_blue"),
        ("ic_reddit", "com.reddit.frontpage/launcher.amazedoge"),
        ("ic_reddit", "com.reddit.frontpage/launcher.astronaut"),
        ("ic_reddit", "com.reddit.frontpage/launcher.brrr"),
        ("ic_reddit", "com.reddit.frontpage/launcher.chibi"),
        ("ic_reddit", "com.reddit.frontpage/launcher.classic"),
        ("ic_reddit", "com.reddit.frontpage/launcher.doge"),
        ("ic_reddit", "com.reddit.frontpage/launcher.mechasnoo"),
        ("ic_reddit", "com.reddit.frontpage/launcher.neon"),
        ("ic_reddit", "com.reddit.frontpage/launcher.pixels"),
        ("ic_reddit", "com.reddit.frontpage/launcher.planet"),
        ("ic_reddit", "com.reddit.frontpage/launcher.pullover"),
        ("ic_reddit", "com.reddit.frontpage/launcher.redditgifts"),
        ("ic_reddit", "com.reddit.frontpage/launcher.retro"),
        ("ic_reddit", "com.reddit.frontpage/launcher.stocks"),
        ("ic_reddit", "com.reddit.frontpage/launcher.tothemoon"),
        ("ic_reddit", "com.reddit.frontpage/launcher.vaporwave"),
        ("ic_reddit", "com.reddit.frontpage/launcher.vitruvian"),
        ("ic_reddit", "com.reddit.frontpage/launcher.wallstreet"),
        ("ic_reddit", "com.reddit.frontpage/launcher.worldcup2026"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.LaunchActivity"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.MainActivity"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.AATestDefaultActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.BirthdayActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.CarnivalFestivalActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.DiwaliActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.EarthFestivalActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.FallFestivalActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.IndianIndependenceActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.IntlWomensDayActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.LaborDayActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.LaunchActivityDefault"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.LunarNewYearActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.NYEFestivalActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.PreInstallLaunchActivity"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.PremiumV2ActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.SpringActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.SummerSolsticeFestivalActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.WinterFestivalActivityAlias"),
        ("ic_linkedin", "com.linkedin.android/com.linkedin.android.authenticator.YIRActivityAlias"),
        ("ic_discord", "com.discord/com.discord.app.AppActivity$Main"),
        ("ic_discord", "com.discord/com.discord.MainActivity"),
        ("ic_discord", "com.discord/com.discord.app.AppActivity"),
        ("ic_discord", "com.discord/com.discord.app.AppActivityMain"),
        ("ic_discord", "com.discord/com.discord.main.MainActivity"),
        ("ic_discord", "com.discord/com.discord.main.MainAngry"),
        ("ic_discord", "com.discord/com.discord.main.MainBeanie"),
        ("ic_discord", "com.discord/com.discord.main.MainBlurpleTwilight"),
        ("ic_discord", "com.discord/com.discord.main.MainBlush"),
        ("ic_discord", "com.discord/com.discord.main.MainBrandDark"),
        ("ic_discord", "com.discord/com.discord.main.MainBrandInverted"),
        ("ic_discord", "com.discord/com.discord.main.MainCamo"),
        ("ic_discord", "com.discord/com.discord.main.MainCherryBlossom"),
        ("ic_discord", "com.discord/com.discord.main.MainCircuit"),
        ("ic_discord", "com.discord/com.discord.main.MainClydeStein"),
        ("ic_discord", "com.discord/com.discord.main.MainColorWave"),
        ("ic_discord", "com.discord/com.discord.main.MainController"),
        ("ic_discord", "com.discord/com.discord.main.MainDefault"),
        ("ic_discord", "com.discord/com.discord.main.MainDrip"),
        ("ic_discord", "com.discord/com.discord.main.MainGalaxy"),
        ("ic_discord", "com.discord/com.discord.main.MainGaming"),
        ("ic_discord", "com.discord/com.discord.main.MainHoloWaves"),
        ("ic_discord", "com.discord/com.discord.main.MainInRainbows"),
        ("ic_discord", "com.discord/com.discord.main.MainManga"),
        ("ic_discord", "com.discord/com.discord.main.MainMatteDark"),
        ("ic_discord", "com.discord/com.discord.main.MainMatteLight"),
        ("ic_discord", "com.discord/com.discord.main.MainMidnightPrism"),
        ("ic_discord", "com.discord/com.discord.main.MainMushroom"),
        ("ic_discord", "com.discord/com.discord.main.MainPastel"),
        ("ic_discord", "com.discord/com.discord.main.MainPirate"),
        ("ic_discord", "com.discord/com.discord.main.MainSlimy"),
        ("ic_discord", "com.discord/com.discord.main.MainSunset"),
        ("ic_discord", "com.discord/com.discord.main.MainY2K"),
        ("ic_discord", "com.discord/com.discord.main.MainZombie"),
        ("ic_discord", "com.discord/com.discord.screens.ScreenAux"),
        ("ic_discord", "com.discord/com.discord.screens.ScreenAux$Main"),
        ("ic_discord", "com.discord/com.discord.screens.ScreenLoading"),
        ("ic_discord", "com.discord/com.discord.screens.ScreenMain"),
        ("ic_discord", "com.discord/com.discord.screens.loading.ScreenLoading"),
        ("ic_pinterest", "com.pinterest/com.pinterest.activity.PinterestActivity"),
        ("ic_pinterest", "com.pinterest/com.pinterest.LauncherActivity"),
        ("ic_pinterest", "com.pinterest/com.pinterest.activity.ExperimentPinterestActivity"),
        ("ic_pinterest", "com.pinterest/com.pinterest.classic.activity.PinterestActivity"),
        ("ic_pinterest", "com.pinterest/com.pinterest.activity.MainActivity"),
        ("ic_threads", "com.instagram.barcelona/com.instagram.barcelona.mainactivity.BarcelonaMainActivity"),
        ("ic_threads", "com.instagram.barcelona/com.instagram.barcelona.MainActivity"),
        ("ic_threads", "com.instagram.barcelona/com.instagram.barcelona.LauncherActivity"),
        ("ic_threads", "com.instagram.barcelona/com.instagram.mainactivity.MainActivity"),
        # Mastodon (org.joinmastodon.android): Decentralized, open-source social network on the fediverse.
        # Launcher component observed from the upstream AndroidManifest.xml and the Arcticons appfilter:
        # MainActivity is the only activity carrying android.intent.category.LAUNCHER.
        ("ic_mastodon", "org.joinmastodon.android/org.joinmastodon.android.MainActivity"),
        # Bluesky (xyz.blueskyweb.app): Decentralized social network built on the AT Protocol.
        # No upstream manifest to read (Expo project, android/ is generated and not committed), so
        # the component comes from published appfilters: Arcticons, Delta-Icons and Lawnicons each
        # carry exactly this one. Arcticons also lists com.google.android.archive.ReactivateActivity,
        # the Play archived-app stub, left out on the ic_sketchbook/ic_waze precedent.
        ("ic_bluesky", "xyz.blueskyweb.app/xyz.blueskyweb.app.MainActivity"),
        # nebenan.de (de.nebenan.app): German neighbourhood social network.
        # Not installed here, so the component comes from published appfilters; Arcticons, Delta-Icons,
        # Lawnicons and snow each carry exactly this one and nothing else, so it is corroborated four ways.
        ("ic_nebenan", "de.nebenan.app/de.nebenan.app.ui.main.LaunchActivity"),
        # Jodel (com.tellm.android.app): Hyperlocal, anonymous community app.
        # Not installed here, so the components come from published appfilters; Arcticons and Delta-Icons
        # carry the same three and nothing else. The app has moved its launcher class twice and still
        # exposes both older aliases, so all three are needed - dropping one silently loses the icon.
        ("ic_jodel", "com.tellm.android.app/com.jodelapp.jodelandroidv3.features.onboarding.activity.LauncherActivity"),
        ("ic_jodel", "com.tellm.android.app/com.jodelapp.jodelandroidv3.view.LauncherActivity"),
        ("ic_jodel", "com.tellm.android.app/com.jodelapp.jodelandroidv3.view.Launcher"),
    ],
    "Messaging": [
        ("ic_whatsapp", "com.whatsapp/com.whatsapp.Main"),
        ("ic_whatsapp", "com.whatsapp/com.whatsapp.HomeActivity"),
        ("ic_whatsapp", "com.whatsapp/com.whatsapp.Main-Plus"),
        ("ic_whatsapp", "com.whatsapp/com.whatsapp.Main-Reborn"),
        ("ic_whatsapp_business", "com.whatsapp.w4b/com.whatsapp.Main"),
        ("ic_whatsapp_business", "com.whatsapp.w4b/com.whatsapp.w4b.Main"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.ui.LaunchActivity"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.AquaIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.ClassicIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.CloudIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.ColoredIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.DarkIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.DefaultIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.MaterialIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.MerioIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.MusheenIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.NekoAquaIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.NekoMusheenIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.NekoNeonIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.NekoPremiumIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.NekoPusheenIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.NekoRainbowIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.NekoSpaceIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.NekoTurboIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.NeonIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.NoxIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.OldSchoolIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.PremiumIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.RainbowIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.SpaceIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.ThemedClassicIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.ThemedXEyeIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.TurboIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.messenger.VintageIcon"),
        ("ic_telegram", "org.telegram.messenger/org.telegram.ui.LaunchActivityRocketIcon"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivity"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.ConversationListActivity"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivityAltBubbles"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivityAltChat"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivityAltColor"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivityAltDark"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivityAltDarkVariant"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivityAltNews"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivityAltNotes"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivityAltWaves"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivityAltWeather"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivityAltWhite"),
        ("ic_signal", "org.thoughtcrime.securesms/org.thoughtcrime.securesms.RoutingActivityAltYellow"),
        # Messenger (Meta): auth.StartScreenActivity from the app's own icon request (#401,
        # SM-S931B, Android 16); MainActivity from Arcticons -- not confirmed on a device.
        ("ic_messenger", "com.facebook.orca/com.facebook.orca.auth.StartScreenActivity"),
        ("ic_messenger", "com.facebook.orca/com.facebook.orca.MainActivity"),
        ("ic_threema", "ch.threema.app/ch.threema.app.activities.MainActivity"),
        ("ic_threema", "ch.threema.app/ch.threema.app.activities.HomeActivity"),
    ],
    "Media": [
        ("ic_kodi", "org.xbmc.kodi/org.xbmc.kodi.Splash"),
        ("ic_kodi", "org.xbmc.kodi/org.xbmc.kodi.Main"),
        ("ic_kodi", "org.xbmc.kodi/org.xbmc.kodi.MainActivity"),
        ("ic_kodi", "org.xbmc.kodi/org.xbmc.kodi.SplashActivity"),
        ("ic_spotify", "com.spotify.music/com.spotify.music.SpotifyMainActivity"),
        ("ic_spotify", "com.spotify.music/com.google.android.apps.youtube.music.activities.MusicActivity"),
        ("ic_spotify", "com.spotify.music/com.ryanheise.audioservice.AudioServiceActivity"),
        ("ic_spotify", "com.spotify.music/com.spotify.login.loginflowimpl.LoginActivity"),
        ("ic_spotify", "com.spotify.music/com.spotify.music.MainActivity"),
        ("ic_spotify", "com.spotify.music/com.spotify.music.MainActivityAlias"),
        ("ic_spotify", "com.spotify.music/com.spotify.music.ToastActivity"),
        ("ic_spotify", "com.spotify.music/com.spotify.music.main.MainScreenActivity"),
        ("ic_youtube_music", "com.google.android.apps.youtube.music/com.google.android.apps.youtube.music.activities.MusicActivity"),
        ("ic_apple_music", "com.apple.android.music/com.apple.android.music.onboarding.activities.SplashActivity"),
        ("ic_apple_music", "com.apple.android.music/com.google.android.archive.ReactivateActivity"),
        ("ic_netflix", "com.netflix.mediaclient/com.netflix.mediaclient.ui.launch.UIWebViewActivity"),
        ("ic_netflix", "com.netflix.mediaclient/com.netflix.mediaclient.UIWebViewActivity"),
        ("ic_netflix", "com.netflix.mediaclient/com.netflix.mediaclient.UIWebViewTabletActivity"),
        ("ic_twitch", "tv.twitch.android.app/tv.twitch.android.app.core.LandingActivity"),
        ("ic_twitch", "tv.twitch.android.app/tv.twitch.android.apps.LandingActivity"),
        ("ic_twitch", "tv.twitch.android.app/tv.twitch.android.apps.SplashScreenActivity"),
        ("ic_twitch", "tv.twitch.android.app/tv.twitch.android.apps.TVLandingActivity"),
        ("ic_twitch", "tv.twitch.android.app/tv.twitch.android.apps.TwitchActivity"),
        ("ic_twitch", "tv.twitch.android.app/tv.twitch.starshot64.app.StarshotActivity"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.launcher.LauncherActivity"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.activity.Dashboard"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.activity.Launch"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.activity.Main"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.launcher.LauncherActivityBlackIconAlias"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.launcher.LauncherActivityChromeIconAlias"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.launcher.LauncherActivityHotPinkIconAlias"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.launcher.LauncherActivityLeopardIconAlias"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.launcher.LauncherActivityOgIconAlias"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.main.MainActivity"),
        ("ic_soundcloud", "com.soundcloud.android/com.soundcloud.android.main.LauncherActivity"),
        ("ic_ard_mediathek", "de.swr.avp.ard/de.ard.ardmediathek.ui.main.MainActivity"),
        ("ic_ard_mediathek", "de.swr.avp.ard/de.swr.avp.ard.MainActivity"),
        # ARD Sounds (de.ard.audiothek): ARD's podcast and radio app, formerly ARD Audiothek.
        # MainActivity is observed from the official APK manifest (4.6.1, already "ARD Sounds"): the only
        # activity with MAIN + LAUNCHER, no aliases; matches Arcticons and snow (issue #331). Confirm on a
        # device the next time the app is installed.
        ("ic_ard_sounds", "de.ard.audiothek/de.ard.audiothek.MainActivity"),
        ("ic_arte", "tv.arte.plus7/tv.arte.plus7.mobile.presentation.home.HomeActivityPortraitMobile"),
        ("ic_arte", "tv.arte.plus7/tv.arte.plus7.mobile.presentation.home.HomeActivityMobile"),
        ("ic_arte", "tv.arte.plus7/tv.arte.plus7.leanback.MainActivity"),
        ("ic_audible", "com.audible.application/com.audible.application.SplashScreen"),
        ("ic_audible", "com.audible.application/com.audible.application.MainLauncher"),
        ("ic_prime_video", "com.amazon.avod.thirdpartyclient/com.amazon.avod.client.activity.HomeScreenActivity"),
        ("ic_prime_video", "com.amazon.avod.thirdpartyclient/com.amazon.avod.thirdpartyclient.LauncherActivity"),
        # Fire TV (#418). Component observed on the device (SM-S931B, 2026-10-03) with
        # query-activities: one launcher activity.
        ("ic_fire_tv", "com.amazon.storm.lightning.client.aosp/com.amazon.storm.lightning.client.aosp.MainActivity"),
        ("ic_steam", "com.valvesoftware.android.steam.community/com.valvesoftware.android.steam.community.activity.MainActivity"),
        ("ic_steam", "com.valvesoftware.android.steam.community/com.valvesoftware.android.steam.community.MainActivity"),
        ("ic_steam", "com.valvesoftware.android.steam.community/com.valvesoftware.android.steam.community.activity.CommunityActivity"),
        ("ic_steam", "com.valvesoftware.android.steam.community/com.valvesoftware.android.steam.community.activity.SteamGuardActivity"),
        ("ic_crunchyroll", "com.crunchyroll.crunchyroid/com.ellation.crunchyroll.presentation.startup.StartupActivity"),
        ("ic_crunchyroll", "com.crunchyroll.crunchyroid/com.crunchyroll.crunchyroid.activities.SplashActivity"),
        ("ic_crunchyroll", "com.crunchyroll.crunchyroid/com.crunchyroll.crunchyroid.activity.SplashActivity"),
        ("ic_crunchyroll", "com.crunchyroll.crunchyroid/com.crunchyroll.crunchyroid.ui.views.activities.SplashActivity"),
        ("ic_crunchyroll", "com.crunchyroll.crunchyroid/com.crunchyroll.neo.android.activity.DelegatingActivity"),
        ("ic_wikipedia", "org.wikipedia/org.wikipedia.main.MainActivity"),
        ("ic_wikipedia", "org.wikipedia/org.wikipedia.DefaultIcon"),
        ("ic_wikipedia", "org.wikipedia/org.wikipedia.MainActivity"),
        ("ic_wikipedia", "org.wikipedia/org.wikipedia.PageActivity"),
        ("ic_wikipedia", "org.wikipedia/org.wikipedia.WikipediaActivity"),
        ("ic_wikipedia", "org.wikipedia/org.wikipedia.onboarding.InitialOnboardingActivity"),
        ("ic_wikipedia", "org.wikipedia/org.wikipedia.page.PageActivity"),
        ("ic_zdf", "com.zdf.android.mediathek/com.zdf.android.mediathek.ui.splash.SplashActivity"),
        ("ic_zdf", "com.zdf.android.mediathek/com.zdf.android.mediathek.MainActivity"),
        ("ic_zdf", "com.zdf.android.mediathek/com.zdf.android.mediathek.PlatformSwitch"),
        ("ic_zdf", "com.zdf.android.mediathek/com.zdf.android.mediathek.handheld.MainActivity"),
        ("ic_3sat", "com.mediathek_3sat.android/com.mediathek_3sat.android.MainActivity"),
        ("ic_magentatv", "de.telekom.magentatv.mobile/de.telekom.magentatv.androidtv.ApplicationMainActivity"),
        ("ic_wow", "de.sky.online/com.nowtv.startup.StartupActivity"),
        ("ic_wow", "de.sky.online/com.peacocktv.legacy.monolith.main.MainActivity"),
        ("ic_rtl_plus", "de.rtli.tvnow/de.rtli.everest.activity.SplashActivity"),
        ("ic_rtl_plus", "de.rtli.tvnow/com.bedrockstreaming.shared.mobile.activity.SplashActivity"),
        ("ic_rtl_plus", "de.rtli.tvnow/de.rtl.plus.RtlPlusLauncherActivity"),
        ("ic_joyn", "de.prosiebensat1digital.seventv/de.prosiebensat1digital.seventv.MainActivity"),
        ("ic_joyn", "de.prosiebensat1digital.seventv/de.joyn.mobile.app.splash.SplashActivity"),
        ("ic_joyn", "de.prosiebensat1digital.seventv/de.prosiebensat1digital.playerpluggable.testapp.splash.SplashActivity"),
        ("ic_joyn", "de.prosiebensat1digital.seventv/de.prosiebensat1digital.seventv.view.SplashScreenActivity"),
        ("ic_hbo_max", "com.wbd.stream/com.wbd.stream.MainActivity"),
        ("ic_hbo_max", "com.wbd.stream/com.wbd.fuse.appcore.FuseActivity"),
        ("ic_hbo_max", "com.wbd.stream/com.wbd.stream.VPLActivity"),
        ("ic_hbo_max", "com.wbd.stream/com.wbd.stream.SplashActivity"),
        ("ic_disney_plus", "com.disney.disneyplus/com.bamtechmedia.dominguez.main.MainActivity"),
        ("ic_disney_plus", "com.disney.disneyplus/com.disney.disneyplus.MainActivity"),
        ("ic_capcut", "com.lemon.lvoverseas/com.vega.main.MainActivity"),
        ("ic_capcut", "com.lemon.lvoverseas/com.lemon.lvoverseas.LauncherActivity"),
        ("ic_capcut", "com.lemon.lvoverseas/com.vega.launcher.precondition.PreInstallConfirmActivity"),
        # Adobe Premiere: video editor. Component observed on the device (SM-S931B, Android 17) by the
        # icon request (#426): one launcher activity. Not in Arcticons yet, so the request is the only source.
        ("ic_premiere", "com.adobe.premiere/com.adobe.premiere.ui.activity.MainActivity"),
        # Adobe Lightroom: photo editor. Component observed on the device (SM-S931B, Android 17) by the
        # icon request (#427): one launcher activity, also in Arcticons. Arcticons' older
        # LrMobileActivity is not exposed now, so it is not mapped.
        ("ic_lightroom", "com.adobe.lrmobile/com.adobe.lrmobile.StorageCheckActivity"),
        # Adobe Express. Component observed on the device (SM-S931B, Android 17) by the icon request
        # (#431): one launcher activity, also in Arcticons. Arcticons' older SplashActivity is not
        # exposed now, so it is not mapped.
        ("ic_adobe_express", "com.adobe.spark.post/com.adobe.express.app.view.RoutingActivity"),
        # Adobe Express (Beta). Component observed on the device (SM-S931B, Android 17) by the icon
        # request (#432): one launcher activity, also in Arcticons. Arcticons' ExpressActivity is not
        # exposed now, so it is not mapped.
        ("ic_adobe_express_beta", "com.adobe.spark.post.beta/com.adobe.express.app.view.RoutingActivity"),
        # Adobe Firefly. Component observed on the device (SM-S931B, Android 17) by the icon request
        # (#433): one launcher activity; Arcticons carries the same component.
        ("ic_adobe_firefly", "com.adobe.firefly/com.adobe.firefly.home.FFHomeActivity"),
        # Adobe Photoshop Express. Component observed on the device (SM-S931B, Android 17) by the icon
        # request (#435): one launcher activity, also in Arcticons. Arcticons' older MainActivity and
        # PhotoshopMobile are not exposed now, so they are not mapped.
        ("ic_adobe_photoshop_express", "com.adobe.psmobile/com.adobe.psmobile.SplashScreen"),
        # Adobe Photoshop. Component observed on the device (SM-S931B, Android 17) by the icon request
        # (#440): one launcher activity, also in Arcticons. Arcticons' MainActivity is not exposed now,
        # so it is not mapped.
        ("ic_photoshop", "com.adobe.photoshop.retail/com.adobe.photoshop.LoadingActivity"),
        ("ic_amazon_music", "com.amazon.mp3/com.amazon.mp3.client.activity.HomeActivity"),
        ("ic_amazon_music", "com.amazon.mp3/com.amazon.mp3.client.activity.LauncherActivity"),
        ("ic_amazon_music", "com.amazon.mp3/com.amazon.mp3.library.activity.LaunchActivity"),
        ("ic_amazon_music", "com.amazon.mp3/com.amazon.mp3.android.client.HomeActivity"),
        ("ic_zattoo", "com.zattoo.player/com.zattoo.player.ui.StartupActivity"),
        ("ic_zattoo", "com.zattoo.player/com.zattoo.mobile.MobileActivity"),
        ("ic_zattoo", "com.zattoo.player/com.utv.MainActivity"),
        ("ic_sportschau", "de.apptelligence.sportschau.android/de.apptelligence.sportschau.android.MainActivity"),
        ("ic_sportschau", "de.apptelligence.sportschau.android/com.sportschaunext.SplashActivity"),
        ("ic_waipu_tv", "de.exaring.waipu/de.exaring.waipu.ui.start.StartUpActivity"),
        ("ic_waipu_tv", "de.exaring.waipu/de.exaring.waipu.ui.login.LoginActivity"),
        ("ic_kindle", "com.amazon.kindle/com.amazon.kcp.library.LibraryActivity"),
        ("ic_kindle", "com.amazon.kindle/com.amazon.kindle.UpgradePage"),
        ("ic_kindle", "com.amazon.kindle/com.amazon.kcp.redding.ReddingActivity"),
        ("ic_kindle", "com.amazon.kindle/com.amazon.kindle.MainActivity"),
        ("ic_kicker", "com.netbiscuits.kicker/com.netbiscuits.kicker.MainActivity"),
        ("ic_kicker", "com.netbiscuits.kicker/com.netbiscuits.kicker.activity.SplashActivity"),
        ("ic_kicker", "com.netbiscuits.kicker/com.netbiscuits.kicker.home.HomeActivity"),
        ("ic_kicker", "com.netbiscuits.kicker/de.kicker.news.MainActivity"),
        ("ic_dazn", "com.dazn/com.dazn.splash.view.SplashActivity"),
        ("ic_dazn", "com.dazn/com.dazn.MainActivity"),
        ("ic_dazn", "com.dazn/com.dazn.app.MainActivity"),
        ("ic_dazn", "com.dazn/com.dazn.home.view.HomeActivity"),
        # Bundesliga: not installed here and no device was reachable, so the component
        # comes from published appfilters (Arcticons) rather than `adb ... query-activities`.
        # Confirm on a device the next time Bundesliga is installed.
        ("ic_bundesliga", "com.bundesliga/com.bundesliga.MainActivity"),
        # OneFootball: not installed here and no device was reachable, so the components
        # come from published appfilters (Arcticons, Lawnicons, Delta) rather than
        # `adb ... query-activities`. Confirm on a device the next time OneFootball is installed.
        ("ic_onefootball", "de.motain.iliga/com.onefootball.android.activity.FastLaunchSplashScreenActivity"),
        ("ic_onefootball", "de.motain.iliga/de.motain.iliga.activity.SplashScreenActivity"),
        ("ic_onefootball", "de.motain.iliga/de.motain.iliga.activity.FastLaunchSplashScreenActivity"),
        # Apple TV: the launcher activity lives outside the package namespace. Observed on a
        # device (SM-S931B, Android 16) via the app's own icon request (#341), and Arcticons
        # carries the same component. The earlier `...appletv.MainActivity` was a guess.
        ("ic_apple_tv", "com.apple.atve.androidtv.appletv/com.apple.android.tv.MainActivity"),
        # Pluto TV: SplashActivity observed on a device (SM-S931B, Android 16) via the app's own
        # icon request (#342). EntryPoint is the pre-Paramount launcher from Arcticons.
        ("ic_pluto_tv", "tv.pluto.android/com.paramount.android.pplus.features.splash.mobile.integration.SplashActivity"),
        ("ic_pluto_tv", "tv.pluto.android/tv.pluto.android.EntryPoint"),
        # Shazam: not installed here and no device was reachable, so the components come
        # from published appfilters rather than `adb ... query-activities`. SplashActivity
        # is the current one and is carried by Arcticons, CandyBar, snow and frost alike;
        # the three legacy aliases below are in Arcticons and CandyBar. Left out:
        # com.shazam.android.activities.MainActivity (Arcticons only, uncorroborated),
        # vn.adflex.sdk.AdFlexSDKActivity (Arcticons only, a third-party ad SDK activity
        # and plainly a bad submission), and com.google.android.archive.ReactivateActivity,
        # the Play archived-app stub, on the ic_sketchbook precedent in Tools. The separate
        # packages com.shazam.encore.android, com.shazam.android.lite and com.shazam.motoid
        # are discontinued apps and are deliberately not mapped here. Confirm on a device
        # the next time Shazam is installed.
        ("ic_shazam", "com.shazam.android/com.shazam.android.activities.SplashActivity"),
        ("ic_shazam", "com.shazam.android/com.shazam.android.activities.Splash"),
        ("ic_shazam", "com.shazam.android/com.shazam.android.Splash"),
        ("ic_shazam", "com.shazam.android/com.shazam.android.Home"),
        # Deezer: not installed here and no device was reachable, so the components come
        # from published appfilters. LauncherActivity is corroborated by Arcticons, snow
        # and frost. The ten themed aliases are Arcticons-only and mapped anyway, on the
        # ic_strava / ic_blitzer_de_pro precedent -- they are an in-app icon picker, and
        # whichever one the user enabled is what the launcher resolves. DZMidlet and
        # dz.ApplicationScreens are legacy names, distinctive enough not to be invented.
        # Left out: com.jojoy.delegate.JojoyInstallerActivity (Jojoy is a modded-APK store,
        # so that entry came off a repackaged build), the obfuscated RIzkE listed beside
        # it, and the Play archived-app stub. Confirm on a device when Deezer is installed.
        ("ic_deezer", "deezer.android.app/com.deezer.android.ui.activity.LauncherActivity"),
        ("ic_deezer", "deezer.android.app/com.deezer.android.ui.activity.LauncherActivityBlack"),
        ("ic_deezer", "deezer.android.app/com.deezer.android.ui.activity.LauncherActivityBlue"),
        ("ic_deezer", "deezer.android.app/com.deezer.android.ui.activity.LauncherActivityDark"),
        ("ic_deezer", "deezer.android.app/com.deezer.android.ui.activity.LauncherActivityHalloween"),
        ("ic_deezer", "deezer.android.app/com.deezer.android.ui.activity.LauncherActivityLava"),
        ("ic_deezer", "deezer.android.app/com.deezer.android.ui.activity.LauncherActivityMagenta"),
        ("ic_deezer", "deezer.android.app/com.deezer.android.ui.activity.LauncherActivityPride"),
        ("ic_deezer", "deezer.android.app/com.deezer.android.ui.activity.LauncherActivityTeal"),
        ("ic_deezer", "deezer.android.app/com.deezer.android.ui.activity.LauncherActivityValentines"),
        ("ic_deezer", "deezer.android.app/com.deezer.android.ui.activity.LauncherActivityWhite"),
        ("ic_deezer", "deezer.android.app/deezer.android.app.DZMidlet"),
        ("ic_deezer", "deezer.android.app/dz.ApplicationScreens"),
        # radio.de: not installed here, so the components come from published appfilters. Arcticons and
        # Delta-Icons carry NO component in common for the free package -- Arcticons has ui.AppActivity,
        # Delta-Icons has activity.LaunchActivity and activity.StartupActivity -- which reads as a
        # launcher rename recorded at different times. All three are mapped so every build resolves.
        # The prime package is the paid PRIME build, same mark with a magenta ring, identical once
        # monochrome, on the ic_keepassdx free/pro/libre precedent; its three are in both packs.
        # Left out: at.radio.android, which is radio.at, a sibling brand rather than a variant.
        ("ic_radio_de", "de.radio.android/de.radio.android.ui.AppActivity"),
        ("ic_radio_de", "de.radio.android/de.radio.android.activity.LaunchActivity"),
        ("ic_radio_de", "de.radio.android/de.radio.android.activity.StartupActivity"),
        ("ic_radio_de", "de.radio.android.prime/de.radio.android.ui.AppActivity"),
        ("ic_radio_de", "de.radio.android.prime/de.radio.android.AppActivity"),
        ("ic_radio_de", "de.radio.android.prime/de.radio.android.activity.SplashActivity"),
    ],
    "News": [
        ("ic_sueddeutsche", "de.sueddeutsche/de.sueddeutsche.LauncherActivity"),
        ("ic_sueddeutsche", "de.sueddeutsche/com.twipeappv4.MainActivity"),
        ("ic_faz", "net.faz.FAZ/net.faz.faz.MainActivity"),
        ("ic_faz", "net.faz.FAZ/net.faz.FAZ.MainActivity"),
        ("ic_t_online", "de.telekom.t_online_de/de.telekom.t_online_de.MainActivity"),
        ("ic_t_online", "de.telekom.t_online_de/de.telekom.t_online_de.ui.MainActivity"),
        ("ic_t_online", "de.telekom.t_online_de/de.telekom.t_online_de.SplashActivity"),
        ("ic_zeit_online", "de.zeit.online/com.prepublic.zeitonline.ui.mainscreens.home.presentation.HomeActivity"),
        ("ic_zeit_online", "de.zeit.online/de.zeit.online.MainActivity"),
        ("ic_focus_online", "de.cellular.focus/de.cellular.focus.MainActivity"),
        ("ic_handelsblatt", "com.handelsblatt.live/com.handelsblatt.live.MainActivity"),
        ("ic_der_spiegel", "de.spiegel.android.app.spon/de.spiegel.android.app.spon.activities.SplashScreenActivity"),
        ("ic_der_spiegel", "de.spiegel.android.app.spon/de.spiegel.android.lib.spon.activities.SplashScreenActivity"),
        ("ic_welt", "de.cellular.n24hybrid/de.cellular.n24hybrid.MainActivity"),
        ("ic_welt", "de.cellular.n24hybrid/de.cellular.n24hybrid.SplashActivity"),
        ("ic_bild", "com.netbiscuits.bild.android/com.netbiscuits.bild.android.MainActivity"),
        ("ic_bild", "com.netbiscuits.bild.android/de.bild.android.app.MainActivity"),
        ("ic_tagesschau", "de.tagesschau/de.tagesschau.ui.activities.MainActivity"),
        ("ic_tagesschau", "de.tagesschau/de.tagesschau.ui.activities.StartActivity"),
        ("ic_tagesschau", "de.tagesschau/de.tagesschau.ui.MainActivity"),
        ("ic_tagesschau", "de.tagesschau/de.tagesschau.ui.splashscreen.SplashScreen"),
        ("ic_tagesschau", "de.cellular.tagesschau/de.cellular.tagesschau.Splash"),
        ("ic_ntv", "de.lineas.lit.ntv.android/de.lineas.lit.ntv.android.SplashScreenActivity"),
        ("ic_ntv", "de.lineas.lit.ntv.android/de.lineas.lit.ntv.android.MainTabActivity"),
        ("ic_ntv", "de.lineas.lit.ntv.android/de.lineas.ntv.tablet.MainActivity"),
        ("ic_stiftung_warentest", "de.stiftungwarentest.ePaper/de.stiftungwarentest.ePaper.MainActivity"),
        ("ic_stiftung_warentest", "de.stiftungwarentest.ePaper/de.stiftungwarentest.ePaper.ui.MainActivity"),
        ("ic_stiftung_warentest", "de.stiftungwarentest.ePaper/de.stiftungwarentest.ePaper.SplashActivity"),
        ("ic_stiftung_warentest", "de.stiftungwarentest.ePaper/de.stiftungwarentest.ePaper.splash.SplashActivity"),
        ("ic_stiftung_warentest", "de.stiftungwarentest.ePaper/com.twipeappv4.MainActivity"),
        ("ic_zdf_heute", "de.heute.mobile/de.heute.mobile.ui.splash.SplashActivity"),
        ("ic_zdf_heute", "de.heute.mobile/de.heute.mobile.ui.web.WebActivity"),
        ("ic_zdf_heute", "de.heute.mobile/de.heute.mobile.MainActivity"),
    ],
    "Browsers": [
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.fenix.HomeActivity"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AlternativeApp"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.App"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppCool"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppCuddling"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppFlaming"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppGradientBlueHour"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppGradientGoldenHour"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppGradientMidnight"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppGradientNorthernLights"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppGradientSunrise"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppGradientSunset"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppGradientTwilight"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppMinimal"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppMomo"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppPixelated"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppPride"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppRetro2004"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppSolidBlue"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppSolidDark"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppSolidGreen"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppSolidLight"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppSolidPurple"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppSolidPurpleDark"),
        ("ic_firefox", "org.mozilla.firefox/org.mozilla.firefox.AppSolidRed"),
        ("ic_brave", "com.brave.browser/com.google.android.apps.chrome.Main"),
        ("ic_edge", "com.microsoft.emmx/com.microsoft.ruby.Main"),
        ("ic_edge", "com.microsoft.emmx/com.microsoft.ruby.Main1"),
        ("ic_edge", "com.microsoft.emmx/com.microsoft.ruby.Main2"),
        ("ic_edge", "com.microsoft.emmx/com.microsoft.ruby.Main3"),
        ("ic_edge", "com.microsoft.emmx/com.microsoft.ruby.Main4"),
        ("ic_edge", "com.microsoft.emmx/com.microsoft.ruby.Main5"),
        ("ic_edge", "com.microsoft.emmx/com.microsoft.ruby.Main6"),
        ("ic_edge", "com.microsoft.emmx/com.microsoft.ruby.Main7"),
        ("ic_edge", "com.microsoft.emmx/com.google.android.apps.chrome.Main"),
        ("ic_samsung_internet", "com.sec.android.app.sbrowser/com.sec.android.app.sbrowser.SBrowserMainActivity"),
        ("ic_samsung_internet", "com.sec.android.app.sbrowser/com.sec.android.app.sbrowser.SBrowserMainActivityManager"),
        ("ic_samsung_internet", "com.sec.android.app.sbrowser/com.sec.android.app.sbrowser.SBrowserLauncherActivity"),
        ("ic_opera", "com.opera.browser/com.opera.Opera"),
        ("ic_opera", "com.opera.browser/com.opera.Launcher1"),
        ("ic_opera", "com.opera.browser/com.opera.Launcher2"),
        ("ic_opera", "com.opera.browser/com.opera.Launcher3"),
        ("ic_opera", "com.opera.browser/com.opera.Launcher4"),
        ("ic_opera", "com.opera.browser/com.opera.Launcher5"),
        ("ic_opera", "com.opera.browser/com.opera.Launcher6"),
        ("ic_opera", "com.opera.browser/com.opera.Launcher7"),
        ("ic_opera", "com.opera.browser/com.opera.Launcher8"),
        ("ic_opera", "com.opera.browser/com.opera.Launcher9"),
        ("ic_opera", "com.opera.browser/com.opera.Launcher10"),
        ("ic_opera", "com.opera.browser/com.opera.Launcher11"),
        ("ic_duckduckgo", "com.duckduckgo.mobile.android/com.duckduckgo.app.launch.Launcher"),
        ("ic_duckduckgo", "com.duckduckgo.mobile.android/com.duckduckgo.app.browser.BrowserActivity"),
        ("ic_duckduckgo", "com.duckduckgo.mobile.android/com.duckduckgo.app.systemsearch.SystemSearchActivity"),
        ("ic_duckduckgo", "com.duckduckgo.mobile.android/com.duckduckgo.app.launch.LaunchBridgeActivity"),
        ("ic_ecosia", "com.ecosia.android/com.google.android.apps.chrome.Main"),
        ("ic_ecosia", "com.ecosia.android/com.ecosia.android.MainActivity"),
        ("ic_ecosia", "com.ecosia.android/com.ecosia.android.Main"),
        ("ic_ecosia", "com.ecosia.android/org.chromium.chrome.browser.ChromeTabbedActivity"),
        # Tor Browser (org.torproject.torbrowser): Privacy-focused web browser based on Mozilla Firefox.
        # Launcher components observed from maintained appfilters (Arcticons and snow):
        # org.torproject.torbrowser.App, plus alpha and nightly variants.
        ("ic_tor_browser", "org.torproject.torbrowser/org.torproject.torbrowser.App"),
        ("ic_tor_browser", "org.torproject.torbrowser_alpha/org.torproject.torbrowser_alpha.App"),
        ("ic_tor_browser", "org.torproject.torbrowser_alpha/org.torproject.torbrowser_alpha.AppSolidDark"),
        ("ic_tor_browser", "org.torproject.torbrowser_nightly/org.torproject.torbrowser_nightly.App"),
        # Vivaldi Browser (com.vivaldi.browser): Fast, privacy-focused browser with built-in ad blocker.
        # Launcher components observed from maintained appfilters (Arcticons and snow):
        # com.vivaldi.browser/com.google.android.apps.chrome.Main, icon aliases IconAlt0, IconAlt17,
        # IconAlt19, IconAlt20, plus Vivaldi Snapshot (com.vivaldi.browser.snapshot).
        ("ic_vivaldi", "com.vivaldi.browser/com.google.android.apps.chrome.Main"),
        ("ic_vivaldi", "com.vivaldi.browser/com.vivaldi.browser.IconAlt0"),
        ("ic_vivaldi", "com.vivaldi.browser/com.vivaldi.browser.IconAlt17"),
        ("ic_vivaldi", "com.vivaldi.browser/com.vivaldi.browser.IconAlt19"),
        ("ic_vivaldi", "com.vivaldi.browser/com.vivaldi.browser.IconAlt20"),
        ("ic_vivaldi", "com.vivaldi.browser.snapshot/com.google.android.apps.chrome.Main"),
        ("ic_vivaldi", "com.vivaldi.browser.snapshot/com.vivaldi.browser.snapshot.IconAlt0"),
    ],
    "System": [
        ("ic_settings", "com.android.settings/com.android.settings.Settings"),
        ("ic_settings", "com.android.settings/com.android.kc_settings.LauncherActivity"),
        ("ic_settings", "com.android.settings/com.android.kc_settings.common.LauncherActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.ApplicationSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.DisplaySettings"),
        ("ic_settings", "com.android.settings/com.android.settings.FaceUnlockSettingActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.FakeFingerSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.FireFlyMobile"),
        ("ic_settings", "com.android.settings/com.android.settings.GnSettingsTabActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.GridSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.HWSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.HotspotSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.KeypadActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.KstFaceLockActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.LavaOtaActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.LewaSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.MacSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.MainActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.MainEntry"),
        ("ic_settings", "com.android.settings/com.android.settings.MainSettingActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.MainSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.MainSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.MiniromTebEktipiti"),
        ("ic_settings", "com.android.settings/com.android.settings.MiuiPasswordGuardActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.MiuiSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.MlehoySettings"),
        ("ic_settings", "com.android.settings/com.android.settings.MySettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.OntimSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.OppoSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.OriginSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$AudioProfileSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$EdgeSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$FingerprintOperationActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$GLFingerPrintManagerActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$HotspotActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$HtcAboutPhoneHelpActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$SecuritySettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$SprdManageApplicationsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$SprdManageTasksActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$SprdTetherSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$SuperSnapSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$TetherSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$TetherSettingsActivity2"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$TetherSettingsActivityMPCS"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$TetherWifiSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$WifiApSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$WifiDisplaySettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$WifiP2pSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$WifiSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings$ZteTmoTetheringActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.SettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.SettingsEMUI"),
        ("ic_settings", "com.android.settings/com.android.settings.SettingsMain"),
        ("ic_settings", "com.android.settings/com.android.settings.SettingsMatricStyle"),
        ("ic_settings", "com.android.settings/com.android.settings.SettingsTab"),
        ("ic_settings", "com.android.settings/com.android.settings.SettingsTabActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.SettingsTabStyle"),
        ("ic_settings", "com.android.settings/com.android.settings.Settings_Root"),
        ("ic_settings", "com.android.settings/com.android.settings.SimCardManagement"),
        ("ic_settings", "com.android.settings/com.android.settings.SugarKeyStart"),
        ("ic_settings", "com.android.settings/com.android.settings.SystemActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.TabSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.TabbedSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.TetherSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.TetherSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.TetherSettingsLenovo"),
        ("ic_settings", "com.android.settings/com.android.settings.TetherSettingsShortCutLauncherSupport"),
        ("ic_settings", "com.android.settings/com.android.settings.TetherSettingsShortCutMPCS"),
        ("ic_settings", "com.android.settings/com.android.settings.TetherSettingsWifi"),
        ("ic_settings", "com.android.settings/com.android.settings.UsageManager"),
        ("ic_settings", "com.android.settings/com.android.settings.biometrics.fingerprint.FingerprintSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.bluetooth.BluetoothSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.dual.DualManagerAppActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.fakefinger.FakeFingerprintLauncher"),
        ("ic_settings", "com.android.settings/com.android.settings.fingerprint.FingerprintSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.fingerprint.YLFingerprintMainActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.fpmanager.FpSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.framework.activity.HtcSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.jrdTethering.JrdTetherSettings"),
        ("ic_settings", "com.android.settings/com.android.settings.mokee.helper.activities.MoKeeForum"),
        ("ic_settings", "com.android.settings/com.android.settings.mokee.helper.activities.TipsHelp"),
        ("ic_settings", "com.android.settings/com.android.settings.power.PowerManagementActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.powersave.MainActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.simplesettings.SimpleSettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.sudamod.LocationLookup"),
        ("ic_settings", "com.android.settings/com.android.settings.system.SystemUpdateActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.usagemanager.UsageManagerActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.wfd.WifiDisplayEnableActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.wfd.WifiDisplaySettingsActivity"),
        ("ic_settings", "com.android.settings/com.android.settings.wifi.hotspot.TetherWifiSettings"),
        ("ic_settings", "com.android.settings/com.magcomm.powersave.SurperPowerLauncher"),
        ("ic_settings", "com.android.settings/com.meizu.settings.ContainerActivity"),
        ("ic_settings", "com.android.settings/com.miui.securitycenter.Main"),
        ("ic_settings", "com.android.settings/com.oppo.settings.SettingsActivity"),
        ("ic_settings", "com.android.settings/com.transsion.faq.activity.MainActivity"),
        ("ic_settings", "com.android.settings/com_android_settings_applicationsettings"),
        ("ic_camera", "com.google.android.GoogleCamera/com.android.camera.CameraLauncher"),
        ("ic_camera", "com.google.android.GoogleCamera/com.android.camera.CameraActivity"),
        ("ic_camera", "com.google.android.GoogleCamera/com.android.camera.CameraAcvtivity"),
        ("ic_camera", "com.google.android.GoogleCamera/com.android.camera.SecureCameraActivity"),
        ("ic_camera", "com.google.android.GoogleCamera/com.android.camera.VideoCamera"),
        ("ic_samsung_camera", "com.sec.android.app.camera/com.sec.android.app.camera.Camera"),
        ("ic_samsung_camera", "com.sec.android.app.camera/com.sec.android.app.camera.DocumentScanner"),
        ("ic_samsung_calculator", "com.sec.android.app.popupcalculator/com.sec.android.app.popupcalculator.Calculator"),
        ("ic_samsung_calculator", "com.google.android.calculator/com.android.calculator2.Calculator"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.PeopleActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.BaiJiaXingActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.BbDialtactsMainFrameActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.CallDialtactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.CallLog"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.CallLogActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.CallLogLauncherActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.CallLogShortcut"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.ContactHostActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.ContactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.ContactsListActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.ContactsListActivityEx"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.ContactsListActivityLauncher"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.ContactsMainFromHomeActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialerActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsActivityAlias"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsCallListEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsCallLogActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsCallLogEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsCallsEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsContactsEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsContactsEntryActivityForDialpad"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsContactsEntryActivityForRecentCalls"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsDialerEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsPhoneEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsRecentCallEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsRecentCallsEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsRecentCallsListActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.DialtactsRecentEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.Dialtactscontacts_blueEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.LaunchCallLogActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.MmsConversationActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.PeopleActivityAlias"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.PhoneContactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.PhoneDialtactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.RecentCallLogLaunchActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.RecentCallsEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.RecentCallsLauncherActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.RecentCallsListActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.SmartDailerActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.SmartDialerActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.SmartDialerListActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.TransparentActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.TwelveKeyDialer"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activites.ContactFrontDoor"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activites.ContactSelectionActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activites.DialtactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activites.NonPhoneActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activites.PeopleActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.CallLogActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.ContactTabBrowserActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.ContactsFrontDoor"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.ContactsToDialerActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.DialerActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.DialtactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.FineOSPeopleActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.IphonePeopleActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.LenovoStyleActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.PCUDialtactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.PeopleActivityEx"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.PeopleActivityV2"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.PhoneFrontDoor"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.TwelveKeyDialer"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.activities.WtDialerActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.att.ATTContactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.dialer.DialerPhoneActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.ice.IcePeopleActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.mainlist.PeopleActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.contacts.tmo.LaunchCommunityActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.dcm.DCMActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.dialer.DialtactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.dialer.TwelveKeyDialer"),
        ("ic_contacts_system", "com.android.contacts/com.android.dialer.activities.DialtactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.dialer.app.DialtactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.android.mms.ui.ConversationList"),
        ("ic_contacts_system", "com.android.contacts/com.android.mms.ui.SearchActivity"),
        ("ic_contacts_system", "com.android.contacts/com.app.contacts.PhoneBookTopMenuActivity"),
        ("ic_contacts_system", "com.android.contacts/com.com.android.contacts.activities.TwelveKeyDialersec.android.app.contacts.PhoneBookTopMenuActivity"),
        ("ic_contacts_system", "com.android.contacts/com.duoqin.contacts.PeopleActivity"),
        ("ic_contacts_system", "com.android.contacts/com.freeme.contacts.FreemePeopleActivity"),
        ("ic_contacts_system", "com.android.contacts/com.gionee.contacts.activities.BaseActivity"),
        ("ic_contacts_system", "com.android.contacts/com.oneplus.contacts.activities.OPDialtactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.oneplus.contacts.activities.OPPeopleActivity"),
        ("ic_contacts_system", "com.android.contacts/com.oppo.contacts.OppoDialtactsActivity"),
        ("ic_contacts_system", "com.android.contacts/com.prc.activities.ToDialerActivity"),
        ("ic_contacts_system", "com.android.contacts/com.sec.android.app.contacts.ContactListActivity"),
        ("ic_contacts_system", "com.android.contacts/com.sec.android.app.contacts.ContactsEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.sec.android.app.contacts.DialerEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.sec.android.app.contacts.GroupMemberListActivity"),
        ("ic_contacts_system", "com.android.contacts/com.sec.android.app.contacts.PhoneBookSplitTopMenuActivity"),
        ("ic_contacts_system", "com.android.contacts/com.sec.android.app.contacts.PhoneBookTopMenuActivity"),
        ("ic_contacts_system", "com.android.contacts/com.sec.android.app.contacts.RecntcallEntryActivity"),
        ("ic_contacts_system", "com.android.contacts/com.sec.android.app.contacts.contacts_blueEntryActivity"),
        ("ic_contacts_system", "com.samsung.android.app.contacts/com.samsung.android.contacts.contactslist.PeopleActivity"),
        ("ic_joom", "com.joom/com.joom.ui.main.MainActivity"),
        ("ic_aliexpress", "com.alibaba.aliexpresshd/com.alibaba.aliexpresshd.home.ui.MainActivity"),
        ("ic_aliexpress", "com.alibaba.aliexpresshd/com.alibaba.aliexpresshd.SplashActivity"),
        ("ic_aliexpress", "com.alibaba.aliexpresshd/com.alibaba.aliexpresshd.module.home.MainActivity"),
        ("ic_aliexpress", "com.alibaba.aliexpresshd/com.alibaba.aliexpresshd.module.home.SplashActivity"),
        ("ic_aliexpress", "com.alibaba.aliexpresshd/com.aliexpress.app.FirstActivity"),
        ("ic_aliexpress", "com.alibaba.aliexpresshd/com.aliexpress.module.home.MainActivity"),
        ("ic_alibaba", "com.alibaba.intl.android.apps.poseidon/com.alibaba.intl.android.apps.poseidon.app.activity.ActivityMainMaterial"),
        ("ic_benefits", "de.corporatebenefits.app/de.corporatebenefits.app.MainActivity"),
        ("ic_benefits", "de.corporatebenefits.app/de.corporatebenefits.app.SetupActivity"),
        ("ic_benefits", "de.corporatebenefits.app/de.corporatebenefits.app.ui.MainActivity"),
        ("ic_benefits", "com.corporatebenefits.app/com.corporatebenefits.app.MainActivity"),
        ("ic_bzst_iban", "de.bzst.app/de.bzst.app.MainActivity"),
        ("ic_bzst_iban", "de.bzst.app/de.bzst.iban.MainActivity"),
        ("ic_bzst_iban", "de.bzst.app/com.damapp.MainActivity"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/com.deutschebahn.bahnbonus.ui.LauncherActivity"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/com.deutschebahn.bahnbonus.ui.login.LoginActivityDefault"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/com.deutschebahn.bahnbonus.ui.login.LoginActivityEaster"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/com.deutschebahn.bahnbonus.ui.login.LoginActivityInitial"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/com.deutschebahn.bahnbonus.ui.login.LoginActivityTwentyYearsBabo"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/com.deutschebahn.bahnbonus.ui.NavigationActivityDefault"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/com.deutschebahn.bahnbonus.ui.NavigationActivityEaster"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/com.deutschebahn.bahnbonus.ui.NavigationActivityInitial"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/com.deutschebahn.bahnbonus.ui.NavigationActivityTwentyYearsBabo"),
        ("ic_bahnbonus", "com.deutschebahn.bahnbonus/de.db.kubi.ui.LauncherActivity"),
        ("ic_db_navigator", "de.hafas.android.db/db.vendo.android.vendigator.view.main.MainActivity"),
        ("ic_db_navigator", "de.hafas.android.db/de.bahn.dbtickets.ui.DBNavLauncherActivity"),
        ("ic_db_navigator", "de.hafas.android.db/de.hafas.j2me.Hafas"),
        ("ic_db_navigator", "de.hafas.android.db/de.hafas.main.HafasApp"),
        ("ic_flixbus", "de.flixbus.app/de.flixbus.activity.MainActivity"),
        ("ic_flixbus", "de.flixbus.app/de.flixbus.app.Main"),
        ("ic_flixbus", "de.flixbus.app/de.meinfernbus.Main"),
        ("ic_gboard", "com.google.android.inputmethod.latin/com.android.inputmethod.latin.setup.SetupActivity"),
        ("ic_gboard", "com.google.android.inputmethod.latin/com.google.android.apps.inputmethod.libs.framework.core.LauncherActivity"),
        ("ic_gboard", "com.google.android.inputmethod.latin/com.google.android.libraries.inputmethod.launcher.LauncherActivity"),
        ("ic_geraet_finden", "com.google.android.apps.adm/com.google.android.apps.adm.MainActivity"),
        ("ic_geraet_finden", "com.google.android.apps.adm/com.google.android.apps.adm.LicenseActivity"),
        ("ic_geraet_finden", "com.google.android.apps.adm/com.google.android.apps.adm.activities.MainActivity"),
        ("ic_microg", "com.google.android.gms/org.microg.gms.ui.SettingsActivity"),
        ("ic_microg", "com.google.android.gms/com.google.android.gms.app.settings.GoogleSettingsActivity"),
        ("ic_microg", "com.google.android.gms/com.google.android.gms.bugreport.BugreportActivity"),
        ("ic_microg", "com.google.android.gms/com.google.android.gms.common.settings.GoogleSettingsActivity"),
        ("ic_microg", "com.google.android.gms/com.google.android.gms.mdm.RingMyPhoneActivity"),
        ("ic_microg", "com.google.android.gms/com.google.android.gms.org.microg.nlp.ui.SettingsLauncherActivity"),
        ("ic_microg", "com.google.android.gms/org.microg.gms.ui.SettingsActivityLauncher"),
        ("ic_microg", "com.google.android.gms/org.microg.nlp.ui.SettingsLauncherActivity"),
        ("ic_microg", "app.revanced.android.gms/org.microg.gms.ui.SettingsActivity"),
        ("ic_meinelster", "de.elster.elsterapp.release/de.elster.elsterapp.MainActivity"),
        ("ic_meinelster", "de.elster.elsterapp.release/de.elster.elsterapp.release.MainActivity"),
        ("ic_meinmagenta", "de.telekom.android.customercenter/com.telekom.oneapp.launcher.components.launcher.LauncherActivity"),
        ("ic_meinmagenta", "de.telekom.android.customercenter/de.telekom.android.customercenter.ui.activities.MainActivity"),
        ("ic_elstersecure", "de.elster.elstersecure.app/de.elster.elstersecure.app.MainActivity"),
        ("ic_elstersecure", "de.elster.elstersecure.app/com.secunet.protect4use.app.JniActivity"),
        ("ic_elstersecure", "de.elster.elstersecure.app/de.elster.elstersecure.MainActivity"),
        ("ic_ausweisapp", "com.governikus.ausweisapp2/com.governikus.ausweisapp2.MainActivity"),
        # BA-mobil: from the app's own icon request (#402, SM-S931B, Android 16); Arcticons
        # carries the same one and nothing else.
        ("ic_ba_mobil", "de.arbeitsagentur.bka/de.arbeitsagentur.bka.landing.LandingActivity"),
        # WarnWetter: MainActivity observed directly from the official APK's AndroidManifest.xml;
        # legacy aliases corroborated by Arcticons.
        ("ic_warnwetter", "de.dwd.warnapp/de.dwd.warnapp.base.MainActivity"),
        ("ic_warnwetter", "de.dwd.warnapp/com.min.n.MainActivity"),
        ("ic_warnwetter", "de.dwd.warnapp/de.dwd.warnapp.MainActivity"),
        # KATWARN: component observed directly from the official APK's AndroidManifest.xml;
        # corroborated by Arcticons.
        ("ic_katwarn", "de.combirisk.katwarn/de.combirisk.katwarn.MainActivity"),
        ("ic_nina", "de.materna.bbk.mobile.app/de.materna.bbk.mobile.app.MainActivity"),
        ("ic_nina", "de.materna.bbk.mobile.app/de.materna.bbk.mobile.app.ui.SplashScreenActivity"),
        ("ic_nina", "de.materna.bbk.mobile.app/de.materna.bbk.mobile.app.ui.MainActivity"),
        ("ic_recorder", "com.sec.android.app.voicenote/com.sec.android.app.voicenote.main.VNMainActivity"),
        ("ic_recorder", "com.oneplus.soundrecorder/com.oneplus.soundrecorder.SoundRecorder"),
        ("ic_uestra", "de.gvh.app/de.gvh.app.MainActivity"),
        ("ic_uestra", "de.hafas.android.gvh/de.hafas.android.gvh.Main"),
        ("ic_uestra", "de.hafas.android.gvh/de.hafas.android.gvh.MainActivity"),
        ("ic_uestra", "de.hafas.android.gvh/de.hafas.android.gvh.StartActivity"),
        ("ic_uestra", "de.hafas.android.gvh/de.hafas.android.gvh.SplashActivity"),
        ("ic_uestra", "de.hafas.android.gvh/de.hafas.main.HafasApp"),
        ("ic_samsung_my_files", "com.sec.android.app.myfiles/com.sec.android.app.myfiles.ui.MainActivity"),
        ("ic_samsung_gallery", "com.sec.android.gallery3d/com.samsung.android.gallery.app.activity.GalleryActivity"),
        ("ic_samsung_find", "com.samsung.android.app.find/com.samsung.android.app.find.MainActivity"),
        ("ic_samsung_reminder", "com.samsung.android.app.reminder/com.samsung.android.app.reminder.ui.LaunchMainActivity"),
        ("ic_smart_switch", "com.sec.android.easyMover/com.sec.android.easyMover.ui.launch.LauncherActivity"),
        ("ic_galaxy_store", "com.sec.android.app.samsungapps/com.sec.android.app.samsungapps.SamsungAppsMainActivity"),
    ],
    "Productivity": [
        ("ic_outlook", "com.microsoft.office.outlook/com.microsoft.office.outlook.MainActivity"),
        ("ic_outlook", "com.microsoft.office.outlook/com.microsoft.office.outlook.MainActivityEdu"),
        ("ic_outlook", "com.microsoft.office.outlook/com.microsoft.office.outlook.MainCalendarActivity"),
        ("ic_outlook", "com.microsoft.office.outlook/com.microsoft.office.outlook.WearActivity"),
        ("ic_outlook", "com.microsoft.office.outlook/com.microsoft.office.outlook.activities.HubActivity"),
        ("ic_outlook", "com.microsoft.office.outlook/com.microsoft.office.outlook.ui.miit.MiitLauncherActivity"),
        ("ic_teams", "com.microsoft.teams/com.microsoft.skype.teams.Launcher"),
        ("ic_zoom", "us.zoom.videomeetings/com.zipow.videobox.LauncherActivity"),
        ("ic_zoom", "us.zoom.videomeetings/com.google.android.archive.ReactivateActivity"),
        # Proton Meet: observed on a device (SM-S931B, Android 16) via query-activities and
        # the app's own icon request (#369).
        ("ic_proton_meet", "proton.android.meet/proton.android.meet.activity.MainActivity"),
        # Adobe Acrobat Reader: not installed here and no device was reachable, so the
        # component comes from published appfilters -- but it is the best-attested one in
        # this batch, carried identically by Arcticons, MaterialOS, snow and frost. It is
        # also the only one: no alternate-icon aliases and no legacy names. The Play
        # archived-app stub is left out. Confirm on a device when Acrobat is installed.
        ("ic_adobe_acrobat", "com.adobe.reader/com.adobe.reader.AdobeReader"),
        # Adobe Acrobat Sign: e-signature app, still under the EchoSign package. Component observed on the
        # device (SM-S931B, Android 17) by the icon request (#428): one launcher activity; Arcticons
        # carries the same component.
        ("ic_adobe_acrobat_sign", "com.adobe.echosign/com.adobe.echosign.ui.ASLauncherActivity"),
        # Adobe Scan. Component observed on the device (SM-S931B, Android 17) by the icon request (#436):
        # one launcher activity, also in Arcticons. Arcticons' other entry is a repackager's stub, not
        # an Adobe activity, so it is not mapped.
        ("ic_adobe_scan", "com.adobe.scan.android/com.adobe.scan.android.SplashActivity"),
        # Adobe Digital Editions: e-book reader. Component observed on the device (SM-S931B, Android 17)
        # by the icon request (#438): one launcher activity. Not in Arcticons yet, so the request is the
        # only source.
        ("ic_digital_editions", "com.adobe.digitaleditions/com.adobe.reader.ReaderMainActivity"),
        # Adobe Analytics dashboards. Component observed on the device (SM-S931B, Android 17) by the icon
        # request (#429): one launcher activity. Not in Arcticons yet, so the request is the only source.
        ("ic_adobe_analytics", "com.adobe.analyticsdashboards/com.adobe.analyticsdashboards.MainActivity"),
        # Adobe Connect: web conferencing. Component observed on the device (SM-S931B, Android 17) by the
        # icon request (#430): one launcher activity; Arcticons carries the same component.
        ("ic_adobe_connect", "com.adobe.connect.android.mobile/com.adobe.connect.android.mobile.view.homepage.SplashScreenActivity"),
        # Adobe MAX: conference app, on a third-party events platform. Component observed on the device
        # (SM-S931B, Android 17) by the icon request (#434): one launcher activity. Not in Arcticons
        # yet, so the request is the only source.
        ("ic_adobe_max", "com.adobe.adobemax/com.amego.mobile.MainActivity"),
        ("ic_powerpoint", "com.microsoft.office.powerpoint/com.microsoft.office.apphost.LaunchActivity"),
        ("ic_powerpoint", "com.microsoft.office.powerpoint/com.microsoft.office.powerpoint.PPTActivity"),
        ("ic_onenote", "com.microsoft.office.onenote/com.microsoft.office.onenote.ui.ONMSplashActivity"),
        ("ic_onenote", "com.microsoft.office.onenote/com.microsoft.office.onenote.ui.ONMLauncherActivity"),
        ("ic_onedrive", "com.microsoft.skydrive/com.microsoft.skydrive.MainActivity"),
        ("ic_onedrive", "com.microsoft.office.skydrive/com.microsoft.skydrive.MainActivity"),
        ("ic_excel", "com.microsoft.office.excel/com.microsoft.office.apphost.LaunchActivity"),
        ("ic_excel", "com.microsoft.office.excel/com.microsoft.office.excel.excelMainActivity"),
        ("ic_word", "com.microsoft.office.word/com.microsoft.office.apphost.LaunchActivity"),
        ("ic_word", "com.microsoft.office.word/com.microsoft.office.word.WordActivity"),
        ("ic_notion", "notion.id/notion.local.id.MainActivity"),
        ("ic_notion", "notion.id/notion.id.MainActivity"),
        ("ic_goodnotes", "com.goodnotes.android.app/com.goodnotes.android.app.LauncherActivity"),
        ("ic_goodnotes", "com.goodnotes.android.app/com.goodnotes.android.app.MainActivity"),
        # Todoist (com.todoist): To-do list, task manager and calendar app.
        # Main activity and custom theme aliases observed from maintained appfilters (Arcticons, snow):
        # com.todoist/com.todoist.activity.HomeActivity, HomeActivityDefault, HomeActivityTodoist, etc.
        ("ic_todoist", "com.todoist/com.todoist.activity.HomeActivity"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityDefault"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityTodoist"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityDark"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityBlack"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityNoir"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityNeutral"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityGraphite"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityMoonstone"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityBlueberry"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityClover"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityKale"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityRaspberry"),
        ("ic_todoist", "com.todoist/com.todoist.alias.HomeActivityTangerine"),
        ("ic_indeed", "com.indeed.android.jobsearch/com.indeed.android.jobsearch.LaunchActivity"),
        ("ic_indeed", "com.indeed.android.jobsearch/com.indeed.android.jobsearch.MainActivity"),
        ("ic_indeed", "com.indeed.android.jobsearch/com.indeed.android.jobsearch.launch.LaunchActivity"),
        # Tuta Mail: not installed here and no device was reachable, so the components come
        # from published appfilters; Arcticons and Lawnicons carry the same two and
        # Delta-Icons only the first. The package and BOTH activities still say "tutanota",
        # from before the app was renamed to Tuta -- not a typo, and de.tutao.tutanota.Tutanota
        # is the legacy launcher alias from that era. Not mapped: de.tutao.calendar (Tuta
        # Calendar), a separate app with its own icon. Confirm on a device the next time it
        # is installed.
        ("ic_tuta_mail", "de.tutao.tutanota/de.tutao.tutanota.MainActivity"),
        ("ic_tuta_mail", "de.tutao.tutanota/de.tutao.tutanota.Tutanota"),
        # Proton Mail: RoutingActivity observed on a device (SM-S931B, Android 16) via the app's
        # own icon request (#346), and in Arcticons. The rest are older launchers from
        # appfilters: MainActivity and both MailboxActivity paths from Arcticons,
        # activities.SplashActivity from Arcticons and CandyBar. Deliberately not mapped:
        # the RoutingWeather / RoutingNotes aliases, the app's disguise icons, which are meant
        # to look like something else. The earlier feature.account.LauncherActivity and
        # activities.mailbox.MailboxActivity rows appear in no appfilter and were guesses.
        ("ic_proton_mail", "ch.protonmail.android/ch.protonmail.android.RoutingActivity"),
        ("ic_proton_mail", "ch.protonmail.android/ch.protonmail.android.MainActivity"),
        ("ic_proton_mail", "ch.protonmail.android/ch.protonmail.android.mailbox.presentation.MailboxActivity"),
        ("ic_proton_mail", "ch.protonmail.android/ch.protonmail.android.mailbox.presentation.ui.MailboxActivity"),
        ("ic_proton_mail", "ch.protonmail.android/ch.protonmail.android.activities.SplashActivity"),
        # Proton Drive: observed on a device (SM-S931B, Android 16) via query-activities and
        # the app's own icon request (#364); Arcticons carries the same single component.
        ("ic_proton_drive", "me.proton.android.drive/me.proton.android.drive.ui.MainActivity"),
        # Proton Calendar: presentation.main.MainActivity observed on a device (SM-S931B,
        # Android 16, #363). presentation.MainActivity is the older launcher, from Arcticons.
        ("ic_proton_calendar", "me.proton.android.calendar/me.proton.android.calendar.presentation.main.MainActivity"),
        ("ic_proton_calendar", "me.proton.android.calendar/me.proton.android.calendar.presentation.MainActivity"),
        # Thunderbird (net.thunderbird.android): Mozilla's open-source email app, grown out of K-9 Mail.
        # Each component is observed from an official APK manifest, the only MAIN + LAUNCHER activity in
        # its build: app.common.MainActivity in 23.0 (current), com.fsck.k9.activity.MainActivity in 16.1,
        # com.fsck.k9.activity.MessageList in 10.0. All match Arcticons (issue #325). Not mapped: the beta
        # and K-9 Mail, separate packages. Confirm on a device the next time Thunderbird is installed.
        ("ic_thunderbird", "net.thunderbird.android/net.thunderbird.app.common.MainActivity"),
        ("ic_thunderbird", "net.thunderbird.android/com.fsck.k9.activity.MainActivity"),
        ("ic_thunderbird", "net.thunderbird.android/com.fsck.k9.activity.MessageList"),
        ("ic_xing", "com.xing.android/com.xing.android.armstrong.mainpage.implementation.presentation.ui.MainActivity"),
        ("ic_xing", "com.xing.android/com.xing.android.core.navigation.StartActivity"),
        ("ic_xing", "com.xing.android/com.xing.android.activities.StartActivity"),
        ("ic_xing", "com.xing.android/com.xing.android.core.navigation.MainActivity"),
        ("ic_web_de_mail", "de.web.mobile.android.mail/com.unitedinternet.portal.ui.HomeActivity"),
        ("ic_web_de_mail", "de.web.mobile.android.mail/com.unitedinternet.portal.ui.LoginActivity"),
        ("ic_web_de_mail", "de.web.mobile.android.mail/de.web.mobile.android.mail.MainActivity"),
        ("ic_web_de_mail", "de.web.mobile.android.mail/com.unitedinternet.portal.android.mail.MainActivity"),
        ("ic_gmx_mail", "de.gmx.mobile.android.mail/com.unitedinternet.portal.ui.HomeActivity"),
        ("ic_gmx_mail", "de.gmx.mobile.android.mail/com.unitedinternet.portal.ui.LoginActivity"),
        ("ic_gmx_mail", "de.gmx.mobile.android.mail/de.gmx.mobile.android.mail.MainActivity"),
        ("ic_gmx_mail", "de.gmx.mobile.android.mail/com.unitedinternet.portal.android.mail.MainActivity"),
        ("ic_stepstone", "com.stepstone.borowf01/com.stepstone.feature.splash.presentation.view.SCSplashActivityGlobalBrand"),
        ("ic_stepstone", "com.stepstone.borowf01/com.stepstone.feature.splash.presentation.view.SCSplashActivityCustomBrand"),
        ("ic_stepstone", "com.stepstone.borowf01/com.stepstone.feature.splash.presentation.view.splash.SCSplashActivity"),
        ("ic_stepstone", "com.stepstone.borowf01/com.stepstone.feature.splash.presentation.view.SCSplashActivity"),
        ("ic_stepstone", "com.stepstone.borowf01/com.stepstone.base.presentation.splash.view.SCSplashActivity"),
        # Nextcloud: not installed here and no device was reachable, so the components come
        # from published appfilters; Arcticons, Lawnicons and Delta-Icons all carry the same
        # two and no others. Neither activity package is a typo:
        # com.owncloud.android.ui.activity.FileDisplayActivity because Nextcloud is an
        # ownCloud fork, and com.nmc.android.ui.LauncherActivity from the code it shares with
        # Telekom's MagentaCLOUD white-label. Not mapped: com.nextcloud.android.beta
        # (Nextcloud dev), and the third-party ecosystem apps -- Deck, Cookbook, News,
        # Passwords and the rest -- which are separate apps by other authors with their own
        # icons. Confirm on a device the next time it is installed.
        ("ic_nextcloud", "com.nextcloud.client/com.owncloud.android.ui.activity.FileDisplayActivity"),
        ("ic_nextcloud", "com.nextcloud.client/com.nmc.android.ui.LauncherActivity"),
        ("ic_dropbox", "com.dropbox.android/com.dropbox.android.activity.DbxMainActivity"),
        ("ic_dropbox", "com.dropbox.android/com.dropbox.android.activity.DropboxBrowser"),
        # Amazon A to Z (#417). Component observed on the device (SM-S931B, 2026-10-03) with
        # query-activities: one launcher activity.
        ("ic_amazon_a_to_z", "com.amazon.atozm/com.amazon.atozm.MainActivity"),
    ],
    "Finance": [
        ("ic_scalable_capital", "capital.scalable.droid/capital.scalable.droid.redesign.screens.cockpit.CockpitActivity"),
        ("ic_scalable_capital", "capital.scalable.droid/capital.scalable.droid.cockpit.overlay.cockpit.screen.CockpitActivity"),
        ("ic_scalable_capital", "capital.scalable.droid/capital.scalable.droid.overlay.cockpit.screen.CockpitActivity"),
        ("ic_scalable_capital", "capital.scalable.droid/capital.scalable.droid.cockpit.overlay.cockpit.gatekeeper.GatekeeperActivity"),
        ("ic_deutsche_bank", "com.db.pbc.mibanking.db/com.db.pbc.mibanking.db.MainActivity"),
        ("ic_deutsche_bank", "com.db.pbc.mibanking.db/com.db.pbc.miba.MainActivity"),
        ("ic_deutsche_bank", "com.db.pbc.mibanking.db/com.db.pbc.mibanking.db.ui.MainActivity"),
        ("ic_deutsche_bank", "com.db.pbc.mibanking.db/com.db.pbc.mibanking.db.SplashActivity"),
        ("ic_commerzbank", "de.commerzbanking.mobil/de.commerzbanking.mobil.MainActivity"),
        ("ic_commerzbank", "de.commerzbanking.mobil/de.commerzbanking.mobil.ui.MainActivity"),
        ("ic_commerzbank", "de.commerzbanking.mobil/de.commerzbanking.mobil.SplashActivity"),
        ("ic_commerzbank", "de.commerzbanking.mobil/com.commerzbank.mobile.MainActivity"),
        ("ic_ing", "de.ingdiba.bankingapp/de.ingdiba.bankingapp.MainActivity"),
        ("ic_ing", "de.ingdiba.bankingapp/de.ingdiba.bankingapp.ui.MainActivity"),
        ("ic_ing", "de.ingdiba.bankingapp/com.ing.mobile.MainActivity"),
        ("ic_ing", "de.ingdiba.bankingapp/de.ingdiba.bankingapp.SplashActivity"),
        ("ic_dkb", "com.dkbcodefactory.banking/com.dkbcodefactory.banking.MainActivity"),
        ("ic_dkb", "com.dkbcodefactory.banking/com.dkbcodefactory.banking.ui.MainActivity"),
        ("ic_dkb", "com.dkbcodefactory.banking/com.dkbcodefactory.banking.SplashActivity"),
        ("ic_dkb", "com.dkbcodefactory.banking/de.dkb.banking.MainActivity"),
        ("ic_n26", "de.number26.android/de.number26.android.MainActivity"),
        ("ic_n26", "de.number26.android/de.number26.android.splash.SplashActivity"),
        ("ic_n26", "de.number26.android/com.n26.MainActivity"),
        ("ic_n26", "de.number26.android/de.number26.android.ui.MainActivity"),
        ("ic_vr_banking", "de.fiducia.smartphone.android.banking.vr/de.fiducia.smartphone.android.banking.vr.MainActivity"),
        ("ic_vr_banking", "de.fiducia.smartphone.android.banking.vr/de.fiducia.smartphone.android.banking.vr.ui.MainActivity"),
        ("ic_vr_banking", "de.fiducia.smartphone.android.banking.vr/de.fiducia.smartphone.android.banking.vr.SplashActivity"),
        ("ic_vr_banking", "de.fiducia.smartphone.android.banking.vr/de.fiduciagad.banking.vr.MainActivity"),
        # VR Banking moved package (#393): de.fiducia.smartphone.android.banking.vr is gone from
        # Play (404) and the live app is de.fiduciagad.banking.vr, which the rows above never
        # reached. These three are from Arcticons' appfilter -- the app is not installed here,
        # so not confirmed on a device: the new package's activity and hashed launcher alias,
        # and the old package's hashed alias.
        ("ic_vr_banking", "de.fiduciagad.banking.vr/de.fiduciagad.banking.screens.navigation.NavigationActivity"),
        ("ic_vr_banking", "de.fiduciagad.banking.vr/de.fiduciagad.banking.vr.launcher_29fc222b0bc82b2baf49d2304c981d830ece84f640dcf1d647e5706aeb35b2b3"),
        ("ic_vr_banking", "de.fiducia.smartphone.android.banking.vr/de.fiducia.smartphone.android.banking.vr.launcher_c99b8623bf88d047ce6c7714002e8da0bfba680414df6903ecfa544d74367ec5"),
        ("ic_comdirect", "de.comdirect.app/de.comdirect.app.MainActivity"),
        ("ic_comdirect", "de.comdirect.app/de.comdirect.app.ui.MainActivity"),
        ("ic_comdirect", "de.comdirect.app/de.comdirect.app.SplashActivity"),
        ("ic_comdirect", "de.comdirect.app/de.comdirect.mobile.MainActivity"),
        ("ic_consorsbank", "de.consorsbank/de.consorsbank.MainActivity"),
        ("ic_consorsbank", "de.consorsbank/de.consorsbank.ui.MainActivity"),
        ("ic_consorsbank", "de.consorsbank/de.consorsbank.SplashActivity"),
        ("ic_consorsbank", "com.consorsbank.mobile/com.consorsbank.mobile.MainActivity"),
        ("ic_wiso_steuer", "de.buhl.steuerphone/de.buhl.steuer.MainActivity"),
        ("ic_wiso_steuer", "de.buhl.steuerphone/de.buhl.steuer.ui.MainActivity"),
        ("ic_wiso_steuer", "de.buhl.steuerphone/de.buhl.steuer.SplashActivity"),
        ("ic_wiso_steuer", "de.buhl.steuerphone/de.buhl.wiso.steuer.MainActivity"),
        ("ic_wiso_steuer_scan", "de.buhl.steuerscan/de.buhl.steuerscan.MainActivity"),
        ("ic_wiso_steuer_scan", "de.buhl.steuerscan/de.buhl.steuerscan.ui.MainActivity"),
        ("ic_wiso_steuer_scan", "de.buhl.steuerscan/de.buhl.steuerscan.SplashActivity"),
        ("ic_wiso_steuer_scan", "de.buhl.steuerscan/de.buhl.wiso.steuerscan.MainActivity"),
        ("ic_wiso_gehalt", "de.buhl.wisogehalt/de.buhl.wisogehalt.MainActivity"),
        ("ic_wiso_gehalt", "de.buhl.wisogehalt/de.buhl.wisogehalt.ui.MainActivity"),
        ("ic_wiso_gehalt", "de.buhl.wisogehalt/de.buhl.wisogehalt.SplashActivity"),
        ("ic_wiso_gehalt", "de.buhl.wisogehalt/de.buhl.wiso.gehalt.MainActivity"),
        ("ic_wiso_meinbuero_dokumente", "com.BuhlData.MeinBueroScan/com.BuhlData.MeinBueroScan.MainActivity"),
        ("ic_wiso_meinbuero_dokumente", "com.BuhlData.MeinBueroScan/com.BuhlData.MeinBueroScan.ui.MainActivity"),
        ("ic_wiso_meinbuero_dokumente", "com.BuhlData.MeinBueroScan/com.BuhlData.MeinBueroScan.SplashActivity"),
        ("ic_wiso_meinbuero_dokumente", "com.BuhlData.MeinBueroScan/com.buhldata.meinbueroscan.MainActivity"),
        ("ic_wiso_meinbuero", "com.BuhlData.MeinBuero2/com.BuhlData.MeinBuero2.MainActivity"),
        ("ic_wiso_meinbuero", "com.BuhlData.MeinBuero2/com.BuhlData.MeinBuero2.ui.MainActivity"),
        ("ic_wiso_meinbuero", "com.BuhlData.MeinBuero2/com.BuhlData.MeinBuero2.SplashActivity"),
        ("ic_wiso_meinbuero", "com.BuhlData.MeinBuero2/com.buhldata.meinbuero.MainActivity"),
        ("ic_taxfix", "de.taxfix/de.taxfix.MainActivity"),
        ("ic_taxfix", "de.taxfix/de.taxfix.ui.MainActivity"),
        ("ic_taxfix", "de.taxfix/de.taxfix.SplashActivity"),
        ("ic_taxfix", "de.taxfix/com.taxfix.MainActivity"),
        ("ic_targobank", "com.targo_prod.bad/com.e_i.bad.controls.activities.StartActivity"),
        ("ic_bitpanda", "com.bitpanda.bitpanda/com.bitpanda.bitpanda.MainActivity"),
        ("ic_bitpanda", "com.bitpanda.bitpanda/com.bitpanda.MainActivity"),
        ("ic_bitpanda", "com.bitpanda.bitpanda/com.bitpanda.bitpanda.SplashActivity"),
        ("ic_bitpanda", "io.bitpanda.app/io.bitpanda.app.MainActivity"),
        ("ic_finanztip", "de.finanztip.mobileapp/de.finanztip.mobileapp.MainActivity"),
        ("ic_wero", "eu.epicompany.wero.wallet/eu.epicompany.wero.wallet.MainActivity"),
        # Revolut: not installed here and no device was reachable, so the component comes
        # from published appfilters; Arcticons, snow and frost all carry exactly this one
        # and nothing else -- no alternate-icon aliases, no legacy names. Not mapped:
        # com.revolut.business and com.revolut.junior, separate apps with their own icons.
        # The Play archived-app stub is left out (Arcticons maps a com.revolut.junior stub
        # to its parent drawable, which looks like an error there; different package
        # either way). Confirm on a device the next time Revolut is installed.
        ("ic_revolut", "com.revolut.revolut/com.revolut.ui.login.pin.LoginActivity"),
        # Verivox: not installed here, no device was reachable, and -- unlike every other
        # entry above -- NO published appfilter carries it. Arcticons, Lawnicons,
        # Delta-Icons, CandyBar, MaterialOS, snow and frost were all fetched and grepped and
        # none has a Verivox entry, so neither the two-pack cross-check nor the appfilter
        # fallback could be met. This component comes from a public Appium test config
        # (clarabez/appium, receitas/python/verivox/conftest.py), where it is the
        # `appActivity` used to launch the app on a real device -- observed rather than
        # guessed, but a single old source, so a launcher activity added since is very
        # likely missing. The package still says "contractmanager" from the app's origin as
        # a contract manager, before it became the general comparison portal it is now.
        # Treat this mapping as provisional and confirm on a device the next time Verivox
        # is installed.
        ("ic_verivox", "de.verivox.contractmanager/de.verivox.contractmanager.MainActivity"),
        # VR SecureGo plus: not installed here and no device was reachable, so the component
        # comes from published appfilters; Arcticons and Lawnicons carry exactly this one and
        # nothing else for the package, the latter naming it "VR SecureGo plus". The activity
        # class has NO "vr" in it -- every SecureGo white-label shares
        # de.fiduciagad.securego.MainActivity (de.fiduciagad.securego.wl, de.bbbank.securego,
        # de.sparda.securego, de.renaultbankdirekt.securego) -- so the package qualifier is
        # what makes this mapping specific; do not shorten it. Not mapped: those white-labels,
        # separate apps under their own banks' branding, and
        # de.fiducia.smartphone.android.securego.vr, the retired predecessor "VR SecureGo".
        # Note this is a THIRD fiducia package alongside the ic_vr_banking rows above.
        # Confirm on a device the next time it is installed.
        ("ic_vr_securego_plus", "de.fiduciagad.securego.vr/de.fiduciagad.securego.MainActivity"),
        # HVB Mobile Banking: not installed here and no device was reachable, so the
        # component comes from published appfilters; Arcticons and Lawnicons carry exactly
        # this one and nothing else, the latter naming it "HVB". The package still says
        # "apptan", from the app's origin as HVB's appTAN authorisation app before it became
        # the full banking app -- not a typo. Both packs point it at their generic UniCredit
        # drawable, which is right: the tile carries the UniCredit group mark rather than an
        # HVB-specific one. Not mapped: the group's other national apps (com.unicredit,
        # com.bankaustria.android.olb, the hr.asseco.android.jimba.mUCI.* family,
        # eu.unicredit.internet.buddybank) -- separate apps, and ic_hvb_mobile_banking would
        # fit them if they are ever wanted. Confirm on a device the next time it is
        # installed.
        ("ic_hvb_mobile_banking", "eu.unicreditgroup.hvbapptan/eu.unicreditgroup.hvbapptan.MainActivity"),
        # Postbank: not installed here and no device was reachable, so the component comes
        # from published appfilters; Arcticons, Lawnicons and Delta-Icons all carry exactly
        # this one and nothing else. The activity sits under com.db.dbmobile -- Deutsche
        # Bank's shared mobile shell, which Postbank runs on since the merger -- and
        # de.postbank.bestsign exposes the SAME class name, so the package qualifier is what
        # makes this mapping specific; do not shorten it. Not mapped: de.postbank.bestsign
        # (BestSign), de.postbank.finanzassistent (Finanzassistent) and com.postbank.wallet,
        # separate apps with their own icons, and the bg.postbank.* packages, which are the
        # unrelated Bulgarian Postbank. Confirm on a device the next time it is installed.
        ("ic_postbank", "de.postbank.banking/com.db.dbmobile.unity.feature.splash.SplashActivity"),
        # Finanzguru (de.dwins.financeguru): German personal-finance app for accounts and contracts.
        # MainActivity is observed from the official APK manifest (2.155.8): the only activity with MAIN +
        # LAUNCHER, no aliases. Arcticons' SplashActivity is absent from that build and left out, as is its
        # malformed package-only entry (issue #329). Confirm on a device.
        ("ic_finanzguru", "de.dwins.financeguru/de.dwins.financeguru.MainActivity"),
        # Kraken and Kraken Pro: both observed on a device (SM-S931B, Android 16) via
        # query-activities and the app's own icon requests (#366, #367). The two tiles carry
        # the same mark on different purples, so Kraken Pro gets the brand's Pro lockup.
        ("ic_kraken", "com.kraken.invest.app/com.kraken.invest.app.MainActivity"),
        ("ic_kraken_pro", "com.kraken.trade/com.kraken.trade.MainActivity"),
        # Proton Wallet: observed on a device (SM-S931B, Android 16) via query-activities and
        # the app's own icon request (#370).
        ("ic_proton_wallet", "me.proton.wallet.android/me.proton.wallet.android.activity.MainActivity"),
    ],
    "Shopping": [
        ("ic_momox", "de.momox/de.momox.inbound.ui.MainActivity"),
        ("ic_momox", "de.momox/de.momox.ui.component.splash.SplashActivity"),
        ("ic_medimops", "de.momox.medimops/de.medimops.ui.main.MainActivity"),
        ("ic_amazon", "com.amazon.mShop.android.shopping/com.amazon.mShop.home.HomeActivity"),
        # Amazon Business (#416). Component observed on the device (SM-S931B, 2026-10-03) with
        # query-activities: one launcher activity, the same class name as the shopping app's.
        ("ic_amazon_business", "com.amazon.mShop.android.business.shopping/com.amazon.mShop.home.HomeActivity"),
        ("ic_paypal", "com.paypal.android.p2pmobile/com.paypal.android.p2pmobile.startup.activities.StartupActivity"),
        ("ic_paypal", "com.paypal.android.p2pmobile/com.paypal.android.p2pmobile.activity.GridLauncherActivity"),
        ("ic_paypal", "com.paypal.android.p2pmobile/com.paypal.android.p2pmobile.activity.HubActivity"),
        ("ic_paypal", "com.paypal.android.p2pmobile/com.paypal.android.p2pmobile.activity.IntroActivity"),
        ("ic_paypal", "com.paypal.android.p2pmobile/com.paypal.android.p2pmobile.p2p"),
        ("ic_paypal", "com.paypal.android.p2pmobile/com.paypal.oslo.app.MainActivity"),
        # Freecash: from the app's own icon request (#396, SM-S931B, Android 16). Arcticons
        # does not carry the app, so a second launcher activity could be missing.
        ("ic_freecash", "com.freecash.app2/com.freecash.MainActivity"),
        ("ic_klarna", "com.myklarnamobile/com.klarna.MainActivity"),
        ("ic_klarna", "com.myklarnamobile/com.klarna.LaunchActivity"),
        ("ic_klarna", "com.myklarnamobile/com.klarna.SplashActivity"),
        ("ic_klarna", "com.myklarnamobile/com.myklarnamobile.MainActivity"),
        ("ic_ebay", "com.ebay.mobile/com.ebay.mobile.activities.MainActivity"),
        ("ic_ebay", "com.ebay.mobile/com.ebay.mobile.activities.eBay"),
        ("ic_ebay", "com.ebay.mobile/com.ebay.mobile.activities.eBay$"),
        ("ic_ebay", "com.ebay.mobile/com.ebay.mobile.home.impl.main.MainActivity"),
        ("ic_expert", "de.expert.brntgs.app.twa/com.google.androidbrowserhelper.trusted.LauncherActivity"),
        ("ic_expert", "de.expert.brntgs.app.twa/de.expert.brntgs.app.twa.LauncherActivity"),
        ("ic_expert", "de.expert.brntgs.app.twa/de.expert.brntgs.app.twa.BasicLauncherActivity"),
        ("ic_idealo", "de.idealo.android/de.idealo.android.MainActivity"),
        ("ic_kaufland", "com.kaufland.Kaufland/com.kaufland.Kaufland.MainActivity"),
        ("ic_kaufland", "com.kaufland.Kaufland/com.kaufland.kaufland.SplashActivity_"),
        ("ic_kaufland", "com.kaufland.Kaufland/com.kaufland.kaufland.splash.SplashActivity"),
        ("ic_kaufland", "com.kaufland.Kaufland/com.kaufland.kaufland.MainActivity"),
        ("ic_kleinanzeigen", "com.ebay.kleinanzeigen/ebk.ui.splash.SplashActivity"),
        ("ic_kleinanzeigen", "com.ebay.kleinanzeigen/com.ebay.kleinanzeigen.SplashScreenActivity"),
        ("ic_kleinanzeigen", "com.ebay.kleinanzeigen/com.ebay.kleinanzeigen.ui.main.MainActivity"),
        ("ic_kleinanzeigen", "com.ebay.kleinanzeigen/ebk.SplashActivity"),
        ("ic_kleinanzeigen", "com.ebay.kleinanzeigen/ebk.home.HomeActivity"),
        ("ic_kleinanzeigen", "com.ebay.kleinanzeigen/ebk.ui.bottom_nav.BottomNavigationActivity"),
        ("ic_vinted", "fr.vinted/com.vinted.activities.MDActivity"),
        ("ic_vinted", "fr.vinted/com.vinted.feature.shell.MDActivity"),
        ("ic_lidl_plus", "com.lidl.eci.lidlplus/es.lidlplus.i18n.splash.presentation.view.SplashActivity"),
        ("ic_lidl_plus", "com.lidl.eci.lidlplus/es.lidlplus.i18n.StandardLauncher"),
        # ALDI Nord (de.aldiNord.android): Official app of the German discount supermarket chain.
        # applobby.AppLobbyActivity is observed from the official APK manifest (5.13.0): the only activity
        # with MAIN + LAUNCHER, no aliases. Arcticons' main.MainActivity (present, not a launcher) and
        # activities.MainActivity (absent) are left out (issue #332). Confirm on a device.
        ("ic_aldi_nord", "de.aldiNord.android/de.aldiNord.android.applobby.AppLobbyActivity"),
        # ALDI SÜD: observed on the device (SM-S931B, Android 17) by the icon request (#423): one launcher
        # activity, also in Arcticons. Arcticons' older splash.SplashActivity is not exposed now, so not
        # mapped. The request suggested ic_aldi_süd; resource names must be ASCII.
        ("ic_aldi_sued", "de.apptiv.business.android.aldi_de/com.aldi.ui.launch.LaunchScreenActivity"),
        # Tchibo (de.tchibo.app): App of the German coffee and consumer-goods retailer.
        # de.tchibo.beta.MainActivity -- the "beta" class name is real in the production app -- is observed
        # from the official APK manifest (10.29.0): the only activity with MAIN + LAUNCHER, no aliases;
        # matches Arcticons and TapTrap (issue #334). Confirm on a device.
        ("ic_tchibo", "de.tchibo.app/de.tchibo.beta.MainActivity"),
        # Fressnapf (com.fressnapf.mobileapp): App of the European pet-supplies retailer (Maxi Zoo abroad).
        # app.ui.main.MainActivity is observed from the official APK manifest (2026.9.0): the only activity
        # with MAIN + LAUNCHER, no aliases; matches Arcticons (filed as maxi_zoo) and TapTrap (issue #335).
        # One icon for both brands. Confirm on a device.
        ("ic_fressnapf", "com.fressnapf.mobileapp/com.fressnapf.app.ui.main.MainActivity"),
        ("ic_mediamarkt", "com.media.markt/com.media.markt.MainActivity"),
        ("ic_mediamarkt", "com.media.markt/com.mediamarkt.mms_oscapps_flutter.MainActivity"),
        ("ic_mydealz", "com.tippingcanoe.mydealz/com.pepper.presentation.dispatch.DispatchActivity"),
        ("ic_mydealz", "com.tippingcanoe.mydealz/com.pepper.apps.android.app.activity.MainActivity"),
        ("ic_mydealz", "com.tippingcanoe.mydealz/com.pepper.apps.android.presentation.MainActivityDarkIcon"),
        ("ic_mydealz", "com.tippingcanoe.mydealz/com.pepper.apps.android.presentation.MainActivityEventThemingBlackFridayIcon"),
        ("ic_mydealz", "com.tippingcanoe.mydealz/com.pepper.apps.android.presentation.MainActivityLightIcon"),
        ("ic_mydealz", "com.tippingcanoe.mydealz/com.pepper.apps.android.presentation.MainActivitySilverIcon"),
        ("ic_mydealz", "com.tippingcanoe.mydealz/com.pepper.apps.android.presentation.MainActivityV2"),
        ("ic_mydealz", "com.tippingcanoe.mydealz/com.tippingcanoe.launchpad.Launcher"),
        ("ic_mydealz", "com.tippingcanoe.mydealz/com.pepper.apps.android.presentation.MainActivity"),
        ("ic_mein_dm", "de.dm.meindm.android/de.dm.meindm.android.MainActivity"),
        ("ic_mein_dm", "de.dm.meindm.android/de.dm.meindm.android.NavigationActivity"),
        ("ic_mein_dm", "de.dm.meindm.android/de.dm.meindm.android.SplashActivity"),
        ("ic_mein_dm", "de.dm.meindm.android/de.dm.meindm.android.StartActivity"),
        ("ic_mein_dm", "de.dm.meindm.android/de.dm.meindm.android.welcome.StartActivity"),
        ("ic_penny", "de.penny.app/de.penny.app.MainActivity"),
        ("ic_penny", "de.penny.app/de.penny.app.main.view.MainActivity"),
        ("ic_penny", "de.penny.app/de.penny.app.ui.MainActivity"),
        ("ic_rewe", "de.rewe.app.mobile/de.rewe.app.app.view.MainActivity"),
        ("ic_rewe", "de.rewe.app.mobile/de.rewe.app.view.MainActivity"),
        ("ic_rossmann", "de.rossmann.app.android/de.rossmann.app.android.ui.splash.SplashScreen"),
        ("ic_rossmann", "de.rossmann.app.android/de.rossmann.app.android.splash.SplashScreen"),
        ("ic_action", "com.action.consumerapp/com.action.consumerapp.MainActivity"),
        ("ic_edeka", "de.edeka.genuss/edeka.digital.app.edeka2020.ui.SplashActivity"),
        ("ic_edeka", "de.edeka.genuss/de.edeka.app.mobile.MainActivity"),
        ("ic_edeka", "de.edeka.genuss/edeka.digital.app.edeka2020.ui.overview.Edeka2020MainActivity"),
        ("ic_netto_plus", "com.valuephone.vpnetto/de.netto.b2c.activity.FragmentActivity"),
        ("ic_netto_plus", "com.valuephone.vpnetto/de.netto.b2c.FragmentActivity"),
        # Netto plus: the current launcher activity, from the app's own icon request (#382,
        # SM-S931B, Android 16); Arcticons carries it too. The two above are older names.
        ("ic_netto_plus", "com.valuephone.vpnetto/de.netto.b2c.MainActivity"),
        ("ic_temu", "com.einnovation.temu/com.baogong.splash.activity.MainFrameActivity"),
        ("ic_otto", "de.cellular.ottohybrid/de.cellular.ottohybrid.MainActivity"),
        ("ic_otto", "de.cellular.ottohybrid/de.cellular.ottohybrid.ui.MainActivity"),
        ("ic_bauhaus", "info.bauhaus.bauhaus/info.bauhaus.bauhaus.MainActivity"),
        ("ic_bauhaus", "info.bauhaus.bauhaus/info.bauhaus.bauhaus.ui.MainActivity"),
        ("ic_deichmann", "com.deichmann.deichmannapp/com.deichmann.deichmannapp.MainActivity"),
        ("ic_hm", "com.hm.goe/com.hm.goe.startup.StartupActivity"),
        ("ic_hm", "com.hm.goe/com.hm.goe.app.HomeActivity"),
        ("ic_hm", "com.hm.goe/com.hm.goe.app.home.HomeActivity"),
        ("ic_hm", "com.hm.goe/com.hm.goe.MainDefaultAlias"),
        ("ic_decathlon", "com.decathlon.app/com.decathlon.app.splash.SplashActivity"),
        ("ic_decathlon", "com.decathlon.app/com.decathlon.app.splash.ActivitySplash"),
        ("ic_decathlon", "com.decathlon.app/com.decathlon.app.activities.main.ShoppingAppActivity"),
        ("ic_decathlon", "com.decathlon.app/com.decathlon.app.BLUE"),
        ("ic_sparkasse", "com.starfinanz.smob.android.sfinanzstatus/com.starfinanz.smob.android.sfinanzstatus.LauncherActivity"),
        ("ic_sparkasse", "com.starfinanz.smob.android.sfinanzstatus/com.starfinanz.smob.android.sfinanzstatus.SFinanzstatus"),
        ("ic_sparkasse", "com.starfinanz.smob.android.sfinanzstatus/com.starfinanz.smob.android.sfinanzstatus.launcher_d2e0d35b0d2e12e29c6ccf966a5435faae9646169ae568656ab4a71cdfe6399d"),
        ("ic_sparkasse", "com.starfinanz.smob.android.sfinanzstatus/com.starfinanz.smob.android.sfinanzstatus.launcher_fd05d76a69e57bac37b561311ae14d12a659ff4ae5076870418ef6d6c5888fb3"),
        # Mobiles Bezahlen: the hashed launcher alias from the app's own icon request (#405,
        # SM-S931B, Android 16); convego.ui.MainActivity from Arcticons -- not confirmed on a
        # device.
        ("ic_mobiles_bezahlen", "com.s_payment.mobiles_bezahlen/com.s_payment.mobiles_bezahlen.launcher_baa083a7a092f38e8deb2bc73613cf9c91197cf30cc045df4157288cc7937a73"),
        ("ic_mobiles_bezahlen", "com.s_payment.mobiles_bezahlen/com.gieseckedevrient.convego.ui.MainActivity"),
        # TicketPlus+: from the app's own icon request (#403, SM-S931B, Android 16). Arcticons
        # does not carry the app, so a second launcher activity could be missing.
        ("ic_ticketplus", "digital.cuisine.ticketplus/digital.cuisine.ticketplus.MainActivity"),
        ("ic_s_pushtan", "com.starfinanz.mobile.android.pushtan/com.starfinanz.mobile.android.spushtan.SPushTan"),
        ("ic_s_pushtan", "com.starfinanz.mobile.android.pushtan/com.starfinanz.mobile.android.pushtan.SPushTan"),
        ("ic_too_good_to_go", "com.app.tgtg/com.app.tgtg.activities.login.SplashActivity"),
        ("ic_too_good_to_go", "com.app.tgtg/com.app.tgtg.activities.ActivitySplash"),
        ("ic_too_good_to_go", "com.app.tgtg/com.app.tgtg.activities.SplashActivity"),
        ("ic_too_good_to_go", "com.app.tgtg/com.app.tgtg.feature.login.SplashActivity"),
        ("ic_too_good_to_go", "com.app.tgtg/com.app.tgtg.activities.main.MainActivity"),
        ("ic_bison", "de.bisonapp/de.bisonapp.MainActivity"),
        ("ic_bison", "de.bisonapp/de.bisonapp.ui.main.MainActivity"),
        ("ic_bison", "de.bisonapp/de.bisonapp.ui.MainActivity"),
        ("ic_trade_republic", "de.traderepublic.app/de.traderepublic.app.ui.splash.LaunchActivity"),
        ("ic_check24", "de.check24.check24/de.check24.check24.activities.Check24Activity"),
        ("ic_finanzfluss", "de.finanzfluss.copilot/de.finanzfluss.copilot.MainActivity"),
        ("ic_finanzfluss", "de.finanzfluss.copilot/de.finanzfluss.copilot.ui.MainActivity"),
        ("ic_immobilienscout24", "de.is24.android/de.is24.mobile.splash.SplashScreenActivity"),
        ("ic_immobilienscout24", "de.is24.android/de.is24.mobile.splash.LegacySplashscreenActivity"),
        ("ic_immobilienscout24", "de.is24.android/de.is24.mobile.android.ui.Splash"),
        # immowelt (de.immowelt.android.immobiliensuche): German property portal.
        # com.avivgroup.seeker.common.MainActivity is observed from the official APK manifest (11.51.0): the
        # only activity with MAIN + LAUNCHER, no aliases. Arcticons' iw.search.launch.LaunchActivity is
        # absent from that build and left out (issue #328). Confirm on a device.
        ("ic_immowelt", "de.immowelt.android.immobiliensuche/com.avivgroup.seeker.common.MainActivity"),
        ("ic_ikea", "com.ingka.ikea.app/com.ingka.ikea.app.SplashActivity"),
        ("ic_ikea", "com.ingka.ikea.app/com.ingka.ikea.app.splash.SplashActivity"),
        ("ic_ikea", "com.ingka.ikea.app/com.ingka.ikea.app.splash.FirstEntryActivity"),
        ("ic_saturn", "com.media.saturn/com.mediamarkt.mms_oscapps_flutter.MainActivity"),
        ("ic_saturn", "com.media.saturn/com.media.saturn.MainActivity"),
        ("ic_obi", "de.obi.app/de.obi.app.CustomerMainActivity"),
        ("ic_obi", "de.obi.app/de.obi.app.CustomerMainActivityLive"),
        ("ic_obi", "de.obi.app/de.obi.app.CustomerMainActivityLiveChristmas"),
        ("ic_obi", "de.obi.app/de.obi.app.shared.activity.SplashActivity"),
        ("ic_hornbach", "de.hornbach/com.hbapp.MainActivity"),
        ("ic_hornbach", "de.hornbach/de.hornbach.MainActivity"),
        ("ic_toom", "de.toom.app/de.toom.app.features.main.MainActivity"),
        ("ic_toom", "de.toom.app/de.toom.app.MainActivity"),
        ("ic_about_you", "de.aboutyou.mobile.app/de.aboutyou.mobile.app.MainActivity"),
        ("ic_payback", "de.payback.client.android/de.payback.client.android.activity.SplashActivity"),
        ("ic_payback", "de.payback.client.android/de.payback.client.android.MainActivity"),
        ("ic_payback", "de.payback.client.android/payback.client.android.MainActivity"),
        ("ic_payback", "de.payback.client.android/de.payback.core.ui.MainActivity"),
        # PAYBACK: the current launcher activity, from the app's own icon request (#381,
        # SM-S931B, Android 16); the only one Arcticons carries. The four above are older names.
        ("ic_payback", "de.payback.client.android/de.payback.app.ui.main.MainActivity"),
        # CouponBirds: from the app's own icon request (#389, SM-S931B, Android 16). No
        # published appfilter carries the app, so a second launcher activity could be missing.
        ("ic_couponbirds", "com.couponbirds.dealsandcoupons/com.couponbirds.dealsandcoupons.SplashActivity"),
        # Takko Friends: from the app's own icon request (#386, SM-S931B, Android 16) -- the
        # activity really is in com.takko.mobile.test. No published appfilter carries the app,
        # so a second launcher activity could be missing.
        ("ic_takko_friends", "com.point4more.ios.tak.user.prod/com.takko.mobile.test.MainActivity"),
        # ADLER: from the app's own icon request (#406, SM-S931B, Android 16) -- the activity
        # really is in ...adl.user.test. No published appfilter carries the app, so a second
        # launcher activity could be missing.
        ("ic_adler", "com.point4more.android.adl.user.prod/com.point4more.android.adl.user.test.MainActivity"),
        # Shop (Shopify): shopnativeandroid.MainActivity from the app's own icon request (#384,
        # SM-S931B, Android 16); arrive.MainActivity is the older name, from Arcticons -- not
        # confirmed on a device.
        ("ic_shop", "com.shopify.arrive/com.shopify.shopnativeandroid.MainActivity"),
        ("ic_shop", "com.shopify.arrive/com.shopify.arrive.MainActivity"),
        ("ic_mobile_de", "de.mobile.android.app/de.mobile.android.app.ui.activity.HomeActivity"),
        ("ic_mobile_de", "de.mobile.android.app/de.mobile.android.app.ui.activity.SplashActivity"),
        ("ic_mobile_de", "de.mobile.android.app/de.mobile.android.app.SplashActivity"),
        ("ic_mobile_de", "de.mobile.android.app/de.mobile.android.app.MainActivity"),
        ("ic_mueller", "de.mueller.mueller/de.mueller.mueller.MainActivity"),
        ("ic_mueller", "de.mueller.mueller/de.mueller.mueller.ui.MainActivity"),
        ("ic_mueller", "de.mueller.mueller/de.mueller.mueller.SplashActivity"),
        ("ic_mueller", "de.mueller.mueller/de.mueller.app.MainActivity"),
        ("ic_douglas", "com.douglas.main/com.douglas.main.MainActivity"),
        ("ic_douglas", "com.douglas.main/com.douglas.main.ui.MainActivity"),
        ("ic_douglas", "com.douglas.main/com.douglas.main.splash.SplashActivity"),
        ("ic_douglas", "com.douglas.main/de.douglas.app.MainActivity"),
        ("ic_zalando", "de.zalando.mobile/de.zalando.mobile.ui.start.StartActivity"),
        ("ic_zalando", "de.zalando.mobile/de.zalando.mobile.main.MainActivity"),
        ("ic_zalando", "de.zalando.mobile/de.zalando.mobile.ui.splash.SplashActivity"),
        ("ic_zalando", "de.zalando.mobile/de.zalando.mobile.MainActivity"),
        ("ic_kaufda", "com.bonial.kaufda/com.bonial.kaufda.SplashActivity"),
        ("ic_kaufda", "com.bonial.kaufda/com.bonial.kaufda.navigation.homev2.HomeActivity"),
        ("ic_kaufda", "com.bonial.kaufda/com.bonial.kaufda.MainActivity"),
        ("ic_kaufda", "com.bonial.kaufda/com.bonial.kaufda.ui.MainActivity"),
        # DeutschlandCard: not installed here and no device was reachable, so the component
        # comes from published appfilters. Single-sourced from Arcticons - the app is
        # German-only and CandyBar, snow, frost and MaterialOS carry no entry for it, so the
        # usual two-pack cross-check was not possible. No aliases or legacy names found.
        # Confirm on a device the next time DeutschlandCard is installed.
        ("ic_deutschlandcard", "de.deutschlandcard.app/de.deutschlandcard.app.ui.LaunchActivity"),
        # Shop Apotheke: not installed here and no device was reachable, so the components
        # come from published appfilters. These are per-locale splash aliases: the DE and IT
        # ones are corroborated by Arcticons and Lawnicons, the unsuffixed one is
        # Arcticons-only. All three are mapped because the country aliases are switched by
        # the install's locale and a launcher can report any of them. CandyBar, snow, frost,
        # MaterialOS, Whicons and Kaisericons have no entry. Note the operator now trades as
        # Redcare Pharmacy, which is why Arcticons files it under "shop_apotheke_redcare".
        # Confirm on a device the next time Shop Apotheke is installed.
        ("ic_shop_apotheke", "shop.shop_apotheke.com.shopapotheke/com.shopapotheke.activities.splash.AliasSplashActivityDE"),
        ("ic_shop_apotheke", "shop.shop_apotheke.com.shopapotheke/com.shopapotheke.activities.splash.AliasSplashActivityIT"),
        ("ic_shop_apotheke", "shop.shop_apotheke.com.shopapotheke/com.shopapotheke.activities.splash.AliasSplashActivity"),
        # Notino: not installed here and no device was reachable, so the components come from
        # published appfilters (Arcticons). Maps both LauncherActivity and CoreActivity.
        # Confirm on a device the next time Notino is installed.
        ("ic_notino", "com.pragonauts.notino/com.pragonauts.notino.feature.splash.presentation.LauncherActivity"),
        ("ic_notino", "com.pragonauts.notino/com.pragonauts.notino.feature.main.presentation.CoreActivity"),
        # marktguru (com.marktguru.mg2.de): Retail leaflets, brochures, deals & cashback app.
        # Launcher components observed directly from the official APK's AndroidManifest.xml:
        # LauncherAliasDefault and LauncherAliasAlternative point to MainActivity.
        ("ic_marktguru", "com.marktguru.mg2.de/com.marktguru.app.ui.LauncherAliasDefault"),
        ("ic_marktguru", "com.marktguru.mg2.de/com.marktguru.app.ui.LauncherAliasAlternative"),
        ("ic_marktguru", "com.marktguru.mg2.de/com.marktguru.app.ui.MainActivity"),
        # Bring! (ch.publisheria.bring): Grocery shopping list & recipe companion app.
        # Launcher component observed directly from the official APK's AndroidManifest.xml
        # (corroborated by Arcticons).
        ("ic_bring", "ch.publisheria.bring/ch.publisheria.bring.activities.BringMainActivity"),
        # rebuy (de.rebuy.android): Recommerce marketplace for used electronics and media.
        # Launcher components observed directly from official APK AndroidManifest.xml:
        # de.rebuy.android.app.activities.MainActivity (modern build) and legacy alias
        # rebuyapp.android.MainActivity.
        ("ic_rebuy", "de.rebuy.android/de.rebuy.android.app.activities.MainActivity"),
        ("ic_rebuy", "de.rebuy.android/rebuyapp.android.MainActivity"),
        # Aurora Store (org.shopage.demo): Boutique clothing store demo app featuring the
        # "Aurora Since 2019" wordmark lockup.
        # Launcher components observed directly from official APK AndroidManifest.xml:
        # com.shopage.app.MainActivity and fallback alias org.shopage.demo.MainActivity.
        ("ic_aurora_store", "org.shopage.demo/com.shopage.app.MainActivity"),
        ("ic_aurora_store", "org.shopage.demo/org.shopage.demo.MainActivity"),
        # flaconi (de.flaconi.shop): German beauty and fragrance online shop.
        # No icon pack carries flaconi (Arcticons, Delta-Icons, Lawnicons, snow all miss it) and no
        # device was reachable, so the component comes from a dump of the decompiled APK manifest in a
        # security-research dataset (beerphilipp/taptrap, results 2025-05-20): of the 15 activities it
        # lists, exactly one carries MAIN + LAUNCHER and there are no aliases. That is the manifest
        # itself, but from the 2024-12-18 build -- confirm on a device when the app is installed.
        ("ic_flaconi", "de.flaconi.shop/de.flaconi.shop.MainActivity"),
        # SHEIN (com.zzkko): Global fast-fashion online shop.
        # com.shein.welcome.WelcomeActivity is observed from the real APK manifest (beerphilipp/taptrap
        # dump, results 2025-05-20): of 254 activities it is the only one with MAIN + LAUNCHER, no
        # aliases. The other three are older names for the same welcome screen, attested by Arcticons,
        # Delta-Icons and Lawnicons -- the class migrated com.zzkko.bussiness.login.ui ->
        # com.zzkko.bussiness.welcome -> com.shein.user_service.welcome -> com.shein.welcome -- so all
        # four are mapped and older builds still resolve. Left out: the Play archived-app stub, on the
        # ic_sketchbook/ic_waze precedent. APK was the 2024-12-18 build; confirm on a device.
        ("ic_shein", "com.zzkko/com.shein.welcome.WelcomeActivity"),
        ("ic_shein", "com.zzkko/com.shein.user_service.welcome.WelcomeActivity"),
        ("ic_shein", "com.zzkko/com.zzkko.bussiness.welcome.WelcomeActivity"),
        ("ic_shein", "com.zzkko/com.zzkko.bussiness.login.ui.WelcomeActivity"),
        # Knuspr (de.knuspr.app): German grocery-delivery shop, the Rohlik group's German brand.
        # No icon pack carries Knuspr and no device was reachable, so the component comes from the
        # decompiled APK manifest in a security-research dataset (beerphilipp/taptrap, results
        # 2025-05-20): of 22 activities exactly one carries MAIN + LAUNCHER, no aliases. The class is
        # cz.rohlik.*, NOT de.knuspr.* -- Knuspr ships the Czech Rohlik group's app -- which is exactly
        # why components are never inferred from the package name. APK was the 2024-12-18 build;
        # confirm on a device. Not mapped: the sibling brands rohlik.cz, Gurkerl.at and Kifli.hu, which
        # are separate packages with their own logos.
        ("ic_knuspr", "de.knuspr.app/cz.rohlik.app.ui.RohlikActivity"),
        # Flink (com.pickery.app): German grocery-delivery shop.
        # LauncherSplashActivity is observed from the real APK manifest (beerphilipp/taptrap dump,
        # results 2025-05-20): of 99 activities it is the only one with MAIN + LAUNCHER, no aliases.
        # The plain SplashActivity is the older name, carried by Arcticons, and is mapped so older
        # builds still resolve. DeepLinkSplashActivity handles deep links and is not a launcher entry.
        # The classes are com.flink.consumer.*, not com.pickery.* -- Pickery is the company behind the
        # Flink brand. APK was the 2024-12-18 build; confirm on a device.
        ("ic_flink", "com.pickery.app/com.flink.consumer.feature.splash.LauncherSplashActivity"),
        ("ic_flink", "com.pickery.app/com.flink.consumer.feature.splash.SplashActivity"),
        # AutoScout24 (com.autoscout24): Online marketplace for buying and selling cars.
        # splash.ui.StartUpActivity is observed from the official APK manifest (26.36.9): of 60
        # activities it is the only one with MAIN + LAUNCHER, no aliases. Arcticons' splash.StartUpActivity
        # and splash.SplashScreenActivity are absent from that build and left out (issue #327). Confirm on
        # a device the next time AutoScout24 is installed.
        ("ic_autoscout24", "com.autoscout24/com.autoscout24.splash.ui.StartUpActivity"),
        # Thalia (eu.thalia.app): App from the German bookseller Thalia.
        # ui.MainActivity is observed from the official APK manifest (7.15.1): the only activity with
        # MAIN + LAUNCHER, no aliases. Arcticons' ui.appstart.BootActivity is absent from that build and
        # left out (issue #320). eu.thalia.consumer.app is a separate app with its own drawable, below.
        # Confirm on a device the next time Thalia is installed.
        ("ic_thalia", "eu.thalia.app/eu.thalia.app.ui.MainActivity"),
        # Thalia – Lesen & Hören (eu.thalia.consumer.app): Thalia's eBook and audiobook reading app.
        # com.musketeer.host.MainActivity is observed from the official APK manifest (2.1.1_android): the
        # only activity with MAIN + LAUNCHER, no aliases; matches Arcticons (issue #321). Confirm on a
        # device the next time the app is installed.
        ("ic_thalia_lesen_hoeren", "eu.thalia.consumer.app/com.musketeer.host.MainActivity"),
        # Osiander – Bücher & mehr (eu.thalia.osi): App from the German bookseller Osiander.
        # eu.thalia.app.ui.appstart.BootActivity is observed from the official APK manifest (7.14.0): the
        # only activity with MAIN + LAUNCHER, no aliases; no icon pack carries the app (issue #322). It is a
        # rebranded Thalia build, whose 7.15.1 moved LAUNCHER to ui.MainActivity -- not mapped here until
        # observed. Confirm on a device the next time Osiander is installed.
        ("ic_osiander", "eu.thalia.osi/eu.thalia.app.ui.appstart.BootActivity"),
        # Storytel (grit.storytel.app): Audiobook and e-book subscription app.
        # MainActivity is observed from the official phone APK manifest (26.35): the only activity with
        # MAIN + LAUNCHER, no aliases; matches Arcticons and smooty (issue #323). The Wear OS build's
        # ui.launch.LaunchActivity is the watch app and is not mapped. Confirm on a device.
        ("ic_storytel", "grit.storytel.app/grit.storytel.app.MainActivity"),
        # C&A: fashion retailer's shop app. Component observed on the device (SM-S931B, Android 17) by
        # the icon request (#419): one launcher activity; Arcticons carries the same component.
        ("ic_c_a", "com.canda.mobileapp/com.deloitte.canda.view.splash.SplashActivity"),
    ],
    "Tools": [
        ("ic_1password", "com.onepassword.android/com.onepassword.android.app.StartActivity"),
        ("ic_1password", "com.agilebits.onepassword/com.agilebits.onepassword.activity.LoginActivity"),
        ("ic_deepl", "com.deepl.mobiletranslator/com.deepl.mobiletranslator.MainActivity"),
        ("ic_deepl", "com.deepl.mobiletranslator/com.deepl.mobiletranslator.MiniTranslatorActivity"),
        ("ic_deepl", "com.deepl.mobiletranslator/com.deepl.mobiletranslator.ui.MainActivity"),
        ("ic_deepl", "com.deepl.mobiletranslator/com.deepl.mobiletranslator.SplashActivity"),
        ("ic_google_authenticator", "com.google.android.apps.authenticator2/com.google.android.apps.authenticator.AuthenticatorActivity"),
        ("ic_google_authenticator", "com.google.android.apps.authenticator2/com.google.android.apps.authenticator2.main.MainActivity"),
        # Aegis Authenticator (com.beemdevelopment.aegis): Free, secure, open-source 2FA authenticator.
        # Main activity observed directly from upstream AndroidManifest.xml and corroborated by Arcticons & snow.
        ("ic_aegis", "com.beemdevelopment.aegis/com.beemdevelopment.aegis.ui.MainActivity"),
        ("ic_aegis", "com.beemdevelopment.aegis/com.beemdevelopment.aegis.ui.AuthActivity"),
        ("ic_aegis", "com.beemdevelopment.aegis.debug/com.beemdevelopment.aegis.ui.MainActivity"),
        # KeePassDX Passkey-Tresor (com.kunzisoft.keepass.free): Open-source password & passkey manager.
        # Main activity observed directly from upstream AndroidManifest.xml and corroborated by Arcticons & snow.
        ("ic_keepassdx", "com.kunzisoft.keepass.free/com.kunzisoft.keepass.activities.FileDatabaseSelectActivity"),
        ("ic_keepassdx", "com.kunzisoft.keepass.pro/com.kunzisoft.keepass.activities.FileDatabaseSelectActivity"),
        ("ic_keepassdx", "com.kunzisoft.keepass.libre/com.kunzisoft.keepass.activities.FileDatabaseSelectActivity"),
        ("ic_keepassdx", "com.kunzisoft.keepass.libre/com.kunzisoft.keepass.fileselect.FileSelectActivity"),
        ("ic_keepassdx", "com.kunzisoft.keepass.libre/com.kunzisoft.keepass.fileselect.FilePickerStylishActivity"),
        ("ic_keepassdx", "com.kunzisoft.keepass.libre/com.kunzisoft.keepass.KeePass"),
        ("ic_keepassdx", "com.kunzisoft.keepass.libre/com.kunzisoft.keepass.password.PasswordActivity"),
        ("ic_github", "com.github.android/com.github.android.activities.MainActivity"),
        ("ic_github", "com.github.android/com.github.android.main.MainActivity"),
        ("ic_github", "com.github.android/com.github.android.activities.SplashScreenActivity"),
        ("ic_ledger", "com.ledger.live/com.ledger.live.MainActivity"),
        ("ic_nfc_tools", "com.wakdev.wdnfc/com.wakdev.nfctools.free.views.MainActivityFree"),
        ("ic_nfc_tools", "com.wakdev.wdnfc/com.wakdev.nfctools.free.MainActivityFree"),
        ("ic_post_dhl", "de.dhl.paket/de.its_berlin.dhlpaket.base.main.MainActivity"),
        ("ic_post_dhl", "de.dhl.paket/de.dhl.packet.MainActivity"),
        ("ic_post_dhl", "de.dhl.paket/de.dhl.packet.MigrationScreenActivity"),
        ("ic_post_dhl", "de.dhl.paket/de.its_berlin.dhlpaket.base.MainActivity"),
        ("ic_post_dhl", "de.dhl.paket/de.its_berlin.dhlpaket.ui.MainActivity"),
        # UPS (com.ups.mobile.android): Parcel shipping and tracking.
        # No taptrap manifest dump exists for this package (404), so unlike the other recent additions
        # the components come from published appfilters only. Arcticons, Delta-Icons and Lawnicons all
        # carry MainActivity and crc6466778ac8e5630834.SplashActivity; Arcticons and Lawnicons also
        # carry beta.MainActivity. The crc64... class is a Xamarin/MAUI build-generated name, stable
        # only while UPS keeps that managed type where it is -- re-observe it on a device first if the
        # icon ever stops applying. Confirm on a device when the app is installed.
        ("ic_ups", "com.ups.mobile.android/com.ups.mobile.android.MainActivity"),
        ("ic_ups", "com.ups.mobile.android/com.ups.mobile.android.beta.MainActivity"),
        ("ic_ups", "com.ups.mobile.android/crc6466778ac8e5630834.SplashActivity"),
        # GLS Pakete (com.gls.glsappde.consumer): German parcel shipping and tracking.
        # SINGLE-SOURCED and the least-corroborated entry here: no taptrap manifest dump (404), no
        # device, no Sourcegraph hit, and only Arcticons carries this package -- Delta-Icons and
        # Lawnicons do not. Both of its entries are mapped; they read as a rename pair, the
        # package-prefixed name being the older style. Re-observe on a device at the first chance.
        # Not mapped, all separate apps rather than variants: com.gls.glsone.hybridapp (GLS ONE
        # business app), com.glsitaly.glstracking (Italy), com.gls.loyalty.hu, com.gls.loyalty.ro.
        ("ic_gls", "com.gls.glsappde.consumer/de.gls.features.main.MainActivity"),
        ("ic_gls", "com.gls.glsappde.consumer/com.gls.glsappde.consumer.MainActivity"),
        # DPD (de.dpd.mobile): German parcel shipping and tracking.
        # No taptrap manifest dump (404), no device, no Sourcegraph hit, so this comes from appfilters.
        # Arcticons and Lawnicons both carry exactly this one component and nothing else. Arcticons
        # files it under the drawable "graphene_apps", which is a mislabel on their side -- the
        # component string is identical in both packs, so the sources do not actually disagree.
        # Confirm on a device when the app is installed.
        ("ic_dpd", "de.dpd.mobile/com.dpd.navigator.ui.splashscreen.SplashScreenActivity"),
        ("ic_roboform", "com.siber.roboform/com.siber.roboform.StarterActivity"),
        # FRITZ!App Smart Home (de.avm.android.smarthome): AVM's app for FRITZ! DECT sockets,
        # thermostats and templates. Arcticons and Lawnicons both carry exactly this one component
        # and nothing else; no device. Confirm on a device when the app is installed.
        ("ic_fritz_smart_home", "de.avm.android.smarthome/de.avm.android.smarthome.activities.StartActivity"),
        # FRITZ!App WLAN (de.avm.android.wlanapp): AVM's Wi-Fi companion -- signal strength,
        # channel and mesh diagnostics. Arcticons and Lawnicons both carry exactly this one
        # component and nothing else; no device. The activity is the location-permission gate
        # (a Wi-Fi scan needs location), which is what the app declares as its launcher.
        # Confirm on a device when the app is installed.
        ("ic_fritz_wlan", "de.avm.android.wlanapp/de.avm.android.wlanapp.permissions.LocationPermissionActivity"),
        # FRITZ!App Fon (de.avm.android.fritzapp): turns the phone into a DECT handset on the
        # FRITZ!Box. No device, so this comes from appfilters. Arcticons carries both names,
        # Lawnicons only StartActivity; they read as a rename pair with gui.FRITZApp the older,
        # so both are mapped. Not mapped: de.avm.android.fritzapptv (FRITZ!App TV), a separate
        # app with its own listing. Confirm on a device when the app is installed.
        ("ic_fritz_fon", "de.avm.android.fritzapp/de.avm.android.fritzapp.StartActivity"),
        ("ic_fritz_fon", "de.avm.android.fritzapp/de.avm.android.fritzapp.gui.FRITZApp"),
        # FRITZ!App TV (de.avm.android.fritzapptv): streams the FRITZ!Box's live TV to the phone.
        # No device, so this comes from appfilters: Arcticons and Lawnicons both carry exactly this
        # one component and nothing else. Confirm on a device when the app is installed.
        ("ic_fritz_tv", "de.avm.android.fritzapptv/de.avm.android.fritzapptv.main.MainActivity"),
        # MyFRITZ! (de.avm.android.myfritz2): AVM's app for reaching a FRITZ!Box from outside the home
        # network. No device, so this comes from appfilters: Arcticons and Lawnicons both carry exactly
        # this one component and nothing else. The activity sits in AVM's shared de.avm.android.one
        # package rather than under the app's own package, so it could not have been inferred. Delta-Icons
        # and CandyBar do not carry the package. Confirm on a device when the app is installed.
        ("ic_myfritz", "de.avm.android.myfritz2/de.avm.android.one.activities.StartActivity"),
        # Tapo: TP-Link's smart home app. Component observed on the device (SM-S931B, Android 17) by the
        # icon request (#425): one launcher activity; Arcticons carries the same component.
        ("ic_tapo", "com.tplink.iot/com.tplink.iot.view.welcome.StartupActivity"),
        # clever tanken (de.mobilesoftwareag.clevertanken): German fuel-price comparison app.
        # activities.SplashActivity is observed from the real APK manifest (beerphilipp/taptrap dump,
        # results 2025-05-20): of 41 activities it is the only one with MAIN + LAUNCHER, no aliases.
        # CleverTankenActivity is the older launcher name -- it still exists in that build but no longer
        # declares a launcher filter -- and Arcticons and Delta-Icons both carry it, so it is mapped for
        # older builds. APK was the 2024-12-18 build; confirm on a device.
        ("ic_clever_tanken", "de.mobilesoftwareag.clevertanken/de.mobilesoftwareag.clevertanken.activities.SplashActivity"),
        ("ic_clever_tanken", "de.mobilesoftwareag.clevertanken/de.mobilesoftwareag.clevertanken.CleverTankenActivity"),
        # Shell: the fuel retailer's app. Component observed on the device (SM-S931B, Android 17) by the
        # icon request (#424): one launcher activity; Arcticons carries the same component.
        ("ic_shell", "com.shell.sitibv.retail/com.mobgen.fireblade.presentation.splash.SplashActivity"),
        ("ic_spritpreise_deutschland", "tech.pertiller.spritpreise.de/tech.pertiller.spritpreise.MainActivity"),
        ("ic_spritpreise", "com.braffdev.fuelprice/com.braffdev.fuelprice.frontend.ui.splash.view.SplashActivity"),
        # Benzinpreis-Blitz: from the app's own icon request (#404, SM-S931B, Android 16);
        # Arcticons carries the same one and nothing else.
        ("ic_benzinpreis_blitz", "de.mwwebwork.benzinpreisblitz/de.mwwebwork.benzinpreisblitz.MainActivity"),
        # Volkswagen (com.volkswagen.weconnect): The carmaker's connected-vehicle app, formerly We Connect.
        # SingleActivity is observed from the official APK manifest (4.3.2): the only activity with MAIN +
        # LAUNCHER, no aliases; matches Arcticons (issue #326). Confirm on a device the next time the app
        # is installed.
        ("ic_volkswagen", "com.volkswagen.weconnect/com.volkswagen.weconnect.SingleActivity"),
        ("ic_sim_de", "de.sim.servicewelt/de.sim.servicewelt.MainActivity"),
        ("ic_sim_de", "de.sim.servicewelt/de.serviceworld.ui.MainActivity"),
        # Blitzer.de: the free app. Component observed on the device (SM-S931B, Android 17) by the icon
        # request (#422): one launcher activity; Arcticons carries the same component.
        ("ic_blitzer_de", "de.blitzer/de.blitzer.activity.SplashScreen"),
        ("ic_blitzer_de_pro", "de.blitzer.plus/de.blitzer.activity.SplashScreen"),
        ("ic_blitzer_de_pro", "de.blitzer.plus/com.eifrig.blitzerde.activity.splash.SplashActivity"),
        ("ic_blitzer_de_pro", "de.blitzer.plus/com.eifrig.blitzerde.activity.splash.SplashActivityAlias11"),
        ("ic_blitzer_de_pro", "de.blitzer.plus/com.eifrig.blitzerde.activity.splash.SplashActivityAlias2"),
        ("ic_blitzer_de_pro", "de.blitzer.plus/com.eifrig.blitzerde.activity.splash.SplashActivityAlias5"),
        ("ic_blitzer_de_pro", "de.blitzer.plus/net.graphmasters.blitzerde.activity.splash.SplashActivity"),
        ("ic_blitzer_de_pro", "de.blitzer.plus/de.blitzer.plus.activity.SplashScreen"),
        # TIER (com.tier.app): E-scooter and e-moped sharing.
        # com.tier.legacy.ui.splash.SplashActivity is observed from the real APK manifest
        # (beerphilipp/taptrap dump, results 2025-05-20): of 101 activities it is the only one with
        # MAIN + LAUNCHER, no aliases. Note it is the "legacy" package that is current -- the
        # newer-looking com.tier.mytier.ui.splash.SplashActivity also exists but declares no launcher
        # filter, so guessing by name would have picked the wrong one. The other two are older names
        # carried by Arcticons and Delta-Icons; app.LaunchActivity looks malformed but is an absolute
        # class in a top-level "app" package and is attested twice, so it is recorded as observed.
        # Left out: the Play archived-app stub, on the ic_sketchbook/ic_waze precedent.
        # APK was the 2024-12-18 build; confirm on a device.
        ("ic_tier", "com.tier.app/com.tier.legacy.ui.splash.SplashActivity"),
        ("ic_tier", "com.tier.app/com.tier.app.ui.splash.SplashActivity"),
        ("ic_tier", "com.tier.app/app.LaunchActivity"),
        # nextbike (de.nextbike): Bike-sharing.
        # Unusual case -- the APK manifest and the appfilters each hold one name the other does not, and
        # both are mapped. The taptrap dump (results 2025-05-20) shows MapActivity as the only one of 58
        # activities with MAIN + LAUNCHER, no aliases. All three packs carry that one AND
        # app.tier.MainActivity, which is absent from that 2024-12-18 build -- so it reads as the NEWER
        # name: TIER acquired nextbike and app.tier.* is TIER's shared codebase (compare ic_tier's
        # app.LaunchActivity in the same top-level "app" package, which this independently corroborates).
        # Appfilters ahead of the manifest here, the reverse of the usual. Confirm on a device.
        ("ic_nextbike", "de.nextbike/net.nextbike.v3.presentation.ui.main.view.MapActivity"),
        ("ic_nextbike", "de.nextbike/app.tier.MainActivity"),
        # BlaBlaCar (com.comuto): Long-distance carpooling and bus marketplace.
        # proxy.ProxyActivity is observed from the real APK manifest (beerphilipp/taptrap dump, results
        # 2025-05-20): of 274 activities it is the only one with MAIN + LAUNCHER, no aliases. All three
        # packs carry it plus two older names, SplashActivity and v3.activity.ProxyActivity, neither of
        # which survives in that build; both are mapped for older builds. Not mapped:
        # com.blablalines (BlaBlaCar Daily), a separate commuting app with its own listing.
        # APK was the 2024-12-18 build; confirm on a device.
        ("ic_blablacar", "com.comuto/com.comuto.proxy.ProxyActivity"),
        ("ic_blablacar", "com.comuto/com.comuto.v3.activity.ProxyActivity"),
        ("ic_blablacar", "com.comuto/com.comuto.SplashActivity"),
        ("ic_dott", "com.ridedott.rider/com.ridedott.rider.MainActivity"),
        ("ic_dott", "com.ridedott.rider/com.ridedott.rider.ui.MainActivity"),
        ("ic_bolt", "ee.mtakso.client/ee.mtakso.client.newbase.RideHailingMapActivity"),
        ("ic_bolt", "ee.mtakso.client/ee.mtakso.client.activity.SplashHomeActivity"),
        ("ic_uber", "com.ubercab/com.ubercab.presidio.app.core.root.RootActivity"),
        ("ic_uber", "com.ubercab/com.ubercab.UBUberActivity"),
        ("ic_uber", "com.ubercab/com.ubercab.activities.MapActivity"),
        ("ic_uber", "com.ubercab/com.ubercab.UberActivity"),
        # Freenow: RouterActivity observed directly from the official APK's AndroidManifest.xml;
        # StartupActivity is the legacy launcher component corroborated by Arcticons.
        ("ic_freenow", "taxi.android.client/com.mytaxi.passenger.startup.impl.ui.RouterActivity"),
        ("ic_freenow", "taxi.android.client/taxi.android.client.feature.startup.ui.StartupActivity"),
        ("ic_easypark", "net.easypark.android/net.easypark.android.mvp.splash.SplashActivity"),
        ("ic_amazon_alexa", "com.amazon.dee.app/com.amazon.dee.app.Launcher"),
        ("ic_amazon_alexa", "com.amazon.dee.app/com.amazon.dee.webapp.activity.AlexaWebAppActivity"),
        ("ic_amazon_alexa", "com.amazon.dee.app/com.amazon.dee.app.ui.main.MainActivity"),
        ("ic_meta_ai", "com.meta.ai/com.meta.ai.MainActivity"),
        ("ic_meta_ai", "com.facebook.stella/com.facebook.stella.MainActivity"),
        ("ic_meta_ai", "com.facebook.stella/com.facebook.stella.SplashActivity"),
        ("ic_meta_ai", "com.facebook.stella/com.facebook.stella.StartActivity"),
        ("ic_meta_ai", "com.facebook.stella/com.facebook.stella.LauncherActivity"),
        ("ic_meta_ai", "com.facebook.stella/com.facebook.stella.ui.MainActivity"),
        ("ic_meta_ai", "com.facebook.stella/com.facebook.stella.app.MainActivity"),
        ("ic_perplexity", "ai.perplexity.app.android/ai.perplexity.app.android.ui.main.MainActivity"),
        ("ic_perplexity", "ai.perplexity.app.android/ai.perplexity.app.android.SamsungAiKeyAlias"),
        ("ic_perplexity", "ai.perplexity.app.android/ai.perplexity.app.android.assistant.AssistantActivity"),
        ("ic_perplexity", "ai.perplexity.app.android/ai.perplexity.app.android.ui.common.TrampolineActivity"),
        ("ic_smartthings", "com.samsung.android.oneconnect/com.samsung.android.oneconnect.ui.SCMainActivity"),
        ("ic_smartthings", "com.samsung.android.oneconnect/com.samsung.android.oneconnect.ui.launcher.LauncherActivity"),
        # Roborock (com.roborock.smart): Companion app for Roborock robot vacuums and mops.
        # refactor.ui.splash.SplashActivity is observed from the official APK manifest (4.74.04): the only
        # activity with MAIN + LAUNCHER, no aliases. Arcticons' older activity.SplashActivity is absent from
        # that build and left out (issue #330). Confirm on a device.
        ("ic_roborock", "com.roborock.smart/com.roborock.smart.refactor.ui.splash.SplashActivity"),
        ("ic_samsung_creative_studio", "com.samsung.android.app.sketchbook/com.samsung.android.app.sketchbook.MainActivity"),
        ("ic_samsung_creative_studio", "com.samsung.android.app.sketchbook/com.samsung.android.app.sketchbook.ui.MainActivity"),
        ("ic_samsung_creative_studio", "com.samsung.android.app.sketchbook/com.samsung.android.app.sketchbook.application.DrawingActivity"),
        ("ic_samsung_smart_tutor", "com.rsupport.rs.activity.rsupport.aas2/com.rsupport.rs.activity.edit.IntroActivity"),
        ("ic_phone_clone", "com.oneplus.backuprestore/com.oplus.phoneclone.PhoneCloneMainActivity"),
        ("ic_proton_pass", "proton.android.pass/proton.android.pass.ui.MainActivity"),
        # Proton Authenticator: observed on a device (SM-S931B, Android 16, #362). The
        # .fdroid package is the F-Droid build of the same app, from Arcticons -- not
        # confirmed on a device.
        ("ic_proton_authenticator", "proton.android.authenticator/proton.android.authenticator.app.ui.MainActivity"),
        ("ic_proton_authenticator", "proton.android.authenticator.fdroid/proton.android.authenticator.app.ui.MainActivity"),
        # Authenticator (Microsoft): ui.LaunchActivity from the app's own icon request (#378,
        # SM-S931B, Android 16); ui.MainActivity from Arcticons -- not confirmed on a device.
        ("ic_authenticator", "com.azure.authenticator/com.azure.authenticator.ui.LaunchActivity"),
        ("ic_authenticator", "com.azure.authenticator/com.azure.authenticator.ui.MainActivity"),
        # Nect Wallet: dashboard.ui.MainActivity from the app's own icon request (#380,
        # SM-S931B, Android 16); app.MainActivity is the older name, from Arcticons -- not
        # confirmed on a device.
        ("ic_nect_wallet", "com.nect.app.prod/com.nect.dashboard.ui.MainActivity"),
        ("ic_nect_wallet", "com.nect.app.prod/com.nect.app.MainActivity"),
        # Postident: de.post.ident.MainActivity from the app's own icon request (#400,
        # SM-S931B, Android 16); ui.WelcomeActivity from Arcticons -- not confirmed on a device.
        ("ic_postident", "de.deutschepost.postident/de.post.ident.MainActivity"),
        ("ic_postident", "de.deutschepost.postident/de.post.ident.ui.WelcomeActivity"),
        # QR-Scanner (TeaCapps): ui.main.MainActivity from the app's own icon request (#391,
        # SM-S931B, Android 16); the other two from Arcticons -- not confirmed on a device.
        ("ic_qr_scanner", "com.teacapps.barcodescanner/net.qrbot.ui.main.MainActivity"),
        ("ic_qr_scanner", "com.teacapps.barcodescanner/net.qrbot.ui.scan.ScanActivity"),
        ("ic_qr_scanner", "com.teacapps.barcodescanner/com.google.android.archive.ReactivateActivity"),
        # QR & Barcode Scanner (Gamma Play): BarcodeCaptureActivity from the app's own icon
        # request (#407, SM-S931B, Android 16); SplashActivity from Arcticons -- not confirmed
        # on a device.
        ("ic_qr_barcode_scanner", "com.gamma.scan/com.gamma.barcodeapp.ui.BarcodeCaptureActivity"),
        ("ic_qr_barcode_scanner", "com.gamma.scan/com.gamma.scan.SplashActivity"),
        # congstar: not installed here and no device was reachable, so the component comes
        # from published appfilters; Arcticons, Lawnicons and Delta-Icons all carry exactly
        # this one and nothing else. The activity is de.congstar.meincongstar.ui.login
        # .LoginActivity, and congstar's white-labels run the SAME class from their own
        # packages -- de.congstar.ja (ja! mobil) and de.congstar.penny (Penny Mobil) both
        # appear in the packs with it -- so the package qualifier is what makes this mapping
        # specific; do not shorten it. Not mapped: those two, and de.congstar.fraenk
        # (fraenk), which is a separate brand with its own icon. Confirm on a device the next
        # time it is installed.
        ("ic_congstar", "de.congstar.meincongstar/de.congstar.meincongstar.ui.login.LoginActivity"),
        ("ic_mein_o2", "canvasm.myo2/canvasm.myo2.SplashActivity"),
        ("ic_mein_o2", "canvasm.myo2/com.tuenti.messenger.ui.activity.MainActivity"),
        ("ic_aldi_talk", "de.eplus.mappecc.client.android.alditalk/de.eplus.mappecc.client.android.feature.splashscreen.SplashActivity"),
        ("ic_aldi_talk", "de.eplus.mappecc.client.android.alditalk/de.eplus.mappecc.client.android.SplashActivity"),
        ("ic_aldi_talk", "de.eplus.mappecc.client.android.alditalk/de.eplus.mappecc.client.android.ui.MainMenuActivity"),
        ("ic_mein_vodafone", "com.appseleration.android.selfcare/com.appseleration.android.selfcare.ui.base.VodafoneSplashActivity"),
        ("ic_mein_vodafone", "com.appseleration.android.selfcare/com.vis.meinvodafone.ui.activity.StartActivity"),
        ("ic_mein_vodafone", "com.appseleration.android.selfcare/com.vis.meinvodafone.view.activity.launch.VfLaunchBaseActivity"),
        ("ic_mein_vodafone", "com.appseleration.android.selfcare/com.vis.meinvodafone.view.activity.load.VfLoadPhoneActivity"),
        ("ic_proton_vpn", "ch.protonvpn.android/com.protonvpn.android.ui.onboarding.SplashActivity"),
        ("ic_proton_vpn", "ch.protonvpn.android/ch.protonvpn.android.RoutingActivity"),
        ("ic_proton_vpn", "ch.protonvpn.android/ch.protonvpn.android.RoutingCalculator"),
        ("ic_proton_vpn", "ch.protonvpn.android/ch.protonvpn.android.RoutingDark"),
        ("ic_proton_vpn", "ch.protonvpn.android/ch.protonvpn.android.RoutingNotes"),
        ("ic_proton_vpn", "ch.protonvpn.android/ch.protonvpn.android.RoutingRetro"),
        ("ic_proton_vpn", "ch.protonvpn.android/ch.protonvpn.android.RoutingWeather"),
        ("ic_nordvpn", "com.nordvpn.android/com.nordvpn.android.MainActivity"),
        ("ic_nordvpn", "com.nordvpn.android/com.nordvpn.android.mobile.MainActivity"),
        ("ic_adac_pannenhilfe", "de.adac.mobile.pannenhilfe/de.adac.mobile.pannenhilfe.MainActivity"),
        ("ic_adac_pannenhilfe", "de.adac.mobile.pannenhilfe/de.adac.mobile.pannenhilfe.ui.MainActivity"),
        ("ic_adac_pannenhilfe", "de.adac.mobile.pannenhilfe/de.adac.mobile.pannenhilfe.splash.SplashActivity"),
        ("ic_adac_pannenhilfe", "de.adac.mobile.pannenhilfe/de.adac.mobile.pannenhilfe.presentation.MainActivity"),
        ("ic_adac_fuehrerschein", "de.adac.Fuehrerschein/de.adac.Fuehrerschein.MainActivity"),
        ("ic_adac_fuehrerschein", "de.adac.Fuehrerschein/de.adac.Fuehrerschein.ui.MainActivity"),
        ("ic_adac_fuehrerschein", "de.adac.Fuehrerschein/de.adac.Fuehrerschein.splash.SplashActivity"),
        ("ic_adac_fuehrerschein", "de.adac.Fuehrerschein/de.adac.Fuehrerschein.presentation.MainActivity"),
        ("ic_adac_drive", "com.ptvag.android.adacgasprices/com.ptvag.android.adacgasprices.MainActivity"),
        ("ic_adac_drive", "com.ptvag.android.adacgasprices/com.ptvag.android.adacgasprices.ui.MainActivity"),
        ("ic_adac_drive", "com.ptvag.android.adacgasprices/com.ptvag.android.adacgasprices.splash.SplashActivity"),
        ("ic_adac_drive", "com.ptvag.android.adacgasprices/com.ptvag.android.adacgasprices.presentation.MainActivity"),
        ("ic_adac_medical", "de.adac.ehealth/de.adac.ehealth.MainActivity"),
        ("ic_adac_medical", "de.adac.ehealth/de.adac.ehealth.ui.MainActivity"),
        ("ic_adac_medical", "de.adac.ehealth/de.adac.ehealth.splash.SplashActivity"),
        ("ic_adac_medical", "de.adac.ehealth/de.adac.ehealth.presentation.MainActivity"),
        ("ic_hermes", "de.myhermes.app/de.myhermes.app.MainActivity"),
        ("ic_hermes", "de.myhermes.app/de.myhermes.app.ui.MainActivity"),
        ("ic_hermes", "de.myhermes.app/de.myhermes.app.splash.SplashActivity"),
        ("ic_hermes", "de.myhermes.app/de.myhermes.app.presentation.MainActivity"),
        # SIXT: package is com.sixt.reservation (de.sixt.reservation is a dead
        # id -- the Play listing 404s on it, so the entries keyed to it could
        # never match). Activity names below are still UNVERIFIED: no device was
        # reachable when this was corrected, so they have not been read with
        # `adb shell cmd package query-activities`. Confirm them on a device and
        # replace this block before relying on the mapping.
        ("ic_sixt", "com.sixt.reservation/com.sixt.reservation.MainActivity"),
        ("ic_sixt", "com.sixt.reservation/com.sixt.reservation.ui.MainActivity"),
        ("ic_sixt", "com.sixt.reservation/com.sixt.reservation.SplashActivity"),
        # MILES: package is com.driveby.app (com.milesmobility.miles was a guess
        # and does not exist -- the Play listing for MILES Car & Van Sharing is
        # id=com.driveby.app). Activity names below are UNVERIFIED: no device was
        # reachable when this was corrected, so they have not been read with
        # `adb shell cmd package query-activities`. Confirm them on a device and
        # replace this block before relying on the mapping.
        ("ic_miles", "com.driveby.app/com.driveby.app.MainActivity"),
        ("ic_miles", "com.driveby.app/com.driveby.app.ui.MainActivity"),
        ("ic_miles", "com.driveby.app/com.driveby.app.SplashActivity"),
        ("ic_miles", "com.driveby.app/com.driveby.app.presentation.MainActivity"),
        # Sketchbook: not installed on the device (com.samsung.android.app.sketchbook is
        # Samsung's unrelated app), so the component comes from the Arcticons appfilter
        # rather than `adb ... query-activities`. Only this one is attested; Arcticons also
        # lists com.google.android.archive.ReactivateActivity, the Play archived-app stub,
        # which is left out because the pack maps no other app's archive stub.
        ("ic_sketchbook", "com.adsk.sketchbook/com.adsk.sketchbook.SketchBook"),
        # Waze: not installed here and no device was reachable, so the component comes
        # from published appfilters rather than `adb ... query-activities`. Arcticons,
        # snow and frost each carry exactly com.waze.FreeMapAppActivity and nothing else,
        # so it is corroborated three ways. Arcticons additionally lists
        # com.google.android.archive.ReactivateActivity, the Play archived-app stub, left
        # out on the ic_sketchbook precedent above. A launcher activity added since could
        # be missing; confirm on the device the next time Waze is installed.
        ("ic_waze", "com.waze/com.waze.FreeMapAppActivity"),
        # BVG Fahrinfo: not installed here and no device was reachable, so the component
        # comes from published appfilters, corroborated by Arcticons and Delta-Icons; it is
        # the only one. HafasApp is the HAFAS journey-planner SDK's activity and 14 other
        # packages expose the same class name (DB Navigator, VBB, CFL ...), so the package
        # qualifier is what makes this mapping specific - do not shorten it. Not mapped:
        # com.trafi.whitelabel.bvg (Jelbi) and de.bvg.ticket (BVG Tickets), separate BVG
        # apps with their own icons. Confirm on a device the next time it is installed.
        ("ic_bvg_fahrinfo", "de.eos.uptrade.android.fahrinfo.berlin/de.hafas.main.HafasApp"),
        # MVGO: not installed here and no device was reachable, so the component comes from
        # published appfilters, corroborated by Arcticons and Lawnicons; it is the only one.
        # The package still says "more" (the app was MVG more before the MVGO rebrand) and
        # the activity sits under de.swm (Stadtwerke Muenchen) - neither half matches the
        # app's current name and neither is a typo. Not mapped: de.swm.mvgfahrinfo.muenchen
        # (MVG Fahrinfo) and de.apptiv.business.android.mvgmeinrad (MVG Rad), separate MVG
        # apps with their own icons, and com.cubic.rmvgo (RMVgo), a different operator.
        # Confirm on a device the next time MVGO is installed.
        ("ic_mvgo", "de.mvg.more/de.swm.mvgo.main.MainActivity"),
        # hvv switch: not installed here and no device was reachable, so the components
        # come from published appfilters, corroborated by Arcticons and Lawnicons, which
        # carry the same two and no others. Not mapped:
        # de.eos.uptrade.android.fahrinfo.hamburg, the separate HVV timetable app - the
        # Hamburg sibling of the de.eos.uptrade...berlin entry above, same vendor, so it
        # will want its own icon. Confirm on a device the next time it is installed.
        ("ic_hvv_switch", "de.hochbahn.hvvswitch/de.hochbahn.hvvswitch.ui.home.MainActivity"),
        ("ic_hvv_switch", "de.hochbahn.hvvswitch/de.hochbahn.hvvswitch.ui.splash.SplashActivity"),
        # Canva: not installed here and no device was reachable. Arcticons is the ONLY
        # source - CandyBar, MaterialOS, snow and frost carry no Canva at all - so the
        # two-pack cross-check in AGENTS.md cannot be met; this follows the ic_sketchbook
        # precedent of a single-source Arcticons entry. com.canva.editor.samsung is the
        # Samsung-preload package of the same app, mapped here too on the ic_phone /
        # ic_contacts_system / ic_recorder precedent for OEM variants. Left out:
        # cn.canva.editor (the Chinese edition, a separate app) and
        # com.google.android.archive.ReactivateActivity, the Play archived-app stub.
        # Confirm on a device the next time Canva is installed.
        ("ic_canva", "com.canva.editor/com.canva.app.editor.splash.SplashActivity"),
        ("ic_canva", "com.canva.editor.samsung/com.canva.app.editor.splash.SplashActivity"),
        # Bitwarden: not installed here and no device was reachable, so the components
        # come from published appfilters. MainActivity and the md5b95ad... SplashActivity
        # are each corroborated by Arcticons, snow and frost; the md5fb78b... one is
        # Arcticons-only. The md5-prefixed names are Xamarin/Mono generated activity names
        # from before the app's Kotlin rewrite, and installs old enough still expose them,
        # so all three are mapped. Not mapped: com.x8bit.bitwarden.beta and
        # com.bitwarden.authenticator, which are separate apps with their own icons.
        # Confirm on a device the next time Bitwarden is installed.
        ("ic_bitwarden", "com.x8bit.bitwarden/com.x8bit.bitwarden.MainActivity"),
        ("ic_bitwarden", "com.x8bit.bitwarden/md5b95ad25b85f158431f24aa9fc17a1c1e.SplashActivity"),
        ("ic_bitwarden", "com.x8bit.bitwarden/md5fb78b69c5ddbc157f4db38fd738139a6.SplashActivity"),
        # wetter.com: not installed here and no device was reachable, so the components
        # come from published appfilters. Arcticons and Delta-Icons carry the same two and
        # no others - Delta under the drawable name "wetter_com", which also confirms the
        # app identity. The bare EntryActivity is the legacy name and .entry.EntryActivity
        # the package-refactored one; both are still exposed, so both are mapped. CandyBar,
        # snow, frost, MaterialOS and Whicons have no entry. Confirm on a device the next
        # time wetter.com is installed.
        ("ic_wetter_com", "com.wetter.androidclient/com.wetter.androidclient.EntryActivity"),
        ("ic_wetter_com", "com.wetter.androidclient/com.wetter.androidclient.entry.EntryActivity"),
        # Termux (com.termux): Terminal emulator and Linux environment for Android.
        # Launcher components observed directly from official GitHub repository
        # AndroidManifest.xml (termux/termux-app) and corroborated by Arcticons:
        # com.termux.app.TermuxActivity and relative alias .app.TermuxActivity, plus
        # com.termux.app.TermuxFailsafeActivity.
        ("ic_termux", "com.termux/com.termux.app.TermuxActivity"),
        ("ic_termux", "com.termux/.app.TermuxActivity"),
        ("ic_termux", "com.termux/com.termux.app.TermuxFailsafeActivity"),
        # Miele (de.miele.infocontrol, #414) and Miele Scout (de.miele.ScoutRX2, #415).
        # Components observed on the device (SM-S931B, 2026-10-03) with query-activities:
        # each app exposes exactly one launcher activity.
        ("ic_miele", "de.miele.infocontrol/crc641d7bafa858a7525d.LauncherActivity"),
        ("ic_miele_scout", "de.miele.ScoutRX2/de.miele.scoutrx2.ui.activities.SplashActivity"),
        # HP (printer app). Component observed on the device (SM-S931B, Android 17) by the icon request
        # (#420): one launcher activity. Arcticons also lists base.PrinterControlActivity and
        # base.UiDrawerBaseAct from older builds; neither is exposed now, so they are not mapped.
        ("ic_hp", "com.hp.printercontrol/com.hp.printercontrol.hpx.PrinterControlWrapperActivity"),
    ],
    "Launchers": [
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.teslacoilsw.launcher.NovaLauncher"),
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.android.launcher2.Launcher"),
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.android.launcher3.LauncherWallpaperPickerActivity"),
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.android.launcher3.WallpaperCropActivity"),
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.teslacoilsw.launcher.ActivitiesShortcutActivity"),
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.teslacoilsw.launcher.IconThemePrompt"),
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.teslacoilsw.launcher.NovaShortcutCreateActivity"),
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.teslacoilsw.launcher.NovaShortcutHandler"),
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.teslacoilsw.launcher.RestoreBackupFileHandler"),
        ("ic_nova_launcher", "com.teslacoilsw.launcher/com.teslacoilsw.launcher.preferences.SettingsActivity"),
        ("ic_nova_launcher", "com.teslacoilsw.launcher/preferences.SettingsActivity"),
        ("ic_nova_launcher_prime", "com.teslacoilsw.launcher.prime/com.teslacoilsw.launcher.prime.NovaLauncherPrimeActivity"),
        ("ic_nova_launcher_prime", "com.teslacoilsw.launcher.prime/android.app.AppDetailsActivity"),
        ("ic_nova_launcher_prime", "com.teslacoilsw.launcher.prime/com.teslacoilsw.launcher.preferences.SettingsActivity"),
        ("ic_nobodyperfecz", "com.nobodyperfecz.nobodydark/com.nobodyperfecz.nobodydark.activities.MainActivity"),
        ("ic_niagara_launcher", "bitpit.launcher/bitpit.launcher.ui.HomeActivity"),
    ],
}
# fmt: on

# Drawable-only icons (shown in the icon list, no app component mapping)
drawable_only = {
    # com.momoxfashion appears in no published appfilter (Arcticons, CandyBar, MaterialOS, snow,
    # frost) and is not installed here, so its launcher activity has never been observed and none
    # is guessed. Picker-only until then; move it into "Shopping" once the component has been
    # verified with `adb ... query-activities`.
    "Shopping": [
        "ic_momox_fashion",
        "ic_momox_shop",
    ],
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
    # The Apply screen draws one of these next to every launcher it offers, installed or not,
    # so the pack has to carry them all. They stay picker-only: their launcher components can
    # only be read off a device that has the launcher installed, and guessing one would map the
    # icon to nothing at best. Move an entry into the "Launchers" category once its components
    # have been verified with `adb ... query-activities`.
    "Launchers": [
        "ic_action_launcher",
        "ic_adw_launcher",
        "ic_apex_launcher",
        "ic_lawnchair",
        "ic_microsoft_launcher",
        "ic_nothing_launcher",
        "ic_one_ui_home",
        "ic_pixel_launcher",
        "ic_poco_launcher",
        "ic_smart_launcher",
        "ic_solo_launcher",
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
# A drawable_only key that names an existing category is folded into it: the picker must
# show one heading per category, not a second copy of it further down the list.
for cat, items in categories.items():
    drawable_content += f'    <category title="{cat}" />\n'
    seen = set()
    for drawable, _ in items:
        if drawable in seen:
            continue
        seen.add(drawable)
        drawable_content += f'    <item drawable="{drawable}" />\n'
    for drawable in drawable_only.get(cat, []):
        if drawable in seen:
            continue
        seen.add(drawable)
        drawable_content += f'    <item drawable="{drawable}" />\n'
    drawable_content += "\n"
for cat, drawables in drawable_only.items():
    if cat in categories:
        continue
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
    <Label value="nobodyPerfecZ Dark Icon Pack" />

"""
for cat, items in categories.items():
    theme_resources_content += f"    <!-- {cat} -->\n"
    for drawable, component in items:
        theme_resources_content += (
            f'    <AppIcon name="{component}" image="{drawable}" />\n'
        )
    theme_resources_content += "\n"
theme_resources_content += "</Theme>\n"

# Write theme_resources.xml to both locations
with open(os.path.join(xml_dir, "theme_resources.xml"), "w") as f:
    f.write(theme_resources_content)
with open(os.path.join(assets_dir, "theme_resources.xml"), "w") as f:
    f.write(theme_resources_content)

print("Successfully generated appfilter.xml, drawable.xml, and theme_resources.xml!")
