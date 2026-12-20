/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.apply

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.appContainer
import com.nobodyperfecz.pidarkiconpack.data.LauncherEntry
import com.nobodyperfecz.pidarkiconpack.domain.ReapplyReminder
import com.nobodyperfecz.pidarkiconpack.ui.components.ICON_FILL
import com.nobodyperfecz.pidarkiconpack.ui.components.TextBlock
import com.nobodyperfecz.pidarkiconpack.ui.components.WideButton
import com.nobodyperfecz.pidarkiconpack.ui.theme.figureStyle
import com.nobodyperfecz.pidarkiconpack.util.IconShape

@Composable
fun ApplyScreen(viewModel: ApplyViewModel, contentPadding: PaddingValues) {
    val context = LocalContext.current
    var instructions by remember { mutableStateOf<Instructions?>(null) }
    var awaitingPermission by remember { mutableStateOf<LauncherEntry?>(null) }

    fun apply(entry: LauncherEntry) {
        instructions = Instructions.from(entry, ReapplyReminder.apply(context, entry))
    }

    // Asked once, on the first apply. Whatever the answer, the apply goes ahead.
    val askForNotifications =
        rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
            awaitingPermission?.let(::apply)
            awaitingPermission = null
        }

    fun onPick(entry: LauncherEntry) {
        if (
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ReapplyReminder.shouldAskForNotifications(context)
        ) {
            context.appContainer.settings.notificationPermissionAsked = true
            awaitingPermission = entry
            askForNotifications.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            apply(entry)
        }
    }

    // Without an installed launcher from the catalog there is nothing to feature.
    val featured = viewModel.launchers.firstOrNull()?.takeIf { it.installed }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(contentPadding),
        contentPadding = PaddingValues(bottom = 16.dp),
    ) {
        if (featured != null) {
            item(key = "featured") {
                FeaturedLauncher(featured.entry, onApply = { onPick(featured.entry) })
            }
        }
        items(viewModel.launchers.filter { it != featured }, key = { it.entry.id }) { row ->
            LauncherListRow(row, onClick = { onPick(row.entry) })
        }
        item(key = "other") {
            TextBlock(
                title = stringResource(R.string.apply_other_title),
                text = stringResource(R.string.apply_manual_generic),
            )
        }
    }

    instructions?.let { InstructionsSheet(it, onDismiss = { instructions = null }) }
}

@Composable
private fun FeaturedLauncher(entry: LauncherEntry, onApply: () -> Unit) {
    BoxWithConstraints(Modifier.padding(start = 16.dp, end = 16.dp, bottom = 12.dp)) {
        val narrow = maxWidth < NARROW_CONTENT
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.widthIn(max = 560.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                LauncherIcon(entry, Modifier.size(112.dp))
                Text(
                    text = entry.name,
                    style = if (narrow) figureStyle(48.dp, 46.dp) else figureStyle(57.dp, 52.dp),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            WideButton(text = stringResource(R.string.apply_to, entry.name), onClick = onApply)
        }
    }
}

@Composable
private fun LauncherListRow(row: LauncherRow, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier =
            Modifier.fillMaxWidth()
                .clickable(onClick = onClick)
                .heightIn(min = 72.dp)
                .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        LauncherIcon(row.entry, Modifier.size(48.dp).alpha(if (row.installed) 1f else 0.5f))
        Column {
            Text(
                text = row.entry.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text =
                    stringResource(
                        if (row.installed) R.string.apply_installed
                        else R.string.apply_not_installed
                    ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** The pack's own icon for this launcher. */
@Composable
fun LauncherIcon(entry: LauncherEntry, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(entry.iconRes),
        contentDescription = null,
        modifier = modifier.clip(IconShape.CIRCLE.shape).scale(ICON_FILL),
    )
}

/** The content width of a screen narrower than 385 dp. */
private val NARROW_CONTENT = 353.dp
