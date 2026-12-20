/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.LauncherEntry
import com.nobodyperfecz.pidarkiconpack.domain.ReapplyReminder
import com.nobodyperfecz.pidarkiconpack.domain.UpdateNotice
import com.nobodyperfecz.pidarkiconpack.ui.apply.Instructions
import com.nobodyperfecz.pidarkiconpack.ui.apply.InstructionsSheet
import com.nobodyperfecz.pidarkiconpack.ui.components.FigureText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    contentPadding: PaddingValues,
    onLoaded: () -> Unit = {},
    onOpenApply: () -> Unit = {},
    onOpenIcons: () -> Unit = {},
    onOpenRequest: () -> Unit = {},
    updateNotice: UpdateNotice? = null,
    reapplyRequested: Boolean = false,
    onReapplyHandled: () -> Unit = {},
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsStateWithLifecycle()
    // Held here because applying hides the popup and the instructions must outlive it.
    var instructions by remember { mutableStateOf<Instructions?>(null) }

    fun reapply(entry: LauncherEntry) {
        instructions = Instructions.from(entry, ReapplyReminder.apply(context, entry))
    }

    // The update notification opens the app with a request to apply straight away.
    LaunchedEffect(reapplyRequested) {
        if (reapplyRequested) {
            updateNotice?.launcher?.let(::reapply)
            onReapplyHandled()
        }
    }
    LaunchedEffect(state.loaded) { if (state.loaded) onLoaded() }

    LifecycleResumeEffect(viewModel) {
        viewModel.refresh()
        onPauseOrDispose {}
    }

    PullToRefreshBox(
        isRefreshing = state.refreshing,
        onRefresh = { viewModel.refresh(showIndicator = true) },
        modifier = Modifier.fillMaxSize().padding(contentPadding),
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier =
                Modifier.fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 24.dp)
                    .widthIn(max = 560.dp),
        ) {
            Figures(state, onOpenApply, onOpenIcons, onOpenRequest)
            state.coverage?.let { AppField(it, onClick = onOpenRequest) }
        }
    }

    // Not while the notification's apply request is pending: it answers the popup by itself.
    if (!reapplyRequested) {
        updateNotice?.let { notice ->
            UpdateDialog(
                notice = notice,
                onReapply = { notice.launcher?.let(::reapply) },
                onOpenApply = {
                    ReapplyReminder.dismiss(context)
                    onOpenApply()
                },
                onDismiss = { ReapplyReminder.dismiss(context) },
            )
        }
    }
    instructions?.let { InstructionsSheet(it, onDismiss = { instructions = null }) }
}

/** Coverage as the largest number, with the icon count and the missing apps side by side below. */
@Composable
private fun Figures(
    state: HomeUiState,
    onOpenApply: () -> Unit,
    onOpenIcons: () -> Unit,
    onOpenRequest: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        state.coverage?.let {
            BoxWithConstraints(Modifier.fillMaxWidth()) {
                // Half the width as the font size is what "100%" needs to stay on the screen.
                val size = minOf(maxWidth * 0.5f, 172.dp)
                Figure(
                    value = "${it.percent}%",
                    label = stringResource(R.string.start_coverage),
                    size = size,
                    height = size * 0.75f,
                    onClick = onOpenApply,
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Figure(
                value = state.iconCount.toString(),
                label = stringResource(R.string.start_icon_count),
                size = 56.dp,
                height = 43.dp,
                onClick = onOpenIcons,
                modifier = Modifier.weight(1f),
            )
            state.coverage?.let {
                Figure(
                    value = it.missing.toString(),
                    label = stringResource(R.string.start_missing_apps),
                    size = 56.dp,
                    height = 43.dp,
                    onClick = onOpenRequest,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

/** A number over its label, both one button. */
@Composable
private fun Figure(
    value: String,
    label: String,
    size: Dp,
    height: Dp,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = onClick)
                .heightIn(min = 48.dp)
                .padding(vertical = 4.dp)
    ) {
        FigureText(value, size, height)
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = 4.dp),
        )
    }
}
