package com.nobodyperfecz.nobodydark.domain

import android.content.Context
import android.content.Intent
import com.nobodyperfecz.nobodydark.data.ApplyStrategy
import com.nobodyperfecz.nobodydark.data.LauncherEntry

/** What happened when the user tapped a launcher on the Apply screen. */
sealed interface ApplyResult {
    data object Applied : ApplyResult

    /** Show the launcher's instructions — either it has no apply intent, or the intent bounced. */
    data class ShowInstructions(val instructionsRes: Int) : ApplyResult
}

object LauncherApplier {

    /** The package of a launcher from [entry] that is actually installed, or null. */
    fun installedPackage(context: Context, entry: LauncherEntry): String? =
        entry.packages.firstOrNull { pkg ->
            @Suppress("DEPRECATION")
            runCatching { context.packageManager.getPackageInfo(pkg, 0) }.isSuccess
        }

    fun apply(context: Context, entry: LauncherEntry): ApplyResult {
        val factory = entry.intentFactory
        if (entry.strategy != ApplyStrategy.DIRECT_INTENT || factory == null) {
            openLauncher(context, entry)
            return ApplyResult.ShowInstructions(entry.instructionsRes)
        }
        val intent = factory(context.packageName).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        // ADW and Smart Launcher listen for a broadcast; the rest expose an activity. Try the
        // activity first and fall back, rather than hard-coding which is which per launcher.
        return runCatching { context.startActivity(intent) }
            .recoverCatching { context.sendBroadcast(intent) }
            .fold(
                onSuccess = { ApplyResult.Applied },
                onFailure = {
                    openLauncher(context, entry)
                    ApplyResult.ShowInstructions(entry.instructionsRes)
                },
            )
    }

    private fun openLauncher(context: Context, entry: LauncherEntry) {
        val pkg = installedPackage(context, entry) ?: return
        val intent = context.packageManager.getLaunchIntentForPackage(pkg) ?: return
        runCatching { context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
    }
}
