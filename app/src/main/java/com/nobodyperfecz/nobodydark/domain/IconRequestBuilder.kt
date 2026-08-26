package com.nobodyperfecz.nobodydark.domain

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Build
import androidx.core.content.FileProvider
import com.nobodyperfecz.nobodydark.BuildConfig
import com.nobodyperfecz.nobodydark.R
import com.nobodyperfecz.nobodydark.data.model.InstalledApp
import com.nobodyperfecz.nobodydark.util.toBitmap
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Packs an icon request into a zip and hands it to an email client.
 *
 * The zip contains one 192x192 PNG per requested app plus an `appfilter.xml` fragment written in
 * exactly the form `scripts/generate_xmls.py` expects, so the entries paste straight into the
 * generator's `categories` table with no reformatting. Only appfilter is emitted — `drawable.xml`
 * and `theme_resources.xml` are derived by the generator, so shipping them would just be noise to
 * throw away on the receiving end.
 */
object IconRequestBuilder {

    /** Matches the pack's canvas in `scripts/generate_svgs.py`. */
    private const val ICON_SIZE = 192

    suspend fun build(context: Context, apps: List<InstalledApp>): Intent =
        withContext(Dispatchers.IO) {
            val dir = File(context.cacheDir, "icon_request")
            dir.deleteRecursively()
            dir.mkdirs()

            val files = mutableListOf<File>()
            files += writeAppfilterFragment(dir, apps)
            files += writeIcons(context, dir, apps)

            val stamp = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(Date())
            val zip = File(dir, "request-$stamp.zip")
            ZipOutputStream(zip.outputStream().buffered()).use { out ->
                for (file in files) {
                    out.putNextEntry(ZipEntry(file.name))
                    file.inputStream().use { it.copyTo(out) }
                    out.closeEntry()
                }
            }

            val uri =
                FileProvider.getUriForFile(
                    context,
                    "${BuildConfig.APPLICATION_ID}.fileProvider",
                    zip,
                )
            Intent(Intent.ACTION_SEND)
                .setType("application/zip")
                .putExtra(Intent.EXTRA_EMAIL, arrayOf(context.getString(R.string.request_email)))
                .putExtra(
                    Intent.EXTRA_SUBJECT,
                    context.getString(
                        R.string.request_email_subject,
                        context.getString(R.string.app_name),
                    ),
                )
                .putExtra(Intent.EXTRA_TEXT, buildBody(apps))
                .putExtra(Intent.EXTRA_STREAM, uri)
                .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

    private fun writeAppfilterFragment(dir: File, apps: List<InstalledApp>): File {
        val file = File(dir, "appfilter.xml")
        file.writeText(
            buildString {
                for (app in apps) {
                    appendLine("<!-- ${app.label} -->")
                    appendLine(
                        "<item component=\"ComponentInfo{${app.component}}\" " +
                            "drawable=\"${app.suggestedDrawableName}\" />"
                    )
                }
            }
        )
        return file
    }

    private fun writeIcons(context: Context, dir: File, apps: List<InstalledApp>): List<File> {
        val pm = context.packageManager
        return apps.mapNotNull { app ->
            runCatching {
                    val drawable =
                        pm.getActivityIcon(ComponentName(app.packageName, app.activityName))
                    val file = File(dir, "${app.suggestedDrawableName}.png")
                    FileOutputStream(file).use { out ->
                        drawable.toBitmap(ICON_SIZE).compress(Bitmap.CompressFormat.PNG, 100, out)
                    }
                    file
                }
                .getOrNull()
        }
    }

    /**
     * Written directly, rather than post-processing someone else's template — the old dashboard
     * built this body itself and MainActivity had to regex its branding back out.
     */
    private fun buildBody(apps: List<InstalledApp>): String = buildString {
        appendLine("Manufacturer : ${Build.MANUFACTURER}")
        appendLine("Model : ${Build.MODEL}")
        appendLine("Android Version : ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})")
        appendLine("Icon Pack Version : ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
        appendLine("Requested Icons : ${apps.size}")
        appendLine()
        for (app in apps) {
            appendLine("${app.label} (${app.component})")
        }
    }
}
