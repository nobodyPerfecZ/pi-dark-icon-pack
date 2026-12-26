/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.pidarkiconpack.data.LauncherEntry
import com.nobodyperfecz.pidarkiconpack.domain.ReapplyReminder
import com.nobodyperfecz.pidarkiconpack.domain.UpdateNotice
import com.nobodyperfecz.pidarkiconpack.ui.apply.Instructions
import com.nobodyperfecz.pidarkiconpack.ui.apply.InstructionsSheet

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
    val loaded = state.apps != null
    LaunchedEffect(loaded) { if (loaded) onLoaded() }

    LifecycleResumeEffect(viewModel) {
        viewModel.refresh()
        onPauseOrDispose {}
    }

    PullToRefreshBox(
        isRefreshing = state.refreshing,
        onRefresh = { viewModel.refresh(showIndicator = true) },
        modifier = Modifier.fillMaxSize().padding(contentPadding),
    ) {
        state.apps?.let { Coverage(it, onOpenIcons, onOpenRequest) }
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
