package com.nobodyperfecz.darkiconpack.unit

import com.nobodyperfecz.darkiconpack.data.ThemeMode
import com.nobodyperfecz.darkiconpack.util.IconShape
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
