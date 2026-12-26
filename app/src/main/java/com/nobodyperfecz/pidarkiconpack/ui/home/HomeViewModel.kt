/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nobodyperfecz.pidarkiconpack.data.InstalledAppsRepository
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApps
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeUiState(
    /** Null until they are read. The splash screen waits for them on a cold start. */
    val apps: InstalledApps? = null,
    val refreshing: Boolean = false,
)

class HomeViewModel(private val installedApps: InstalledAppsRepository) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state: StateFlow<HomeUiState> = _state.asStateFlow()

    private var loadJob: Job? = null

    init {
        refresh()
    }

    /**
     * Reloads the installed apps. Called on every resume; [showIndicator] is set only for a
     * pull-to-refresh.
     */
    fun refresh(showIndicator: Boolean = false) {
        if (loadJob?.isActive == true) return
        if (showIndicator) _state.update { it.copy(refreshing = true) }
        loadJob =
            viewModelScope.launch {
                val apps = installedApps.apps()
                _state.update { it.copy(apps = apps, refreshing = false) }
            }
    }
}
