/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.Manifest
import android.app.Application
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.activities.MainActivity
import com.nobodyperfecz.pidarkiconpack.appContainer
import com.nobodyperfecz.pidarkiconpack.data.AppliedPack
import com.nobodyperfecz.pidarkiconpack.data.LauncherCatalog
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.UNTHEMED_ACTIVITY
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.UNTHEMED_PACKAGE
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Shadows.shadowOf

/** The whole app under Robolectric: every screen, driven the way a user would. */
@RunWith(AndroidJUnit4::class)
class AppScreensTest {

    private val app: Application = ApplicationProvider.getApplicationContext()
    private val device = TestDevice(app)

    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private val robot = ScreenRobot(rule) { rule.activity }
    private val settings
        get() = app.appContainer.settings

    private val updateTitle
        get() = robot.text(R.string.reapply_title, BuildConfig.VERSION_NAME)

    private val nothing = LauncherCatalog.entries.single { it.id == "nothing" }

    @Before
    fun setUp() {
        // The permission prompt has its own test; everywhere else it would sit in front of apply.
        settings.notificationPermissionAsked = true
        device.addLauncherActivity("Unthemed", UNTHEMED_PACKAGE, UNTHEMED_ACTIVITY)
    }

    private fun startedIntents(): List<Intent> {
        rule.waitForIdle()
        return generateSequence { shadowOf(app).nextStartedActivity }.toList()
    }

    private fun openIconPreview() {
        robot.openTab(R.string.nav_icons)
        robot.waitForText(robot.text(R.string.icons_search_hint))
        rule.onNode(hasSetTextAction()).performTextInput("spotify")
        rule.onNode(hasText("Spotify") and hasClickAction()).performClick()
        robot.waitForText(robot.text(R.string.icons_request_change))
    }

    @Test
    fun homeShowsTheNumberOfIcons() {
        val count = runBlocking { app.appContainer.iconPack.iconCount() }

        robot.waitForText(count.toString())
        robot.waitForText(robot.text(R.string.home_title))
    }

    @Test
    fun theBottomBarReachesEveryTab() {
        robot.openTab(R.string.nav_icons)
        robot.waitForText(robot.text(R.string.icons_search_hint))

        robot.openTab(R.string.nav_apply)
        robot.waitForListed(robot.text(R.string.apply_other_title))

        robot.openTab(R.string.nav_request)
        robot.waitForListed("Unthemed")

        robot.openTab(R.string.nav_home)
        robot.waitForText(robot.text(R.string.home_title))
    }

    @Test
    fun theCoverageTileOpensTheApplyTab() {
        robot.tapInColumn(robot.text(R.string.start_coverage))

        robot.waitForListed(robot.text(R.string.apply_other_title))
    }

    @Test
    fun theIconCountTileOpensTheIconList() {
        robot.tapInColumn(robot.text(R.string.start_icon_count))

        robot.waitForText(robot.text(R.string.icons_search_hint))
    }

    @Test
    fun theMissingAppsTileOpensTheRequestList() {
        robot.tapInColumn(robot.text(R.string.start_missing_apps))

        robot.waitForListed("Unthemed")
    }

    @Test
    fun searchNarrowsTheIconsAndSaysWhenNothingMatches() {
        robot.openTab(R.string.nav_icons)
        robot.waitForText(robot.text(R.string.icons_search_hint))

        val field = rule.onNode(hasSetTextAction())
        field.performTextInput("spotify")
        rule.onNode(hasText("Spotify") and hasClickAction()).assertIsDisplayed()

        field.performTextClearance()
        field.performTextInput("no such icon")
        robot.waitForText(robot.text(R.string.icons_no_results))
    }

    @Test
    fun theIconPreviewOpensAndCloses() {
        openIconPreview()
        robot.waitForText(robot.text(R.string.icons_request_change))

        robot.dismissSheet()

        robot.waitForGone(robot.text(R.string.icons_request_change))
    }

    @Test
    fun aChangeRequestOpensThePrefilledIssueInTheGitHubApp() {
        openIconPreview()

        robot.tap(robot.text(R.string.icons_request_change))
        robot.waitForGone(robot.text(R.string.icons_request_change))

        val intent = startedIntents().single()
        assertEquals("com.github.android", intent.`package`)
        assertTrue(intent.data.toString().contains("ic_spotify"))
    }

    @Test
    fun aChangeRequestWithNowhereToOpenItSaysSo() {
        shadowOf(app).checkActivities(true)
        openIconPreview()

        robot.tap(robot.text(R.string.icons_request_change))

        robot.waitForText(robot.text(R.string.request_send_failed))
    }

    @Test
    fun anIconRequestCarriesTheAppAndIsMarkedAsOpened() {
        robot.openTab(R.string.nav_request)
        robot.tapInList("Unthemed")

        robot.waitForText(robot.text(R.string.request_send))
        robot.tap(robot.text(R.string.request_send))
        robot.waitForGone(robot.text(R.string.request_send))

        val url = Uri.parse(startedIntents().single().dataString)
        assertTrue(url.toString().contains(UNTHEMED_PACKAGE))
        assertEquals(setOf(UNTHEMED_PACKAGE), settings.openedRequests.value)

        robot.waitForListed(robot.text(R.string.request_opened))
        robot.tapInList("Unthemed")
        robot.waitForText(robot.text(R.string.request_status_opened))
        robot.waitForText(robot.text(R.string.request_send_again))
    }

    @Test
    fun anIconRequestWithNowhereToOpenItSaysSo() {
        shadowOf(app).checkActivities(true)
        robot.openTab(R.string.nav_request)
        robot.tapInList("Unthemed")

        robot.tap(robot.text(R.string.request_send))

        robot.waitForText(robot.text(R.string.request_send_failed))
        assertTrue(settings.openedRequests.value.isEmpty())
    }

