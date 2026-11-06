/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.app.Application
import android.content.ComponentName
import android.content.Intent
import android.content.IntentFilter
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.data.ApplyStrategy
import com.nobodyperfecz.pidarkiconpack.data.LauncherCatalog
import com.nobodyperfecz.pidarkiconpack.domain.ApplyResult
import com.nobodyperfecz.pidarkiconpack.domain.LauncherApplier
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Shadows.shadowOf

@RunWith(AndroidJUnit4::class)
class LauncherApplierTest {

    private val context: Application = ApplicationProvider.getApplicationContext()
    private val device = TestDevice(context)

    private fun launcher(id: String) = LauncherCatalog.entries.single { it.id == id }

    @Test
    fun anyInstalledVariantCountsAsTheLauncher() {
        device.installPackage("com.teslacoilsw.launcher.prime")

        assertEquals(
            "com.teslacoilsw.launcher.prime",
            LauncherApplier.installedPackage(context, launcher("nova")),
        )
    }

    @Test
    fun aMissingLauncherIsNotInstalled() {
        assertNull(LauncherApplier.installedPackage(context, launcher("nova")))
    }

    @Test
    fun aMissingLauncherGetsInstructionsWithNothingToOpen() {
        val entry = launcher("nova")

        assertEquals(
            ApplyResult.ShowInstructions(entry.instructionsRes, canOpenLauncher = false),
            LauncherApplier.apply(context, entry),
        )
        assertNull(shadowOf(context).nextStartedActivity)
    }

    @Test
    fun aManualLauncherGetsInstructionsAndStartsNothing() {
        val entry = launcher("lawnchair")
        device.installPackage("app.lawnchair")

        assertEquals(
            ApplyResult.ShowInstructions(entry.instructionsRes, canOpenLauncher = true),
            LauncherApplier.apply(context, entry),
        )
        assertNull(shadowOf(context).nextStartedActivity)
    }

    @Test
    fun aDirectIntentLauncherWithAnActivityIsStarted() {
        device.installPackage("com.teslacoilsw.launcher")
        device.addActivityHandling(
            ComponentName("com.teslacoilsw.launcher", "com.teslacoilsw.launcher.Apply"),
            IntentFilter("com.teslacoilsw.launcher.APPLY_ICON_THEME").apply {
                addCategory(Intent.CATEGORY_DEFAULT)
            },
        )

        assertEquals(ApplyResult.Applied, LauncherApplier.apply(context, launcher("nova")))

        val started = shadowOf(context).nextStartedActivity
        assertEquals("com.teslacoilsw.launcher.APPLY_ICON_THEME", started.action)
        assertTrue(started.flags and Intent.FLAG_ACTIVITY_NEW_TASK != 0)
    }

    @Test
    fun aDirectIntentLauncherWithoutAnActivityGetsABroadcast() {
        device.installPackage("org.adw.launcher")

        assertEquals(ApplyResult.Applied, LauncherApplier.apply(context, launcher("adw")))

        assertEquals(
            listOf("org.adw.launcher.SET_THEME"),
            shadowOf(context).broadcastIntents.map { it.action },
        )
    }

    @Test
    fun everyApplyIntentNamesThePack() {
        val direct = LauncherCatalog.entries.filter { it.strategy == ApplyStrategy.DIRECT_INTENT }
        for (entry in direct) {
            val intent = entry.intentFactory!!("com.example.pack")
            val values = intent.extras!!.keySet().map { intent.getStringExtra(it) }
            assertTrue(entry.id, "com.example.pack" in values)
        }
    }

    @Test
    fun openLauncherStartsItsLaunchActivity() {
        val entry = launcher("lawnchair")
        device.installPackage("app.lawnchair")
        device.addActivityHandling(
            ComponentName("app.lawnchair", "app.lawnchair.Main"),
            IntentFilter(Intent.ACTION_MAIN).apply { addCategory(Intent.CATEGORY_LAUNCHER) },
        )

        LauncherApplier.openLauncher(context, entry)

        assertEquals("app.lawnchair", shadowOf(context).nextStartedActivity.component?.packageName)
    }

    @Test
    fun openLauncherDoesNothingWhenItIsNotInstalled() {
        LauncherApplier.openLauncher(context, launcher("lawnchair"))

        assertNull(shadowOf(context).nextStartedActivity)
    }
}
