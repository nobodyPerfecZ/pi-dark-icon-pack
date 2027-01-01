/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.domain

import android.net.Uri

/** One prefilled email, as a `mailto:` link, for users without a GitHub account. */
data class EmailRequest(val url: String) {

    companion object {
        /** [contactLink] is a bare `mailto:` link. RFC 6068 wants line breaks as CRLF. */
        fun of(contactLink: String, subject: String, body: String): EmailRequest {
            val text = body.trimEnd().replace("\n", "\r\n")
            return EmailRequest(
                "$contactLink?subject=${Uri.encode(subject)}&body=${Uri.encode(text)}"
            )
        }
    }
}
