/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.activities

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.splashscreen.SplashScreenViewProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.pidarkiconpack.appContainer
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository
import com.nobodyperfecz.pidarkiconpack.data.ThemeMode
import com.nobodyperfecz.pidarkiconpack.domain.ReapplyReminder
import com.nobodyperfecz.pidarkiconpack.ui.AppRoot
import com.nobodyperfecz.pidarkiconpack.ui.Destination
import com.nobodyperfecz.pidarkiconpack.ui.theme.PiDarkTheme

/**
 * The single activity. Launchers find the pack through its intent filters, so it must stay
 * `com.nobodyperfecz.pidarkiconpack.activities.MainActivity`.
 */
class MainActivity : ComponentActivity() {

    private var startDestination by mutableStateOf(Destination.HOME)

    /** Set when the update notification opened the app, cleared once Home has acted on it. */
    private var reapplyRequested by mutableStateOf(false)

    /** Holds the splash until Home has its numbers. */
    private var keepSplash = true

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(SettingsRepository.localizedContext(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splash = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        startDestination = shortcutDestination(intent)
        reapplyRequested = intent.getBooleanExtra(ReapplyReminder.EXTRA_REAPPLY, false)
        val settings = appContainer.settings
        // A language change recreates the activity; the repository outlives it and may be stale.
        settings.refreshLanguage()

        // A shortcut to another tab and a recreate have nothing to wait for. A recreate shows no
        // splash, but the condition would still hold back the first frame until the timeout.
        if (startDestination != Destination.HOME || savedInstanceState != null) keepSplash = false
        window.decorView.postDelayed({ keepSplash = false }, SPLASH_TIMEOUT_MS)
        splash.setKeepOnScreenCondition { keepSplash }
        splash.setOnExitAnimationListener(::animateSplashExit)

        setContent {
            val themeMode by settings.themeMode.collectAsStateWithLifecycle()
            val dark =
                when (themeMode) {
                    ThemeMode.SYSTEM -> isSystemInDarkTheme()
                    ThemeMode.LIGHT -> false
                    ThemeMode.DARK -> true
                }
            PiDarkTheme(darkTheme = dark) {
                AppRoot(
                    startDestination = startDestination,
                    onHomeLoaded = { keepSplash = false },
                    reapplyRequested = reapplyRequested,
                    onReapplyHandled = ::onReapplyHandled,
                )
            }
        }
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        // `locale` is handled in place, so a change from the system's app-language screen lands
        // here rather than in onCreate.
        appContainer.settings.refreshLanguage()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        // The activity is singleTop, so a shortcut tap while it is already running lands here.
        setIntent(intent)
        startDestination = shortcutDestination(intent)
        reapplyRequested = intent.getBooleanExtra(ReapplyReminder.EXTRA_REAPPLY, false)
    }

    /** Drops the extra too, so a recreate does not apply the pack a second time. */
    private fun onReapplyHandled() {
        reapplyRequested = false
        intent.removeExtra(ReapplyReminder.EXTRA_REAPPLY)
    }

    /** Shrinks the icon and fades the splash out, so Home is revealed rather than cut to. */
    private fun animateSplashExit(provider: SplashScreenViewProvider) {
        // iconView throws when the splash has no icon, e.g. on a launch from a notification.
        runCatching { provider.iconView }
            .getOrNull()
            ?.animate()
            ?.scaleX(SPLASH_EXIT_ICON_SCALE)
            ?.scaleY(SPLASH_EXIT_ICON_SCALE)
            ?.setDuration(SPLASH_EXIT_MS)
            ?.start()
        provider.view
            .animate()
            .alpha(0f)
            .setDuration(SPLASH_EXIT_MS)
            .withEndAction { provider.remove() }
            .start()
    }

    private fun shortcutDestination(intent: Intent?): Destination =
        Destination.fromShortcut(intent?.getStringExtra(EXTRA_DESTINATION)) ?: Destination.HOME

    private companion object {
        /** Set by the launcher shortcuts in res/xml/shortcuts.xml. */
        const val EXTRA_DESTINATION = "nd_destination"

        const val SPLASH_TIMEOUT_MS = 1000L
        const val SPLASH_EXIT_MS = 300L
        const val SPLASH_EXIT_ICON_SCALE = 0.6f
    }
}
