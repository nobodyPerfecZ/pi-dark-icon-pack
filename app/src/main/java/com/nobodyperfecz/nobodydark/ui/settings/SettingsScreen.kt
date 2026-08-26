package com.nobodyperfecz.nobodydark.ui.settings

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.nobodydark.BuildConfig
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.data.SettingsRepository
import com.nobodyperfecz.nobodydark.data.ThemeMode
import com.nobodyperfecz.nobodydark.ui.components.Tile
import com.nobodyperfecz.nobodydark.ui.theme.DarkColors
import com.nobodyperfecz.nobodydark.ui.theme.IconTileCharcoal
import com.nobodyperfecz.nobodydark.ui.theme.LightColors
import com.nobodyperfecz.nobodydark.util.IconShape

@Composable
fun SettingsScreen(
    settings: SettingsRepository,
    contentPadding: PaddingValues,
    onOpenAbout: () -> Unit,
) {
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
                    preview = { ThemePreview(mode) },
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
                    preview = { IconShapePreview(shape) },
                )
            }
        }

        // About lives here rather than in the overflow menu: it is reference material, not a tab.
        Tile(modifier = Modifier.fillMaxWidth(), onClick = onOpenAbout) {
            SectionTitle(stringResource(R.string.nav_about))
            Text(
                text = stringResource(R.string.settings_about_desc),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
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
private fun OptionRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    preview: @Composable (() -> Unit)? = null,
) {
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
            modifier = Modifier.weight(1f),
        )
        if (preview != null) {
            Spacer(Modifier.width(12.dp))
            preview()
        }
    }
}

/**
 * One pack glyph on the charcoal tile, masked with [shape] — the same composition the icon browser
 * draws, just small enough to sit at the end of the row.
 */
@Composable
private fun IconShapePreview(shape: IconShape) {
    Box(
        modifier = Modifier.size(PREVIEW_SIZE).clip(shape.shape).background(IconTileCharcoal),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(R.drawable.ic_settings),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
        )
    }
}

/**
 * A miniature of the app itself in [mode]'s palette: background, a card, an accent dot and two text
 * bars. SYSTEM shows the light palette on the left and the dark one on the right, because that mode
 * can be either.
 */
@Composable
private fun ThemePreview(mode: ThemeMode) {
    val outline = MaterialTheme.colorScheme.outlineVariant
    Canvas(modifier = Modifier.size(PREVIEW_SIZE).clip(MaterialTheme.shapes.small)) {
        when (mode) {
            ThemeMode.LIGHT -> drawThemeSample(LightColors)
            ThemeMode.DARK -> drawThemeSample(DarkColors)
            ThemeMode.SYSTEM -> {
                clipRect(right = size.width / 2f) { drawThemeSample(LightColors) }
                clipRect(left = size.width / 2f) { drawThemeSample(DarkColors) }
            }
        }
        drawRect(color = outline, style = Stroke(width = 1.dp.toPx()))
    }
}

/** Paints the miniature over the whole canvas; callers clip it to the half they want. */
private fun DrawScope.drawThemeSample(colors: ColorScheme) {
    val w = size.width
    val h = size.height
    drawRect(color = colors.surface)
    drawRoundRect(
        color = colors.surfaceVariant,
        topLeft = Offset(w * 0.14f, h * 0.20f),
        size = Size(w * 0.72f, h * 0.60f),
        cornerRadius = CornerRadius(w * 0.10f),
    )
    drawCircle(color = colors.primary, radius = w * 0.075f, center = Offset(w * 0.29f, h * 0.40f))
    drawBar(colors.onSurface, w * 0.42f, h * 0.36f, w * 0.32f, h * 0.08f)
    drawBar(colors.onSurfaceVariant, w * 0.24f, h * 0.57f, w * 0.44f, h * 0.07f)
}

private fun DrawScope.drawBar(color: Color, x: Float, y: Float, width: Float, height: Float) {
    drawRoundRect(
        color = color,
        topLeft = Offset(x, y),
        size = Size(width, height),
        cornerRadius = CornerRadius(height / 2f),
    )
}

private val PREVIEW_SIZE = 40.dp
