/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ActivityInfo
import android.content.pm.ApplicationInfo
import android.content.pm.PackageInfo
import android.content.pm.ResolveInfo
import org.robolectric.Shadows.shadowOf

/** Android components a test pretends are installed on the device. */
class TestDevice(private val context: Context) {

    private val pm = shadowOf(context.packageManager)

    val launcherQuery: Intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)

    fun installPackage(name: String) {
        pm.installPackage(
            PackageInfo().apply {
                packageName = name
                applicationInfo = ApplicationInfo().apply { packageName = name }
            }
        )
    }

    fun addLauncherActivity(label: String, packageName: String, activity: String) {
        val info =
            ResolveInfo().apply {
                nonLocalizedLabel = label
                activityInfo =
                    ActivityInfo().apply {
                        this.packageName = packageName
                        name = activity
                        applicationInfo = ApplicationInfo().apply { this.packageName = packageName }
                    }
            }
        pm.addResolveInfoForIntent(launcherQuery, info)
    }

    fun removeLauncherActivities(packageName: String) {
        pm.removeResolveInfosForIntent(launcherQuery, packageName)
    }

    fun addActivityHandling(component: ComponentName, filter: IntentFilter) {
        pm.addActivityIfNotPresent(component)
        pm.addIntentFilterForActivity(component, filter)
    }

    companion object {
        /** Themed by the pack: both are in `appfilter.xml`. */
        const val THEMED_PACKAGE = "com.android.chrome"
        const val THEMED_ACTIVITY = "com.android.chrome.Main"

        const val UNTHEMED_PACKAGE = "org.example.unthemed"
        const val UNTHEMED_ACTIVITY = "org.example.unthemed.Main"
    }
}
