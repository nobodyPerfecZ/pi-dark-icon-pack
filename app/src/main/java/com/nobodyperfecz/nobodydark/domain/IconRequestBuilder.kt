package com.nobodyperfecz.nobodydark.domain

import android.content.Context
import android.net.Uri
import android.os.Build
import com.nobodyperfecz.nobodydark.BuildConfig
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.data.model.InstalledApp

/**
 * Builds the URL that opens a prefilled icon request on GitHub.
 *
 * The app has no network access and never will, so a request is not posted through the API — it is
 * handed to the browser as a prefilled `issues/new` form and the user presses Submit themselves.
 * The parameter names are the `id`s of the fields in `.github/ISSUE_TEMPLATE/icon_request.yml`;
 * renaming a field there breaks the prefill silently, leaving an empty form.
 *
 * The `apps` field carries `<item>` lines written in exactly the form `scripts/generate_xmls.py`
 * expects, so they paste straight into the generator's `categories` table with no reformatting. No
 * icons are attached: the pack traces from the app's Play Store artwork, so the launcher's own PNG
 * would only be thrown away on the receiving end.
 */
object IconRequestBuilder {

    /**
     * Cap on the finished URL. GitHub's own limit is around 8 KB and browsers vary, so this leaves
     * headroom; apps past the cap are dropped and the count is reported instead.
     */
    private const val MAX_URL_LENGTH = 6000

    fun issueUrl(context: Context, apps: List<InstalledApp>): String {
        val base = context.getString(R.string.about_github_url) + "/issues/new"
        val title = context.getString(R.string.request_issue_title, apps.size)

        var included = apps
        var url = build(base, title, included, dropped = 0)
        while (url.length > MAX_URL_LENGTH && included.size > 1) {
            // Halve rather than peel one off — a hundred selected apps would take a hundred
            // rebuilds, and the body is only ever a few kilobytes either way.
            val keep = maxOf(1, included.size / 2)
            included = included.take(keep)
            url = build(base, title, included, dropped = apps.size - included.size)
        }
        return url
    }

    private fun build(base: String, title: String, apps: List<InstalledApp>, dropped: Int): String =
        Uri.parse(base)
            .buildUpon()
            .appendQueryParameter("template", "icon_request.yml")
            .appendQueryParameter("labels", "enhancement")
            .appendQueryParameter("title", title)
            .appendQueryParameter("apps", appfilterFragment(apps, dropped))
            .appendQueryParameter("device", deviceInfo())
            .build()
            .toString()

    private fun appfilterFragment(apps: List<InstalledApp>, dropped: Int): String = buildString {
        for (app in apps) {
            appendLine("<!-- ${app.label} -->")
            appendLine(
                "<item component=\"ComponentInfo{${app.component}}\" " +
                    "drawable=\"${app.suggestedDrawableName}\" />"
            )
        }
        if (dropped > 0) {
            appendLine()
            appendLine("<!-- $dropped more app(s) did not fit in this request. -->")
        }
    }

    private fun deviceInfo(): String = buildString {
        appendLine("Manufacturer : ${Build.MANUFACTURER}")
        appendLine("Model : ${Build.MODEL}")
        appendLine("Android Version : ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})")
        appendLine("Icon Pack Version : ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
    }
}
