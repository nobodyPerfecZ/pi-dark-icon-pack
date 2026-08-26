package com.nobodyperfecz.nobodydark.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.nobodydark.BuildConfig
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.data.SettingsRepository
import com.nobodyperfecz.nobodydark.data.ThemeMode
import com.nobodyperfecz.nobodydark.ui.components.Tile
import com.nobodyperfecz.nobodydark.util.IconShape

@Composable
fun SettingsScreen(settings: SettingsRepository, contentPadding: PaddingValues) {
    val themeMode by settings.themeMode.collectAsStateWithLifecycle()
    val iconShape by settings.iconShape.collectAsStateWithLifecycle()

    Column(
        modifier =
            Modifier.fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(contentPadding)
                .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Tile(modifier = Modifier.fillMaxWidth()) {
            SectionTitle(stringResource(R.string.settings_theme))
            for (mode in ThemeMode.entries) {
                OptionRow(
                    label = stringResource(mode.labelRes),
                    selected = mode == themeMode,
                    onClick = { settings.setThemeMode(mode) },
                )
            }
        }

        Tile(modifier = Modifier.fillMaxWidth()) {
            SectionTitle(stringResource(R.string.settings_icon_shape))
            Text(
                text = stringResource(R.string.settings_icon_shape_desc),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(8.dp))
            for (shape in IconShape.entries) {
                OptionRow(
                    label = stringResource(shape.labelRes),
                    selected = shape == iconShape,
                    onClick = { settings.setIconShape(shape) },
                )
            }
        }

        Tile(modifier = Modifier.fillMaxWidth()) {
            SectionTitle(stringResource(R.string.settings_version))
            Text(
                text = "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
    )
    Spacer(Modifier.height(8.dp))
}

@Composable
private fun OptionRow(label: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier =
            Modifier.fillMaxWidth()
                .selectable(selected = selected, onClick = onClick)
                .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected = selected, onClick = null)
        Spacer(Modifier.width(12.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}
