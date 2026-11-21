/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.apply

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.LauncherEntry
import com.nobodyperfecz.pidarkiconpack.domain.ApplyResult
import com.nobodyperfecz.pidarkiconpack.domain.LauncherApplier

/** The launcher whose instructions the dialog is showing, plus whether we can open it. */
data class Instructions(
    val entry: LauncherEntry,
    val instructionsRes: Int,
    val canOpenLauncher: Boolean,
) {
    companion object {
        /** The dialog to show for [result], or null when the launcher was switched directly. */
        fun from(entry: LauncherEntry, result: ApplyResult): Instructions? =
            (result as? ApplyResult.ShowInstructions)?.let {
                Instructions(entry, it.instructionsRes, it.canOpenLauncher)
            }
    }
}

/** How to apply the pack by hand, shared by the Apply screen and the update banner on Home. */
@Composable
fun InstructionsDialog(shown: Instructions, onDismiss: () -> Unit) {
    val context = LocalContext.current
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            if (shown.canOpenLauncher) {
                TextButton(
                    onClick = {
                        onDismiss()
                        LauncherApplier.openLauncher(context, shown.entry)
                    }
                ) {
                    Text(stringResource(R.string.apply_open_launcher))
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(R.string.close)) }
        },
        title = { Text(stringResource(R.string.apply_how_to)) },
        text = { Text(stringResource(shown.instructionsRes)) },
    )
}
