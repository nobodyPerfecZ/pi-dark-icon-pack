/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.data.model.MissingApp
import com.nobodyperfecz.pidarkiconpack.domain.IconRequests
import com.nobodyperfecz.pidarkiconpack.util.IconShape
import com.nobodyperfecz.pidarkiconpack.util.openEmailRequest
import com.nobodyperfecz.pidarkiconpack.util.openIssueRequest
import kotlinx.coroutines.launch

/** The popup of an app without an icon. [onFailed] runs when nothing can open the request. */
@Composable
fun MissingAppSheet(
    app: MissingApp,
    requests: IconRequests,
    onFailed: () -> Unit,
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    // Read once, so the text does not change while the sheet slides away.
    val wasOpened = remember(app) { app.packageName in requests.opened.value }
    AppSheet(
        title = app.label,
        status =
            stringResource(
                if (wasOpened) R.string.request_status_opened else R.string.request_status_missing
            ),
        onDismiss = onDismiss,
        icon = { AppIcon(app.packageName, it) },
        button = { close ->
            WideButton(
                text =
                    stringResource(
                        if (wasOpened) R.string.request_send_again else R.string.request_send
                    ),
                iconRes = R.drawable.ic_open_in_new,
                onClick = {
                    close()
                    if (context.openIssueRequest(requests.issueRequest(app))) requests.onOpened(app)
                    else onFailed()
                },
            )
            EmailButton {
                close()
                if (context.openEmailRequest(requests.requestEmail(app))) requests.onOpened(app)
                else onFailed()
            }
        },
    ) {
        RequestDetails(app.activities.map { it.component })
    }
}

/** The popup of an [icon] in the pack. [onFailed] runs when nothing can open the request. */
@Composable
fun IconSheet(
    icon: IconItem,
    title: String,
    status: String,
    shape: IconShape,
    requests: IconRequests,
    onFailed: () -> Unit,
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    val components by produceState<List<String>?>(null, icon) { value = requests.components(icon) }
    AppSheet(
        title = title,
        status = status,
        onDismiss = onDismiss,
        icon = { PackIcon(icon, shape, it) },
        button = { close ->
            val scope = rememberCoroutineScope()
            WideButton(
                text = stringResource(R.string.icons_request_change),
                iconRes = R.drawable.ic_open_in_new,
                onClick = {
                    scope.launch {
                        val opened = context.openIssueRequest(requests.changeRequest(icon))
                        close()
                        if (!opened) onFailed()
                    }
                },
            )
            EmailButton {
                scope.launch {
                    val opened = context.openEmailRequest(requests.changeEmail(icon))
                    close()
                    if (!opened) onFailed()
                }
            }
        },
    ) {
        components?.let { RequestDetails(it) }
    }
}

/** The quieter second way to send a request, for users without a GitHub account. */
@Composable
private fun EmailButton(onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.padding(top = 8.dp).fillMaxWidth().heightIn(min = 48.dp),
    ) {
        Text(
            text = stringResource(R.string.request_send_email),
            style = MaterialTheme.typography.titleMedium,
        )
    }
}

/** Says in the snackbar of the page that a request could not be opened. */
@Composable
fun rememberRequestFailed(snackbarHostState: SnackbarHostState): () -> Unit {
    val scope = rememberCoroutineScope()
    val message = stringResource(R.string.request_send_failed)
    return { scope.launch { snackbarHostState.showSnackbar(message) } }
}
