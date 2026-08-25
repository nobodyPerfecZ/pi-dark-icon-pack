package com.nobodyperfecz.nobodydark.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.core.text.HtmlCompat

/**
 * The home and about copy are authored as HTML (they came over from CandyBar's CDATA config
 * strings). This renders the inline markup without pulling in a WebView or a TextView.
 */
@Composable
fun rememberHtmlText(resId: Int): AnnotatedString {
    val context = LocalContext.current
    return remember(resId) {
        val spanned =
            HtmlCompat.fromHtml(context.getString(resId), HtmlCompat.FROM_HTML_MODE_LEGACY)
        AnnotatedString(spanned.toString().trimEnd())
    }
}
