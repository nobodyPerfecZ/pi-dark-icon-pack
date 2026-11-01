package com.nobodyperfecz.darkiconpack.unit

import com.nobodyperfecz.darkiconpack.data.model.CoverageStats
import com.nobodyperfecz.darkiconpack.ui.home.HomeUiState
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
