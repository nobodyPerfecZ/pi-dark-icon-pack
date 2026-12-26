/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.request

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nobodyperfecz.pidarkiconpack.data.InstalledAppsRepository
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository
import com.nobodyperfecz.pidarkiconpack.data.model.CoveredApp
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApps
import com.nobodyperfecz.pidarkiconpack.data.model.MissingApp
import com.nobodyperfecz.pidarkiconpack.domain.IconRequests
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RequestUiState(
    val apps: InstalledApps = InstalledApps(),
    val query: String = "",
    val loading: Boolean = true,
    val refreshing: Boolean = false,
) {
    /** The apps without an icon whose name or package name contains the query. */
    val missing: List<MissingApp> = apps.missing.filter { matches(it.label, it.packageName) }

    /** The same for the apps that have one. */
    val covered: List<CoveredApp> = apps.covered.filter { matches(it.label, it.packageName) }

    private fun matches(vararg texts: String): Boolean =
        texts.any { it.contains(query.trim(), ignoreCase = true) }
}

class RequestViewModel(
    private val installedApps: InstalledAppsRepository,
    val requests: IconRequests,
    settings: SettingsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(RequestUiState())
    val state: StateFlow<RequestUiState> = _state.asStateFlow()

    val iconShape = settings.iconShape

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
                _state.update { it.copy(apps = apps, loading = false, refreshing = false) }
            }
    }

    fun onQueryChange(value: String) {
        _state.update { it.copy(query = value) }
    }
}
