/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.domain

import android.content.Context
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem

/**
 * Builds the links that open a prefilled change request, on GitHub or as an email, for an icon
 * already in the pack.
 *
 * Works like [IconRequestBuilder]; the headings mirror `.github/ISSUE_TEMPLATE/icon_change.md`. The
 * "What does not match" section is left as an HTML comment for the user to fill in.
 */
object IconChangeRequestBuilder {

    /** [components] are every `package/activity` that [icon] is mapped to in `appfilter.xml`. */
    fun issueRequest(context: Context, icon: IconItem, components: List<String>): IssueRequest {
        val base = context.getString(R.string.about_github_url) + "/issues/new"
        val title = context.getString(R.string.icon_change_issue_title, icon.displayName)
        val appName = context.getString(R.string.app_name)
        val body = issueBody(appName, icon, components)
        return IssueRequest.of(base, "icon_change.md", title, body)
    }

    /** The same request as [issueRequest] as an email, in plain text instead of Markdown. */
    fun emailRequest(context: Context, icon: IconItem, components: List<String>): EmailRequest {
        val contactLink = context.getString(R.string.contact_link)
        val subject = context.getString(R.string.icon_change_issue_title, icon.displayName)
        val prompt = context.getString(R.string.email_change_prompt)
        return EmailRequest.of(contactLink, subject, emailBody(prompt, icon, components))
    }

    /** [prompt] comes first, so the user sees what to fill in without scrolling. */
    private fun emailBody(prompt: String, icon: IconItem, components: List<String>): String =
        buildString {
            appendLine(prompt)
            appendLine()
            appendLine()
            appendLine("Icon: ${icon.displayName} (${icon.drawableName})")
            for (pkg in components.map { it.substringBefore('/') }.distinct()) {
                appendLine("Package: $pkg")
            }
            appendLine()
            append(IconRequestBuilder.deviceInfo())
        }

    private fun issueBody(appName: String, icon: IconItem, components: List<String>): String =
        buildString {
            appendLine("## Icon")
            appendLine()
            appendLine("| Name | Drawable |")
            appendLine("| --- | --- |")
            appendLine("| ${icon.displayName} | `${icon.drawableName}` |")
            appendLine()
            appendLine("## Apps")
            appendLine()
            val packages = components.map { it.substringBefore('/') }.distinct()
            if (packages.isEmpty()) {
                appendLine("_Not mapped to any app — picker-only icon._")
            } else {
                appendLine("| Package | Play Store |")
                appendLine("| --- | --- |")
                for (pkg in packages) {
                    appendLine("| `$pkg` | [Listing](${IconRequestBuilder.playStoreUrl(pkg)}) |")
                }
            }
            appendLine()
            appendLine("## What does not match")
            appendLine()
            appendLine(
                "<!-- Describe what differs from the app's current icon, e.g. the logo was " +
                    "redesigned, a detail is missing, or the glyph is too small or too large. -->"
            )
            appendLine()
            appendLine("## Device and pack version")
            appendLine()
            appendLine("```text")
            append(IconRequestBuilder.deviceInfo())
            appendLine("```")
            appendLine()
            appendLine("## Notes")
            appendLine()
            appendLine("- This request was auto-generated with the $appName app.")
            appendLine()
            // The body replaces the template, so the checklist is repeated here.
            appendLine("## Checklist")
            appendLine()
            appendLine(
                "- [ ] I have searched the existing issues and no change for this icon has been " +
                    "requested yet."
            )
            appendLine("- [X] I am using the latest version of the icon pack.")
            appendLine("- [ ] I have described what does not match the app's current icon.")
        }
}
