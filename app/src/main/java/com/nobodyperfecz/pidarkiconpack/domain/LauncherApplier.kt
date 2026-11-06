/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.domain

import android.content.Context
import android.content.Intent
import com.nobodyperfecz.pidarkiconpack.data.ApplyStrategy
import com.nobodyperfecz.pidarkiconpack.data.LauncherEntry

/** What happened when the user tapped a launcher on the Apply screen. */
sealed interface ApplyResult {
    data object Applied : ApplyResult

    /**
     * Show the launcher's instructions — either it has no apply intent, or the intent bounced.
     * [canOpenLauncher] is true when the launcher is installed, so the dialog can offer to open it.
     * Nothing is started before the dialog: launching the launcher backgrounds this app, and the
     * instructions would then be sitting behind it, unread.
     */
    data class ShowInstructions(val instructionsRes: Int, val canOpenLauncher: Boolean) :
        ApplyResult
}

object LauncherApplier {

    /** The package of a launcher from [entry] that is actually installed, or null. */
    fun installedPackage(context: Context, entry: LauncherEntry): String? =
        entry.packages.firstOrNull { pkg ->
            @Suppress("DEPRECATION")
            runCatching { context.packageManager.getPackageInfo(pkg, 0) }.isSuccess
        }

    fun apply(context: Context, entry: LauncherEntry): ApplyResult {
        val installed = installedPackage(context, entry)
        val factory = entry.intentFactory
        if (entry.strategy != ApplyStrategy.DIRECT_INTENT || factory == null || installed == null) {
            return instructions(entry, installed)
        }
        val intent = factory(context.packageName).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        // ADW and Smart Launcher listen for a broadcast; the rest expose an activity. Resolve
        // first rather than hard-coding which is which per launcher — and never fall back to
        // sendBroadcast blindly, because it succeeds even when nobody is listening, which would
        // report "applied" for an intent that did nothing.
        val started =
            if (intent.resolveActivity(context.packageManager) != null) {
                runCatching { context.startActivity(intent) }.isSuccess
            } else {
                runCatching { context.sendBroadcast(intent) }.isSuccess
            }
        return if (started) ApplyResult.Applied else instructions(entry, installed)
    }

    fun openLauncher(context: Context, entry: LauncherEntry) {
        val pkg = installedPackage(context, entry) ?: return
        val intent = context.packageManager.getLaunchIntentForPackage(pkg) ?: return
        runCatching { context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
    }

    private fun instructions(entry: LauncherEntry, installed: String?) =
        ApplyResult.ShowInstructions(entry.instructionsRes, canOpenLauncher = installed != null)
}
