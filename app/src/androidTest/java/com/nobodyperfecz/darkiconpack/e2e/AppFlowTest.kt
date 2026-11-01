package com.nobodyperfecz.darkiconpack.e2e

import android.app.Activity
import android.app.Instrumentation
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.Espresso.pressBack
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.intending
import androidx.test.espresso.intent.matcher.IntentMatchers.anyIntent
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.darkiconpack.R
import com.nobodyperfecz.darkiconpack.activities.MainActivity
import com.nobodyperfecz.darkiconpack.appContainer
import com.nobodyperfecz.darkiconpack.data.LauncherCatalog
import com.nobodyperfecz.darkiconpack.domain.LauncherApplier
import com.nobodyperfecz.darkiconpack.fixture.UnthemedActivity
import com.nobodyperfecz.darkiconpack.util.IconShape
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

    @Before
    fun stubOutgoingIntents() {
        originalShape = settings.iconShape.value
        Intents.init()
        intending(anyIntent())
            .respondWith(Instrumentation.ActivityResult(Activity.RESULT_OK, Intent()))
    }

    /** Runs on real phones too, so whatever a test changes has to be put back. */
    @After
    fun restore() {
        Intents.release()
        settings.setIconShape(originalShape)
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
        robot.waitForText(robot.text(R.string.apply_description))

        robot.openTab(R.string.nav_request)
        robot.waitForListed(UnthemedActivity.LABEL)

        robot.openTab(R.string.nav_home)
        robot.waitForText(robot.text(R.string.home_title))
    }

    @Test
    fun settingsDrillsDownAndBackWalksBackUp() {
        val question = rule.activity.resources.getStringArray(R.array.faq_questions).first()
        robot.openSettings()

        robot.tap(robot.text(R.string.nav_faqs))
        robot.waitForText(question)
        pressBack()
        robot.waitForText(robot.text(R.string.settings_theme))

        robot.tap(robot.text(R.string.nav_about))
        robot.waitForText(robot.text(R.string.about_title))
        pressBack()
        robot.waitForText(robot.text(R.string.settings_theme))
    }

    @Test
    fun searchNarrowsTheIconsAndSaysWhenNothingMatches() {
        robot.openTab(R.string.nav_icons)
        robot.waitForText(robot.text(R.string.icons_search_hint))

        val field = rule.onNode(hasSetTextAction())
        field.performTextInput("spotify")
        rule.onNodeWithContentDescription("Spotify").assertIsDisplayed()

        field.performTextClearance()
        field.performTextInput("no such icon")
        robot.waitForText(robot.text(R.string.icons_no_results))
    }

    @Test
    fun theIconPreviewOpensAndCloses() {
        openIconPreview()

        robot.waitForText("ic_spotify")
        robot.tap(robot.text(R.string.close))
        robot.waitForGone("ic_spotify")
    }

    @Test
    fun aChangeRequestOpensThePrefilledIssue() {
        openIconPreview()

        robot.tap(robot.text(R.string.icons_request_change))
        robot.waitForGone("ic_spotify")

        val url = lastIssueUrl()
        assertEquals("[ICON] Change app icon 'Spotify'", url.getQueryParameter("title"))
        assertTrue(url.getQueryParameter("body")!!.contains("`ic_spotify`"))
    }

    private fun openIconPreview() {
        robot.openTab(R.string.nav_icons)
        robot.waitForText(robot.text(R.string.icons_search_hint))
        rule.onNode(hasSetTextAction()).performTextInput("spotify")
        rule.onNodeWithContentDescription("Spotify").performClick()
    }

    @Test
    fun anIconRequestCarriesTheSelectedAppAndClearsTheSelection() {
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
