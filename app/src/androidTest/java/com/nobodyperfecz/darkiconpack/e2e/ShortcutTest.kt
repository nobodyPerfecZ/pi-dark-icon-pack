package com.nobodyperfecz.darkiconpack.e2e

import android.content.Intent
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.pressBack
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.darkiconpack.R
import com.nobodyperfecz.darkiconpack.activities.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** The launcher shortcuts from `res/xml/shortcuts.xml`, as the launcher fires them. */
@RunWith(AndroidJUnit4::class)
class ShortcutTest {

    @get:Rule val rule = createEmptyComposeRule()

    private val robot = AppRobot(rule)

    private fun launch(destination: String): ActivityScenario<MainActivity> =
        ActivityScenario.launch(
            Intent(ApplicationProvider.getApplicationContext(), MainActivity::class.java)
                .setAction(Intent.ACTION_VIEW)
                .putExtra("nd_destination", destination)
        )

    @Test
    fun aShortcutOpensItsTabAndBackLandsOnHome() {
        launch("icons").use {
            robot.waitForText(robot.text(R.string.icons_search_hint))

            pressBack()

            robot.waitForText(robot.text(R.string.home_title))
        }
    }

    @Test
    fun anUnknownShortcutOpensHome() {
        launch("nowhere").use { robot.waitForText(robot.text(R.string.home_title)) }
    }
}
