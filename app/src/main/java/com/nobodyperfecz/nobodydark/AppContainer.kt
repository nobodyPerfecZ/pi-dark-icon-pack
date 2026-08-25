package com.nobodyperfecz.nobodydark

import android.content.Context
import com.nobodyperfecz.nobodydark.data.IconPackRepository
import com.nobodyperfecz.nobodydark.data.InstalledAppsRepository
import com.nobodyperfecz.nobodydark.data.SettingsRepository

/**
 * Hand-rolled dependency holder. The app has three repositories and no tests, so a DI framework
 * would be more moving parts than it removes.
 */
class AppContainer(context: Context) {
    val appContext: Context = context.applicationContext

    val settings: SettingsRepository by lazy { SettingsRepository(appContext) }
    val iconPack: IconPackRepository by lazy { IconPackRepository(appContext) }
    val installedApps: InstalledAppsRepository by lazy {
        InstalledAppsRepository(appContext, iconPack)
    }
}

val Context.appContainer: AppContainer
    get() = (applicationContext as IconPackApplication).container
