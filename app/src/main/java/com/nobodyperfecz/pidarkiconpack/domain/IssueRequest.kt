/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.domain

import android.net.Uri

/**
 * One prefilled GitHub issue, addressed to each of the two places that can open it.
 *
 * The two need different URLs because they treat the `template` parameter differently. The browser
 * lets `body` replace the template's text, and needs `template` to pick up the template's label and
 * to get past the disabled blank-issue form. The GitHub app does the opposite: given `template` it
 * loads the template and throws `body` away, leaving every placeholder in place — so [appUrl] goes
 * without it. The app ignores `labels` too, so an issue filed through it arrives unlabelled.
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
