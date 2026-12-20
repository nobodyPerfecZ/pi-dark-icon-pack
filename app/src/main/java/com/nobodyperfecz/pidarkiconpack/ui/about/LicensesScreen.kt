/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.about

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.ui.components.TextBlock

private data class Attribution(val name: String, val license: String, val url: String)

private val attributions =
    listOf(
        Attribution(
            "AndroidX / Jetpack Compose",
            "Apache License 2.0",
            "https://developer.android.com/jetpack",
        ),
        Attribution(
            "Material Components for Android",
            "Apache License 2.0",
            "https://m3.material.io",
        ),
        Attribution("Material Symbols", "Apache License 2.0", "https://fonts.google.com/icons"),
        Attribution("Kotlin Standard Library", "Apache License 2.0", "https://kotlinlang.org"),
        Attribution(
            "M PLUS Rounded 1c",
            "SIL Open Font License 1.1",
            "https://fonts.google.com/specimen/M+PLUS+Rounded+1c",
        ),
        Attribution(
            "Sofia Sans Extra Condensed",
            "SIL Open Font License 1.1",
            "https://github.com/lettersoup/Sofia-Sans",
        ),
    )

@Composable
fun LicensesScreen(contentPadding: PaddingValues) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(contentPadding),
        contentPadding = PaddingValues(bottom = 16.dp),
    ) {
        item {
            Text(
                text = stringResource(R.string.licenses_description),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )
        }
        items(attributions) { TextBlock(title = it.name, text = "${it.license}\n${it.url}") }
    }
}
