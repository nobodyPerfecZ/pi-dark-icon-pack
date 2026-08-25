package com.nobodyperfecz.nobodydark.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.nobodydark.appContainer
import com.nobodyperfecz.nobodydark.data.ThemeMode
import com.nobodyperfecz.nobodydark.ui.AppRoot
import com.nobodyperfecz.nobodydark.ui.Destination
import com.nobodyperfecz.nobodydark.ui.theme.NobodyDarkTheme

/**
 * The single activity.
 *
 * Its fully-qualified name is part of the icon pack's public contract: every launcher intent filter
 * in AndroidManifest.xml hangs off it, and launchers that have already applied the pack remember it
 * by component. It must stay `com.nobodyperfecz.nobodydark.activities.MainActivity`.
 */
class MainActivity : ComponentActivity() {

    private var startDestination by mutableStateOf(Destination.HOME)

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        startDestination = shortcutDestination(intent)
        val settings = appContainer.settings

        setContent {
            val themeMode by settings.themeMode.collectAsStateWithLifecycle()
            val dark =
                when (themeMode) {
                    ThemeMode.SYSTEM -> isSystemInDarkTheme()
                    ThemeMode.LIGHT -> false
                    ThemeMode.DARK -> true
                }
            NobodyDarkTheme(darkTheme = dark) { AppRoot(startDestination = startDestination) }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        // The activity is singleTop, so a shortcut tap while it is already running lands here.
        setIntent(intent)
        startDestination = shortcutDestination(intent)
    }

    private fun shortcutDestination(intent: Intent?): Destination =
        Destination.fromShortcut(intent?.getStringExtra(EXTRA_DESTINATION)) ?: Destination.HOME

    private companion object {
        /** Set by the launcher shortcuts in res/xml/shortcuts.xml. */
        const val EXTRA_DESTINATION = "nd_destination"
    }
}
