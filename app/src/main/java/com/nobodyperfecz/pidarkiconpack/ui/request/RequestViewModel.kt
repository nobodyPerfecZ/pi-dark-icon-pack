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
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApp
import com.nobodyperfecz.pidarkiconpack.domain.IconRequestBuilder
import com.nobodyperfecz.pidarkiconpack.domain.IssueRequest
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RequestUiState(
    val apps: List<InstalledApp> = emptyList(),
    /** The component of the one app this request is about, or null. */
    val selected: String? = null,
    val loading: Boolean = true,
    val refreshing: Boolean = false,
)

class RequestViewModel(
    private val context: Context,
    private val installedApps: InstalledAppsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(RequestUiState())
    val state: StateFlow<RequestUiState> = _state.asStateFlow()

    private var loadJob: Job? = null

    init {
        refresh()
    }

    /**
     * Reloads the unthemed apps. Called on every resume, so an app installed while the pack was in
     * the background shows up without a restart; [showIndicator] is set only for a pull-to-refresh,
     * so the resume reload stays silent. The selection survives unless that app has since been
     * uninstalled or themed.
     */
    fun refresh(showIndicator: Boolean = false) {
        if (loadJob?.isActive == true) return
        if (showIndicator) _state.update { it.copy(refreshing = true) }
        loadJob =
            viewModelScope.launch {
                val apps = installedApps.missingApps()
                _state.update { current ->
                    current.copy(
                        apps = apps,
                        selected = current.selected?.takeIf { c -> apps.any { it.component == c } },
                        loading = false,
                        refreshing = false,
                    )
                }
            }
    }

    /**
     * One app per request: selecting an app replaces the previous one, tapping it again clears it.
     */
    fun toggle(app: InstalledApp) {
        _state.update {
            it.copy(selected = if (app.component == it.selected) null else app.component)
        }
    }

    /**
     * Clears the selection once the request is open in the browser. Otherwise the app is still
     * selected when the user comes back, and the next tap files the same request a second time.
     */
    fun onRequestSent() {
        _state.update { it.copy(selected = null) }
    }

    /**
     * A GitHub issue prefilled with the selected app, or null if nothing is selected.
     *
     * The list shows one row per launcher activity, but the request is per app: every unthemed
     * activity of the selected package goes along, because a missing one means the icon silently
     * does not apply there.
     */
    fun issueRequest(): IssueRequest? {
        val current = _state.value
        val app = current.apps.find { it.component == current.selected } ?: return null
        val activities = current.apps.filter { it.packageName == app.packageName }
        return IconRequestBuilder.issueRequest(context, app, activities)
    }
}
