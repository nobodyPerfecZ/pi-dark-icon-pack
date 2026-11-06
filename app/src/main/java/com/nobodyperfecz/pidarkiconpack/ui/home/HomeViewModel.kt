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
    /** Both numbers are in — the splash screen waits for this on a cold start. */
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
        // Coverage needs the full appfilter plus a PackageManager query, so it lands second.
        refresh()
    }

    /**
     * Recounts coverage against the apps installed right now. Called on every resume, so an app
     * installed while the pack was in the background shows up without a restart; [showIndicator] is
     * set only for a pull-to-refresh, so the resume reload stays silent.
     */
    fun refresh(showIndicator: Boolean = false) {
        if (coverageJob?.isActive == true) return
        if (showIndicator) _state.update { it.copy(refreshing = true) }
        coverageJob =
            viewModelScope.launch {
                // Suspend first, then merge into the state as it is *now*: the icon count loads in
                // parallel, and a copy taken before this suspends would write it back as 0.
                val coverage = installedApps.coverage()
                _state.update { it.copy(coverage = coverage, refreshing = false) }
            }
    }
}
