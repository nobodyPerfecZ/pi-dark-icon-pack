/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.app.Application
import android.content.Intent
import androidx.annotation.StringRes
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.activities.MainActivity
import com.nobodyperfecz.pidarkiconpack.appContainer
import com.nobodyperfecz.pidarkiconpack.data.AppLanguage
import com.nobodyperfecz.pidarkiconpack.data.ThemeMode
import com.nobodyperfecz.pidarkiconpack.util.IconShape
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotSame
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

/** Settings and the screens reached from it, under Robolectric. */
@RunWith(AndroidJUnit4::class)
class SettingsScreensTest {

    private val app: Application = ApplicationProvider.getApplicationContext()

    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private val robot = ScreenRobot(rule) { rule.activity }
    private val settings
        get() = app.appContainer.settings

    @Before
    fun openSettings() {
        robot.openSettings()
    }

    private fun lastStartedIntent(): Intent {
        rule.waitForIdle()
        return generateSequence { shadowOf(app).nextStartedActivity }.last()
    }

    private fun pressBack() {
        rule.runOnUiThread { rule.activity.onBackPressedDispatcher.onBackPressed() }
        robot.waitForText(robot.text(R.string.settings_theme))
    }

    /**
     * Opens the picker behind [row] and taps [option]; the dialog's rows are the selectable ones.
     */
    private fun pick(@StringRes row: Int, @StringRes option: Int) {
        robot.tapInColumn(robot.text(row))
        rule.onNode(hasText(robot.text(option)) and isSelectable()).performClick()
        rule.waitForIdle()
    }

    @Test
    fun everyThemeCanBePickedAndTheDialogCloses() {
        for (mode in listOf(ThemeMode.LIGHT, ThemeMode.SYSTEM, ThemeMode.DARK)) {
            pick(R.string.settings_theme, mode.labelRes)
            assertEquals(mode, settings.themeMode.value)
            robot.tap(robot.text(R.string.close))
            robot.waitForGone(robot.text(R.string.close))
        }
    }

    @Test
    fun aPickedIconShapeIsShownAndStored() {
        val picked = IconShape.entries.first { it != settings.iconShape.value }

        pick(R.string.settings_icon_shape, picked.labelRes)
        robot.waitForText(robot.text(R.string.settings_icon_shape_desc))
        robot.tap(robot.text(R.string.close))

        assertEquals(picked, settings.iconShape.value)
        robot.waitForText(robot.text(picked.labelRes))
    }

    @Test
    fun pickingALanguageStoresItAndClosesThePicker() {
        pick(R.string.settings_language, AppLanguage.GERMAN.labelRes)

        assertEquals(AppLanguage.GERMAN, settings.language.value)
        assertFalse(robot.exists(robot.text(R.string.close)))
    }

    @Test
    fun pickingTheCurrentLanguageChangesNothing() {
        val current = settings.language.value

        pick(R.string.settings_language, current.labelRes)

        assertEquals(current, settings.language.value)
    }

    @Test
    @Config(sdk = [32])
    fun belowApi33ALanguageChangeRebuildsTheActivity() {
        val before = rule.activity

        pick(R.string.settings_language, AppLanguage.ENGLISH.labelRes)

        assertEquals(AppLanguage.ENGLISH, settings.language.value)
        rule.waitForIdle()
        assertNotSame(before, rule.activity)
        robot.waitForText(robot.text(R.string.settings_theme))
    }

    @Test
    fun faqsOpenAndBackReturnsToSettings() {
        robot.tapInColumn(robot.text(R.string.nav_faqs))

        robot.waitForText(robot.text(R.string.faq_apply_question))
        pressBack()
    }

    @Test
    fun aboutShowsTheVersionAndTheChangelog() {
        robot.tapInColumn(robot.text(R.string.nav_about))
        robot.waitForText(robot.text(R.string.about_title))
        robot.waitForText(BuildConfig.VERSION_NAME)

        robot.tapInColumn(robot.text(R.string.about_changelog_desc))
        robot.waitForText(robot.text(R.string.close))
        robot.tap(robot.text(R.string.close))
        robot.waitForGone(robot.text(R.string.close))

        pressBack()
    }

    @Test
    fun licensesListEveryAttribution() {
        robot.tapInColumn(robot.text(R.string.nav_licenses))

        robot.waitForText(robot.text(R.string.licenses_description))
        robot.waitForListed("Space Grotesk")
        pressBack()
    }

    @Test
    fun theProjectAndLegalRowsOpenTheirLinks() {
        val links =
            mapOf(
                R.string.about_rate to
                    robot.text(R.string.rate_and_review_link, BuildConfig.APPLICATION_ID),
                R.string.about_share to robot.text(R.string.share_link, BuildConfig.APPLICATION_ID),
                R.string.donate_title to robot.text(R.string.donate_url),
                R.string.about_github to robot.text(R.string.about_github_url),
                R.string.about_privacy to robot.text(R.string.privacy_policy_link),
            )
        for ((row, url) in links) {
            robot.tapInColumn(robot.text(row))

            val intent = lastStartedIntent()
            assertEquals(Intent.ACTION_VIEW, intent.action)
            assertEquals(url, intent.dataString)
        }
    }
}
