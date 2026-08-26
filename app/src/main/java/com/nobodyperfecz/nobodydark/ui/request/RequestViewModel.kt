package com.nobodyperfecz.nobodydark.ui.request

import android.content.Context
import android.content.Intent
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
    val building: Boolean = false,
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

    /** Builds the zip off the main thread and hands the share intent back for the UI to launch. */
    fun buildRequest(onReady: (Intent) -> Unit) {
        val current = _state.value
        val apps = current.apps.filter { it.component in current.selected }
        if (apps.isEmpty() || current.building) return
        _state.value = current.copy(building = true)
        viewModelScope.launch {
            val intent = runCatching { IconRequestBuilder.build(context, apps) }.getOrNull()
            _state.value = _state.value.copy(building = false)
            if (intent != null) onReady(intent)
        }
    }
}
