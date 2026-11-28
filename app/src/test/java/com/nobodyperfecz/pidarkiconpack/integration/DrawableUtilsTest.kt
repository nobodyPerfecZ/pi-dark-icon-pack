/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.app.Application
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.ColorDrawable
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.util.toBitmap
import com.nobodyperfecz.pidarkiconpack.util.toImageBitmap
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DrawableUtilsTest {

    private val context: Application = ApplicationProvider.getApplicationContext()

    private fun bitmapDrawable(size: Int): BitmapDrawable {
        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        return BitmapDrawable(context.resources, bitmap).apply { setTargetDensity(bitmap.density) }
    }

    @Test
    fun aBitmapOfTheRightSizeIsReturnedAsItIs() {
        val drawable = bitmapDrawable(96)

        assertSame(drawable.bitmap, drawable.toBitmap(96))
    }

    @Test
    fun aBitmapOfAnotherSizeIsRedrawn() {
        val drawable = bitmapDrawable(48)

        val bitmap = drawable.toBitmap(96)

        assertNotSame(drawable.bitmap, bitmap)
        assertEquals(96, bitmap.width)
    }

    @Test
    fun anyOtherDrawableIsRasterisedAtTheRequestedSize() {
        val image = ColorDrawable(Color.RED).toImageBitmap(64)

        assertEquals(64, image.width)
        assertEquals(64, image.height)
    }
}
