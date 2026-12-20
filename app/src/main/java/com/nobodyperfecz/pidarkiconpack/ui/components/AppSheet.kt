/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.components

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.util.deviceName
import kotlinx.coroutines.launch

/**
 * The popup every page uses: icon, title, one status line, a box of details and a button. The box
 * scrolls when it is long, so the button always stays visible. [button] gets a function that slides
 * the sheet away.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppSheet(
    title: String,
    status: String,
    onDismiss: () -> Unit,
    icon: @Composable (Modifier) -> Unit,
    button: @Composable (close: () -> Unit) -> Unit,
    details: @Composable ColumnScope.() -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val close: () -> Unit = {
        scope.launch { sheetState.hide() }.invokeOnCompletion { onDismiss() }
    }

    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth().padding(start = 24.dp, end = 24.dp, bottom = 24.dp),
        ) {
            icon(Modifier.size(128.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 16.dp),
            )
            Text(
                text = status,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp, bottom = 20.dp),
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier =
                    Modifier.weight(1f, fill = false)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                content = details,
            )
            Column(modifier = Modifier.padding(top = 20.dp)) { button(close) }
        }
    }
}

/**
 * What a request on GitHub is about: the same rows for an icon of the pack and for an app without
 * one. [components] are `package/activity` names.
 */
@Composable
fun RequestDetails(components: List<String>) {
    val packages = components.map { it.substringBefore('/') }.distinct()
    // The app's own classes first: only the first one shows without a tap.
    val activities =
        components
            .sortedByDescending { it.substringAfter('/').startsWith(it.substringBefore('/')) }
            .map { it.substringAfter('/') }
            .distinct()
    if (packages.isEmpty()) {
        Detail(
            stringResource(R.string.details_package),
            listOf(stringResource(R.string.details_no_package)),
        )
    } else {
        Detail(
            stringResource(
                if (packages.size == 1) R.string.details_package else R.string.details_packages
            ),
            packages.map(::breakable),
        )
        Detail(
            stringResource(
                if (activities.size == 1) R.string.details_activity else R.string.details_activities
            ),
            activities.map(::breakable),
        )
    }
    Detail(stringResource(R.string.details_device), listOf(deviceName()))
    Detail(stringResource(R.string.details_android_version), listOf(Build.VERSION.RELEASE))
    Detail(stringResource(R.string.details_pack_version), listOf(BuildConfig.VERSION_NAME))
}

/** A label over its values. Only the first value shows until the user asks for the rest. */
@Composable
private fun Detail(label: String, values: List<String>) {
    var expanded by remember { mutableStateOf(false) }
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            for (value in if (expanded) values else values.take(1)) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
        if (!expanded && values.size > 1) {
            TextButton(onClick = { expanded = true }, contentPadding = PaddingValues(0.dp)) {
                Text(stringResource(R.string.details_show_more, values.size - 1))
            }
        }
    }
}

/** Lets a long package or class name wrap after its dots instead of inside a word. */
private fun breakable(name: String): String = name.replace(".", ".\u200B")
