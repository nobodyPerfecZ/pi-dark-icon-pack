package com.nobodyperfecz.nobodydark.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri

/** Opens a URL, quietly doing nothing if the device has no browser or mail client. */
fun Context.openUrl(url: String) {
    try {
        startActivity(
            Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    } catch (ignored: ActivityNotFoundException) {
        // Nothing sensible to fall back to.
    }
}

fun Context.startSafely(intent: Intent): Boolean =
    try {
        startActivity(intent)
        true
    } catch (ignored: ActivityNotFoundException) {
        false
    }
