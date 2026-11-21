/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.Manifest
import android.app.Application
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.appContainer
import com.nobodyperfecz.pidarkiconpack.data.AppliedPack
import com.nobodyperfecz.pidarkiconpack.data.LauncherCatalog
import com.nobodyperfecz.pidarkiconpack.domain.ApplyResult
import com.nobodyperfecz.pidarkiconpack.domain.ReapplyReminder
import com.nobodyperfecz.pidarkiconpack.domain.UpdateNotice
import com.nobodyperfecz.pidarkiconpack.receivers.PackageReplacedReceiver
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Shadows.shadowOf

@RunWith(AndroidJUnit4::class)
class ReapplyReminderTest {

    private val context: Context = ApplicationProvider.getApplicationContext()
    private val settings
        get() = context.appContainer.settings

    private val notifications
        get() = shadowOf(context.getSystemService(NotificationManager::class.java)).allNotifications

    private val niagara = LauncherCatalog.entries.single { it.id == "niagara" }

    private fun appliedBeforeTheUpdate() {
        settings.setAppliedPack(AppliedPack(niagara.id, "0.0.1"))
    }

    private fun allowNotifications() {
        shadowOf(context as Application).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
    }

    private fun sendUpdateBroadcast() {
        PackageReplacedReceiver().onReceive(context, Intent(Intent.ACTION_MY_PACKAGE_REPLACED))
    }

    @Test
    fun nothingIsPendingBeforeThePackWasEverApplied() {
        assertNull(ReapplyReminder.pendingLauncher(null))
    }

    @Test
    fun nothingIsPendingWhileTheVersionIsUnchanged() {
        assertNull(ReapplyReminder.pendingLauncher(AppliedPack("niagara", "1.0.0"), "1.0.0"))
    }

    @Test
    fun anUpdatePointsBackAtTheAppliedLauncher() {
        assertEquals(
            niagara,
            ReapplyReminder.pendingLauncher(AppliedPack("niagara", "1.0.0"), "1.0.1"),
        )
    }

    @Test
    fun aLauncherNoLongerInTheCatalogIsIgnored() {
        assertNull(ReapplyReminder.pendingLauncher(AppliedPack("gone", "1.0.0"), "1.0.1"))
    }

    @Test
    fun aFreshInstallHasNoPopup() {
        assertNull(ReapplyReminder.pendingNotice(null, null, updated = false, "1.0.1"))
    }

    @Test
    fun anUpdateWithAnUnknownLauncherShowsThePopupWithoutOne() {
        assertEquals(
            UpdateNotice("1.0.1", null),
            ReapplyReminder.pendingNotice(null, null, updated = true, "1.0.1"),
        )
        assertEquals(
            UpdateNotice("1.0.1", null),
            ReapplyReminder.pendingNotice(null, "1.0.0", updated = true, "1.0.1"),
        )
    }

    @Test
    fun anUpdateWithAKnownLauncherShowsThePopupWithIt() {
        assertEquals(
            UpdateNotice("1.0.1", niagara),
            ReapplyReminder.pendingNotice(
                AppliedPack("niagara", "1.0.0"),
                "1.0.0",
                updated = true,
                "1.0.1",
            ),
        )
    }

    @Test
    fun anAnsweredPopupStaysHidden() {
        assertNull(
            ReapplyReminder.pendingNotice(
                AppliedPack("niagara", "1.0.1"),
                "1.0.1",
                updated = true,
                "1.0.1",
            )
        )
    }

    @Test
    fun aFreshInstallIsNotAnUpdate() {
        assertFalse(ReapplyReminder.wasUpdated(context))
    }

    @Test
    fun applyingRemembersTheLauncherWithTheCurrentVersion() {
        val result = ReapplyReminder.apply(context, niagara)

        assertTrue(result is ApplyResult.ShowInstructions)
        assertEquals(AppliedPack(niagara.id, BuildConfig.VERSION_NAME), settings.appliedPack.value)
        assertEquals(BuildConfig.VERSION_NAME, settings.seenVersion.value)
    }

    @Test
    fun dismissingKeepsTheLauncherButHidesTheReminder() {
        appliedBeforeTheUpdate()

        ReapplyReminder.dismiss(context)

        assertEquals(AppliedPack(niagara.id, BuildConfig.VERSION_NAME), settings.appliedPack.value)
        assertNull(ReapplyReminder.pendingLauncher(settings.appliedPack.value))
    }

    @Test
    fun dismissingWithoutAKnownLauncherStillHidesThePopup() {
        ReapplyReminder.dismiss(context)

        assertNull(settings.appliedPack.value)
        assertEquals(BuildConfig.VERSION_NAME, settings.seenVersion.value)
    }

    @Test
    fun anUpdateNotifiesWhenThePackWasAppliedBefore() {
        appliedBeforeTheUpdate()
        allowNotifications()

        sendUpdateBroadcast()

        val notification = notifications.single()
        assertEquals(
            context.getString(R.string.reapply_notification_text, niagara.name),
            notification.extras.getString("android.text"),
        )
    }

    @Test
    fun anUpdateStaysQuietWhenThePackWasNeverApplied() {
        allowNotifications()

        sendUpdateBroadcast()

        assertTrue(notifications.isEmpty())
    }

    @Test
    fun anUpdateStaysQuietWithoutTheNotificationPermission() {
        appliedBeforeTheUpdate()

        sendUpdateBroadcast()

        assertTrue(notifications.isEmpty())
    }

    @Test
    fun applyingAgainClearsTheNotification() {
        appliedBeforeTheUpdate()
        allowNotifications()
        sendUpdateBroadcast()

        ReapplyReminder.apply(context, niagara)

        assertTrue(notifications.isEmpty())
    }

    @Test
    fun thePermissionIsAskedForOnlyOnce() {
        assertTrue(ReapplyReminder.shouldAskForNotifications(context))

        settings.notificationPermissionAsked = true

        assertFalse(ReapplyReminder.shouldAskForNotifications(context))
    }
}
