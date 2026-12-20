/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.request

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nobodyperfecz.pidarkiconpack.data.InstalledAppsRepository
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository
import com.nobodyperfecz.pidarkiconpack.data.model.MissingApp
import com.nobodyperfecz.pidarkiconpack.domain.IconRequestBuilder
import com.nobodyperfecz.pidarkiconpack.domain.IssueRequest
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RequestUiState(
    val apps: List<MissingApp> = emptyList(),
    val query: String = "",
    val loading: Boolean = true,
    val refreshing: Boolean = false,
) {
    /** The apps whose name or package name contains the query. */
    val matches: List<MissingApp> =
        query.trim().let { text ->
            apps.filter {
                it.label.contains(text, ignoreCase = true) ||
                    it.packageName.contains(text, ignoreCase = true)
            }
        }
}

class RequestViewModel(
    private val context: Context,
    private val installedApps: InstalledAppsRepository,
    private val settings: SettingsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(RequestUiState())
    val state: StateFlow<RequestUiState> = _state.asStateFlow()

    val opened: StateFlow<Set<String>> = settings.openedRequests

    private var loadJob: Job? = null

    init {
        refresh()
    }

    /**
     * Reloads the unthemed apps. Called on every resume; [showIndicator] is set only for a
     * pull-to-refresh.
     */
    fun refresh(showIndicator: Boolean = false) {
        if (loadJob?.isActive == true) return
        if (showIndicator) _state.update { it.copy(refreshing = true) }
        loadJob =
            viewModelScope.launch {
                val apps = installedApps.missingApps()
                _state.update { it.copy(apps = apps, loading = false, refreshing = false) }
            }
    }

    fun onQueryChange(value: String) {
        _state.update { it.copy(query = value) }
    }

    /** Remembers that the request for [app] was opened on GitHub. */
    fun onRequestOpened(app: MissingApp) {
        settings.setOpenedRequests(settings.openedRequests.value + app.packageName)
    }

    /** A GitHub issue prefilled with [app] and every unthemed launcher activity it has. */
    fun issueRequest(app: MissingApp): IssueRequest =
        IconRequestBuilder.issueRequest(context, app.activities.first(), app.activities)
}
