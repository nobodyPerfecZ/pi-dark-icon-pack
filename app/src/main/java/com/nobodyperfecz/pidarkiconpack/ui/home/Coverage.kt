/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.home

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApps
import com.nobodyperfecz.pidarkiconpack.ui.components.FigureText
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.atan2

/** How many of the installed apps are covered: a ring, and below it both counts. */
@Composable
fun Coverage(
    apps: InstalledApps,
    onOpenIcons: () -> Unit,
    onOpenRequest: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier.fillMaxSize()) {
        val pageHeight = maxHeight
        val ringSize = minOf(maxWidth - 32.dp, maxHeight * 0.75f, 340.dp).coerceAtLeast(200.dp)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly,
            modifier =
                Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).heightIn(pageHeight),
        ) {
            Ring(apps, ringSize)
            Column(Modifier.fillMaxWidth()) {
                CountRow(
                    label = stringResource(R.string.home_covered),
                    count = apps.covered.size,
                    dashed = false,
                    onClick = onOpenIcons,
                )
                if (apps.missing.isNotEmpty()) {
                    CountRow(
                        label = stringResource(R.string.home_not_covered),
                        count = apps.missing.size,
                        dashed = true,
                        onClick = onOpenRequest,
                    )
                }
            }
        }
    }
}

/**
 * The covered share as a solid arc that fills in once, the rest as a dashed outline. The middle
 * shows the percentage, or the number of apps of the part that was tapped.
 */
@Composable
private fun Ring(apps: InstalledApps, size: Dp) {
    val total = apps.covered.size + apps.missing.size
    val share = if (total == 0) 0f else apps.covered.size.toFloat() / total
    val played = rememberSaveable { booleanArrayOf(false) }
    val progress = remember { Animatable(if (played[0]) 1f else 0f) }
    LaunchedEffect(Unit) {
        progress.animateTo(1f, tween(FILL_MS))
        played[0] = true
    }
    var picked by rememberSaveable { mutableStateOf<RingPart?>(null) }
    // A part can disappear while it is picked, e.g. when the last missing app gets its icon.
    val part = picked.takeUnless { it == RingPart.MISSING && apps.missing.isEmpty() }
    val color = MaterialTheme.colorScheme.onSurface
    val muted = MaterialTheme.colorScheme.outline

    Box(
        contentAlignment = Alignment.Center,
        // No semantics: the rows below say the same numbers to screen readers.
        modifier =
            Modifier.size(size).testTag(RING_TAG).pointerInput(share) {
                detectTapGestures { position ->
                    val tapped = ringPartAt(position, this.size.width.toFloat(), share)
                    picked = tapped.takeIf { it != picked }
                }
            },
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawMissing(if (part == RingPart.COVERED) muted else color, from = 360f * share)
            drawCovered(
                color = if (part == RingPart.MISSING) muted else color,
                sweep = 360f * share * progress.value,
            )
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.semantics(mergeDescendants = true) {},
        ) {
            FigureText(
                text =
                    when (part) {
                        null -> stringResource(R.string.home_percent, apps.percent)
                        RingPart.COVERED -> apps.covered.size.toString()
                        RingPart.MISSING -> apps.missing.size.toString()
                    },
                size = size * 0.373f,
                height = size * 0.29f,
            )
            Text(
                text =
                    when (part) {
                        null -> stringResource(R.string.home_percent_label)
                        RingPart.COVERED ->
                            pluralStringResource(R.plurals.home_covered_apps, apps.covered.size)
                        RingPart.MISSING ->
                            pluralStringResource(R.plurals.home_missing_apps, apps.missing.size)
                    },
                style = MaterialTheme.typography.bodyLarge,
                color = color,
                textAlign = TextAlign.Center,
            )
        }
    }
}

enum class RingPart {
    COVERED,
    MISSING,
}

/**
 * The part of a ring [size] wide that a tap at [position] means, or null in the middle and outside.
 * [share] is the covered share. A part too small for a finger reaches into the other one.
 */
fun ringPartAt(position: Offset, size: Float, share: Float): RingPart? {
    val fromCenter = position - Offset(size / 2, size / 2)
    val radius = fromCenter.getDistance() / size
    if (radius !in (0.5f - RING_WIDTH - TAP_SLOP)..(0.5f + TAP_SLOP)) return null
    if (share <= 0f) return RingPart.MISSING
    if (share >= 1f) return RingPart.COVERED

    // Clockwise from the top, 0 to 1, like the share itself.
    val turn = (atan2(fromCenter.x, -fromCenter.y) / (2 * PI.toFloat())).mod(1f)
    val reach = share.coerceIn(MIN_TAP_SHARE, 1 - MIN_TAP_SHARE)
    val middleOfCovered = share / 2
    val distance = abs(turn - middleOfCovered).let { minOf(it, 1 - it) }
    return if (distance <= reach / 2) RingPart.COVERED else RingPart.MISSING
}

private fun DrawScope.drawCovered(color: Color, sweep: Float) {
    val width = size.width * RING_WIDTH
    drawArc(
        color = color,
        startAngle = TOP,
        sweepAngle = sweep,
        useCenter = false,
        topLeft = Offset(width / 2, width / 2),
        size = Size(size.width - width, size.height - width),
        style = Stroke(width),
    )
}

private fun DrawScope.drawMissing(color: Color, from: Float) {
    val line = 2.5.dp.toPx()
    val outer = Rect(Offset.Zero, size).deflate(line / 2)
    val inner = Rect(Offset.Zero, size).deflate(size.width * RING_WIDTH - line / 2)
    // Keeps the outline clear of the solid arc on both ends.
    val gap = 360f * line / (PI.toFloat() * size.width)
    val start = if (from == 0f) TOP else TOP + from + gap
    val sweep = TOP + 360f - gap - start
    if (sweep <= 0f) return
    val outline =
        Path().apply {
            arcTo(outer, start, sweep, forceMoveTo = true)
            arcTo(inner, start + sweep, -sweep, forceMoveTo = false)
            close()
        }
    drawPath(outline, color, style = dashed(line))
}

/** One entry of the legend, which leads to the page with those apps. */
@Composable
private fun CountRow(label: String, count: Int, dashed: Boolean, onClick: () -> Unit) {
    val color = MaterialTheme.colorScheme.onSurface
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier =
            Modifier.fillMaxWidth()
                .clickable(role = Role.Button, onClick = onClick)
                .heightIn(min = 56.dp)
                .padding(horizontal = 16.dp),
    ) {
        Canvas(Modifier.size(20.dp)) {
            val line = 2.dp.toPx()
            if (dashed) drawCircle(color, (size.width - line) / 2, style = dashed(line))
            else drawCircle(color)
        }
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = color,
            modifier = Modifier.weight(1f),
        )
        Text(text = count.toString(), style = MaterialTheme.typography.titleMedium, color = color)
    }
}

private fun DrawScope.dashed(line: Float): Stroke =
    Stroke(line, pathEffect = PathEffect.dashPathEffect(floatArrayOf(2 * line, 1.6f * line)))

/** The ring's thickness as a share of its diameter. */
private const val RING_WIDTH = 0.11f
private const val TOP = -90f

/** How far beside the ring a tap still counts, as a share of its diameter. */
private const val TAP_SLOP = 0.03f

/** The smallest share that can be tapped, about 48 dp along the ring. */
private const val MIN_TAP_SHARE = 0.05f
const val RING_TAG = "coverage_ring"
private const val FILL_MS = 700
