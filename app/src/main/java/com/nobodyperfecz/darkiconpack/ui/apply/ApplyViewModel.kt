package com.nobodyperfecz.darkiconpack.ui.apply

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.nobodyperfecz.darkiconpack.data.LauncherCatalog
import com.nobodyperfecz.darkiconpack.data.LauncherEntry
import com.nobodyperfecz.darkiconpack.domain.LauncherApplier

data class LauncherRow(val entry: LauncherEntry, val installed: Boolean)

class ApplyViewModel(app: Application) : AndroidViewModel(app) {

    /** Installed launchers first - that is the one the user almost certainly wants. */
    val launchers: List<LauncherRow> =
        LauncherCatalog.entries
            .map { LauncherRow(it, LauncherApplier.installedPackage(app, it) != null) }
            .sortedWith(compareByDescending<LauncherRow> { it.installed }.thenBy { it.entry.name })
}
