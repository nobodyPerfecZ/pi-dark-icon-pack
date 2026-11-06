/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.unit

import com.nobodyperfecz.pidarkiconpack.ui.Destination
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class DestinationTest {

    @Test
    fun everyRouteResolvesBackToItsDestination() {
        for (destination in Destination.entries) {
            assertEquals(destination, Destination.fromShortcut(destination.route))
        }
    }

    @Test
    fun anUnknownOrMissingShortcutResolvesToNothing() {
        assertNull(Destination.fromShortcut("nowhere"))
        assertNull(Destination.fromShortcut(null))
    }

    @Test
    fun everyBottomBarEntryHasAnIcon() {
        for (destination in Destination.bottomBar) assertNotNull(destination.iconRes)
    }
}
