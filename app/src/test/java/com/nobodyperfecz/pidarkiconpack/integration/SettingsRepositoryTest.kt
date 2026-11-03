package com.nobodyperfecz.pidarkiconpack.integration

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository
import com.nobodyperfecz.pidarkiconpack.data.ThemeMode
import com.nobodyperfecz.pidarkiconpack.util.IconShape
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SettingsRepositoryTest {

    private val context: Context = ApplicationProvider.getApplicationContext()

    @Test
    fun aFreshInstallStartsOnTheDefaults() {
        val settings = SettingsRepository(context)
        assertEquals(ThemeMode.DARK, settings.themeMode.value)
        assertEquals(IconShape.CIRCLE, settings.iconShape.value)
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
}
