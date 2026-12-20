/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.app.Application
import android.content.Intent
import android.content.res.Configuration
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.activities.MainActivity
import com.nobodyperfecz.pidarkiconpack.appContainer
import com.nobodyperfecz.pidarkiconpack.data.AppliedPack
import com.nobodyperfecz.pidarkiconpack.data.LauncherCatalog
import com.nobodyperfecz.pidarkiconpack.domain.ReapplyReminder
import com.nobodyperfecz.pidarkiconpack.ui.Destination
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.android.controller.ActivityController

/** What MainActivity does with the intent it is started with: shortcuts and the update reminder. */
@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    private val app: Application = ApplicationProvider.getApplicationContext()

    @get:Rule val rule = createEmptyComposeRule()

    private val robot = ScreenRobot(rule) { app }
    private val settings
        get() = app.appContainer.settings

    private var scenario: ActivityScenario<MainActivity>? = null
    private var controller: ActivityController<MainActivity>? = null

    private val nothing = LauncherCatalog.entries.single { it.id == "nothing" }

    @After
    fun close() {
        scenario?.close()
        controller?.pause()?.stop()?.destroy()
    }

    private fun intent(): Intent = Intent(app, MainActivity::class.java)

    private fun shortcut(destination: Destination): Intent =
        intent().putExtra("nd_destination", destination.route)

    private fun launch(intent: Intent) {
        scenario = ActivityScenario.launch(intent)
    }

    @Test
    fun aShortcutOpensItsTab() {
        launch(shortcut(Destination.ICONS))

        robot.waitForText(robot.text(R.string.icons_search_hint))
    }

    @Test
    fun anUnknownShortcutFallsBackToHome() {
        launch(intent().putExtra("nd_destination", "nowhere"))

        robot.waitForText(robot.text(R.string.home_title))
    }

    @Test
    fun aShortcutTappedWhileRunningSwitchesTheTab() {
        controller = Robolectric.buildActivity(MainActivity::class.java, intent()).setup()
        robot.waitForText(robot.text(R.string.home_title))

        controller!!.newIntent(shortcut(Destination.APPLY))

        robot.waitForListed(robot.text(R.string.apply_other_title))
    }

    @Test
    fun theUpdateNotificationAppliesThePackStraightAway() {
        settings.setAppliedPack(AppliedPack(nothing.id, "0.0.1"))

        launch(shortcut(Destination.ICONS).putExtra(ReapplyReminder.EXTRA_REAPPLY, true))

        robot.waitForText(robot.text(R.string.apply_how_to))
        assertEquals(AppliedPack(nothing.id, BuildConfig.VERSION_NAME), settings.appliedPack.value)
        assertFalse(robot.exists(robot.text(R.string.reapply_title, BuildConfig.VERSION_NAME)))
        scenario!!.onActivity { assertFalse(it.intent.hasExtra(ReapplyReminder.EXTRA_REAPPLY)) }
    }

    @Test
    fun theUpdateNotificationTappedWhileRunningAppliesThePack() {
        controller = Robolectric.buildActivity(MainActivity::class.java, intent()).setup()
        robot.waitForText(robot.text(R.string.home_title))
        settings.setAppliedPack(AppliedPack(nothing.id, "0.0.1"))

        controller!!.newIntent(intent().putExtra(ReapplyReminder.EXTRA_REAPPLY, true))

        robot.waitForText(robot.text(R.string.apply_how_to))
    }

    @Test
    fun aConfigurationChangeRereadsTheLanguage() {
        launch(intent())
        robot.waitForText(robot.text(R.string.home_title))

        scenario!!.onActivity {
            it.onConfigurationChanged(Configuration(it.resources.configuration))
        }

        robot.waitForText(robot.text(R.string.home_title))
    }

    @Test
    fun aRecreateKeepsTheAppOnScreen() {
        launch(intent())
        robot.waitForText(robot.text(R.string.home_title))

        scenario!!.recreate()

        robot.waitForText(robot.text(R.string.home_title))
    }
}
