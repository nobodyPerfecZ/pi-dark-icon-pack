/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.e2e

import android.app.Activity
import android.app.Instrumentation
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.Espresso.pressBack
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.intending
import androidx.test.espresso.intent.matcher.IntentMatchers.anyIntent
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.activities.MainActivity
import com.nobodyperfecz.pidarkiconpack.appContainer
import com.nobodyperfecz.pidarkiconpack.data.AppliedPack
import com.nobodyperfecz.pidarkiconpack.data.LauncherCatalog
import com.nobodyperfecz.pidarkiconpack.domain.LauncherApplier
import com.nobodyperfecz.pidarkiconpack.fixture.UnthemedActivity
import com.nobodyperfecz.pidarkiconpack.util.IconShape
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** The whole app on a device. Every intent leaving it is stubbed, so nothing opens a browser. */
@RunWith(AndroidJUnit4::class)
class AppFlowTest {

    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private val robot = AppRobot(rule)
    private val settings
        get() = rule.activity.appContainer.settings

    private lateinit var originalShape: IconShape
    private var originalAppliedPack: AppliedPack? = null
    private var originalPermissionAsked = false
    private var originalSeenVersion: String? = null
    private var originalOpenedRequests = emptySet<String>()

    private val updateTitle
        get() = rule.activity.getString(R.string.reapply_title, BuildConfig.VERSION_NAME)

    @Before
    fun stubOutgoingIntents() {
        originalShape = settings.iconShape.value
        originalAppliedPack = settings.appliedPack.value
        originalPermissionAsked = settings.notificationPermissionAsked
        originalSeenVersion = settings.seenVersion.value
        originalOpenedRequests = settings.openedRequests.value
        // The system permission dialog is not part of the app and would block every apply tap.
        settings.notificationPermissionAsked = true
        // A phone that was updated would open on the update popup, covering every other screen.
        settings.setSeenVersion(BuildConfig.VERSION_NAME)
        originalAppliedPack?.let {
            settings.setAppliedPack(it.copy(version = BuildConfig.VERSION_NAME))
        }
        Intents.init()
        intending(anyIntent())
            .respondWith(Instrumentation.ActivityResult(Activity.RESULT_OK, Intent()))
    }

    /** Runs on real phones too, so whatever a test changes has to be put back. */
    @After
    fun restore() {
        Intents.release()
        settings.setIconShape(originalShape)
        settings.setAppliedPack(originalAppliedPack)
        settings.notificationPermissionAsked = originalPermissionAsked
        settings.setSeenVersion(originalSeenVersion)
        settings.setOpenedRequests(originalOpenedRequests)
    }

    private fun lastIssueUrl(): Uri {
        rule.waitForIdle()
        return Intents.getIntents().last().data!!
    }

    @Test
    fun homeShowsTheNumberOfIcons() {
        val count = runBlocking { rule.activity.appContainer.iconPack.iconCount() }

        robot.waitForText(count.toString())
    }

    @Test
    fun theBottomBarReachesEveryTab() {
        robot.openTab(R.string.nav_icons)
        robot.waitForText(robot.text(R.string.icons_search_hint))

        robot.openTab(R.string.nav_apply)
        robot.waitForListed(robot.text(R.string.apply_other_title))

        robot.openTab(R.string.nav_request)
        robot.waitForListed(UnthemedActivity.LABEL)

        robot.openTab(R.string.nav_home)
        robot.waitForText(robot.text(R.string.home_title))
    }

    @Test
    fun theCoverageTileOpensTheApplyTab() {
        robot.tapOnHome(robot.text(R.string.start_coverage))

        robot.waitForListed(robot.text(R.string.apply_other_title))
    }

    @Test
    fun theIconCountTileOpensTheIconList() {
        robot.tapOnHome(robot.text(R.string.start_icon_count))

        robot.waitForText(robot.text(R.string.icons_search_hint))
    }

    @Test
    fun theMissingAppsTileOpensTheRequestList() {
        robot.tapOnHome(robot.text(R.string.start_missing_apps))

        robot.waitForListed(UnthemedActivity.LABEL)
    }

