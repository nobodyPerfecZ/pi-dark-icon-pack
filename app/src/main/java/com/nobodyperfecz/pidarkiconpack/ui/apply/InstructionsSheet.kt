/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.apply

import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.LauncherEntry
import com.nobodyperfecz.pidarkiconpack.domain.ApplyResult
import com.nobodyperfecz.pidarkiconpack.domain.LauncherApplier
import com.nobodyperfecz.pidarkiconpack.ui.components.AppSheet
import com.nobodyperfecz.pidarkiconpack.ui.components.WideButton

/** The launcher whose instructions the popup is showing, plus whether we can open it. */
data class Instructions(
    val entry: LauncherEntry,
    val instructionsRes: Int,
    val canOpenLauncher: Boolean,
) {
    companion object {
        /** The popup to show for [result], or null when the launcher was switched directly. */
        fun from(entry: LauncherEntry, result: ApplyResult): Instructions? =
            (result as? ApplyResult.ShowInstructions)?.let {
                Instructions(entry, it.instructionsRes, it.canOpenLauncher)
            }
    }
}

/** How to apply the pack by hand, shared by the Apply screen and the update popup on Home. */
@Composable
fun InstructionsSheet(shown: Instructions, onDismiss: () -> Unit) {
    val context = LocalContext.current
    AppSheet(
        title = shown.entry.name,
        status = stringResource(R.string.apply_how_to),
        onDismiss = onDismiss,
        icon = { LauncherIcon(shown.entry, it) },
        button = { close ->
            if (shown.canOpenLauncher) {
                WideButton(
                    text = stringResource(R.string.apply_open_launcher),
                    onClick = {
                        close()
                        LauncherApplier.openLauncher(context, shown.entry)
                    },
                )
            } else {
                WideButton(
                    text = stringResource(R.string.close),
                    onClick = close,
                    colors = ButtonDefaults.filledTonalButtonColors(),
                )
            }
        },
    ) {
        Text(
            text = stringResource(shown.instructionsRes),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}
