/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.domain.UpdateNotice
import com.nobodyperfecz.pidarkiconpack.ui.about.changelogSection

/**
 * Shown on Home after an update: what is new, then a way to get the new icons into the launcher.
 * With a known launcher the pack is applied there directly, otherwise the Apply screen is opened.
 */
@Composable
fun UpdateDialog(
    notice: UpdateNotice,
    onReapply: () -> Unit,
    onOpenApply: () -> Unit,
    onDismiss: () -> Unit,
) {
    val changes = changelogSection(stringArrayResource(R.array.changelog).toList(), notice.version)
    val launcher = notice.launcher

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            if (launcher != null) {
                TextButton(onClick = onReapply) { Text(stringResource(R.string.reapply_action)) }
            } else {
                TextButton(onClick = onOpenApply) {
                    Text(stringResource(R.string.reapply_open_apply))
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(R.string.reapply_dismiss)) }
        },
        title = { Text(stringResource(R.string.reapply_title, notice.version)) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                for (change in changes) {
                    Text(
                        text = change,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Text(
                    text =
                        if (launcher != null) {
                            stringResource(R.string.reapply_message, launcher.name)
                        } else {
                            stringResource(R.string.reapply_message_unknown)
                        },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = if (changes.isEmpty()) Modifier else Modifier.padding(top = 10.dp),
                )
            }
        },
    )
}
