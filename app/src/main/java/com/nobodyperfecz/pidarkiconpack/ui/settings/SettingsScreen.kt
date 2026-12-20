/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.settings

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Build
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.AppLanguage
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository
import com.nobodyperfecz.pidarkiconpack.data.ThemeMode
import com.nobodyperfecz.pidarkiconpack.ui.about.ChangelogDialog
import com.nobodyperfecz.pidarkiconpack.ui.components.ICON_FILL
import com.nobodyperfecz.pidarkiconpack.ui.components.PreferenceGroup
import com.nobodyperfecz.pidarkiconpack.ui.components.PreferenceRow
import com.nobodyperfecz.pidarkiconpack.ui.theme.DarkColors
import com.nobodyperfecz.pidarkiconpack.ui.theme.FlagGermanyBlack
import com.nobodyperfecz.pidarkiconpack.ui.theme.FlagGermanyGold
import com.nobodyperfecz.pidarkiconpack.ui.theme.FlagGermanyRed
import com.nobodyperfecz.pidarkiconpack.ui.theme.FlagUkBlue
import com.nobodyperfecz.pidarkiconpack.ui.theme.FlagUkRed
import com.nobodyperfecz.pidarkiconpack.ui.theme.FlagWhite
import com.nobodyperfecz.pidarkiconpack.ui.theme.IconTileCharcoal
import com.nobodyperfecz.pidarkiconpack.ui.theme.LightColors
import com.nobodyperfecz.pidarkiconpack.util.IconShape
import com.nobodyperfecz.pidarkiconpack.util.openUrl

