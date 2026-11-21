/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.about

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

@Composable
fun ChangelogDialog(onDismiss: () -> Unit) {
    val entries = stringArrayResource(R.array.changelog)

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(R.string.close)) }
        },
        title = { Text(stringResource(R.string.about_changelog)) },
        text = {
            // An entry is either a version heading or one of its bullets; the bullet is what
            // tells them apart, so the array stays a flat list of lines.
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                for (entry in entries) {
                    val heading = !entry.startsWith(BULLET)
                    Text(
                        text = entry,
                        style =
                            if (heading) MaterialTheme.typography.titleSmall
                            else MaterialTheme.typography.bodyMedium,
                        color =
                            if (heading) MaterialTheme.colorScheme.onSurface
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = if (heading) Modifier.padding(top = 6.dp) else Modifier,
                    )
                }
            }
        },
    )
}

/**
 * The bullets listed under [version] in the flat changelog array. Empty when the version has no
 * entry, e.g. a build whose changelog was not written yet.
 */
fun changelogSection(entries: List<String>, version: String): List<String> =
    entries.dropWhile { it != version }.drop(1).takeWhile { it.startsWith(BULLET) }

private const val BULLET = "\u2022"
