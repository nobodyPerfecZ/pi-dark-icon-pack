/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.unit

import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApp
import org.junit.Assert.assertEquals
import org.junit.Test

class ModelsTest {

    private fun app(label: String) = InstalledApp(label, "com.example", "com.example.Main", false)

    @Test
    fun displayNameDropsThePrefixAndCapitalisesEachWord() {
        assertEquals("Google Calendar", IconItem("ic_google_calendar", 1).displayName)
    }

    @Test
    fun displayNameIgnoresRepeatedUnderscores() {
        assertEquals("Foo Bar", IconItem("ic_foo__bar_", 1).displayName)
    }

    @Test
    fun componentJoinsPackageAndActivity() {
        assertEquals("com.example/com.example.Main", app("Example").component)
    }

    @Test
    fun suggestedDrawableNameMatchesTheIconSourceFileNames() {
        assertEquals("ic_google_maps", app("Google Maps").suggestedDrawableName)
    }

    @Test
    fun suggestedDrawableNameCollapsesAndTrimsSeparators() {
        assertEquals("ic_foo_bar", app("  Foo -- Bar! ").suggestedDrawableName)
    }
}
