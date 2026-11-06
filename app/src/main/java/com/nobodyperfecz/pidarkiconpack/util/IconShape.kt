/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.util

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.R

/**
 * Mask shapes for the icon browser preview.
 *
 * The pack's own glyphs are already flat charcoal circles on a transparent canvas, so this masks
 * the *tile behind* the glyph rather than the glyph itself. Purely a preview aid; it has no effect
 * on what launchers draw.
 */
enum class IconShape(val labelRes: Int) {
    CIRCLE(R.string.icon_shape_circle),
    SQUIRCLE(R.string.icon_shape_squircle),
    ROUNDED(R.string.icon_shape_rounded),
    SQUARE(R.string.icon_shape_square),
    TEARDROP(R.string.icon_shape_teardrop);

    val shape: Shape
        get() =
            when (this) {
                CIRCLE -> CircleShape
                SQUIRCLE -> RoundedCornerShape(percent = 32)
                ROUNDED -> RoundedCornerShape(16.dp)
                SQUARE -> RectangleShape
                TEARDROP ->
                    RoundedCornerShape(
                        topStartPercent = 50,
                        topEndPercent = 50,
                        bottomEndPercent = 50,
                        bottomStartPercent = 0,
                    )
            }

    companion object {
        val DEFAULT = CIRCLE

        fun fromName(name: String?): IconShape = entries.firstOrNull { it.name == name } ?: DEFAULT
    }
}
