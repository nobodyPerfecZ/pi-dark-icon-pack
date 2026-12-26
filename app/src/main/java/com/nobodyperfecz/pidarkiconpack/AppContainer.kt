/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack

import android.content.Context
import com.nobodyperfecz.pidarkiconpack.data.IconPackRepository
import com.nobodyperfecz.pidarkiconpack.data.InstalledAppsRepository
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository
import com.nobodyperfecz.pidarkiconpack.domain.IconRequests

/** Holds the app's repositories. */
class AppContainer(context: Context) {
    val appContext: Context = context.applicationContext

    val settings: SettingsRepository by lazy { SettingsRepository(appContext) }
    val iconPack: IconPackRepository by lazy { IconPackRepository(appContext) }
    val installedApps: InstalledAppsRepository by lazy {
        InstalledAppsRepository(appContext, iconPack)
    }
    val requests: IconRequests by lazy { IconRequests(appContext, iconPack, settings) }
}

val Context.appContainer: AppContainer
    get() = (applicationContext as IconPackApplication).container
