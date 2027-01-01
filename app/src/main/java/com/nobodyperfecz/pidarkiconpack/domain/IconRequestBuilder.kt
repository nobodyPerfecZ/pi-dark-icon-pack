/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.domain

import android.content.Context
import android.os.Build
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.data.model.InstalledApp

/**
 * Builds the links that open a prefilled icon request on GitHub or as an email, one app per
 * request.
 *
 * The app has no network access, so the issue is opened as a prefilled `issues/new` form and the
 * user submits it (see [IssueRequest]). The whole body replaces the text of
 * `.github/ISSUE_TEMPLATE/icon_request.md`, so its headings must mirror the template's. The
 * Launcher activities section pastes straight into a new `icons/src/<drawable>.toml`.
 */
object IconRequestBuilder {

    /**
     * [app] names the request — its label is the issue title. [activities] are all of that app's
     * unthemed launcher activities, [app] included, and each becomes one `components` entry.
     */
    fun issueRequest(
        context: Context,
        app: InstalledApp,
        activities: List<InstalledApp>,
    ): IssueRequest {
        val base = context.getString(R.string.about_github_url) + "/issues/new"
        val title = context.getString(R.string.request_issue_title, app.label)
        val appName = context.getString(R.string.app_name)
        val body = issueBody(appName, app, activities)
        return IssueRequest.of(base, "icon_request.md", title, body)
    }

    /** The same request as [issueRequest] as an email, in plain text instead of Markdown. */
    fun emailRequest(
        context: Context,
        app: InstalledApp,
        activities: List<InstalledApp>,
    ): EmailRequest {
        val contactLink = context.getString(R.string.contact_link)
        val subject = context.getString(R.string.request_issue_title, app.label)
        return EmailRequest.of(contactLink, subject, emailBody(app, activities))
    }

    private fun emailBody(app: InstalledApp, activities: List<InstalledApp>): String = buildString {
        appendLine("App: ${app.label}")
        appendLine("Package: ${app.packageName}")
        appendLine("Play Store: ${playStoreUrl(app.packageName)}")
        appendLine()
        append(componentsFragment(app, activities))
        appendLine()
        append(deviceInfo())
    }

    private fun issueBody(
        appName: String,
        app: InstalledApp,
        activities: List<InstalledApp>,
    ): String = buildString {
        appendLine("## App")
        appendLine()
        appendLine("| Name | Package | Play Store |")
        appendLine("| --- | --- | --- |")
        appendLine(
            "| ${app.label.replace("|", "\\|")} | `${app.packageName}` | " +
                "[Listing](${playStoreUrl(app.packageName)}) |"
        )
        appendLine()
        appendLine("## Launcher activities")
        appendLine()
        appendLine("```toml")
        append(componentsFragment(app, activities))
        appendLine("```")
        appendLine()
        appendLine("## Device and pack version")
        appendLine()
        appendLine("```text")
        append(deviceInfo())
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
            "- [X] I have searched the existing issues and this app has not been requested yet."
        )
        appendLine("- [X] I am using the latest version of the icon pack.")
        appendLine("- [X] I have listed every launcher activity, not just the package name.")
    }

    internal fun playStoreUrl(packageName: String): String =
        "https://play.google.com/store/apps/details?id=$packageName"

    private fun componentsFragment(app: InstalledApp, activities: List<InstalledApp>): String =
        buildString {
            appendLine("# icons/src/${app.suggestedDrawableName}.toml")
            appendLine("components = [")
            for (activity in activities) {
                appendLine("    # ${activity.label}")
                appendLine("    \"${activity.component}\",")
            }
            appendLine("]")
        }

    internal fun deviceInfo(): String = buildString {
        appendLine("Manufacturer : ${Build.MANUFACTURER}")
        appendLine("Model : ${Build.MODEL}")
        appendLine("Android Version : ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})")
        appendLine("Icon Pack Version : ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
    }
}
