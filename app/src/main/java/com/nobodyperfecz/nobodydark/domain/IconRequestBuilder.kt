package com.nobodyperfecz.nobodydark.domain

import android.content.Context
import android.net.Uri
import android.os.Build
import com.nobodyperfecz.nobodydark.BuildConfig
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.data.model.InstalledApp

/**
 * Builds the URL that opens a prefilled icon request on GitHub — one app per request, so each issue
 * can be traced, reviewed and closed on its own.
 *
 * The app has no network access and never will, so a request is not posted through the API — it is
 * handed to the browser as a prefilled `issues/new` form and the user presses Submit themselves. It
 * has to be the browser: the GitHub app also answers `github.com` links but ignores the prefill, so
 * the URL is opened with `openInBrowser`, never `openUrl`.
 *
 * `.github/ISSUE_TEMPLATE/icon_request.md` is a markdown template, not an issue form, so GitHub
 * accepts no per-field parameters: the whole issue body arrives as one `body` value that replaces
 * the template's own text. The headings written here therefore have to mirror the template's, so a
 * prefilled issue and a hand-filed one read the same in the issue list.
 *
 * The Launcher activities section carries `<item>` lines written in exactly the form
 * `scripts/generate_xmls.py` expects, so they paste straight into the generator's `categories`
 * table with no reformatting. No icons are attached — a prefilled URL cannot carry attachments, and
 * the pack traces from the app's Play Store artwork anyway, so each app is linked to its Play
 * listing instead. The link is built from the package name alone, so an app that is not on Play
 * (F-Droid, sideloaded) gets a dead link; that is harmless, and still names the package.
 */
object IconRequestBuilder {

    /**
     * [app] names the request — its label is the issue title. [activities] are all of that app's
     * unthemed launcher activities, [app] included, and each becomes one `<item>` line.
     */
    fun issueUrl(context: Context, app: InstalledApp, activities: List<InstalledApp>): String {
        val base = context.getString(R.string.about_github_url) + "/issues/new"
        val title = context.getString(R.string.request_issue_title, app.label)
        val appName = context.getString(R.string.app_name)
        return build(base, title, appName, app, activities)
    }

    private fun build(
        base: String,
        title: String,
        appName: String,
        app: InstalledApp,
        activities: List<InstalledApp>,
    ): String =
        Uri.parse(base)
            .buildUpon()
            .appendQueryParameter("template", "icon_request.md")
            .appendQueryParameter("labels", "enhancement")
            .appendQueryParameter("title", title)
            .appendQueryParameter("body", issueBody(appName, app, activities))
            .build()
            .toString()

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
        appendLine("```xml")
        append(appfilterFragment(activities))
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

    private fun appfilterFragment(activities: List<InstalledApp>): String = buildString {
        for (app in activities) {
            appendLine("<!-- ${app.label} -->")
            appendLine(
                "<item component=\"ComponentInfo{${app.component}}\" " +
                    "drawable=\"${app.suggestedDrawableName}\" />"
            )
        }
    }

    internal fun deviceInfo(): String = buildString {
        appendLine("Manufacturer : ${Build.MANUFACTURER}")
        appendLine("Model : ${Build.MODEL}")
        appendLine("Android Version : ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})")
        appendLine("Icon Pack Version : ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
    }
}
