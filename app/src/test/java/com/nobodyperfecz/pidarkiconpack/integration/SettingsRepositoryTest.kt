/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.data.AppLanguage
import com.nobodyperfecz.pidarkiconpack.data.AppliedPack
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository
import com.nobodyperfecz.pidarkiconpack.data.ThemeMode
import com.nobodyperfecz.pidarkiconpack.util.IconShape
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
class SettingsRepositoryTest {

    private val context: Context = ApplicationProvider.getApplicationContext()

    @Test
    fun aFreshInstallStartsOnTheDefaults() {
        val settings = SettingsRepository(context)
        assertEquals(ThemeMode.DARK, settings.themeMode.value)
        assertEquals(IconShape.CIRCLE, settings.iconShape.value)
        assertEquals(AppLanguage.SYSTEM, settings.language.value)
    }

    @Test
    fun changesAreVisibleImmediately() {
        val settings = SettingsRepository(context)
        settings.setThemeMode(ThemeMode.LIGHT)
        settings.setIconShape(IconShape.SQUARE)
        assertEquals(ThemeMode.LIGHT, settings.themeMode.value)
        assertEquals(IconShape.SQUARE, settings.iconShape.value)
    }

    @Test
    fun changesSurviveARestart() {
        SettingsRepository(context).apply {
            setThemeMode(ThemeMode.SYSTEM)
            setIconShape(IconShape.TEARDROP)
        }
        val restarted = SettingsRepository(context)
        assertEquals(ThemeMode.SYSTEM, restarted.themeMode.value)
        assertEquals(IconShape.TEARDROP, restarted.iconShape.value)
    }

    @Test
    fun theAppliedLauncherSurvivesARestart() {
        assertNull(SettingsRepository(context).appliedPack.value)

        SettingsRepository(context).setAppliedPack(AppliedPack("nova", "1.0.11"))

        assertEquals(AppliedPack("nova", "1.0.11"), SettingsRepository(context).appliedPack.value)
    }

    @Test
    fun theSeenVersionSurvivesARestart() {
        assertNull(SettingsRepository(context).seenVersion.value)

        SettingsRepository(context).setSeenVersion("1.0.12")

        assertEquals("1.0.12", SettingsRepository(context).seenVersion.value)
    }

    @Test
    fun openedRequestsSurviveARestart() {
        assertTrue(SettingsRepository(context).openedRequests.value.isEmpty())

        SettingsRepository(context).setOpenedRequests(setOf("org.one", "org.two"))

        assertEquals(setOf("org.one", "org.two"), SettingsRepository(context).openedRequests.value)
    }

    @Test
    fun aStaleStoredValueFallsBackToTheDefault() {
        context
            .getSharedPreferences("settings", Context.MODE_PRIVATE)
            .edit()
            .putString("theme_mode", "SEPIA")
            .putString("icon_shape", "HEXAGON")
            .commit()
        val settings = SettingsRepository(context)
        assertEquals(ThemeMode.DARK, settings.themeMode.value)
        assertEquals(IconShape.CIRCLE, settings.iconShape.value)
    }

    @Test
    fun aChosenLanguageSurvivesARestart() {
        SettingsRepository(context).setLanguage(AppLanguage.ENGLISH)
        assertEquals(AppLanguage.ENGLISH, SettingsRepository(context).language.value)
        SettingsRepository(context).setLanguage(AppLanguage.SYSTEM)
        assertEquals(AppLanguage.SYSTEM, SettingsRepository(context).language.value)
    }

    @Test
    fun languageTagsMatchOnTheLanguageAlone() {
        assertEquals(AppLanguage.GERMAN, AppLanguage.fromTag("de-AT"))
        assertEquals(AppLanguage.ENGLISH, AppLanguage.fromTag("en-US"))
        assertEquals(AppLanguage.SYSTEM, AppLanguage.fromTag("fr"))
        assertEquals(AppLanguage.SYSTEM, AppLanguage.fromTag(""))
        assertEquals(AppLanguage.SYSTEM, AppLanguage.fromTag(null))
    }

    @Test
    @Config(sdk = [32])
    fun belowApi33TheActivityContextCarriesTheStoredLanguage() {
        SettingsRepository(context).setLanguage(AppLanguage.GERMAN)
        val localized = SettingsRepository.localizedContext(context)
        assertEquals("de", localized.resources.configuration.locales[0].language)

        SettingsRepository(context).setLanguage(AppLanguage.SYSTEM)
        assertSame(context, SettingsRepository.localizedContext(context))
    }
}