    @Test
    fun theMissingAppsCanBeSearchedByPackageName() {
        robot.openTab(R.string.nav_request)
        robot.waitForListed("Unthemed")

        val field = rule.onNode(hasSetTextAction())
        field.performTextInput(UNTHEMED_PACKAGE)
        robot.waitForListed("Unthemed")

        field.performTextClearance()
        field.performTextInput("no such app")
        robot.waitForText(robot.text(R.string.request_no_results))
    }

    @Test
    fun aCategoryChipNarrowsTheIcons() {
        val category = runBlocking { app.appContainer.iconPack.categories() }[1]
        robot.openTab(R.string.nav_icons)
        robot.waitForText(robot.text(R.string.icons_search_hint))

        robot.tapInColumn(category.title)

        val text =
            app.resources.getQuantityString(
                R.plurals.icons_count_category,
                category.icons.size,
                category.title,
            )
        robot.waitForText(text)
        robot.waitForText(category.icons.size.toString())
    }

    @Test
    fun withEveryAppThemedTheRequestListSaysSo() {
        device.removeLauncherActivities(UNTHEMED_PACKAGE)
        robot.openTab(R.string.nav_request)

        robot.waitForText(robot.text(R.string.request_all_covered))
        robot.tap(robot.text(R.string.request_see_icons))
        robot.waitForText(robot.text(R.string.icons_search_hint))
    }

    @Test
    fun aLauncherThatIsNotInstalledExplainsItselfWithNothingToOpen() {
        robot.openTab(R.string.nav_apply)

        robot.tapInList(nothing.name)

        robot.waitForText(robot.text(R.string.apply_how_to))
        assertFalse(robot.exists(robot.text(R.string.apply_open_launcher)))
        robot.tap(robot.text(R.string.close))
        robot.waitForGone(robot.text(R.string.apply_how_to))
        assertEquals(AppliedPack(nothing.id, BuildConfig.VERSION_NAME), settings.appliedPack.value)
    }

    @Test
    fun anInstalledManualLauncherCanBeOpenedFromItsInstructions() {
        val pkg = nothing.packages.first()
        device.installPackage(pkg)
        device.addLauncherActivity(nothing.name, pkg, "$pkg.Home")
        robot.openTab(R.string.nav_apply)

        robot.tapInList(robot.text(R.string.apply_to, nothing.name))
        robot.tap(robot.text(R.string.apply_open_launcher))

        robot.waitForGone(robot.text(R.string.apply_how_to))
        assertEquals(pkg, startedIntents().single().component?.packageName)
    }

    @Test
    fun anInstalledDirectLauncherIsAppliedWithoutInstructions() {
        val niagara = LauncherCatalog.entries.single { it.id == "niagara" }
        device.installPackage(niagara.packages.first())
        robot.openTab(R.string.nav_apply)

        robot.tapInList(robot.text(R.string.apply_to, niagara.name))

        rule.waitForIdle()
        assertFalse(robot.exists(robot.text(R.string.apply_how_to)))
        assertEquals(niagara.id, settings.appliedPack.value?.launcherId)
    }

    @Test
    fun theFirstApplyAsksForNotificationsAndAppliesWhateverTheAnswer() {
        settings.notificationPermissionAsked = false
        robot.openTab(R.string.nav_apply)

        robot.tapInList(nothing.name)
        rule.waitForIdle()

        val activity = shadowOf(rule.activity)
        val request = activity.lastRequestedPermission
        assertTrue(request.requestedPermissions.contains(Manifest.permission.POST_NOTIFICATIONS))
        assertTrue(settings.notificationPermissionAsked)
        rule.runOnUiThread {
            rule.activity.onRequestPermissionsResult(
                request.requestCode,
                request.requestedPermissions,
                intArrayOf(PackageManager.PERMISSION_DENIED),
            )
        }
        robot.waitForText(robot.text(R.string.apply_how_to))
    }

    @Test
    fun afterAnUpdateHomeOffersToApplyAgainAndCanBeDismissed() {
        settings.setAppliedPack(AppliedPack(nothing.id, "0.0.1"))
        robot.waitForText(updateTitle)
        robot.waitForText(robot.text(R.string.reapply_message, nothing.name))

        robot.tap(robot.text(R.string.reapply_dismiss))

        robot.waitForGone(updateTitle)
        assertEquals(BuildConfig.VERSION_NAME, settings.appliedPack.value?.version)
        assertEquals(BuildConfig.VERSION_NAME, settings.seenVersion.value)
    }

    @Test
    fun anUpdateWithoutAKnownLauncherLeadsToTheApplyTab() {
        settings.setAppliedPack(null)
        settings.setSeenVersion("0.0.1")
        robot.waitForText(updateTitle)
        robot.waitForText(robot.text(R.string.reapply_message_unknown))

        robot.tap(robot.text(R.string.reapply_open_apply))

        robot.waitForGone(updateTitle)
        robot.waitForListed(robot.text(R.string.apply_other_title))
        assertEquals(BuildConfig.VERSION_NAME, settings.seenVersion.value)
        assertNull(settings.appliedPack.value)
    }

    @Test
    fun applyingAgainFromHomeShowsTheLaunchersInstructions() {
        settings.setAppliedPack(AppliedPack(nothing.id, "0.0.1"))
        robot.waitForText(updateTitle)

        robot.tap(robot.text(R.string.reapply_action))

        robot.waitForText(robot.text(R.string.apply_how_to))
        robot.waitForGone(updateTitle)
        robot.tap(robot.text(R.string.close))
        robot.waitForGone(robot.text(R.string.apply_how_to))
    }
}
