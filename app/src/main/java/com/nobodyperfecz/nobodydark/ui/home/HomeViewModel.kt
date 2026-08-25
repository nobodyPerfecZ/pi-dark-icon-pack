package com.nobodyperfecz.nobodydark.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nobodyperfecz.nobodydark.data.IconPackRepository
import com.nobodyperfecz.nobodydark.data.InstalledAppsRepository
import com.nobodyperfecz.nobodydark.data.model.CoverageStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeUiState(val iconCount: Int = 0, val coverage: CoverageStats? = null)

class HomeViewModel(
    private val iconPack: IconPackRepository,
    private val installedApps: InstalledAppsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state: StateFlow<HomeUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.value = _state.value.copy(iconCount = iconPack.iconCount())
            // Coverage needs the full appfilter plus a PackageManager query, so it lands second.
            _state.value = _state.value.copy(coverage = installedApps.coverage())
        }
    }
}
