/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import com.nobodyperfecz.pidarkiconpack.ui.components.Tile

private data class Attribution(val name: String, val license: String, val url: String)

/**
 * Everything the app ships that someone else wrote. Short and hand-kept — the dependency list is
 * small enough that a license-scanner plugin would be more machinery than it saves.
 */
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
        Attribution("Kotlin Standard Library", "Apache License 2.0", "https://kotlinlang.org"),
        Attribution(
            "Space Grotesk",
            "SIL Open Font License 1.1",
            "https://floriankarsten.github.io/space-grotesk/",
        ),
    )

@Composable
fun LicensesScreen(contentPadding: PaddingValues) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(contentPadding),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Text(
                text = stringResource(R.string.licenses_description),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        items(attributions) { attribution ->
            Tile(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = attribution.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = attribution.license,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = attribution.url,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
