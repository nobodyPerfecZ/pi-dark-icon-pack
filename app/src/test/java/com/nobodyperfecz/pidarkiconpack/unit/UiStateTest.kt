package com.nobodyperfecz.pidarkiconpack.unit

import com.nobodyperfecz.pidarkiconpack.data.model.CoverageStats
import com.nobodyperfecz.pidarkiconpack.ui.home.HomeUiState
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UiStateTest {

    @Test
    fun homeIsLoadedOnlyOnceBothNumbersAreIn() {
        assertFalse(HomeUiState().loaded)
        assertFalse(HomeUiState(iconCount = 5).loaded)
        assertFalse(HomeUiState(coverage = CoverageStats.EMPTY).loaded)
        assertTrue(HomeUiState(iconCount = 5, coverage = CoverageStats.EMPTY).loaded)
    }
}
