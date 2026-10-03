package com.nobodyperfecz.nobodydark.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri

/**
 * Opens a URL, returning false if the device has no browser or mail client. Callers that have
 * somewhere to say so — the request screen's snackbar — report the failure; the rest ignore it,
 * because there is nothing sensible to fall back to.
 */
fun Context.openUrl(url: String): Boolean =
    try {
        startActivity(
            Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
        true
    } catch (ignored: ActivityNotFoundException) {
        false
    }

/**
 * Opens a URL in the browser, even when an installed app has claimed its host.
 *
 * The prefilled GitHub requests need this. The GitHub app registers for `github.com` links, so a
 * plain [openUrl] lands there — and the app drops the `title` and `body` query parameters, leaving
 * the user with the bare issue template and every placeholder still in it. Only the browser honours
 * the prefill.
 *
 * The selector does the routing: the intent is resolved as if it were a hostless `https:` link,
 * which no app-link filter can match and only browsers handle, and the real URL is what gets
 * delivered. Nothing is queried, so this needs no `<queries>` entry. A device with no browser falls
 * back to [openUrl], so whatever does handle the link still gets the chance.
 */
fun Context.openInBrowser(url: String): Boolean {
    val browser =
        Intent(Intent.ACTION_VIEW, Uri.fromParts("https", "", null))
            .addCategory(Intent.CATEGORY_BROWSABLE)
    val intent =
        Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK).apply {
            selector = browser
        }
    return startSafely(intent) || openUrl(url)
}

fun Context.startSafely(intent: Intent): Boolean =
    try {
        startActivity(intent)
        true
    } catch (ignored: ActivityNotFoundException) {
        false
    }
