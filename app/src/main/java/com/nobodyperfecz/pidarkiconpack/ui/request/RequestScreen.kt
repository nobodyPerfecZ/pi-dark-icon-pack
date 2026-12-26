/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.request

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.model.CoveredApp
import com.nobodyperfecz.pidarkiconpack.data.model.MissingApp
import com.nobodyperfecz.pidarkiconpack.ui.components.AppIcon
import com.nobodyperfecz.pidarkiconpack.ui.components.GridCell
import com.nobodyperfecz.pidarkiconpack.ui.components.IconSheet
import com.nobodyperfecz.pidarkiconpack.ui.components.MissingAppSheet
import com.nobodyperfecz.pidarkiconpack.ui.components.PackIcon
import com.nobodyperfecz.pidarkiconpack.ui.components.SearchableGrid
import com.nobodyperfecz.pidarkiconpack.ui.components.rememberRequestFailed

/** The apps without an icon, or once there are none, the covered ones to request a change for. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestScreen(viewModel: RequestViewModel, contentPadding: PaddingValues) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val opened by viewModel.requests.opened.collectAsStateWithLifecycle()
    val shape by viewModel.iconShape.collectAsStateWithLifecycle()
    var shownMissing by remember { mutableStateOf<MissingApp?>(null) }
    var shownCovered by remember { mutableStateOf<CoveredApp?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }
    val onFailed = rememberRequestFailed(snackbarHostState)

    LifecycleResumeEffect(viewModel) {
        viewModel.refresh()
        onPauseOrDispose {}
    }

    Box(modifier = Modifier.fillMaxSize().padding(contentPadding)) {
        PullToRefreshBox(
            isRefreshing = state.refreshing,
            onRefresh = { viewModel.refresh(showIndicator = true) },
            modifier = Modifier.fillMaxSize(),
        ) {
            if (state.loading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                val nothingMissing = state.apps.missing.isEmpty()
                SearchableGrid(
                    isEmpty =
                        if (nothingMissing) state.covered.isEmpty() else state.missing.isEmpty(),
                    query = state.query,
                    onQueryChange = viewModel::onQueryChange,
                    searchHint = stringResource(R.string.search_hint),
                    noResults = stringResource(R.string.search_no_results),
                    filterKey = state.query,
                ) {
                    if (nothingMissing) {
                        items(state.covered, key = { it.packageName }) { app ->
                            GridCell(name = app.label, onClick = { shownCovered = app }) {
                                PackIcon(app.icon, shape, it)
                            }
                        }
                    } else {
                        items(state.missing, key = { it.packageName }) { app ->
                            GridCell(
                                name = app.label,
                                onClick = { shownMissing = app },
                                note =
                                    if (app.packageName in opened) {
                                        { OpenedNote() }
                                    } else {
                                        null
                                    },
                            ) {
                                AppIcon(app.packageName, it)
                            }
                        }
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp),
        )
    }

    shownMissing?.let { app ->
        MissingAppSheet(app, viewModel.requests, onFailed, onDismiss = { shownMissing = null })
    }
    shownCovered?.let { app ->
        IconSheet(
            icon = app.icon,
            title = app.label,
            status = stringResource(R.string.request_status_covered),
            shape = shape,
            requests = viewModel.requests,
            onFailed = onFailed,
            onDismiss = { shownCovered = null },
        )
    }
}

@Composable
private fun OpenedNote() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = stringResource(R.string.request_opened),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Icon(
            painter = painterResource(R.drawable.ic_check),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(16.dp),
        )
    }
}
