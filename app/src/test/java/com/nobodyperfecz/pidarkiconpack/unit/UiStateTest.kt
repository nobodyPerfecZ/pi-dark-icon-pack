/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.unit

import com.nobodyperfecz.pidarkiconpack.data.model.CoveredApp
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApps
import com.nobodyperfecz.pidarkiconpack.data.model.MissingApp
import com.nobodyperfecz.pidarkiconpack.ui.request.RequestUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UiStateTest {

    private val chrome =
        CoveredApp("com.android.chrome", "Chrome", IconItem("ic_chrome", 1), "Google")

    private fun percent(covered: Int, missing: Int): Int =
        InstalledApps(
                missing = List(missing) { MissingApp("org.missing$it", emptyList()) },
                covered = List(covered) { chrome },
            )
            .percent

    @Test
    fun theCoveredShareIsRounded() {
        assertEquals(33, percent(covered = 1, missing = 2))
        assertEquals(0, percent(covered = 0, missing = 0))
    }

    @Test
    fun theCoveredShareNeverRoundsToAllOrNothing() {
        assertEquals(100, percent(covered = 500, missing = 0))
        assertEquals(99, percent(covered = 500, missing = 1))
        assertEquals(1, percent(covered = 1, missing = 500))
        assertEquals(0, percent(covered = 0, missing = 1))
    }

    @Test
    fun coveredAppsAreFoundByNameAndPackage() {
        val state = RequestUiState(apps = InstalledApps(covered = listOf(chrome)))

        assertEquals(listOf(chrome), state.copy(query = " CHROME ").covered)
        assertEquals(listOf(chrome), state.copy(query = "com.android").covered)
        assertTrue(state.copy(query = "spotify").covered.isEmpty())
    }
}
