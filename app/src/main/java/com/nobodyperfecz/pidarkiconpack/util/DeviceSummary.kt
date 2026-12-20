/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.util

import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.nobodyperfecz.pidarkiconpack.BuildConfig
import com.nobodyperfecz.pidarkiconpack.R

/** The device and versions a request carries, in one line. */
@Composable
fun deviceSummary(): String =
    stringResource(
        R.string.details_device,
        Build.MANUFACTURER.replaceFirstChar(Char::uppercaseChar),
        Build.MODEL,
        Build.VERSION.RELEASE,
        BuildConfig.VERSION_NAME,
    )
