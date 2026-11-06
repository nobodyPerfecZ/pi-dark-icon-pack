/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.unit

import com.nobodyperfecz.pidarkiconpack.data.ThemeMode
import com.nobodyperfecz.pidarkiconpack.util.IconShape
import org.junit.Assert.assertEquals
import org.junit.Test

class PreferenceParsingTest {

    @Test
    fun themeModeReadsItsStoredName() {
        assertEquals(ThemeMode.LIGHT, ThemeMode.fromName("LIGHT"))
    }

    @Test
    fun themeModeDefaultsToDarkForAMissingOrStaleValue() {
        assertEquals(ThemeMode.DARK, ThemeMode.fromName(null))
        assertEquals(ThemeMode.DARK, ThemeMode.fromName("SEPIA"))
    }

    @Test
    fun iconShapeReadsItsStoredName() {
        assertEquals(IconShape.TEARDROP, IconShape.fromName("TEARDROP"))
    }

    @Test
    fun iconShapeDefaultsToCircleForAMissingOrStaleValue() {
        assertEquals(IconShape.CIRCLE, IconShape.fromName(null))
        assertEquals(IconShape.CIRCLE, IconShape.fromName("HEXAGON"))
    }
}
