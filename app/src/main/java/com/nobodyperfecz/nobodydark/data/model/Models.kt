package com.nobodyperfecz.nobodydark.data.model

import androidx.annotation.DrawableRes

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
) {
    val component: String = "$packageName/$activityName"

    /**
     * The drawable name this app would get in the pack, matching `generate_svgs.py` conventions.
     */
    val suggestedDrawableName: String =
        "ic_" +
            label
                .lowercase()
                .map { if (it.isLetterOrDigit()) it else '_' }
                .joinToString("")
                .replace(Regex("_+"), "_")
                .trim('_')
}

/** The themed-coverage summary shown on the start page. */
data class CoverageStats(val total: Int, val covered: Int, val missing: Int, val percent: Int) {
    companion object {
        val EMPTY = CoverageStats(0, 0, 0, 0)
    }
}
