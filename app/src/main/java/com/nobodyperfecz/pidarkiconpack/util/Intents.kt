/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import com.nobodyperfecz.pidarkiconpack.domain.IssueRequest

private const val GITHUB_APP = "com.github.android"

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
 * Opens a prefilled GitHub issue in the GitHub app if it is installed, otherwise in the browser.
 *
 * The target is chosen here rather than left to Android, because each one needs its own URL (see
 * [IssueRequest]) and a plain [openUrl] cannot know which of the two will answer: the GitHub app
 * registers for `github.com` links, and handed the browser's URL it shows the bare issue template
 * with every placeholder still in it. Naming the package needs no `<queries>` entry — a missing or
 * disabled app simply fails to start, and the browser takes over.
 */
fun Context.openIssueRequest(request: IssueRequest): Boolean {
    val inApp =
        Intent(Intent.ACTION_VIEW, Uri.parse(request.appUrl))
            .setPackage(GITHUB_APP)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    return startSafely(inApp) || openInBrowser(request.browserUrl)
}

/**
 * Opens a URL in the browser, even when an installed app has claimed its host.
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
