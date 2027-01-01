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
import com.nobodyperfecz.pidarkiconpack.domain.EmailRequest
import com.nobodyperfecz.pidarkiconpack.domain.IssueRequest

private const val GITHUB_APP = "com.github.android"

/** Opens a URL, returning false if no app on the device can handle it. */
fun Context.openUrl(url: String): Boolean =
    startSafely(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))

/**
 * Opens a prefilled GitHub issue in the GitHub app if it is installed, otherwise in the browser.
 *
 * Each target needs its own URL (see [IssueRequest]), so the target is picked here instead of by
 * Android. Naming the package needs no `<queries>` entry: a missing app fails to start and the
 * browser takes over.
 */
fun Context.openIssueRequest(request: IssueRequest): Boolean {
    val inApp =
        Intent(Intent.ACTION_VIEW, Uri.parse(request.appUrl))
            .setPackage(GITHUB_APP)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    return startSafely(inApp) || openInBrowser(request.browserUrl)
}

/** Opens a prefilled email. Only email apps handle `SENDTO` with a `mailto:` link. */
fun Context.openEmailRequest(request: EmailRequest): Boolean =
    startSafely(
        Intent(Intent.ACTION_SENDTO, Uri.parse(request.url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    )

/**
 * Opens a URL in the browser, even when an installed app has claimed its host.
 *
 * The selector resolves the intent as a hostless `https:` link, which only browsers handle, and the
 * real URL is delivered. Without a browser it falls back to [openUrl].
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
