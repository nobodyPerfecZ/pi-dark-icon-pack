/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.data

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import com.nobodyperfecz.pidarkiconpack.data.model.CoveredApp
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApp
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApps
import com.nobodyperfecz.pidarkiconpack.data.model.MissingApp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Diffs the launcher activities installed on this device against the pack's appfilter.
 *
 * Needs the MAIN/LAUNCHER entry of `<queries>` in AndroidManifest.xml: without it, API 30+ returns
 * only a subset from [PackageManager.queryIntentActivities].
 */
class InstalledAppsRepository(private val context: Context, private val pack: IconPackRepository) {

    suspend fun launcherApps(): List<InstalledApp> =
        withContext(Dispatchers.IO) {
            val themed = pack.componentDrawables()
            val pm = context.packageManager
            val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
            val ownPackage = context.packageName

            @Suppress("DEPRECATION")
            pm.queryIntentActivities(intent, 0)
                .asSequence()
                .filter { it.activityInfo.packageName != ownPackage }
                .map { info ->
                    val drawable =
                        themed["${info.activityInfo.packageName}/${info.activityInfo.name}"]
                    InstalledApp(
                        label = info.loadLabel(pm).toString(),
                        packageName = info.activityInfo.packageName,
                        activityName = info.activityInfo.name,
                        themed = drawable != null,
                        drawableName = drawable,
                    )
                }
                .sortedBy { it.label.lowercase() }
                .toList()
        }

    /** One entry per package. An app with any unthemed launcher activity is missing. */
    suspend fun apps(): InstalledApps =
        withContext(Dispatchers.IO) {
            val missing = mutableListOf<MissingApp>()
            val covered = mutableListOf<CoveredApp>()
            for ((packageName, activities) in launcherApps().groupBy { it.packageName }) {
                val unthemed = activities.filterNot { it.themed }
                if (unthemed.isNotEmpty()) {
                    missing += MissingApp(packageName, unthemed)
                } else {
                    activities
                        .firstNotNullOfOrNull { app -> app.drawableName?.let(pack::icon) }
                        ?.let { icon ->
                            covered +=
                                CoveredApp(
                                    packageName,
                                    activities.first().label,
                                    icon,
                                    pack.categoryOf(icon),
                                )
                        }
                }
            }
            InstalledApps(missing, covered)
        }
}
