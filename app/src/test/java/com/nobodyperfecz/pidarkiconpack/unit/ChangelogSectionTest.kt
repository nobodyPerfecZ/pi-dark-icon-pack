/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.unit

import com.nobodyperfecz.pidarkiconpack.ui.about.changelogSection
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ChangelogSectionTest {

    private val entries = listOf("1.0.2", "• New icon: B.", "• Fixed C.", "1.0.1", "• New icon: A.")

    @Test
    fun onlyTheBulletsOfTheVersionAreTaken() {
        assertEquals(listOf("• New icon: B.", "• Fixed C."), changelogSection(entries, "1.0.2"))
        assertEquals(listOf("• New icon: A."), changelogSection(entries, "1.0.1"))
    }

    @Test
    fun aVersionWithoutAnEntryHasNoBullets() {
        assertTrue(changelogSection(entries, "1.0.3").isEmpty())
    }
}
