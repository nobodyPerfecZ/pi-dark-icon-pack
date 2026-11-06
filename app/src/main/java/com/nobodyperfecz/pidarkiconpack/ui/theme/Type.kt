/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.nobodyperfecz.pidarkiconpack.R

/** Space Grotesk, the pack's typeface. The three weights live in `res/font/`. */
val SpaceGrotesk =
    FontFamily(
        Font(R.font.regular, FontWeight.Normal),
        Font(R.font.medium, FontWeight.Medium),
        Font(R.font.bold, FontWeight.Bold),
    )

private val Default = Typography()

val AppTypography =
    Typography(
        displayLarge = Default.displayLarge.copy(fontFamily = SpaceGrotesk),
        displayMedium = Default.displayMedium.copy(fontFamily = SpaceGrotesk),
        displaySmall = Default.displaySmall.copy(fontFamily = SpaceGrotesk),
        headlineLarge =
            Default.headlineLarge.copy(fontFamily = SpaceGrotesk, fontWeight = FontWeight.Bold),
        headlineMedium =
            Default.headlineMedium.copy(fontFamily = SpaceGrotesk, fontWeight = FontWeight.Bold),
        headlineSmall =
            Default.headlineSmall.copy(fontFamily = SpaceGrotesk, fontWeight = FontWeight.Bold),
        titleLarge =
            Default.titleLarge.copy(fontFamily = SpaceGrotesk, fontWeight = FontWeight.Bold),
        titleMedium =
            Default.titleMedium.copy(fontFamily = SpaceGrotesk, fontWeight = FontWeight.Medium),
        titleSmall =
            Default.titleSmall.copy(fontFamily = SpaceGrotesk, fontWeight = FontWeight.Medium),
        bodyLarge = Default.bodyLarge.copy(fontFamily = SpaceGrotesk),
        bodyMedium = Default.bodyMedium.copy(fontFamily = SpaceGrotesk),
        bodySmall = Default.bodySmall.copy(fontFamily = SpaceGrotesk),
        labelLarge =
            Default.labelLarge.copy(fontFamily = SpaceGrotesk, fontWeight = FontWeight.Medium),
        labelMedium =
            Default.labelMedium.copy(fontFamily = SpaceGrotesk, fontWeight = FontWeight.Medium),
        labelSmall =
            Default.labelSmall.copy(fontFamily = SpaceGrotesk, fontWeight = FontWeight.Medium),
    )
