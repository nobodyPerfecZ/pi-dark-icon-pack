/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.domain

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.activities.MainActivity
import com.nobodyperfecz.pidarkiconpack.appContainer
import com.nobodyperfecz.pidarkiconpack.data.AppliedPack
import com.nobodyperfecz.pidarkiconpack.data.LauncherCatalog
import com.nobodyperfecz.pidarkiconpack.data.LauncherEntry
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository

/** What the update popup shows: the new [version], and the [launcher] to apply it in, if known. */
data class UpdateNotice(val version: String, val launcher: LauncherEntry?)

/**
 * Launchers cache an icon pack, and many keep the old icons after the pack updates. The pack cannot
 * make them reload, so it remembers which launcher it was applied to and, after an update, asks the
 * user to apply it there again: as a notification right after the update, and as a popup on Home
 * the next time the app is opened. A pack applied from the launcher's own settings is unknown here,
 * so that popup points to the Apply screen instead.
 */
object ReapplyReminder {

    /** Set on the notification's intent, so MainActivity runs the apply flow straight away. */
    const val EXTRA_REAPPLY = "reapply"

    private const val CHANNEL_ID = "updates"
    private const val NOTIFICATION_ID = 1

    /** The launcher to apply the pack to again, or null when it is up to date or never applied. */
    fun pendingLauncher(
        applied: AppliedPack?,
        currentVersion: String = BuildConfig.VERSION_NAME,
    ): LauncherEntry? {
        if (applied == null || applied.version == currentVersion) return null
        return LauncherCatalog.entries.firstOrNull { it.id == applied.launcherId }
    }

    /**
     * The popup to show on Home, or null. It shows while the known launcher still has the old
     * icons, or once per update that has not been answered yet. A fresh install has nothing new to
     * tell.
     */
    fun pendingNotice(
        applied: AppliedPack?,
        seenVersion: String?,
        updated: Boolean,
        currentVersion: String = BuildConfig.VERSION_NAME,
    ): UpdateNotice? {
        val launcher = pendingLauncher(applied, currentVersion)
        val unseen = seenVersion != currentVersion && (seenVersion != null || updated)
        return if (launcher != null || unseen) UpdateNotice(currentVersion, launcher) else null
    }

    /** True when this install came from an update rather than a fresh install. */
    fun wasUpdated(context: Context): Boolean {
        @Suppress("DEPRECATION")
        val info =
            runCatching { context.packageManager.getPackageInfo(context.packageName, 0) }
                .getOrNull() ?: return false
        return info.firstInstallTime != info.lastUpdateTime
    }

    /** Applies the pack and remembers the launcher with the current version. */
    fun apply(context: Context, entry: LauncherEntry): ApplyResult {
        val result = LauncherApplier.apply(context, entry)
        context.appContainer.settings.setAppliedPack(
            AppliedPack(entry.id, BuildConfig.VERSION_NAME)
        )
        context.appContainer.settings.setSeenVersion(BuildConfig.VERSION_NAME)
        NotificationManagerCompat.from(context).cancel(NOTIFICATION_ID)
        return result
    }

    /** Hides the reminder until the next update, without applying anything. */
    fun dismiss(context: Context) {
        val settings = context.appContainer.settings
        settings.appliedPack.value?.let {
            settings.setAppliedPack(it.copy(version = BuildConfig.VERSION_NAME))
        }
        settings.setSeenVersion(BuildConfig.VERSION_NAME)
        NotificationManagerCompat.from(context).cancel(NOTIFICATION_ID)
    }

    /** True once on API 33+, while notifications are not allowed yet. */
    fun shouldAskForNotifications(context: Context): Boolean =
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !hasNotificationPermission(context) &&
            !context.appContainer.settings.notificationPermissionAsked

    /** Posts the reminder after an update, if there is a launcher to apply the pack to again. */
    fun notifyIfPending(context: Context) {
        val entry = pendingLauncher(context.appContainer.settings.appliedPack.value) ?: return
        val manager = NotificationManagerCompat.from(context)
        if (!manager.areNotificationsEnabled()) return
        if (
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS,
                ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }
        // A receiver runs with the system locale; below API 33 the app's own one is applied here.
        val localized = SettingsRepository.localizedContext(context)
        manager.createNotificationChannel(
            NotificationChannelCompat.Builder(
                    CHANNEL_ID,
                    NotificationManagerCompat.IMPORTANCE_DEFAULT,
                )
                .setName(localized.getString(R.string.reapply_channel_name))
                .setDescription(localized.getString(R.string.reapply_channel_description))
                .build()
        )
        val open =
            Intent(context, MainActivity::class.java)
                .putExtra(EXTRA_REAPPLY, true)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val contentIntent =
            PendingIntent.getActivity(
                context,
                0,
                open,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
            )
        val notification =
            NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_nav_apply)
                .setContentTitle(localized.getString(R.string.reapply_notification_title))
                .setContentText(localized.getString(R.string.reapply_notification_text, entry.name))
                .setContentIntent(contentIntent)
                .setAutoCancel(true)
                .build()
        manager.notify(NOTIFICATION_ID, notification)
    }

    private fun hasNotificationPermission(context: Context): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
                PackageManager.PERMISSION_GRANTED
}
