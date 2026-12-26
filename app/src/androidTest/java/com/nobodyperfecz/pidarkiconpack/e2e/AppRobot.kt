/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.e2e

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performSemanticsAction
import androidx.test.core.app.ApplicationProvider
import com.nobodyperfecz.pidarkiconpack.R

/**
 * What a user does on screen. Text always comes from the resources, so the tests pass whatever
 * language the device runs in.
 */
@OptIn(ExperimentalTestApi::class)
class AppRobot(private val rule: ComposeTestRule) {

    private val context: Context = ApplicationProvider.getApplicationContext()

    fun text(@StringRes id: Int): String = context.getString(id)

    fun waitFor(matcher: SemanticsMatcher) {
        rule.waitUntilAtLeastOneExists(matcher, TIMEOUT_MS)
    }

    fun waitForText(value: String) {
        waitFor(hasText(value))
    }

    fun waitForGone(value: String) {
        rule.waitUntilDoesNotExist(hasText(value), TIMEOUT_MS)
    }

    fun openTab(@StringRes title: Int) {
        // Only tabs are selectable: titles and buttons can have the same text.
        val tab = hasText(text(title)) and isSelectable()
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

    /** Taps a row of whichever list is on screen, scrolling to it first. */
    fun tapInList(value: String) {
        waitForListed(value)
        tap(value)
    }

    fun waitForListed(value: String) {
        waitFor(hasScrollToNodeAction())
        rule.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(value))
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