/** The grouped settings list. Pickers open as dialogs. */
@Composable
fun SettingsScreen(
    settings: SettingsRepository,
    contentPadding: PaddingValues,
    onOpenFaqs: () -> Unit,
    onOpenLicenses: () -> Unit,
) {
    val context = LocalContext.current

    val rateLink = stringResource(R.string.rate_and_review_link, BuildConfig.APPLICATION_ID)
    val shareLink = stringResource(R.string.share_link, BuildConfig.APPLICATION_ID)
    val githubUrl = stringResource(R.string.about_github_url)
    val privacyLink = stringResource(R.string.privacy_policy_link)
    val donateUrl = stringResource(R.string.donate_url)

    val themeMode by settings.themeMode.collectAsStateWithLifecycle()
    val iconShape by settings.iconShape.collectAsStateWithLifecycle()
    val language by settings.language.collectAsStateWithLifecycle()

    var picker by remember { mutableStateOf<Picker?>(null) }
    var showChangelog by remember { mutableStateOf(false) }

    Column(
        modifier =
            Modifier.fillMaxWidth()
                .padding(contentPadding)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
    ) {
        PreferenceGroup(stringResource(R.string.group_appearance)) {
            PreferenceRow(
                iconRes = R.drawable.ic_settings_theme,
                title = stringResource(R.string.settings_theme),
                subtitle = stringResource(themeMode.labelRes),
                onClick = { picker = Picker.THEME },
            )
            PreferenceRow(
                iconRes = R.drawable.ic_settings_shape,
                title = stringResource(R.string.settings_icon_shape),
                subtitle = stringResource(iconShape.labelRes),
                onClick = { picker = Picker.SHAPE },
            )
            PreferenceRow(
                iconRes = R.drawable.ic_settings_language,
                title = stringResource(R.string.settings_language),
                subtitle = stringResource(language.labelRes),
                onClick = { picker = Picker.LANGUAGE },
            )
        }

        PreferenceGroup(stringResource(R.string.group_help)) {
            PreferenceRow(
                iconRes = R.drawable.ic_settings_faq,
                title = stringResource(R.string.nav_faqs),
                subtitle = stringResource(R.string.settings_faqs_desc),
                onClick = onOpenFaqs,
            )
        }

        PreferenceGroup(stringResource(R.string.group_project)) {
            PreferenceRow(
                iconRes = R.drawable.ic_about_rate,
                title = stringResource(R.string.about_rate),
                subtitle = stringResource(R.string.about_rate_desc),
                onClick = { context.openUrl(rateLink) },
            )
            PreferenceRow(
                iconRes = R.drawable.ic_about_share,
                title = stringResource(R.string.about_share),
                subtitle = stringResource(R.string.about_share_desc),
                onClick = { context.openUrl(shareLink) },
            )
            PreferenceRow(
                iconRes = R.drawable.ic_settings_donate,
                title = stringResource(R.string.donate_title),
                subtitle = stringResource(R.string.donate_desc),
                onClick = { context.openUrl(donateUrl) },
            )
            PreferenceRow(
                iconRes = R.drawable.ic_about_github,
                title = stringResource(R.string.about_github),
                subtitle = stringResource(R.string.about_github_desc),
                onClick = { context.openUrl(githubUrl) },
            )
        }

        PreferenceGroup(stringResource(R.string.group_legal)) {
            PreferenceRow(
                iconRes = R.drawable.ic_about_privacy,
                title = stringResource(R.string.about_privacy),
                subtitle = stringResource(R.string.about_privacy_desc),
                onClick = { context.openUrl(privacyLink) },
            )
            PreferenceRow(
                iconRes = R.drawable.ic_about_licenses,
                title = stringResource(R.string.nav_licenses),
                subtitle = stringResource(R.string.about_licenses_desc),
                onClick = onOpenLicenses,
            )
        }

        PreferenceGroup(stringResource(R.string.group_app)) {
            PreferenceRow(
                iconRes = R.drawable.ic_about_changelog,
                title = stringResource(R.string.about_changelog),
                subtitle = stringResource(R.string.about_changelog_desc),
                onClick = { showChangelog = true },
            )
            PreferenceRow(
                iconRes = R.drawable.ic_settings_version,
                title = stringResource(R.string.settings_version),
                subtitle = BuildConfig.VERSION_NAME,
            )
        }
    }

    if (showChangelog) ChangelogDialog(onDismiss = { showChangelog = false })

    when (picker) {
        Picker.THEME ->
            PickerDialog(
                title = stringResource(R.string.settings_theme),
                onDismiss = { picker = null },
            ) {
                for (mode in ThemeMode.entries) {
                    OptionRow(
                        label = stringResource(mode.labelRes),
                        selected = mode == themeMode,
                        onClick = { settings.setThemeMode(mode) },
                        preview = { ThemePreview(mode) },
                    )
                }
            }
        Picker.SHAPE ->
            PickerDialog(
                title = stringResource(R.string.settings_icon_shape),
                description = stringResource(R.string.settings_icon_shape_desc),
                onDismiss = { picker = null },
            ) {
                for (shape in IconShape.entries) {
                    OptionRow(
                        label = stringResource(shape.labelRes),
                        selected = shape == iconShape,
                        onClick = { settings.setIconShape(shape) },
                        preview = { IconShapePreview(shape) },
                    )
                }
            }
        Picker.LANGUAGE ->
            PickerDialog(
                title = stringResource(R.string.settings_language),
                onDismiss = { picker = null },
            ) {
                for (option in AppLanguage.entries) {
                    OptionRow(
                        label = stringResource(option.labelRes),
                        selected = option == language,
                        onClick = {
                            picker = null
                            if (option != language) {
                                settings.setLanguage(option)
                                // API 33+ updates the configuration in place; older versions
                                // need the activity rebuilt around the stored locale.
                                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
                                    context.findActivity()?.recreate()
                                }
                            }
                        },
                        preview = { LanguagePreview(option) },
                    )
                }
            }
        null -> Unit
    }
}

/** The settings that open a chooser instead of navigating somewhere. */
private enum class Picker {
    THEME,
    SHAPE,
    LANGUAGE,
}

private tailrec fun Context.findActivity(): Activity? =
    when (this) {
        is Activity -> this
        is ContextWrapper -> baseContext.findActivity()
        else -> null
    }

