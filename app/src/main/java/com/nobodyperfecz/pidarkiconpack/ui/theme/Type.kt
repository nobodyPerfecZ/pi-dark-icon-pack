/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.nobodyperfecz.pidarkiconpack.R

/** Everything except the large figures. The files in `res/font/` are subset to European scripts. */
private val MPlusRounded =
    FontFamily(
        Font(R.font.m_plus_rounded_medium, FontWeight.Medium),
        Font(R.font.m_plus_rounded_bold, FontWeight.Bold),
        Font(R.font.m_plus_rounded_black, FontWeight.Black),
    )

private val SofiaSans = FontFamily(Font(R.font.sofia_sans_extra_condensed, FontWeight.ExtraBold))

private fun style(size: Int, lineHeight: Int, weight: FontWeight) =
    TextStyle(
        fontFamily = MPlusRounded,
        fontWeight = weight,
        fontSize = size.sp,
        lineHeight = lineHeight.sp,
    )

private val Title = style(28, 36, FontWeight.Black)
private val Default = Typography()

val AppTypography =
    Typography(
        displayLarge = Default.displayLarge.copy(fontFamily = MPlusRounded),
        displayMedium = Default.displayMedium.copy(fontFamily = MPlusRounded),
        displaySmall = Default.displaySmall.copy(fontFamily = MPlusRounded),
        headlineLarge = Title,
        headlineMedium = Title,
        headlineSmall = Title,
        titleLarge = Title,
        titleMedium = style(16, 24, FontWeight.Bold),
        titleSmall = style(14, 20, FontWeight.Bold),
        bodyLarge = style(16, 24, FontWeight.Medium),
        bodyMedium = style(14, 20, FontWeight.Medium),
        bodySmall = style(13, 18, FontWeight.Medium),
        labelLarge = style(14, 20, FontWeight.Bold),
        labelMedium = style(12, 16, FontWeight.Bold),
        labelSmall = style(12, 16, FontWeight.Medium),
    )

/**
 * The large condensed figures and the launcher name. Sized in dp on purpose: they are big enough to
 * read at any font scale, and scaling them would push them off the screen.
 */
@Composable
fun figureStyle(size: Dp, lineHeight: Dp): TextStyle =
    with(LocalDensity.current) {
        TextStyle(
            fontFamily = SofiaSans,
            fontWeight = FontWeight.ExtraBold,
            fontSize = size.toSp(),
            lineHeight = lineHeight.toSp(),
            letterSpacing = (-0.02).em,
            lineHeightStyle =
                LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.None),
        )
    }
