/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.data.model

import androidx.annotation.DrawableRes
import kotlin.math.roundToInt

/** One icon in the pack, as listed by `res/xml/drawable.xml`. */
data class IconItem(val drawableName: String, @param:DrawableRes val resId: Int) {
    /** `ic_google_calendar` -> `Google Calendar`. The pack has no separate label table. */
    val displayName: String =
        drawableName
            .removePrefix("ic_")
            .split('_')
            .filter { it.isNotEmpty() }
            .joinToString(" ") { it.replaceFirstChar(Char::uppercaseChar) }
}

/** A `<category title="...">` block from `res/xml/drawable.xml` and the icons that follow it. */
data class IconCategory(val title: String, val icons: List<IconItem>)

/** A launcher activity installed on this device. */
data class InstalledApp(
    val label: String,
    val packageName: String,
    val activityName: String,
    val themed: Boolean,
    /** The pack's drawable for this activity, or null when it has none. */
    val drawableName: String? = null,
) {
    val component: String = "$packageName/$activityName"

    /** The drawable name this app would get in the pack, matching the `icons/src/` file names. */
    val suggestedDrawableName: String =
        "ic_" +
            label
                .lowercase()
                .map { if (it.isLetterOrDigit()) it else '_' }
                .joinToString("")
                .replace(Regex("_+"), "_")
                .trim('_')
}

/** An app with at least one launcher activity the pack has no icon for. */
data class MissingApp(val packageName: String, val activities: List<InstalledApp>) {
    val label: String
        get() = activities.first().label
}

/** An app whose launcher activities all have an icon in the pack. */
data class CoveredApp(
    val packageName: String,
    val label: String,
    val icon: IconItem,
    /** The title of the category that lists [icon]. */
    val category: String,
)

/** Every installed app, split by whether the pack still misses an icon for it. */
data class InstalledApps(
    val missing: List<MissingApp> = emptyList(),
    val covered: List<CoveredApp> = emptyList(),
) {
    /**
     * The covered share, rounded. Only 100 when nothing is missing, only 0 without covered apps.
     */
    val percent: Int
        get() {
            if (covered.isEmpty()) return 0
            if (missing.isEmpty()) return 100
            val share = 100f * covered.size / (covered.size + missing.size)
            return share.roundToInt().coerceIn(1, 99)
        }
}
