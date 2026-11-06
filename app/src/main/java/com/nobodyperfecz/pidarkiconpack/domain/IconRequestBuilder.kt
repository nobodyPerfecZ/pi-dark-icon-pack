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
 * Builds the links that open a prefilled icon request on GitHub — one app per request, so each
 * issue can be traced, reviewed and closed on its own.
 *
 * The app has no network access and never will, so a request is not posted through the API — it is
 * handed to the GitHub app, or failing that the browser, as a prefilled `issues/new` form and the
 * user presses Submit themselves. The two take slightly different URLs — see [IssueRequest].
 *
 * `.github/ISSUE_TEMPLATE/icon_request.md` is a markdown template, not an issue form, so GitHub
 * accepts no per-field parameters: the whole issue body arrives as one `body` value that replaces
 * the template's own text. The headings written here therefore have to mirror the template's, so a
 * prefilled issue and a hand-filed one read the same in the issue list.
 *
 * The Launcher activities section carries a `components` array and the path of its file, so it
 * pastes straight into a new `icons/src/<drawable>.toml` with no reformatting. No icons are
 * attached — a prefilled URL cannot carry attachments, and the pack traces from the app's Play
 * Store artwork anyway, so each app is linked to its Play listing instead. The link is built from
 * the package name alone, so an app that is not on Play (F-Droid, sideloaded) gets a dead link;
 * that is harmless, and still names the package.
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

    private fun issueBody(
        appName: String,
        app: InstalledApp,
        activities: List<InstalledApp>,
    ): String = buildString {
        appendLine("## App")
        appendLine()
        appendLine("| Name | Package | Play Store |")
        appendLine("| --- | --- | --- |")
        // A `|` in the label would end the table cell early.
        appendLine(
            "| ${app.label.replace("|", "\\|")} | `${app.packageName}` | " +
                "[Listing](${playStoreUrl(app)}) |"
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
        // The body replaces the template's text wholesale, so the checklist has to be repeated
        // here or an app-filed issue would arrive without it. It arrives ticked: the app has
        // already listed every launcher activity, and the user can still untick in the browser.
        appendLine("## Checklist")
        appendLine()
        appendLine(
            "- [X] I have searched the existing issues and this app has not been requested yet."
        )
        appendLine("- [X] I am using the latest version of the icon pack.")
        appendLine("- [X] I have listed every launcher activity, not just the package name.")
    }

    private fun playStoreUrl(app: InstalledApp): String = playStoreUrl(app.packageName)

    /** Shared with [IconChangeRequestBuilder], so both kinds of request link apps the same way. */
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
