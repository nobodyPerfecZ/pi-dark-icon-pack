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
import androidx.compose.ui.test.click
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.percentOffset
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTouchInput
import androidx.core.net.MailTo
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.activities.MainActivity
import com.nobodyperfecz.pidarkiconpack.appContainer
import com.nobodyperfecz.pidarkiconpack.data.AppliedPack
import com.nobodyperfecz.pidarkiconpack.data.LauncherCatalog
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.THEMED_ACTIVITY
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.THEMED_PACKAGE
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.UNTHEMED_ACTIVITY
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.UNTHEMED_PACKAGE
import com.nobodyperfecz.pidarkiconpack.ui.home.RING_TAG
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

    /** Home is on screen before a test installs anything, so it has to look again. */
    private fun reopenHome() {
        rule.activityRule.scenario.recreate()
    }

    private fun coverEveryApp() {
        device.removeLauncherActivities(UNTHEMED_PACKAGE)
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        reopenHome()
    }

    private fun openIconPreview() {
        robot.openTab(R.string.nav_icons)
        robot.waitForText(robot.text(R.string.search_hint))
        rule.onNode(hasSetTextAction()).performTextInput("spotify")
        rule.onNode(hasText("Spotify") and hasClickAction()).performClick()
        robot.waitForText(robot.text(R.string.icons_request_change))
    }

    @Test
    fun homeShowsTheCoveredShareAndBothCounts() {
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        reopenHome()

        robot.waitForText("50%")
        robot.waitForText(robot.text(R.string.home_covered))
        robot.waitForText(robot.text(R.string.home_not_covered))
    }

    @Test
    fun withEveryAppThemedHomeLeavesOutTheMissingCount() {
        coverEveryApp()

        robot.waitForText("100%")
        assertFalse(robot.exists(robot.text(R.string.home_not_covered)))
    }

    @Test
    fun theBottomBarReachesEveryTab() {
        robot.openTab(R.string.nav_icons)
        robot.waitForText(robot.text(R.string.search_hint))

        robot.openTab(R.string.nav_apply)
        robot.waitForListed(robot.text(R.string.apply_other_title))

        robot.openTab(R.string.nav_request)
        robot.waitForListed("Unthemed")

        robot.openTab(R.string.nav_home)
        robot.waitForText(robot.text(R.string.home_title))
    }

    @Test
    fun tappingAPartOfTheRingShowsItsNumberOfApps() {
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        device.addLauncherActivity("Other", "org.other", "org.other.Main")
        reopenHome()
        robot.waitForText("33%")
        val ring = rule.onNodeWithTag(RING_TAG)
        val covered = app.resources.getQuantityString(R.plurals.home_covered_apps, 1)
        val missing = app.resources.getQuantityString(R.plurals.home_missing_apps, 2)

        ring.performTouchInput { click(percentOffset(0.94f, 0.45f)) }
        robot.waitForText(covered)

        ring.performTouchInput { click(percentOffset(0.06f, 0.5f)) }
        robot.waitForText(missing)

        ring.performTouchInput { click(center) }
        robot.waitForText("33%")
    }

    @Test
    fun theCoveredCountOnHomeOpensTheIcons() {
        coverEveryApp()

        robot.tapInColumn(robot.text(R.string.home_covered))

        robot.waitForListed("1password")
    }

    @Test
    fun theMissingCountOnHomeOpensTheRequestList() {
        reopenHome()

        robot.tapInColumn(robot.text(R.string.home_not_covered))

        robot.waitForListed("Unthemed")
    }

    @Test
    fun searchNarrowsTheIconsAndSaysWhenNothingMatches() {
        robot.openTab(R.string.nav_icons)
        robot.waitForText(robot.text(R.string.search_hint))

        val field = rule.onNode(hasSetTextAction())
        field.performTextInput("spotify")
        rule.onNode(hasText("Spotify") and hasClickAction()).assertIsDisplayed()

        field.performTextClearance()
        field.performTextInput("no such icon")
        robot.waitForText(robot.text(R.string.search_no_results))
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
    fun anIconRequestCanBeSentByEmailAndIsMarkedAsOpened() {
        robot.openTab(R.string.nav_request)
        robot.tapInList("Unthemed")

        robot.tap(robot.text(R.string.request_send_email))
        robot.waitForGone(robot.text(R.string.request_send_email))

        val intent = startedIntents().single()
        assertEquals(Intent.ACTION_SENDTO, intent.action)
        assertTrue(MailTo.parse(intent.dataString!!).body!!.contains(UNTHEMED_PACKAGE))
        assertEquals(setOf(UNTHEMED_PACKAGE), settings.openedRequests.value)
    }

    @Test
    fun aChangeRequestCanBeSentByEmail() {
        openIconPreview()

        robot.tap(robot.text(R.string.request_send_email))
        robot.waitForGone(robot.text(R.string.request_send_email))

        val intent = startedIntents().single()
        assertEquals(Intent.ACTION_SENDTO, intent.action)
        assertTrue(MailTo.parse(intent.dataString!!).body!!.contains("ic_spotify"))
    }

    @Test
    fun anEmailWithNoAppToWriteItSaysSo() {
        shadowOf(app).checkActivities(true)
        robot.openTab(R.string.nav_request)
        robot.tapInList("Unthemed")

        robot.tap(robot.text(R.string.request_send_email))

        robot.waitForText(robot.text(R.string.request_send_failed))
        assertTrue(settings.openedRequests.value.isEmpty())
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
        robot.waitForText(robot.text(R.string.search_no_results))
    }

    @Test
    fun withEveryAppThemedRequestListsTheCoveredApps() {
        coverEveryApp()
        robot.openTab(R.string.nav_request)
        robot.waitForListed("Chrome")

        val field = rule.onNode(hasSetTextAction())
        field.performTextInput("no such app")
        robot.waitForText(robot.text(R.string.search_no_results))
        field.performTextClearance()

        robot.tapInList("Chrome")
        robot.waitForText("Google")
        robot.waitForText(robot.text(R.string.icons_request_change))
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
