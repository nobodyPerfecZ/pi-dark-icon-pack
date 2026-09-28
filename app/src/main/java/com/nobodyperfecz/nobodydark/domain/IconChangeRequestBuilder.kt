package com.nobodyperfecz.nobodydark.domain

import android.content.Context
import android.net.Uri
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.data.model.IconItem

/**
 * Builds the URL that opens a prefilled change request on GitHub for an icon already in the pack —
 * typically because the brand has redesigned its logo and the glyph no longer matches it.
 *
 * The sibling of [IconRequestBuilder], and handed to the browser the same way: the app has no
 * network access, so the whole issue travels as the `body` of an `issues/new` URL and the user
 * presses Submit. The headings mirror `.github/ISSUE_TEMPLATE/icon_change.md` for the same reason
 * the add request mirrors `icon_request.md`.
 *
 * What the app cannot know is *what* is wrong, so that section is left as an HTML comment for the
 * user to replace in the browser. Everything else — the drawable, the apps it themes, their Play
 * listings to retrace from — is filled in from the pack's own mapping files.
 */
object IconChangeRequestBuilder {

    /** [components] are every `package/activity` that [icon] is mapped to in `appfilter.xml`. */
    fun issueUrl(context: Context, icon: IconItem, components: List<String>): String {
        val base = context.getString(R.string.about_github_url) + "/issues/new"
        val title = context.getString(R.string.icon_change_issue_title, icon.displayName)
        val appName = context.getString(R.string.app_name)
        return Uri.parse(base)
            .buildUpon()
            .appendQueryParameter("template", "icon_change.md")
            .appendQueryParameter("labels", "enhancement")
            .appendQueryParameter("title", title)
            .appendQueryParameter("body", issueBody(appName, icon, components))
            .build()
            .toString()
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
                // Picker-only icons (folders) are in drawable.xml but theme no app.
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
            // Repeated for the same reason as in the add request: the body replaces the template.
            // Only the version box arrives ticked — the app cannot know about existing issues.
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
