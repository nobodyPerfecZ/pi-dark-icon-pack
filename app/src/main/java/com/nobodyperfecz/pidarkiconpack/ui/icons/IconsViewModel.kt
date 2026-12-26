/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.icons

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nobodyperfecz.pidarkiconpack.data.IconPackRepository
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository
import com.nobodyperfecz.pidarkiconpack.data.model.IconCategory
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.domain.IconRequests
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class IconsUiState(val categories: List<IconCategory> = emptyList(), val query: String = "") {
    /** The icons that match the query, sorted by name. */
    val icons: List<IconItem> =
        categories
            .flatMap { it.icons }
            .filter { it.displayName.contains(query.trim(), ignoreCase = true) }
            .sortedBy { it.displayName.lowercase() }

    fun categoryOf(icon: IconItem): String =
        categories.firstOrNull { icon in it.icons }?.title.orEmpty()
}

class IconsViewModel(
    private val iconPack: IconPackRepository,
    val requests: IconRequests,
    settings: SettingsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(IconsUiState())
    val state: StateFlow<IconsUiState> = _state.asStateFlow()

    val iconShape = settings.iconShape

    init {
        viewModelScope.launch {
            val categories = iconPack.categories()
            _state.update { it.copy(categories = categories) }
        }
    }

    fun onQueryChange(value: String) {
        _state.update { it.copy(query = value) }
    }
}
