/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.data

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import com.nobodyperfecz.pidarkiconpack.data.model.CoverageStats
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApp
import com.nobodyperfecz.pidarkiconpack.data.model.MissingApp
import kotlin.math.roundToInt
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

    /** Counted per package: an app is covered if any of its launcher activities is themed. */
    suspend fun coverage(): CoverageStats {
        val packages = launcherApps().groupBy { it.packageName }.values
        val total = packages.size
        if (total == 0) return CoverageStats.EMPTY
        val drawables =
            packages.mapNotNull { apps -> apps.firstNotNullOfOrNull { it.drawableName } }
        val covered = drawables.size
        return CoverageStats(
            total = total,
            covered = covered,
            missing = total - covered,
            percent = (100f * covered / total).roundToInt(),
            icons = withContext(Dispatchers.IO) { drawables.mapNotNull(pack::icon) },
        )
    }

    /** Every app with unthemed launcher activities, a covered one included. */
    suspend fun missingApps(): List<MissingApp> =
        launcherApps()
            .filterNot { it.themed }
            .groupBy { it.packageName }
            .map { (packageName, activities) -> MissingApp(packageName, activities) }
}
