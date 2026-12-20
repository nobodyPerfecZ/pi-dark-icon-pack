/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui.apply

import android.app.Application
import android.content.Intent
import androidx.lifecycle.AndroidViewModel
import com.nobodyperfecz.pidarkiconpack.data.LauncherCatalog
import com.nobodyperfecz.pidarkiconpack.data.LauncherEntry
import com.nobodyperfecz.pidarkiconpack.domain.LauncherApplier

data class LauncherRow(val entry: LauncherEntry, val installed: Boolean)

class ApplyViewModel(app: Application) : AndroidViewModel(app) {

    private val homePackage: String? =
        app.packageManager
            .resolveActivity(Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME), 0)
            ?.activityInfo
            ?.packageName

    /** The launcher in use first, then the other installed ones. */
    val launchers: List<LauncherRow> =
        LauncherCatalog.entries
            .map { LauncherRow(it, LauncherApplier.installedPackage(app, it) != null) }
            .sortedWith(
                compareByDescending<LauncherRow> { homePackage in it.entry.packages }
                    .thenByDescending { it.installed }
                    .thenBy { it.entry.name }
            )
}
