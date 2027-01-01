/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.domain

import android.content.Context
import com.nobodyperfecz.pidarkiconpack.data.IconPackRepository
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.data.model.MissingApp
import kotlinx.coroutines.flow.StateFlow

/** What the details popup shows and sends, whichever page opened it. */
class IconRequests(
    private val context: Context,
    private val iconPack: IconPackRepository,
    private val settings: SettingsRepository,
) {
    /** The packages whose request was already opened, on GitHub or as an email. */
    val opened: StateFlow<Set<String>> = settings.openedRequests

    /** Every `package/activity` that [icon] themes. */
    suspend fun components(icon: IconItem): List<String> = iconPack.componentsFor(icon.drawableName)

    /** A GitHub issue asking for [icon] to be retraced, with every app it themes. */
    suspend fun changeRequest(icon: IconItem): IssueRequest =
        IconChangeRequestBuilder.issueRequest(context, icon, components(icon))

    /** A GitHub issue prefilled with [app] and every unthemed launcher activity it has. */
    fun issueRequest(app: MissingApp): IssueRequest =
        IconRequestBuilder.issueRequest(context, app.activities.first(), app.activities)

    /** [changeRequest] as an email. */
    suspend fun changeEmail(icon: IconItem): EmailRequest =
        IconChangeRequestBuilder.emailRequest(context, icon, components(icon))

    /** [issueRequest] as an email. */
    fun requestEmail(app: MissingApp): EmailRequest =
        IconRequestBuilder.emailRequest(context, app.activities.first(), app.activities)

    /** Remembers that the request for [app] was opened, on GitHub or as an email. */
    fun onOpened(app: MissingApp) {
        settings.setOpenedRequests(settings.openedRequests.value + app.packageName)
    }
}
