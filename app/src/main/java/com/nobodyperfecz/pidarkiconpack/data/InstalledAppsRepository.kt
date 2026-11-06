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
import kotlin.math.roundToInt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Diffs the launcher activities installed on this device against the pack's appfilter.
 *
 * This is the source of both the start page's coverage percentage and the icon-request list, so the
 * two can never disagree. The `<queries>` element in AndroidManifest.xml is load-bearing here: on
 * API 30+ without it, [PackageManager.queryIntentActivities] returns a filtered subset and the
 * coverage number silently collapses.
 */
class InstalledAppsRepository(private val context: Context, private val pack: IconPackRepository) {

    suspend fun launcherApps(): List<InstalledApp> =
        withContext(Dispatchers.IO) {
            val themed = pack.themedComponents()
            val pm = context.packageManager
            val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
            val ownPackage = context.packageName

            @Suppress("DEPRECATION")
            pm.queryIntentActivities(intent, 0)
                .asSequence()
                .filter { it.activityInfo.packageName != ownPackage }
                .map { info ->
                    InstalledApp(
                        label = info.loadLabel(pm).toString(),
                        packageName = info.activityInfo.packageName,
                        activityName = info.activityInfo.name,
                        themed =
                            themed.contains(
                                "${info.activityInfo.packageName}/${info.activityInfo.name}"
                            ),
                    )
                }
                .sortedBy { it.label.lowercase() }
                .toList()
        }

    /**
     * Coverage is counted per *package*, not per activity: an app counts as covered if any one of
     * its launcher activities is themed. Changing this changes the headline number on the start
     * page.
     */
    suspend fun coverage(): CoverageStats {
        val apps = launcherApps()
        val coveredByPackage = mutableMapOf<String, Boolean>()
        for (app in apps) {
            coveredByPackage.merge(app.packageName, app.themed) { a, b -> a || b }
        }
        val total = coveredByPackage.size
        if (total == 0) return CoverageStats.EMPTY
        val covered = coveredByPackage.count { it.value }
        return CoverageStats(
            total = total,
            covered = covered,
            missing = total - covered,
            percent = (100f * covered / total).roundToInt(),
        )
    }

    /** The apps an icon request would be about — unthemed launcher activities. */
    suspend fun missingApps(): List<InstalledApp> = launcherApps().filterNot { it.themed }
}
