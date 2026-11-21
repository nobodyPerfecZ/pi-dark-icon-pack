/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.ui.components.StatTile
import com.nobodyperfecz.pidarkiconpack.util.rememberHtmlText

/** A taste of the pack, shown above the numbers. */
private val showcase =
    listOf(
        R.drawable.ic_claude,
        R.drawable.ic_spotify,
        R.drawable.ic_whatsapp,
        R.drawable.ic_github,
        R.drawable.ic_gmail,
        R.drawable.ic_netflix,
        R.drawable.ic_instagram,
        R.drawable.ic_steam,
    )

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    contentPadding: PaddingValues,
    onLoaded: () -> Unit = {},
    onOpenApply: () -> Unit = {},
    onOpenIcons: () -> Unit = {},
    onOpenRequest: () -> Unit = {},
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.loaded) { if (state.loaded) onLoaded() }

    LifecycleResumeEffect(viewModel) {
        viewModel.refresh()
        onPauseOrDispose {}
    }

    PullToRefreshBox(
        isRefreshing = state.refreshing,
        onRefresh = { viewModel.refresh(showIndicator = true) },
        modifier = Modifier.fillMaxSize(),
    ) {
        Column(
            modifier =
                Modifier.fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(contentPadding)
                    .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(R.string.home_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = rememberHtmlText(R.string.home_description),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                for (icon in showcase) {
                    Image(
                        painter = painterResource(icon),
                        contentDescription = null,
                        modifier = Modifier.size(36.dp),
                    )
                }
            }

            state.coverage?.let { coverage ->
                StatTile(
                    value = "${coverage.percent}%",
                    description = stringResource(R.string.start_coverage),
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onOpenApply,
                )
            }

            StatTile(
                value = state.iconCount.toString(),
                description = stringResource(R.string.start_icon_count),
                modifier = Modifier.fillMaxWidth(),
                onClick = onOpenIcons,
            )

            state.coverage?.let { coverage ->
                StatTile(
                    value = coverage.missing.toString(),
                    description = stringResource(R.string.start_missing_apps),
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onOpenRequest,
                )
            }
        }
    }
}
