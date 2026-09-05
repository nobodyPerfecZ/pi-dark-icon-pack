package com.nobodyperfecz.nobodydark.ui.request

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Image as ComposeImage
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.util.openUrl
import com.nobodyperfecz.nobodydark.util.toImageBitmap
import kotlinx.coroutines.launch

@Composable
fun RequestScreen(viewModel: RequestViewModel, contentPadding: PaddingValues) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val pm = context.packageManager
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val failedMessage = stringResource(R.string.request_send_failed)

    Box(modifier = Modifier.fillMaxSize().padding(contentPadding)) {
        when {
            state.loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            state.apps.isEmpty() ->
                Text(
                    text = stringResource(R.string.request_all_covered),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.align(Alignment.Center).padding(32.dp),
                )
            else ->
                LazyColumn(
                    contentPadding =
                        PaddingValues(start = 8.dp, end = 8.dp, top = 8.dp, bottom = 96.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text =
                                    stringResource(
                                        R.string.request_selected,
                                        state.selected.size,
                                        state.apps.size,
                                    ),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            TextButton(onClick = viewModel::toggleAll) {
                                Text(stringResource(R.string.request_select_all))
                            }
                        }
                    }
                    items(state.apps, key = { it.component }) { app ->
                        val icon =
                            remember(app.component) {
                                runCatching {
                                        pm.getApplicationIcon(app.packageName).toImageBitmap(96)
                                    }
                                    .getOrNull()
                            }
                        Row(
                            modifier =
                                Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Checkbox(
                                checked = app.component in state.selected,
                                onCheckedChange = { viewModel.toggle(app) },
                            )
                            if (icon != null) {
                                ComposeImage(
                                    bitmap = icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(40.dp),
                                )
                                Spacer(Modifier.width(12.dp))
                            }
                            Column {
                                Text(
                                    text = app.label,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = app.packageName,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
        }

        // Kept mounted so the button grows and fades rather than popping in on the first tick, and
        // so it keeps its label while it leaves — a count animating to zero on the way out reads as
        // a glitch. `count` therefore remembers the last non-empty selection.
        var count by remember { mutableIntStateOf(0) }
        if (state.selected.isNotEmpty()) count = state.selected.size

        AnimatedVisibility(
            visible = state.selected.isNotEmpty(),
            enter = scaleIn(initialScale = 0.8f) + fadeIn(),
            exit = scaleOut(targetScale = 0.8f) + fadeOut(),
            modifier = Modifier.align(Alignment.BottomEnd).padding(20.dp),
        ) {
            ExtendedFloatingActionButton(
                onClick = {
                    val url = viewModel.issueUrl()
                    if (url == null || !context.openUrl(url)) {
                        scope.launch { snackbarHostState.showSnackbar(failedMessage) }
                    }
                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_about_github),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(Modifier.width(12.dp))
                Text(pluralStringResource(R.plurals.request_send, count, count))
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp),
        )
    }
}
