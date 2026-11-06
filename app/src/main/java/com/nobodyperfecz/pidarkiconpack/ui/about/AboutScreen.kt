/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.ui.components.PreferenceDivider
import com.nobodyperfecz.pidarkiconpack.ui.components.PreferenceGroup
import com.nobodyperfecz.pidarkiconpack.ui.components.PreferenceRow
import com.nobodyperfecz.pidarkiconpack.util.rememberHtmlText

@Composable
fun AboutScreen(contentPadding: PaddingValues) {
    var showChangelog by remember { mutableStateOf(false) }

    Column(
        modifier =
            Modifier.fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(contentPadding)
                .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        // The pi wallpaper used to be a banner above this card. It is the author's mark, so it now
        // sits behind the author block itself instead of taking a strip of its own. The artwork is
        // dark: on a light theme it drops to a watermark rather than swallowing the text on it.
        val onDarkSurface = MaterialTheme.colorScheme.surface.luminance() < 0.5f
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
        ) {
            Box {
                Image(
                    painter = painterResource(R.drawable.about_image),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    alpha = if (onDarkSurface) 1f else 0.08f,
                    modifier = Modifier.matchParentSize(),
                )
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                ) {
                    Image(
                        painter = painterResource(R.drawable.profile_picture),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(88.dp).clip(CircleShape),
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.about_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = rememberHtmlText(R.string.about_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        PreferenceGroup(stringResource(R.string.group_app)) {
            PreferenceRow(
                iconRes = R.drawable.ic_settings_version,
                title = stringResource(R.string.settings_version),
                subtitle = BuildConfig.VERSION_NAME,
            )
            PreferenceDivider()
            PreferenceRow(
                iconRes = R.drawable.ic_about_changelog,
                title = stringResource(R.string.about_changelog),
                subtitle = stringResource(R.string.about_changelog_desc),
                onClick = { showChangelog = true },
            )
        }
    }

    if (showChangelog) {
        ChangelogDialog(onDismiss = { showChangelog = false })
    }
}
