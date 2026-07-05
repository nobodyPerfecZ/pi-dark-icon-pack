package com.nobodyperfecz.nobodydark.utils;

import android.content.Context;
import android.os.Build;

import androidx.annotation.NonNull;

import com.nobodyperfecz.nobodydark.R;

import java.util.Locale;

import candybar.lib.helpers.LocaleHelper;
import candybar.lib.preferences.Preferences;

/**
 * Implements the "System" entry of the language chooser (see arrays_language.xml).
 *
 * The chooser stores the sentinel code. CandyBar force-applies the stored locale at
 * several points (Application.onCreate, Activity.attachBaseContext/onCreate and
 * onConfigurationChanged), so around each of those windows the sentinel is swapped
 * for the resolved device language with begin(), and swapped back with end() so the
 * chooser keeps showing "System" as the current selection.
 */
public final class SystemLanguage {

    public static final String SENTINEL = "zz_SYS";

    // Device locale captured at process start, before CandyBar's LocaleHelper overrides
    // the JVM-wide default (after that, Resources.getSystem() no longer reflects the
    // real device language). Fallback for pre-API-33 devices.
    private static Locale sInitialSystemLocale = Locale.getDefault();

    private SystemLanguage() {
    }

    public static void captureInitialLocale(@NonNull Locale locale) {
        sInitialSystemLocale = locale;
    }

    /** Swaps the sentinel for the resolved device language. Returns true if it did. */
    public static boolean begin(@NonNull Context context) {
        Preferences preferences = Preferences.get(context);
        if (SENTINEL.equals(preferences.getCurrentLocale().toString())) {
            preferences.setCurrentLocale(resolveSystemLanguageCode(context));
            return true;
        }
        return false;
    }

    /** Restores the sentinel if begin() swapped it. */
    public static void end(@NonNull Context context, boolean began) {
        if (began) {
            Preferences.get(context).setCurrentLocale(SENTINEL);
        }
    }

    /**
     * Maps the device language to the closest supported entry of languages_code,
     * preferring an exact language+country match, then language only, else English.
     */
    private static String resolveSystemLanguageCode(@NonNull Context context) {
        Locale system = getDeviceLocale(context);
        String[] codes = context.getResources().getStringArray(R.array.languages_code);
        String languageMatch = null;
        for (String code : codes) {
            if (SENTINEL.equals(code)) continue;
            Locale locale = LocaleHelper.getLocale(code);
            if (locale.getLanguage().equals(system.getLanguage())) {
                if (locale.getCountry().equalsIgnoreCase(system.getCountry())) {
                    return code;
                }
                if (languageMatch == null) languageMatch = code;
            }
        }
        return languageMatch != null ? languageMatch : "en_US";
    }

    /**
     * The real device language. Resources.getSystem() is unreliable here because the
     * library sets the JVM-wide default locale; LocaleManager (API 33+) always reports
     * the device setting, older releases use the value captured at process start.
     */
    private static Locale getDeviceLocale(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            android.app.LocaleManager localeManager =
                    context.getSystemService(android.app.LocaleManager.class);
            if (localeManager != null) {
                android.os.LocaleList locales = localeManager.getSystemLocales();
                if (!locales.isEmpty()) return locales.get(0);
            }
        }
        return sInitialSystemLocale;
    }
}