@Composable
private fun PickerDialog(
    title: String,
    onDismiss: () -> Unit,
    description: String? = null,
    content: @Composable () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column {
                if (description != null) {
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(8.dp))
                }
                content()
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.close)) } },
    )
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
                .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
                .heightIn(min = 60.dp)
                .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected = selected, onClick = null)
        Spacer(Modifier.width(16.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f),
        )
        if (preview != null) {
            Spacer(Modifier.width(12.dp))
            preview()
        }
    }
}

/** One pack glyph on the charcoal tile, masked with [shape], as in the icon browser. */
@Composable
private fun IconShapePreview(shape: IconShape) {
    Box(
        modifier = Modifier.size(PREVIEW_SIZE).clip(shape.shape).background(IconTileCharcoal),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(R.drawable.ic_settings),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().scale(ICON_FILL),
        )
    }
}

/**
 * A miniature in [mode]'s palette: a raised surface with a dot and two text bars. SYSTEM shows the
 * light palette on the left and the dark one on the right, because that mode can be either.
 */
@Composable
private fun ThemePreview(mode: ThemeMode) {
    Canvas(modifier = Modifier.preview()) {
        when (mode) {
            ThemeMode.LIGHT -> drawThemeSample(LightColors)
            ThemeMode.DARK -> drawThemeSample(DarkColors)
            ThemeMode.SYSTEM -> {
                clipRect(right = size.width / 2f) { drawThemeSample(LightColors) }
                clipRect(left = size.width / 2f) { drawThemeSample(DarkColors) }
            }
        }
    }
}

/**
 * The flag of [language], cropped to the preview square. SYSTEM shows the Union Jack on the left
 * and the German flag on the right, like [ThemePreview].
 */
@Composable
private fun LanguagePreview(language: AppLanguage) {
    Canvas(modifier = Modifier.preview()) {
        when (language) {
            AppLanguage.ENGLISH -> drawUnionJack()
            AppLanguage.GERMAN -> drawGermanFlag()
            AppLanguage.SYSTEM -> {
                clipRect(right = size.width / 2f) { drawUnionJack() }
                clipRect(left = size.width / 2f) { drawGermanFlag() }
            }
        }
    }
}

/** Proportions of the 30-unit-high flag: white saltire 6, red saltire 2, white cross 10, red 6. */
private fun DrawScope.drawUnionJack() {
    val w = size.width
    val h = size.height
    val unit = h / 30f
    drawRect(color = FlagUkBlue)
    for ((color, stroke) in listOf(FlagWhite to 6f, FlagUkRed to 2f)) {
        drawLine(color, Offset(0f, 0f), Offset(w, h), strokeWidth = stroke * unit)
        drawLine(color, Offset(0f, h), Offset(w, 0f), strokeWidth = stroke * unit)
    }
    for ((color, stroke) in listOf(FlagWhite to 10f, FlagUkRed to 6f)) {
        val half = stroke * unit / 2f
        drawRect(color, topLeft = Offset(w / 2f - half, 0f), size = Size(half * 2f, h))
        drawRect(color, topLeft = Offset(0f, h / 2f - half), size = Size(w, half * 2f))
    }
}

private fun DrawScope.drawGermanFlag() {
    val stripe = size.height / 3f
    listOf(FlagGermanyBlack, FlagGermanyRed, FlagGermanyGold).forEachIndexed { i, color ->
        drawRect(color, topLeft = Offset(0f, stripe * i), size = Size(size.width, stripe))
    }
}

/** Paints the miniature over the whole canvas; callers clip it to the half they want. */
private fun DrawScope.drawThemeSample(colors: ColorScheme) {
    val w = size.width
    val h = size.height
    drawRect(color = colors.surfaceContainer)
    drawRoundRect(
        color = colors.surfaceContainerHigh,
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

/** The outlined square the theme and language previews are drawn in. */
@Composable
private fun Modifier.preview(): Modifier =
    size(PREVIEW_SIZE)
        .clip(MaterialTheme.shapes.small)
        .border(1.dp, MaterialTheme.colorScheme.outline, MaterialTheme.shapes.small)

private val PREVIEW_SIZE = 40.dp
