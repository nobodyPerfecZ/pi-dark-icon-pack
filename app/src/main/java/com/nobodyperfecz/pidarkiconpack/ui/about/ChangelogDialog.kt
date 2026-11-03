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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.R

@Composable
fun ChangelogDialog(onDismiss: () -> Unit) {
    val context = LocalContext.current
    val entries = remember { context.resources.getStringArray(R.array.changelog) }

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

private const val BULLET = "\u2022"
