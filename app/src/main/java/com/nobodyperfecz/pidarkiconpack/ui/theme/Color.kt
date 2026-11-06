/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// The pack palette. These are the exact values the old XML dashboard theme carried, so the
// app keeps looking like itself after the Compose rewrite.
//
//   Background     -> background / surface
//   Surface        -> surfaceContainer / surfaceVariant
//   Accent         -> primary
//   PrimaryText    -> onBackground / onSurface
//   SecondaryText  -> onSurfaceVariant
//   Divider        -> outlineVariant

private val LightBackground = Color(0xFFF4F5FB)
private val LightSurface = Color(0xFFFFFFFF)
private val LightAccent = Color(0xFF5867B5)
private val LightPrimaryText = Color(0xFF1D1F24)
private val LightSecondaryText = Color(0xFF5F6470)
private val LightDivider = Color(0xFFE4E6F0)
private val LightSelected = Color(0x1F5867B5)

private val DarkBackground = Color(0xFF0B0C0F)
private val DarkSurface = Color(0xFF16171C)
private val DarkAccent = Color(0xFFD6DDF7)
private val DarkPrimaryText = Color(0xFFF2F3FA)
private val DarkSecondaryText = Color(0xFF9BA1AF)
private val DarkDivider = Color(0xFF1E2026)
private val DarkSelected = Color(0x1FD6DDF7)

/** The charcoal circle every pack glyph is drawn on — used as the icon-tile backdrop. */
val IconTileCharcoal = Color(0xFF313133)

/** Official flag colours for the language previews in Settings; fixed in both themes. */
val FlagUkBlue = Color(0xFF012169)
val FlagUkRed = Color(0xFFC8102E)
val FlagWhite = Color(0xFFFFFFFF)
val FlagGermanyBlack = Color(0xFF000000)
val FlagGermanyRed = Color(0xFFDD0000)
val FlagGermanyGold = Color(0xFFFFCE00)

val LightColors =
    lightColorScheme(
        primary = LightAccent,
        onPrimary = Color.White,
        primaryContainer = LightSelected,
        onPrimaryContainer = LightAccent,
        secondary = LightAccent,
        onSecondary = Color.White,
        secondaryContainer = LightSelected,
        onSecondaryContainer = LightAccent,
        background = LightBackground,
        onBackground = LightPrimaryText,
        surface = LightBackground,
        onSurface = LightPrimaryText,
        surfaceVariant = LightSurface,
        onSurfaceVariant = LightSecondaryText,
        surfaceContainer = LightSurface,
        surfaceContainerHigh = LightSurface,
        surfaceContainerHighest = LightSurface,
        surfaceContainerLow = LightSurface,
        surfaceContainerLowest = LightSurface,
        outline = LightSecondaryText,
        outlineVariant = LightDivider,
    )

val DarkColors =
    darkColorScheme(
        primary = DarkAccent,
        onPrimary = Color(0xFF0B0C0F),
        primaryContainer = DarkSelected,
        onPrimaryContainer = DarkAccent,
        secondary = DarkAccent,
        onSecondary = Color(0xFF0B0C0F),
        secondaryContainer = DarkSelected,
        onSecondaryContainer = DarkAccent,
        background = DarkBackground,
        onBackground = DarkPrimaryText,
        surface = DarkBackground,
        onSurface = DarkPrimaryText,
        surfaceVariant = DarkSurface,
        onSurfaceVariant = DarkSecondaryText,
        surfaceContainer = DarkSurface,
        surfaceContainerHigh = DarkSurface,
        surfaceContainerHighest = DarkSurface,
        surfaceContainerLow = DarkSurface,
        surfaceContainerLowest = DarkSurface,
        outline = DarkSecondaryText,
        outlineVariant = DarkDivider,
    )
