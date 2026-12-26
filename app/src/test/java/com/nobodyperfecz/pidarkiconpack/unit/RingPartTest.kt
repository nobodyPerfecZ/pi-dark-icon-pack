/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.unit

import androidx.compose.ui.geometry.Offset
import com.nobodyperfecz.pidarkiconpack.ui.home.RingPart
import com.nobodyperfecz.pidarkiconpack.ui.home.ringPartAt
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class RingPartTest {

    /** A tap in the middle of the band, [turn] of the way clockwise from the top. */
    private fun tapAt(turn: Double, share: Float): RingPart? {
        val angle = 2 * PI * turn
        val position =
            Offset(
                (SIZE / 2 + 0.445 * SIZE * sin(angle)).toFloat(),
                (SIZE / 2 - 0.445 * SIZE * cos(angle)).toFloat(),
            )
        return ringPartAt(position, SIZE, share)
    }

    @Test
    fun theCoveredPartRunsClockwiseFromTheTop() {
        assertEquals(RingPart.COVERED, tapAt(0.1, share = 0.5f))
        assertEquals(RingPart.COVERED, tapAt(0.4, share = 0.5f))
        assertEquals(RingPart.MISSING, tapAt(0.6, share = 0.5f))
        assertEquals(RingPart.MISSING, tapAt(0.9, share = 0.5f))
    }

    @Test
    fun aTinyPartIsStillEasyToHit() {
        assertEquals(RingPart.MISSING, tapAt(0.98, share = 0.999f))
        assertEquals(RingPart.MISSING, tapAt(0.02, share = 0.999f))
        assertEquals(RingPart.COVERED, tapAt(0.02, share = 0.001f))
        assertEquals(RingPart.COVERED, tapAt(0.5, share = 0.999f))
    }

    @Test
    fun aRingOfOnePartIsThatPartEverywhere() {
        assertEquals(RingPart.COVERED, tapAt(0.99, share = 1f))
        assertEquals(RingPart.MISSING, tapAt(0.01, share = 0f))
    }

    @Test
    fun theMiddleAndTheCornersAreNoPart() {
        assertNull(ringPartAt(Offset(SIZE / 2, SIZE / 2), SIZE, 0.5f))
        assertNull(ringPartAt(Offset.Zero, SIZE, 0.5f))
    }

    private companion object {
        const val SIZE = 340f
    }
}
