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

fun Context.startSafely(intent: Intent): Boolean =
    try {
        startActivity(intent)
        true
    } catch (ignored: ActivityNotFoundException) {
        false
    }
