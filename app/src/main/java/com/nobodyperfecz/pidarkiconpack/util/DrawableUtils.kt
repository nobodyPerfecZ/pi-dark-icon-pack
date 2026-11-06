/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap

private val drawableIds = HashMap<String, Int>()

/**
 * Resolves `ic_foo` to `R.drawable.ic_foo`. The pack's icon list lives in a generated XML file that
 * only carries names, so the lookup has to go through the resource table by name; results are
 * cached because the icon grid asks for hundreds of them.
 *
 * `-keep class **.R$* { <fields>; }` in proguard-rules.pro is what keeps this working in release.
 */
fun drawableIdByName(context: Context, name: String): Int =
    drawableIds.getOrPut(name) {
        context.resources.getIdentifier(name, "drawable", context.packageName)
    }

/**
 * Rasterises a PackageManager icon so it can be drawn by Compose and written into a request zip.
 */
fun Drawable.toBitmap(size: Int): Bitmap {
    if (
        this is BitmapDrawable &&
            bitmap != null &&
            intrinsicWidth == size &&
            intrinsicHeight == size
    ) {
        return bitmap
    }
    val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    setBounds(0, 0, size, size)
    draw(canvas)
    return bitmap
}

fun Drawable.toImageBitmap(size: Int): ImageBitmap = toBitmap(size).asImageBitmap()
