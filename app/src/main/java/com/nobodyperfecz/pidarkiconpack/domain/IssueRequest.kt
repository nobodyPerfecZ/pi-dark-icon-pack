/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.domain

import android.net.Uri

/**
 * One prefilled GitHub issue, as a URL for the GitHub app and one for the browser.
 *
 * The browser needs `template` to get past the disabled blank-issue form. The GitHub app, given
 * `template`, discards `body`, so [appUrl] goes without it.
 */
data class IssueRequest(val appUrl: String, val browserUrl: String) {

    companion object {
        fun of(base: String, template: String, title: String, body: String): IssueRequest {
            fun url(withTemplate: Boolean): String =
                Uri.parse(base)
                    .buildUpon()
                    .apply { if (withTemplate) appendQueryParameter("template", template) }
                    .appendQueryParameter("labels", "enhancement")
                    .appendQueryParameter("title", title)
                    .appendQueryParameter("body", body)
                    .build()
                    .toString()
            return IssueRequest(appUrl = url(withTemplate = false), browserUrl = url(true))
        }
    }
}
