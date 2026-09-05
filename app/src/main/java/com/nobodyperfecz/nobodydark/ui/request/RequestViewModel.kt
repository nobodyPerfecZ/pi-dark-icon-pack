package com.nobodyperfecz.nobodydark.ui.request

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nobodyperfecz.nobodydark.data.InstalledAppsRepository
import com.nobodyperfecz.nobodydark.data.model.InstalledApp
import com.nobodyperfecz.nobodydark.domain.IconRequestBuilder
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class RequestUiState(
    val apps: List<InstalledApp> = emptyList(),
    val selected: Set<String> = emptySet(),
    val loading: Boolean = true,
)

class RequestViewModel(
    private val context: Context,
    private val installedApps: InstalledAppsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(RequestUiState())
    val state: StateFlow<RequestUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.value = _state.value.copy(apps = installedApps.missingApps(), loading = false)
        }
    }

    fun toggle(app: InstalledApp) {
        val selected = _state.value.selected
        _state.value =
            _state.value.copy(
                selected =
                    if (app.component in selected) selected - app.component
                    else selected + app.component
            )
    }

    fun toggleAll() {
        val current = _state.value
        val all = current.apps.map { it.component }.toSet()
        _state.value =
            current.copy(selected = if (current.selected.size == all.size) emptySet() else all)
    }

    /**
     * The URL of a GitHub issue prefilled with the selected apps, or null if nothing is selected.
     * Cheap enough to build on the main thread — it is a few kilobytes of string formatting, with
     * none of the bitmap encoding the old zip needed.
     */
    fun issueUrl(): String? {
        val current = _state.value
        val apps = current.apps.filter { it.component in current.selected }
        if (apps.isEmpty()) return null
        return IconRequestBuilder.issueUrl(context, apps)
    }
}
