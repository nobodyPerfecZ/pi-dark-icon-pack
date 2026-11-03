package com.nobodyperfecz.pidarkiconpack.data

import android.app.UiModeManager
import android.content.Context
import android.os.Build
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.util.IconShape
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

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

/** Two scalars in SharedPreferences — DataStore would be more machinery than this needs. */
class SettingsRepository(private val context: Context) {

    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    private val _themeMode = MutableStateFlow(ThemeMode.fromName(prefs.getString(KEY_THEME, null)))
    val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()

    private val _iconShape = MutableStateFlow(IconShape.fromName(prefs.getString(KEY_SHAPE, null)))
    val iconShape: StateFlow<IconShape> = _iconShape.asStateFlow()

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

    private companion object {
        const val KEY_THEME = "theme_mode"
        const val KEY_SHAPE = "icon_shape"
    }
}
