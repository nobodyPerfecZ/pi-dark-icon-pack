/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.nobodyperfecz.pidarkiconpack.domain.ReapplyReminder

/** Runs once after every update of the pack itself; the system sends it without a permission. */
class PackageReplacedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_MY_PACKAGE_REPLACED) return
        ReapplyReminder.notifyIfPending(context)
    }
}
