/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.IconPackApplication
import com.nobodyperfecz.pidarkiconpack.fixture.UnthemedActivity
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/** The repositories against the real PackageManager and the resources of the installed build. */
@RunWith(AndroidJUnit4::class)
class DeviceInstalledAppsTest {

    private val application = ApplicationProvider.getApplicationContext<IconPackApplication>()
    private val container = application.container

    @Test
    fun anAppFromAnotherPackageIsVisibleAndUnthemed() = runBlocking {
        val fixture =
            container.installedApps.launcherApps().firstOrNull {
                it.component == UnthemedActivity.COMPONENT
            }

        assertNotNull(fixture)
        assertEquals(UnthemedActivity.LABEL, fixture!!.label)
        assertFalse(fixture.themed)
    }

    @Test
    fun thePackDoesNotCountItself() = runBlocking {
        val packages = container.installedApps.launcherApps().map { it.packageName }

        assertFalse(application.packageName in packages)
    }

    @Test
    fun everyAppIsEitherMissingOrCovered() = runBlocking {
        val apps = container.installedApps.apps()
        val packages = container.installedApps.launcherApps().map { it.packageName }

        assertEquals(
            packages.distinct().sorted(),
            (apps.missing.map { it.packageName } + apps.covered.map { it.packageName }).sorted(),
        )
    }

    @Test
    fun everyIconDecodesOnThisDevice() = runBlocking {
        val icons = container.iconPack.categories().flatMap { it.icons }

        assertTrue(icons.isNotEmpty())
        for (icon in icons) {
            assertNotNull(icon.drawableName, application.getDrawable(icon.resId))
        }
    }
}
