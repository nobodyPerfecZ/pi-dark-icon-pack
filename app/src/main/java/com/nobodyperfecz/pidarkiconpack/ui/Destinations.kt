/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui

import com.nobodyperfecz.pidarkiconpack.R

/** Every screen the app can navigate to. Bottom-bar entries are the ones with an [iconRes]. */
enum class Destination(
    val route: String,
    val titleRes: Int,
    val iconRes: Int? = null,
    /** The filled variant shown while the entry is selected. */
    val selectedIconRes: Int? = iconRes,
) {
    HOME("home", R.string.nav_home, R.drawable.ic_nav_home, R.drawable.ic_nav_home_selected),
    ICONS("icons", R.string.nav_icons, R.drawable.ic_nav_icons),
    APPLY("apply", R.string.nav_apply, R.drawable.ic_nav_apply, R.drawable.ic_nav_apply_selected),
    REQUEST(
        "request",
        R.string.nav_request,
        R.drawable.ic_nav_request,
        R.drawable.ic_nav_request_selected,
    ),
    SETTINGS("settings", R.string.nav_settings),
    FAQS("faqs", R.string.nav_faqs),
    LICENSES("licenses", R.string.nav_licenses);

    companion object {
        val bottomBar = listOf(HOME, ICONS, APPLY, REQUEST)

        /** Resolves the `nd_destination` extra carried by the launcher shortcuts. */
        fun fromShortcut(value: String?): Destination? = entries.firstOrNull { it.route == value }
    }
}
