/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.unit

import com.nobodyperfecz.pidarkiconpack.data.ApplyStrategy
import com.nobodyperfecz.pidarkiconpack.data.LauncherCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LauncherCatalogTest {

    private val entries = LauncherCatalog.entries

    @Test
    fun idsAreUnique() {
        assertEquals(entries.size, entries.map { it.id }.distinct().size)
    }

    @Test
    fun noPackageBelongsToTwoLaunchers() {
        val packages = entries.flatMap { it.packages }
        assertEquals(packages.size, packages.distinct().size)
    }

    @Test
    fun everyLauncherHasAPackage() {
        for (entry in entries) assertTrue(entry.id, entry.packages.isNotEmpty())
    }

    @Test
    fun onlyDirectIntentLaunchersCarryAnIntent() {
        for (entry in entries) {
            when (entry.strategy) {
                ApplyStrategy.DIRECT_INTENT -> assertNotNull(entry.id, entry.intentFactory)
                ApplyStrategy.MANUAL -> assertNull(entry.id, entry.intentFactory)
            }
        }
    }
}
