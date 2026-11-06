/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.apply

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.LauncherEntry
import com.nobodyperfecz.pidarkiconpack.domain.ApplyResult
import com.nobodyperfecz.pidarkiconpack.domain.LauncherApplier
import com.nobodyperfecz.pidarkiconpack.ui.components.Tile

@Composable
fun ApplyScreen(viewModel: ApplyViewModel, contentPadding: PaddingValues) {
    val context = LocalContext.current
    var instructions by remember { mutableStateOf<Instructions?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(contentPadding),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Text(
                text = stringResource(R.string.apply_description),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        items(viewModel.launchers, key = { it.entry.id }) { row ->
            Tile(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    val result = LauncherApplier.apply(context, row.entry)
                    if (result is ApplyResult.ShowInstructions)
                        instructions =
                            Instructions(row.entry, result.instructionsRes, result.canOpenLauncher)
                },
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LauncherIcon(row)
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(
                            text = row.entry.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text =
                                stringResource(
                                    if (row.installed) R.string.apply_installed
                                    else R.string.apply_not_installed
                                ),
                            style = MaterialTheme.typography.bodySmall,
                            color =
                                if (row.installed) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
        item {
            Tile(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.apply_other_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.apply_manual_generic),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }

    instructions?.let { shown ->
        AlertDialog(
            onDismissRequest = { instructions = null },
            confirmButton = {
                if (shown.canOpenLauncher) {
                    TextButton(
                        onClick = {
                            instructions = null
                            LauncherApplier.openLauncher(context, shown.entry)
                        }
                    ) {
                        Text(stringResource(R.string.apply_open_launcher))
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { instructions = null }) {
                    Text(stringResource(R.string.close))
                }
            },
            title = { Text(stringResource(R.string.apply_how_to)) },
            text = { Text(stringResource(shown.instructionsRes)) },
        )
    }
}

/** The launcher whose instructions the dialog is showing, plus whether we can open it. */
private data class Instructions(
    val entry: LauncherEntry,
    val instructionsRes: Int,
    val canOpenLauncher: Boolean,
)

/**
 * The pack's own icon for this launcher. Not installed launchers get the same treatment as
 * installed ones, only dimmed, so the list reads as one set rather than a mix of full-colour app
 * icons and stand-ins.
 */
@Composable
private fun LauncherIcon(row: LauncherRow) {
    Image(
        painter = painterResource(row.entry.iconRes),
        contentDescription = null,
        modifier = Modifier.size(44.dp).alpha(if (row.installed) 1f else 0.45f),
    )
}
