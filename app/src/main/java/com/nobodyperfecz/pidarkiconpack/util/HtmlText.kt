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

/**
 * The home and about copy are authored as HTML (a leftover of the old CDATA config strings). This
 * renders the inline markup without pulling in a WebView or a TextView.
 */
@Composable
fun rememberHtmlText(resId: Int): AnnotatedString {
    val context = LocalContext.current
    // Keyed on the configuration too: a language switch updates it in place without a recreate.
    val configuration = LocalConfiguration.current
    return remember(resId, configuration) {
        val spanned =
            HtmlCompat.fromHtml(context.getString(resId), HtmlCompat.FROM_HTML_MODE_LEGACY)
        AnnotatedString(spanned.toString().trimEnd())
    }
}
