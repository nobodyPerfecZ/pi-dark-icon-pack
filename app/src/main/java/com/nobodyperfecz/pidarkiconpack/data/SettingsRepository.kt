/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.data

import android.app.LocaleManager
import android.app.UiModeManager
import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.os.LocaleList
import androidx.core.content.edit
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.util.IconShape
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** The languages the app ships strings for; [tag] is empty for "follow the system". */
enum class AppLanguage(val tag: String, val labelRes: Int) {
    SYSTEM("", R.string.language_system),
    ENGLISH("en", R.string.language_english),
    GERMAN("de", R.string.language_german);

    companion object {
        val DEFAULT = SYSTEM

        /** Matches on the language alone, so a regional tag such as `de-AT` still picks German. */
        fun fromTag(tag: String?): AppLanguage {
            if (tag.isNullOrEmpty()) return DEFAULT
            val language = Locale.forLanguageTag(tag).language
            return entries.firstOrNull { it.tag.isNotEmpty() && it.tag == language } ?: DEFAULT
        }
    }
}

enum class ThemeMode(val labelRes: Int) {
    SYSTEM(R.string.theme_system),
    LIGHT(R.string.theme_light),
    DARK(R.string.theme_dark);

    companion object {
        /** The pack shipped `default_theme=dark`; keep that. */
        val DEFAULT = DARK

        fun fromName(name: String?): ThemeMode = entries.firstOrNull { it.name == name } ?: DEFAULT
    }
}

/** The launcher the pack was last applied to, and the app version that was current then. */
data class AppliedPack(val launcherId: String, val version: String)

/** A few scalars in SharedPreferences — DataStore would be more machinery than this needs. */
class SettingsRepository(private val context: Context) {

    private val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    private val _themeMode = MutableStateFlow(ThemeMode.fromName(prefs.getString(KEY_THEME, null)))
    val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()

    private val _iconShape = MutableStateFlow(IconShape.fromName(prefs.getString(KEY_SHAPE, null)))
    val iconShape: StateFlow<IconShape> = _iconShape.asStateFlow()

    private val _language = MutableStateFlow(readLanguage())
    val language: StateFlow<AppLanguage> = _language.asStateFlow()

    private val _appliedPack = MutableStateFlow(readAppliedPack())
    val appliedPack: StateFlow<AppliedPack?> = _appliedPack.asStateFlow()

    private val _seenVersion = MutableStateFlow(prefs.getString(KEY_SEEN_VERSION, null))

    /** The last version whose update popup was answered, or null if none ever was. */
    val seenVersion: StateFlow<String?> = _seenVersion.asStateFlow()

    /** Set once the pack has asked for the notification permission, so it never asks twice. */
    var notificationPermissionAsked: Boolean
        get() = prefs.getBoolean(KEY_NOTIFICATIONS_ASKED, false)
        set(value) = prefs.edit { putBoolean(KEY_NOTIFICATIONS_ASKED, value) }

    init {
        // Also catches up installs that picked their theme before the splash followed it.
        syncSplashNightMode(_themeMode.value)
    }

    fun setThemeMode(mode: ThemeMode) {
        prefs.edit().putString(KEY_THEME, mode.name).apply()
        _themeMode.value = mode
        syncSplashNightMode(mode)
    }

    /**
     * The splash is drawn before any app code runs, so it picks values/ or values-night/ by the
     * *system* setting — Dark in the app on a light phone flashed a light splash first. On API 31+
     * the app's own choice can be handed to the system, which persists it and uses it for the next
     * splash. Older versions have no equivalent and keep following the system.
     */
    private fun syncSplashNightMode(mode: ThemeMode) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return
        val uiModeManager = context.getSystemService(UiModeManager::class.java) ?: return
        uiModeManager.setApplicationNightMode(
            when (mode) {
                ThemeMode.SYSTEM -> UiModeManager.MODE_NIGHT_AUTO
                ThemeMode.LIGHT -> UiModeManager.MODE_NIGHT_NO
                ThemeMode.DARK -> UiModeManager.MODE_NIGHT_YES
            }
        )
    }

    fun setIconShape(shape: IconShape) {
        prefs.edit().putString(KEY_SHAPE, shape.name).apply()
        _iconShape.value = shape
    }

    /**
     * On API 33+ the choice goes to the system's per-app language, which persists it, hands the
     * activity the new locale (it declares `locale` in configChanges, so Compose just recomposes)
     * and shows it under the app's language in system settings. Older versions only store it; the
     * caller recreates the activity and [localizedContext] applies it.
     */
    fun setLanguage(language: AppLanguage) {
        prefs.edit().putString(KEY_LANGUAGE, language.tag).apply()
        _language.value = language
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            context.getSystemService(LocaleManager::class.java)?.applicationLocales =
                LocaleList.forLanguageTags(language.tag)
        }
    }

    fun setAppliedPack(pack: AppliedPack?) {
        prefs.edit {
            if (pack == null) {
                remove(KEY_APPLIED_LAUNCHER)
                remove(KEY_APPLIED_VERSION)
            } else {
                putString(KEY_APPLIED_LAUNCHER, pack.launcherId)
                putString(KEY_APPLIED_VERSION, pack.version)
            }
        }
        _appliedPack.value = pack
    }

    fun setSeenVersion(version: String?) {
        prefs.edit {
            if (version == null) remove(KEY_SEEN_VERSION) else putString(KEY_SEEN_VERSION, version)
        }
        _seenVersion.value = version
    }

    private fun readAppliedPack(): AppliedPack? {
        val launcherId = prefs.getString(KEY_APPLIED_LAUNCHER, null) ?: return null
        val version = prefs.getString(KEY_APPLIED_VERSION, null) ?: return null
        return AppliedPack(launcherId, version)
    }

    /** Picks up a language chosen in the system's per-app language screen instead of here. */
    fun refreshLanguage() {
        _language.value = readLanguage()
    }

    private fun readLanguage(): AppLanguage {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val locales =
                context.getSystemService(LocaleManager::class.java)?.applicationLocales
                    ?: return AppLanguage.DEFAULT
            return AppLanguage.fromTag(locales.takeUnless { it.isEmpty }?.get(0)?.toLanguageTag())
        }
        return AppLanguage.fromTag(prefs.getString(KEY_LANGUAGE, null))
    }

    companion object {
        private const val PREFS = "settings"
        private const val KEY_THEME = "theme_mode"
        private const val KEY_SHAPE = "icon_shape"
        private const val KEY_LANGUAGE = "language"
        private const val KEY_APPLIED_LAUNCHER = "applied_launcher"
        private const val KEY_APPLIED_VERSION = "applied_version"
        private const val KEY_NOTIFICATIONS_ASKED = "notifications_asked"
        private const val KEY_SEEN_VERSION = "seen_version"

        /**
         * Below API 33 there is no per-app language, so the activity wraps its base context in the
         * stored one. From 33 on the system does this itself and [base] is returned unchanged.
         */
        fun localizedContext(base: Context): Context {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) return base
            val tag =
                base.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_LANGUAGE, null)
            val language = AppLanguage.fromTag(tag)
            if (language == AppLanguage.SYSTEM) return base
            val config =
                Configuration(base.resources.configuration).apply {
                    setLocales(LocaleList(Locale.forLanguageTag(language.tag)))
                }
            return base.createConfigurationContext(config)
        }
    }
}
