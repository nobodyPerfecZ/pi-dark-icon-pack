package com.nobodyperfecz.darkiconpack.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

/**
 * The pack keeps its own fixed palette — there is deliberately no Material You / dynamic-colour
 * branch, because the charcoal-and-periwinkle scheme *is* the pack's identity.
 */
@Composable
fun NobodyDarkTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content,
    )
}
