/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.content.Context
import android.net.Uri
import androidx.core.net.MailTo
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApp
import com.nobodyperfecz.pidarkiconpack.domain.IconChangeRequestBuilder
import com.nobodyperfecz.pidarkiconpack.domain.IconRequestBuilder
import com.nobodyperfecz.pidarkiconpack.domain.IssueRequest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class IssueBuildersTest {

    private val context: Context = ApplicationProvider.getApplicationContext()

    private val main = InstalledApp("Foo | Bar", "org.foo", "org.foo.Main", false)
    private val second = InstalledApp("Foo Extra", "org.foo", "org.foo.Extra", false)

    private fun IssueRequest.param(name: String) = Uri.parse(browserUrl).getQueryParameter(name)!!

    private fun addRequest() = IconRequestBuilder.issueRequest(context, main, listOf(main, second))

    private fun changeRequest(vararg components: String) =
        IconChangeRequestBuilder.issueRequest(
            context,
            IconItem("ic_foo_bar", 1),
            components.toList(),
        )

    @Test
    fun theAddRequestTitleMatchesTheTemplate() {
        assertEquals("[ICON] Add app icon 'Foo | Bar'", addRequest().param("title"))
    }

    @Test
    fun theAddRequestUsesItsTemplate() {
        assertEquals("icon_request.md", addRequest().param("template"))
    }

    @Test
    fun aPipeInTheLabelCannotEndTheTableCell() {
        assertTrue(addRequest().param("body").contains("| Foo \\| Bar | `org.foo` |"))
    }

    @Test
    fun everyActivityBecomesAComponentsEntryReadyToPaste() {
        val expected =
            """
            # icons/src/ic_foo_bar.toml
            components = [
                # Foo | Bar
                "org.foo/org.foo.Main",
                # Foo Extra
                "org.foo/org.foo.Extra",
            ]
            """
                .trimIndent()
        assertTrue(addRequest().param("body").contains(expected))
    }

    @Test
    fun theAddRequestLinksThePlayListing() {
        assertTrue(
            addRequest()
                .param("body")
                .contains("[Listing](https://play.google.com/store/apps/details?id=org.foo)")
        )
    }

    @Test
    fun theChangeRequestTitleMatchesTheTemplate() {
        assertEquals("[ICON] Change app icon 'Foo Bar'", changeRequest().param("title"))
    }

    @Test
    fun theChangeRequestUsesItsTemplate() {
        assertEquals("icon_change.md", changeRequest().param("template"))
    }

    @Test
    fun theChangeRequestListsEachPackageOnce() {
        val body = changeRequest("org.foo/org.foo.Main", "org.foo/org.foo.Extra").param("body")
        assertEquals(1, Regex("""\| `org\.foo` \|""").findAll(body).count())
    }

    @Test
    fun theAddEmailCarriesTheAppAndItsComponentsInPlainText() {
        val mail =
            MailTo.parse(IconRequestBuilder.emailRequest(context, main, listOf(main, second)).url)
        assertEquals("kontakt@nobodyperfecz.de", mail.to)
        assertEquals("[ICON] Add app icon 'Foo | Bar'", mail.subject)
        assertTrue(mail.body!!.contains("Package: org.foo\r\n"))
        assertTrue(mail.body!!.contains("\"org.foo/org.foo.Extra\","))
        assertFalse(mail.body!!.contains("| --- |"))
    }

    @Test
    fun theChangeEmailStartsWithWhatTheUserHasToFillIn() {
        val components = listOf("org.foo/org.foo.Main", "org.foo/org.foo.Extra")
        val mail =
            MailTo.parse(
                IconChangeRequestBuilder.emailRequest(
                        context,
                        IconItem("ic_foo_bar", 1),
                        components,
                    )
                    .url
            )
        assertEquals("[ICON] Change app icon 'Foo Bar'", mail.subject)
        assertTrue(mail.body!!.startsWith(context.getString(R.string.email_change_prompt)))
        assertTrue(mail.body!!.contains("(ic_foo_bar)"))
        assertEquals(1, Regex("Package: org\\.foo").findAll(mail.body!!).count())
    }

    @Test
    fun aPickerOnlyIconSaysItThemesNoApp() {
        val body = changeRequest().param("body")
        assertTrue(body.contains("picker-only icon"))
        assertFalse(body.contains("| Package | Play Store |"))
    }
}
