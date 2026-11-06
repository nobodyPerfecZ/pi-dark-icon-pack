/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.app.Application
import android.content.ComponentName
import android.content.Intent
import android.content.IntentFilter
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.domain.IssueRequest
import com.nobodyperfecz.pidarkiconpack.util.openIssueRequest
import com.nobodyperfecz.pidarkiconpack.util.openUrl
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Shadows.shadowOf

@RunWith(AndroidJUnit4::class)
class IntentsTest {

    private val context: Application = ApplicationProvider.getApplicationContext()
    private val device = TestDevice(context)
    private val request = IssueRequest("https://github.com/app", "https://github.com/browser")

    @Before
    fun failUnresolvableIntents() {
        shadowOf(context).checkActivities(true)
    }

    private fun addViewHandler(packageName: String) {
        device.addActivityHandling(
            ComponentName(packageName, "$packageName.Main"),
            IntentFilter(Intent.ACTION_VIEW).apply {
                addCategory(Intent.CATEGORY_DEFAULT)
                addCategory(Intent.CATEGORY_BROWSABLE)
                addDataScheme("https")
            },
        )
    }

    @Test
    fun theGitHubAppGetsTheUrlWithoutATemplate() {
        addViewHandler("com.github.android")

        assertTrue(context.openIssueRequest(request))

        val started = shadowOf(context).nextStartedActivity
        assertEquals("com.github.android", started.`package`)
        assertEquals(request.appUrl, started.dataString)
    }

    @Test
    fun withoutTheGitHubAppTheBrowserGetsItsOwnUrl() {
        addViewHandler("org.example.browser")

        assertTrue(context.openIssueRequest(request))

        assertEquals(request.browserUrl, shadowOf(context).nextStartedActivity.dataString)
    }

    @Test
    fun aDeviceWithNothingToOpenItReportsFailure() {
        assertFalse(context.openIssueRequest(request))
        assertFalse(context.openUrl("https://example.org"))
    }
}
