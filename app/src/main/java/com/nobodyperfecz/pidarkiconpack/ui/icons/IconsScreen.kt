/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.icons

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.ui.components.AppSheet
import com.nobodyperfecz.pidarkiconpack.ui.components.GridCell
import com.nobodyperfecz.pidarkiconpack.ui.components.PackIcon
import com.nobodyperfecz.pidarkiconpack.ui.components.RequestDetails
import com.nobodyperfecz.pidarkiconpack.ui.components.SearchableGrid
import com.nobodyperfecz.pidarkiconpack.ui.components.WideButton
import com.nobodyperfecz.pidarkiconpack.util.openIssueRequest
import kotlinx.coroutines.launch

@Composable
fun IconsScreen(viewModel: IconsViewModel, contentPadding: PaddingValues) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val shape by viewModel.iconShape.collectAsStateWithLifecycle()
    var preview by remember { mutableStateOf<IconItem?>(null) }
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val failedMessage = stringResource(R.string.request_send_failed)

    Box(modifier = Modifier.fillMaxSize().padding(contentPadding)) {
        // Nothing to show while the list is still being read, not even a zero.
        if (state.categories.isNotEmpty()) {
            SearchableGrid(
                count = state.icons.size,
                countText = countText(state),
                query = state.query,
                onQueryChange = viewModel::onQueryChange,
                searchHint = stringResource(R.string.icons_search_hint),
                noResults = stringResource(R.string.icons_no_results),
                filterKey = state.category to state.query,
                filters = { CategoryChips(state, viewModel::onCategoryChange) },
            ) {
                items(state.icons, key = { it.drawableName }) { icon ->
                    GridCell(name = icon.displayName, onClick = { preview = icon }) {
                        PackIcon(icon, shape, it)
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp),
        )
    }

    preview?.let { icon ->
        val components by
            produceState<List<String>?>(null, icon) { value = viewModel.components(icon) }
        AppSheet(
            title = icon.displayName,
            status = state.categoryOf(icon),
            onDismiss = { preview = null },
            icon = { PackIcon(icon, shape, it) },
            button = { close ->
                WideButton(
                    text = stringResource(R.string.icons_request_change),
                    iconRes = R.drawable.ic_open_in_new,
                    onClick = {
                        close()
                        scope.launch {
                            if (!context.openIssueRequest(viewModel.changeRequest(icon))) {
                                snackbarHostState.showSnackbar(failedMessage)
                            }
                        }
                    },
                )
            },
        ) {
            components?.let { RequestDetails(it) }
        }
    }
}

@Composable
private fun countText(state: IconsUiState): String {
    val count = state.icons.size
    val query = state.query.trim()
    val category = state.category
    return when {
        query.isNotEmpty() && category != null ->
            pluralStringResource(R.plurals.icons_count_query_category, count, query, category)
        query.isNotEmpty() -> pluralStringResource(R.plurals.icons_count_query, count, query)
        category != null -> pluralStringResource(R.plurals.icons_count_category, count, category)
        else -> pluralStringResource(R.plurals.icons_count, count)
    }
}

@Composable
private fun CategoryChips(state: IconsUiState, onPick: (String?) -> Unit) {
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        for (category in listOf(null) + state.categories.map { it.title }) {
            val selected = category == state.category
            val requester = remember { BringIntoViewRequester() }
            LaunchedEffect(selected) { if (selected) requester.bringIntoView() }
            FilterChip(
                selected = selected,
                onClick = { onPick(category) },
                label = { Text(category ?: stringResource(R.string.icons_all)) },
                leadingIcon =
                    if (selected) {
                        {
                            Icon(
                                painter = painterResource(R.drawable.ic_check),
                                contentDescription = null,
                                modifier = Modifier.size(FilterChipDefaults.IconSize),
                            )
                        }
                    } else {
                        null
                    },
                colors =
                    FilterChipDefaults.filterChipColors(
                        labelColor = MaterialTheme.colorScheme.onSurface,
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                        selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary,
                    ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.bringIntoViewRequester(requester),
            )
        }
    }
}
