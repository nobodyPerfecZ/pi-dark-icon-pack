/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.icons

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nobodyperfecz.pidarkiconpack.data.IconPackRepository
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository
import com.nobodyperfecz.pidarkiconpack.data.model.IconCategory
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.domain.IconChangeRequestBuilder
import com.nobodyperfecz.pidarkiconpack.domain.IssueRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IconsViewModel(
    private val context: Context,
    private val iconPack: IconPackRepository,
    settings: SettingsRepository,
) : ViewModel() {

    private val allCategories = MutableStateFlow<List<IconCategory>>(emptyList())

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    val iconShape = settings.iconShape

    /** Categories with every icon filtered by the search query; empty categories drop out. */
    val categories: StateFlow<List<IconCategory>> =
        combine(allCategories, _query) { categories, query ->
                if (query.isBlank()) {
                    categories
                } else {
                    categories
                        .map { category ->
                            category.copy(
                                icons =
                                    category.icons.filter {
                                        it.displayName.contains(query, ignoreCase = true)
                                    }
                            )
                        }
                        .filter { it.icons.isNotEmpty() }
                }
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        viewModelScope.launch { allCategories.value = iconPack.categories() }
    }

    fun onQueryChange(value: String) {
        _query.value = value
    }

    /** A GitHub issue asking for [icon] to be retraced, with every app it themes. */
    suspend fun changeRequest(icon: IconItem): IssueRequest =
        IconChangeRequestBuilder.issueRequest(
            context,
            icon,
            iconPack.componentsFor(icon.drawableName),
        )
}
