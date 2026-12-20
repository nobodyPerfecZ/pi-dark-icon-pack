/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.home

import android.graphics.BitmapFactory
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.model.CoverageStats
import kotlin.math.PI
import kotlin.math.roundToInt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Every installed app as one tile: covered apps as their pack icon, then a dashed ring for each
 * missing one. The tiles pop in one after the other the first time. One canvas, because a phone can
 * have hundreds of apps.
 */
@Composable
fun AppField(coverage: CoverageStats, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val resources = LocalContext.current.resources
    val icons by
        produceState<List<ImageBitmap>?>(null, coverage.icons) {
            value =
                withContext(Dispatchers.IO) {
                    coverage.icons.mapNotNull {
                        BitmapFactory.decodeResource(resources, it.resId)?.asImageBitmap()
                    }
                }
        }

    // Counts tiles, plus the tail the last one needs to finish growing.
    val total = coverage.covered + coverage.missing
    val end = total + GROW_TILES
    var played by rememberSaveable { mutableStateOf(false) }
    val progress = remember { Animatable(0f) }
    LaunchedEffect(icons != null) {
        if (icons != null && !played) {
            progress.animateTo(end, tween((end * MS_PER_TILE).roundToInt(), easing = LinearEasing))
            played = true
        }
    }

    val description =
        stringResource(R.string.home_field_description, coverage.covered, coverage.missing)
    val ringColor = MaterialTheme.colorScheme.primary

    BoxWithConstraints(modifier.fillMaxWidth()) {
        val cell = maxWidth / COLUMNS
        val rows = (total + COLUMNS - 1) / COLUMNS
        Canvas(
            modifier =
                Modifier.fillMaxWidth()
                    .height(cell * rows)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable(onClick = onClick)
                    .semantics { contentDescription = description }
        ) {
            val shown = icons ?: return@Canvas
            val cellPx = size.width / COLUMNS
            for (index in 0 until total) {
                val scale =
                    if (played) 1f else ((progress.value - index) / GROW_TILES).coerceIn(0f, 1f)
                if (scale == 0f) break
                val center =
                    Offset((index % COLUMNS + 0.5f) * cellPx, (index / COLUMNS + 0.5f) * cellPx)
                val diameter = (cellPx - 3.dp.toPx()) * scale
                val icon = shown.getOrNull(index)
                when {
                    icon != null -> drawIcon(icon, center, diameter)
                    index >= coverage.covered -> drawRing(ringColor, center, diameter)
                }
            }
        }
    }
}

/** Draws the disc of the pack icon, without the transparent margin around it. */
private fun DrawScope.drawIcon(icon: ImageBitmap, center: Offset, diameter: Float) {
    val margin = (icon.width * DISC_MARGIN).roundToInt()
    val side = diameter.roundToInt()
    drawImage(
        image = icon,
        srcOffset = IntOffset(margin, margin),
        srcSize = IntSize(icon.width - 2 * margin, icon.height - 2 * margin),
        dstOffset =
            IntOffset(
                (center.x - diameter / 2).roundToInt(),
                (center.y - diameter / 2).roundToInt(),
            ),
        dstSize = IntSize(side, side),
        filterQuality = FilterQuality.Medium,
    )
}

private fun DrawScope.drawRing(color: Color, center: Offset, diameter: Float) {
    val stroke = 2.dp.toPx()
    val radius = (diameter - stroke) / 2
    if (radius <= 0f) return
    val dash = (2 * PI.toFloat() * radius) / (2 * DASHES)
    drawCircle(
        color = color,
        radius = radius,
        center = center,
        style = Stroke(stroke, pathEffect = PathEffect.dashPathEffect(floatArrayOf(dash, dash))),
    )
}

private const val COLUMNS = 10
private const val DASHES = 12

/** The canvas is 192 px wide and the disc 168 px, so 10 px are cut off each side. */
private const val DISC_MARGIN = 10f / 192f

private const val MS_PER_TILE = 7f
private const val GROW_TILES = 40f
