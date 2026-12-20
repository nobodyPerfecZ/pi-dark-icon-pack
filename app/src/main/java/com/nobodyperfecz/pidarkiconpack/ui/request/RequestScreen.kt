/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.request

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.model.MissingApp
import com.nobodyperfecz.pidarkiconpack.ui.components.AppSheet
import com.nobodyperfecz.pidarkiconpack.ui.components.FigureText
import com.nobodyperfecz.pidarkiconpack.ui.components.GridCell
import com.nobodyperfecz.pidarkiconpack.ui.components.RequestDetails
import com.nobodyperfecz.pidarkiconpack.ui.components.SearchableGrid
import com.nobodyperfecz.pidarkiconpack.ui.components.WideButton
import com.nobodyperfecz.pidarkiconpack.util.openIssueRequest
import com.nobodyperfecz.pidarkiconpack.util.toImageBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestScreen(
    viewModel: RequestViewModel,
    contentPadding: PaddingValues,
    onOpenIcons: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val opened by viewModel.opened.collectAsStateWithLifecycle()
    var shown by remember { mutableStateOf<MissingApp?>(null) }
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val failedMessage = stringResource(R.string.request_send_failed)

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
            when {
                state.loading ->
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                state.apps.isEmpty() -> NothingMissing(onOpenIcons)
                else ->
                    SearchableGrid(
                        count = state.matches.size,
                        countText = countText(state),
                        query = state.query,
                        onQueryChange = viewModel::onQueryChange,
                        searchHint = stringResource(R.string.request_search_hint),
                        noResults = stringResource(R.string.request_no_results),
                        filterKey = state.query,
                    ) {
                        items(state.matches, key = { it.packageName }) { app ->
                            GridCell(
                                name = app.label,
                                onClick = { shown = app },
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

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp),
        )
    }

    shown?.let { app ->
        // Read once, so the text does not change while the sheet slides away.
        val wasOpened = remember(app) { app.packageName in opened }
        AppSheet(
            title = app.label,
            status =
                stringResource(
                    if (wasOpened) R.string.request_status_opened
                    else R.string.request_status_missing
                ),
            onDismiss = { shown = null },
            icon = { AppIcon(app.packageName, it) },
            button = { close ->
                WideButton(
                    text =
                        stringResource(
                            if (wasOpened) R.string.request_send_again else R.string.request_send
                        ),
                    iconRes = R.drawable.ic_open_in_new,
                    onClick = {
                        close()
                        if (context.openIssueRequest(viewModel.issueRequest(app))) {
                            viewModel.onRequestOpened(app)
                        } else {
                            scope.launch { snackbarHostState.showSnackbar(failedMessage) }
                        }
                    },
                )
            },
        ) {
            RequestDetails(app.activities.map { it.component })
        }
    }
}

@Composable
private fun countText(state: RequestUiState): String {
    val count = state.matches.size
    val query = state.query.trim()
    return if (query.isEmpty()) pluralStringResource(R.plurals.request_count, count)
    else pluralStringResource(R.plurals.request_count_query, count, query)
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

/** The app's own icon, loaded off the main thread. An empty disc holds its place until then. */
@Composable
private fun AppIcon(packageName: String, modifier: Modifier = Modifier) {
    val pm = LocalContext.current.packageManager
    val icon by
        produceState<ImageBitmap?>(null, packageName) {
            value =
                withContext(Dispatchers.IO) {
                    runCatching { pm.getApplicationIcon(packageName).toImageBitmap(APP_ICON_PX) }
                        .getOrNull()
                }
        }
    val bitmap = icon
    if (bitmap != null) {
        Image(bitmap = bitmap, contentDescription = null, modifier = modifier)
    } else {
        Box(modifier.background(MaterialTheme.colorScheme.surfaceContainerHigh, CircleShape))
    }
}

/** Scrollable only so pull-to-refresh works. */
@Composable
private fun NothingMissing(onOpenIcons: () -> Unit) {
    Box(contentAlignment = Alignment.CenterStart, modifier = Modifier.fillMaxSize()) {
        Column(
            modifier =
                Modifier.verticalScroll(rememberScrollState())
                    .widthIn(max = 560.dp)
                    .padding(horizontal = 16.dp, vertical = 24.dp)
        ) {
            // Half the width as the font size leaves the figure a margin on every phone.
            BoxWithConstraints {
                val size = minOf(maxWidth * 0.5f, 196.dp)
                FigureText("100%", size = size, height = size * 0.77f)
            }
            Text(
                text = stringResource(R.string.request_all_covered),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(top = 20.dp, bottom = 28.dp).widthIn(max = 280.dp),
            )
            WideButton(
                text = stringResource(R.string.request_see_icons),
                onClick = onOpenIcons,
                colors = ButtonDefaults.filledTonalButtonColors(),
            )
        }
    }
}

private const val APP_ICON_PX = 384
