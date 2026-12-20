/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// The app uses the pack's two colours and shades of them. Light and dark swap the two, and there is
// no accent besides them.

/** The charcoal circle every pack glyph is drawn on. */
val IconTileCharcoal = Color(0xFF313133)

/** The pack's glyph colour. */
private val Periwinkle = Color(0xFFD6DDF7)

/** Official flag colours for the language previews in Settings; fixed in both themes. */
val FlagUkBlue = Color(0xFF012169)
val FlagUkRed = Color(0xFFC8102E)
val FlagWhite = Color(0xFFFFFFFF)
val FlagGermanyBlack = Color(0xFF000000)
val FlagGermanyRed = Color(0xFFDD0000)
val FlagGermanyGold = Color(0xFFFFCE00)

private val LightPage = Color(0xFFE4E9FB)
private val LightVariantText = Color(0xFF4C5063)
private val LightSheet = Color(0xFFF1F3FD)
private val LightRaised = Color(0xFFF8F9FF)
private val LightTonal = Color(0xFFCDD6F5)
private val LightOutline = Color(0xFF767A8C)

private val DarkVariantText = Color(0xFFC3C9DE)
private val DarkSheet = Color(0xFF3D3D40)
private val DarkRaised = Color(0xFF47474B)
private val DarkOutline = Color(0xFF8F94A6)

/**
 * Roles as the screens use them: `surfaceContainerLow` is the bottom sheet, `surfaceContainer` the
 * navigation bar, `surfaceContainerHigh` the search field and dialogs, `secondaryContainer` the
 * tonal button.
 */
val LightColors: ColorScheme =
    lightColorScheme(
        primary = IconTileCharcoal,
        onPrimary = Color.White,
        primaryContainer = IconTileCharcoal,
        onPrimaryContainer = Color.White,
        secondary = IconTileCharcoal,
        onSecondary = Color.White,
        secondaryContainer = LightTonal,
        onSecondaryContainer = IconTileCharcoal,
        tertiary = IconTileCharcoal,
        onTertiary = Color.White,
        tertiaryContainer = LightTonal,
        onTertiaryContainer = IconTileCharcoal,
        background = LightPage,
        onBackground = IconTileCharcoal,
        surface = LightPage,
        onSurface = IconTileCharcoal,
        surfaceVariant = LightSheet,
        onSurfaceVariant = LightVariantText,
        surfaceContainerLowest = LightPage,
        surfaceContainerLow = LightSheet,
        surfaceContainer = Periwinkle,
        surfaceContainerHigh = LightRaised,
        surfaceContainerHighest = LightRaised,
        inverseSurface = IconTileCharcoal,
        inverseOnSurface = LightPage,
        inversePrimary = Periwinkle,
        outline = LightOutline,
        outlineVariant = LightOutline,
    )

val DarkColors: ColorScheme =
    darkColorScheme(
        primary = Periwinkle,
        onPrimary = IconTileCharcoal,
        primaryContainer = Periwinkle,
        onPrimaryContainer = IconTileCharcoal,
        secondary = Periwinkle,
        onSecondary = IconTileCharcoal,
        secondaryContainer = DarkRaised,
        onSecondaryContainer = Periwinkle,
        tertiary = Periwinkle,
        onTertiary = IconTileCharcoal,
        tertiaryContainer = DarkRaised,
        onTertiaryContainer = Periwinkle,
        background = IconTileCharcoal,
        onBackground = Periwinkle,
        surface = IconTileCharcoal,
        onSurface = Periwinkle,
        surfaceVariant = DarkSheet,
        onSurfaceVariant = DarkVariantText,
        surfaceContainerLowest = IconTileCharcoal,
        surfaceContainerLow = DarkSheet,
        surfaceContainer = DarkSheet,
        surfaceContainerHigh = DarkRaised,
        surfaceContainerHighest = DarkRaised,
        inverseSurface = Periwinkle,
        inverseOnSurface = IconTileCharcoal,
        inversePrimary = IconTileCharcoal,
        outline = DarkOutline,
        outlineVariant = DarkOutline,
    )
