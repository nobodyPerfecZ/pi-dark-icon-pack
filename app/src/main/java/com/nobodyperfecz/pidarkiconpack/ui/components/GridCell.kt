/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.ui.theme.IconTileCharcoal
import com.nobodyperfecz.pidarkiconpack.util.IconShape
import com.nobodyperfecz.pidarkiconpack.util.toImageBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** One cell of the Icons and Request grids: a large icon over its [name] and an optional note. */
@Composable
fun GridCell(
    name: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    note: @Composable (() -> Unit)? = null,
    icon: @Composable (Modifier) -> Unit,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier =
            modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .clickable(role = Role.Button, onClick = onClick)
                .padding(horizontal = 4.dp, vertical = 8.dp),
    ) {
        icon(Modifier.fillMaxWidth(0.92f).aspectRatio(1f))
        Text(
            text = name,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 8.dp),
        )
        note?.invoke()
    }
}

/** A pack icon on its charcoal tile, masked with [shape]. The name next to it describes it. */
@Composable
fun PackIcon(icon: IconItem, shape: IconShape, modifier: Modifier = Modifier) {
    Box(modifier = modifier.clip(shape.shape).background(IconTileCharcoal)) {
        Image(
            painter = painterResource(icon.resId),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().scale(ICON_FILL),
        )
    }
}

/** Scales the 192 px canvas up until its disc, 168 px plus a hairline, fills the tile. */
const val ICON_FILL = 192f / 172f

/** The app's own icon, loaded off the main thread. An empty disc holds its place until then. */
@Composable
fun AppIcon(packageName: String, modifier: Modifier = Modifier) {
    val pm = LocalContext.current.packageManager
    val icon by
        produceState<ImageBitmap?>(null, packageName) {
            value =
                withContext(Dispatchers.IO) {
                    runCatching { pm.getApplicationIcon(packageName).toImageBitmap(APP_ICON_PX) }
                        .getOrNull()
                }
        }
    val bitmap = icon
    if (bitmap != null) {
        Image(bitmap = bitmap, contentDescription = null, modifier = modifier)
    } else {
        Box(modifier.background(MaterialTheme.colorScheme.surfaceContainerHigh, CircleShape))
    }
}

private const val APP_ICON_PX = 384
