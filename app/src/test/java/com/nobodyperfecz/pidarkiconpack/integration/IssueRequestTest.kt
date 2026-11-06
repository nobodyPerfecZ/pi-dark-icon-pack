/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.net.Uri
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.domain.IssueRequest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class IssueRequestTest {

    private val body = "## App\n\n| a | b |\n& = ? #"
    private val request =
        IssueRequest.of("https://github.com/o/r/issues/new", "t.md", "A title", body)

    @Test
    fun theBrowserUrlNamesTheTemplate() {
        assertEquals("t.md", Uri.parse(request.browserUrl).getQueryParameter("template"))
    }

    @Test
    fun theAppUrlOmitsTheTemplateOrTheGitHubAppDiscardsTheBody() {
        assertNull(Uri.parse(request.appUrl).getQueryParameter("template"))
    }

    @Test
    fun bothUrlsCarryTheBodyAndTitleIntact() {
        for (url in listOf(request.appUrl, request.browserUrl)) {
            val uri = Uri.parse(url)
            assertEquals(body, uri.getQueryParameter("body"))
            assertEquals("A title", uri.getQueryParameter("title"))
            assertEquals("enhancement", uri.getQueryParameter("labels"))
        }
    }
}
