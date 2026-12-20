/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.nobodyperfecz.pidarkiconpack.ui.theme.figureStyle

/**
 * One line of the large condensed type in a box of [height]. Compose pads a line height below the
 * font's own back up, which would leave a wide gap around the digits.
 */
@Composable
fun FigureText(text: String, size: Dp, height: Dp, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = figureStyle(size, height),
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 1,
        softWrap = false,
        modifier =
            modifier.height(height).wrapContentHeight(Alignment.CenterVertically, unbounded = true),
    )
}
