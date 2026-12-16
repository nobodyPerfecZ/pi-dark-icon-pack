/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nobodyperfecz.pidarkiconpack.data.IconPackRepository
import com.nobodyperfecz.pidarkiconpack.data.InstalledAppsRepository
import com.nobodyperfecz.pidarkiconpack.data.model.CoverageStats
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeUiState(
    val iconCount: Int = 0,
    val coverage: CoverageStats? = null,
    val refreshing: Boolean = false,
) {
    /** Both numbers are in. The splash screen waits for this on a cold start. */
    val loaded: Boolean
        get() = iconCount > 0 && coverage != null
}

class HomeViewModel(
    private val iconPack: IconPackRepository,
    private val installedApps: InstalledAppsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state: StateFlow<HomeUiState> = _state.asStateFlow()

    private var coverageJob: Job? = null

    init {
        viewModelScope.launch {
            val count = iconPack.iconCount()
            _state.update { it.copy(iconCount = count) }
        }
        refresh()
    }

    /**
     * Recounts coverage against the installed apps. Called on every resume; [showIndicator] is set
     * only for a pull-to-refresh.
     */
    fun refresh(showIndicator: Boolean = false) {
        if (coverageJob?.isActive == true) return
        if (showIndicator) _state.update { it.copy(refreshing = true) }
        coverageJob =
            viewModelScope.launch {
                // Merge after suspending: the icon count loads in parallel.
                val coverage = installedApps.coverage()
                _state.update { it.copy(coverage = coverage, refreshing = false) }
            }
    }
}
