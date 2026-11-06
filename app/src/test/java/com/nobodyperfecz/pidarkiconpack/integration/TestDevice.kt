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
import org.robolectric.Shadows.shadowOf

/** Android components a test pretends are installed on the device. */
class TestDevice(private val context: Context) {

    private val pm = shadowOf(context.packageManager)

    val launcherQuery: Intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)

    private val launcherFilter =
        IntentFilter(Intent.ACTION_MAIN).apply { addCategory(Intent.CATEGORY_LAUNCHER) }

    private val launcherActivities = mutableMapOf<String, MutableList<ComponentName>>()

    fun installPackage(name: String) {
        pm.installPackage(
            PackageInfo().apply {
                packageName = name
                applicationInfo = ApplicationInfo().apply { packageName = name }
            }
        )
    }

    fun addLauncherActivity(label: String, packageName: String, activity: String) {
        val component = ComponentName(packageName, activity)
        pm.addOrUpdateActivity(
            ActivityInfo().apply {
                this.packageName = packageName
                name = activity
                nonLocalizedLabel = label
                applicationInfo = ApplicationInfo().apply { this.packageName = packageName }
            }
        )
        pm.addIntentFilterForActivity(component, launcherFilter)
        launcherActivities.getOrPut(packageName) { mutableListOf() } += component
    }

    fun removeLauncherActivities(packageName: String) {
        launcherActivities.remove(packageName)?.forEach { pm.removeActivity(it) }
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
