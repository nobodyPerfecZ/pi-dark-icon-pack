package com.nobodyperfecz.nobodydark.ui.request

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.util.startSafely
import com.nobodyperfecz.nobodydark.util.toImageBitmap

@Composable
fun RequestScreen(viewModel: RequestViewModel, contentPadding: PaddingValues) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val pm = context.packageManager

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

        if (state.selected.isNotEmpty()) {
            ExtendedFloatingActionButton(
                onClick = {
                    viewModel.buildRequest { intent ->
                        context.startSafely(
                            android.content.Intent.createChooser(
                                intent,
                                context.getString(R.string.request_send),
                            )
                        )
                    }
                },
                modifier = Modifier.align(Alignment.BottomEnd).padding(20.dp),
            ) {
                Text(
                    if (state.building) stringResource(R.string.request_building)
                    else stringResource(R.string.request_send)
                )
            }
        }
    }
}
