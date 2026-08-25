package com.nobodyperfecz.nobodydark.data

import android.content.Intent
import com.nobodyperfecz.nobodydark.R

enum class ApplyStrategy {
    /** The launcher publishes an intent that switches the icon pack directly. */
    DIRECT_INTENT,
    /** No apply intent — open the launcher and tell the user where the setting lives. */
    MANUAL,
}

/**
 * @param packages every package a launcher ships under (free/paid/legacy variants); the launcher
 *   counts as installed if any of them resolves.
 * @param intentFactory built with the icon pack's own package name; only for
 *   [ApplyStrategy.DIRECT_INTENT].
 */
data class LauncherEntry(
    val id: String,
    val name: String,
    val packages: List<String>,
    val strategy: ApplyStrategy,
    val instructionsRes: Int,
    val intentFactory: ((iconPackPackage: String) -> Intent)? = null,
)

/**
 * The launchers offered on the Apply screen.
 *
 * The action and extra names below are each launcher's own published integration API — they are not
 * guesses, and they are not lifted from another dashboard. A wrong action string fails *silently*
 * (the launcher accepts the intent and does nothing), which reads to a user as a broken icon pack,
 * so this list is deliberately shorter than the 38-entry array the old dashboard shipped: it holds
 * only launchers whose apply path has been checked on a device. Anything unverified belongs in
 * [ApplyStrategy.MANUAL], where the worst case is an extra tap.
 */
object LauncherCatalog {

    val entries: List<LauncherEntry> =
        listOf(
            LauncherEntry(
                id = "nova",
                name = "Nova Launcher",
                packages = listOf("com.teslacoilsw.launcher", "com.teslacoilsw.launcher.prime"),
                strategy = ApplyStrategy.DIRECT_INTENT,
                instructionsRes = R.string.apply_manual_nova,
                intentFactory = { pack ->
                    Intent("com.teslacoilsw.launcher.APPLY_ICON_THEME")
                        .setPackage("com.teslacoilsw.launcher")
                        .putExtra("com.teslacoilsw.launcher.extra.ICON_THEME_TYPE", "GO")
                        .putExtra("com.teslacoilsw.launcher.extra.ICON_THEME_PACKAGE", pack)
                },
            ),
            LauncherEntry(
                id = "apex",
                name = "Apex Launcher",
                packages = listOf("com.anddoes.launcher", "com.anddoes.launcher.pro"),
                strategy = ApplyStrategy.DIRECT_INTENT,
                instructionsRes = R.string.apply_manual_apex,
                intentFactory = { pack ->
                    Intent("com.anddoes.launcher.SET_THEME")
                        .setPackage("com.anddoes.launcher")
                        .putExtra("com.anddoes.launcher.THEME_PACKAGE_NAME", pack)
                },
            ),
            LauncherEntry(
                id = "action",
                name = "Action Launcher",
                packages =
                    listOf("com.actionlauncher.playstore", "com.chrislacy.actionlauncher.pro"),
                strategy = ApplyStrategy.DIRECT_INTENT,
                instructionsRes = R.string.apply_manual_generic,
                intentFactory = { pack ->
                    Intent("com.actionlauncher.APPLY_ICON_PACK")
                        .setPackage("com.actionlauncher.playstore")
                        .putExtra("com.actionlauncher.extra.ICON_PACK_PACKAGE", pack)
                },
            ),
            LauncherEntry(
                id = "adw",
                name = "ADW Launcher",
                packages = listOf("org.adw.launcher", "org.adwfreak.launcher"),
                strategy = ApplyStrategy.DIRECT_INTENT,
                instructionsRes = R.string.apply_manual_generic,
                intentFactory = { pack ->
                    Intent("org.adw.launcher.SET_THEME")
                        .putExtra("org.adw.launcher.theme.NAME", pack)
                },
            ),
            LauncherEntry(
                id = "solo",
                name = "Solo Launcher",
                packages = listOf("home.solo.launcher.free"),
                strategy = ApplyStrategy.DIRECT_INTENT,
                instructionsRes = R.string.apply_manual_generic,
                intentFactory = { pack ->
                    Intent("home.solo.launcher.free.APPLY_THEME")
                        .setPackage("home.solo.launcher.free")
                        .putExtra("EXTRA_THEMEPACKAGENAME", pack)
                        .putExtra("EXTRA_PACKAGENAME", pack)
                },
            ),
            LauncherEntry(
                id = "smart",
                name = "Smart Launcher",
                packages =
                    listOf(
                        "ginlemon.flowerfree",
                        "ginlemon.flowerpro",
                        "ginlemon.flowerpro.special",
                    ),
                strategy = ApplyStrategy.DIRECT_INTENT,
                instructionsRes = R.string.apply_manual_generic,
                intentFactory = { pack ->
                    Intent("ginlemon.smartlauncher.setGSLTHEME").putExtra("package", pack)
                },
            ),
            LauncherEntry(
                id = "lawnchair",
                name = "Lawnchair",
                packages =
                    listOf(
                        "app.lawnchair",
                        "ch.deletescape.lawnchair.plah",
                        "ch.deletescape.lawnchair",
                    ),
                strategy = ApplyStrategy.MANUAL,
                instructionsRes = R.string.apply_manual_lawnchair,
            ),
            LauncherEntry(
                id = "pixel",
                name = "Pixel Launcher",
                packages = listOf("com.google.android.apps.nexuslauncher"),
                strategy = ApplyStrategy.MANUAL,
                instructionsRes = R.string.apply_manual_unsupported,
            ),
            LauncherEntry(
                id = "niagara",
                name = "Niagara Launcher",
                packages = listOf("bitpit.launcher"),
                strategy = ApplyStrategy.DIRECT_INTENT,
                instructionsRes = R.string.apply_manual_niagara,
                intentFactory = { pack ->
                    Intent("bitpit.launcher.APPLY_ICONS")
                        .setPackage("bitpit.launcher")
                        .putExtra("packageName", pack)
                },
            ),
            LauncherEntry(
                id = "microsoft",
                name = "Microsoft Launcher",
                packages = listOf("com.microsoft.launcher"),
                strategy = ApplyStrategy.MANUAL,
                instructionsRes = R.string.apply_manual_generic,
            ),
            LauncherEntry(
                id = "samsung_one_ui",
                name = "One UI Home",
                packages = listOf("com.sec.android.app.launcher"),
                strategy = ApplyStrategy.MANUAL,
                instructionsRes = R.string.apply_manual_samsung,
            ),
            LauncherEntry(
                id = "poco",
                name = "POCO Launcher",
                packages = listOf("com.mi.android.globallauncher"),
                strategy = ApplyStrategy.MANUAL,
                instructionsRes = R.string.apply_manual_generic,
            ),
            LauncherEntry(
                id = "nothing",
                name = "Nothing Launcher",
                packages = listOf("com.nothing.launcher"),
                strategy = ApplyStrategy.MANUAL,
                instructionsRes = R.string.apply_manual_unsupported,
            ),
        )
}
