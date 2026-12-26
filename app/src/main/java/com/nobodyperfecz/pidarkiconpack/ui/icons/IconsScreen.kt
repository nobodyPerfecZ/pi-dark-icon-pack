/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.icons

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.ui.components.GridCell
import com.nobodyperfecz.pidarkiconpack.ui.components.IconSheet
import com.nobodyperfecz.pidarkiconpack.ui.components.PackIcon
import com.nobodyperfecz.pidarkiconpack.ui.components.SearchableGrid
import com.nobodyperfecz.pidarkiconpack.ui.components.rememberRequestFailed

@Composable
fun IconsScreen(viewModel: IconsViewModel, contentPadding: PaddingValues) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val shape by viewModel.iconShape.collectAsStateWithLifecycle()
    var preview by remember { mutableStateOf<IconItem?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }
    val onFailed = rememberRequestFailed(snackbarHostState)

    Box(modifier = Modifier.fillMaxSize().padding(contentPadding)) {
        // Nothing to show while the list is still being read.
        if (state.categories.isNotEmpty()) {
            SearchableGrid(
                isEmpty = state.icons.isEmpty(),
                query = state.query,
                onQueryChange = viewModel::onQueryChange,
                searchHint = stringResource(R.string.search_hint),
                noResults = stringResource(R.string.search_no_results),
                filterKey = state.query,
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
        IconSheet(
            icon = icon,
            title = icon.displayName,
            status = state.categoryOf(icon),
            shape = shape,
            requests = viewModel.requests,
            onFailed = onFailed,
            onDismiss = { preview = null },
        )
    }
}