    @Test
    fun settingsDrillsDownAndBackWalksBackUp() {
        robot.openSettings()

        robot.tap(robot.text(R.string.nav_faqs))
        robot.waitForText(robot.text(R.string.faq_apply_question))
        pressBack()
        robot.waitForText(robot.text(R.string.settings_theme))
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
    fun aChangeRequestOpensThePrefilledIssue() {
        openIconPreview()

        robot.tap(robot.text(R.string.icons_request_change))
        robot.waitForGone(robot.text(R.string.icons_request_change))

        val url = lastIssueUrl()
        assertEquals("[ICON] Change app icon 'Spotify'", url.getQueryParameter("title"))
        assertTrue(url.getQueryParameter("body")!!.contains("`ic_spotify`"))
    }

    private fun openIconPreview() {
        robot.openTab(R.string.nav_icons)
        robot.waitForText(robot.text(R.string.icons_search_hint))
        rule.onNode(hasSetTextAction()).performTextInput("spotify")
        rule.onNode(hasText("Spotify") and hasClickAction()).performClick()
    }

    @Test
    fun anIconRequestCarriesTheAppAndIsMarkedAsOpened() {
        robot.openTab(R.string.nav_request)
        robot.tapInList(UnthemedActivity.LABEL)

        robot.waitForText(robot.text(R.string.request_send))
        robot.tap(robot.text(R.string.request_send))
        robot.waitForGone(robot.text(R.string.request_send))

        val url = lastIssueUrl()
        assertEquals(
            "[ICON] Add app icon '${UnthemedActivity.LABEL}'",
            url.getQueryParameter("title"),
        )
        assertTrue(url.getQueryParameter("body")!!.contains("\"${UnthemedActivity.COMPONENT}\","))
    }

    @Test
    fun aLauncherThatIsNotInstalledExplainsItselfWithNothingToOpen() {
        val entry = LauncherCatalog.entries.single { it.id == "nothing" }
        assumeTrue(LauncherApplier.installedPackage(rule.activity, entry) == null)
        robot.openTab(R.string.nav_apply)

        robot.tapInList(entry.name)

        robot.waitForText(robot.text(R.string.apply_how_to))
        assertFalse(
            rule
                .onAllNodes(hasText(robot.text(R.string.apply_open_launcher)))
                .fetchSemanticsNodes()
                .isNotEmpty()
        )
        robot.tap(robot.text(R.string.close))
        robot.waitForGone(robot.text(R.string.apply_how_to))
        assertEquals(AppliedPack(entry.id, BuildConfig.VERSION_NAME), settings.appliedPack.value)
    }

    @Test
    fun afterAnUpdateHomeOffersToApplyAgainAndCanBeDismissed() {
        settings.setAppliedPack(AppliedPack("nothing", "0.0.1"))
        robot.waitForText(updateTitle)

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

        robot.tap(robot.text(R.string.reapply_open_apply))

        robot.waitForGone(updateTitle)
        robot.waitForListed(robot.text(R.string.apply_other_title))
        assertEquals(BuildConfig.VERSION_NAME, settings.seenVersion.value)
    }

    @Test
    fun applyingAgainFromHomeShowsTheLaunchersInstructions() {
        val entry = LauncherCatalog.entries.single { it.id == "nothing" }
        assumeTrue(LauncherApplier.installedPackage(rule.activity, entry) == null)
        settings.setAppliedPack(AppliedPack(entry.id, "0.0.1"))
        robot.waitForText(updateTitle)

        robot.tap(robot.text(R.string.reapply_action))

        robot.waitForText(robot.text(R.string.apply_how_to))
        robot.waitForGone(updateTitle)
        robot.tap(robot.text(R.string.close))
        robot.waitForGone(robot.text(R.string.apply_how_to))
    }

    @Test
    fun aPickedIconShapeIsShownAndStored() {
        val picked = IconShape.entries.first { it != originalShape }
        robot.openSettings()

        robot.tap(robot.text(R.string.settings_icon_shape))
        robot.tap(robot.text(picked.labelRes))
        robot.tap(robot.text(R.string.close))

        rule.waitForIdle()
        assertEquals(picked, settings.iconShape.value)
        robot.waitForText(robot.text(picked.labelRes))
    }
}
