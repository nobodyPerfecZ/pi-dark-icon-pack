/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.data.IconPackRepository
import com.nobodyperfecz.pidarkiconpack.data.InstalledAppsRepository
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApps
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.THEMED_ACTIVITY
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.THEMED_PACKAGE
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.UNTHEMED_ACTIVITY
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.UNTHEMED_PACKAGE
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class InstalledAppsRepositoryTest {

    private val context: Context = ApplicationProvider.getApplicationContext()
    private val device = TestDevice(context)
    private val repository = InstalledAppsRepository(context, IconPackRepository(context))

    @Test
    fun appsAreMarkedThemedFromTheAppfilter() = runBlocking {
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        device.addLauncherActivity("Unthemed", UNTHEMED_PACKAGE, UNTHEMED_ACTIVITY)

        val themed = repository.launcherApps().associate { it.label to it.themed }

        assertTrue(themed.getValue("Chrome"))
        assertFalse(themed.getValue("Unthemed"))
    }

    @Test
    fun appsAreSortedByLabelIgnoringCase() = runBlocking {
        device.addLauncherActivity("beta", "org.b", "org.b.Main")
        device.addLauncherActivity("Alpha", "org.a", "org.a.Main")
        device.addLauncherActivity("Gamma", "org.g", "org.g.Main")

        val labels = repository.launcherApps().map { it.label }

        assertEquals(listOf("Alpha", "beta", "Gamma"), labels.filter { it in EXAMPLE_LABELS })
    }

    @Test
    fun thePackItselfIsNeverListed() = runBlocking {
        device.addLauncherActivity("Pack", context.packageName, "${context.packageName}.Main")

        assertTrue(repository.launcherApps().none { it.packageName == context.packageName })
    }

    @Test
    fun appsAreSplitIntoMissingAndCovered() = runBlocking {
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        device.addLauncherActivity("Unthemed", UNTHEMED_PACKAGE, UNTHEMED_ACTIVITY)

        val apps = repository.apps()

        assertEquals(listOf("Unthemed"), apps.missing.map { it.label })
        assertEquals(listOf("Chrome"), apps.covered.map { it.label })
        assertEquals("ic_chrome", apps.covered.single().icon.drawableName)
        assertEquals("Google", apps.covered.single().category)
    }

    @Test
    fun noInstalledAppsIsEmpty() = runBlocking { assertEquals(InstalledApps(), repository.apps()) }

    @Test
    fun anAppWithAnyUnthemedActivityIsMissingAndNotCovered() = runBlocking {
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        device.addLauncherActivity("Chrome Extra", THEMED_PACKAGE, "$THEMED_PACKAGE.Unmapped")

        val apps = repository.apps()

        assertEquals(listOf("Chrome Extra"), apps.missing.map { it.label })
        assertTrue(apps.covered.isEmpty())
    }

    @Test
    fun anAppWithSeveralUnthemedActivitiesIsListedOnce() = runBlocking {
        device.addLauncherActivity("One", "org.one", "org.one.Main")
        device.addLauncherActivity("One Extra", "org.one", "org.one.Extra")

        val app = repository.apps().missing.single()

        assertEquals("One", app.label)
        assertEquals(
            listOf("org.one.Main", "org.one.Extra"),
            app.activities.map { it.activityName },
        )
    }

    private companion object {
        val EXAMPLE_LABELS = setOf("Alpha", "beta", "Gamma")
    }
}
