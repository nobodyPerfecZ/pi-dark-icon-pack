/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.core.text.HtmlCompat

/** Renders a string resource written as HTML to plain text, without a WebView or TextView. */
@Composable
fun rememberHtmlText(resId: Int): AnnotatedString {
    val context = LocalContext.current
    // A language switch changes the configuration in place, without a recreate.
    val configuration = LocalConfiguration.current
    return remember(resId, configuration) {
        val spanned =
            HtmlCompat.fromHtml(context.getString(resId), HtmlCompat.FROM_HTML_MODE_LEGACY)
        AnnotatedString(spanned.toString().trimEnd())
    }
}
