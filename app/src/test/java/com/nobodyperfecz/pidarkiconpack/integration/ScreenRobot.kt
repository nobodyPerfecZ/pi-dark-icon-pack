/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performSemanticsAction
import com.nobodyperfecz.pidarkiconpack.R

/** What a user does on screen, for the Robolectric screen tests. Text comes from the resources. */
@OptIn(ExperimentalTestApi::class)
class ScreenRobot(private val rule: ComposeTestRule, private val context: () -> Context) {

    fun text(@StringRes id: Int, vararg args: Any): String = context().getString(id, *args)

    fun waitFor(matcher: SemanticsMatcher) {
        rule.waitUntilAtLeastOneExists(matcher, TIMEOUT_MS)
    }

    fun waitForText(value: String) = waitFor(hasText(value))

    fun waitForGone(value: String) {
        rule.waitUntilDoesNotExist(hasText(value), TIMEOUT_MS)
    }

    fun exists(value: String): Boolean =
        rule.onAllNodes(hasText(value)).fetchSemanticsNodes().isNotEmpty()

    fun openTab(@StringRes title: Int) {
        // Only the tab is clickable: the top bar shows the same text as a plain title.
        val tab = hasText(text(title)) and hasClickAction()
        waitFor(tab)
        rule.onNode(tab).performClick()
    }

    fun openSettings() {
        rule.onNodeWithContentDescription(text(R.string.nav_settings)).performClick()
        waitForText(text(R.string.settings_theme))
    }

    fun tap(value: String) {
        rule.onNodeWithText(value).performClick()
    }

    /**
     * Clicks a tile on a scrolling column through its semantics. Home's content scrolls under both
     * bars, so a touch could land on a bar instead, depending on the screen size.
     */
    fun tapInColumn(value: String) {
        waitForText(value)
        rule.onNodeWithText(value).performSemanticsAction(SemanticsActions.OnClick)
    }

    /** Taps a row of whichever lazy list is on screen, scrolling to it first. */
    fun tapInList(value: String) {
        waitForListed(value)
        tap(value)
    }

    fun waitForListed(value: String) {
        waitFor(hasScrollToNodeAction())
        rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(value))
        waitForText(value)
    }

    /** Closes the open popup the way a screen reader does, through its dismiss action. */
    fun dismissSheet() {
        rule
            .onNode(SemanticsMatcher.keyIsDefined(SemanticsActions.Dismiss))
            .performSemanticsAction(SemanticsActions.Dismiss)
    }

    private companion object {
        const val TIMEOUT_MS = 10_000L
    }
}
