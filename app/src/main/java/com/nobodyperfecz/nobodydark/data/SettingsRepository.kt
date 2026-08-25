package com.nobodyperfecz.nobodydark.data

import android.content.Context
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.util.IconShape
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
class SettingsRepository(context: Context) {

    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    private val _themeMode = MutableStateFlow(ThemeMode.fromName(prefs.getString(KEY_THEME, null)))
    val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()

    private val _iconShape = MutableStateFlow(IconShape.fromName(prefs.getString(KEY_SHAPE, null)))
    val iconShape: StateFlow<IconShape> = _iconShape.asStateFlow()

    fun setThemeMode(mode: ThemeMode) {
        prefs.edit().putString(KEY_THEME, mode.name).apply()
        _themeMode.value = mode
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
