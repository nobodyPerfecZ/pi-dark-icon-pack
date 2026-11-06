/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import android.app.Application
import android.net.Uri
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nobodyperfecz.pidarkiconpack.data.IconPackRepository
import com.nobodyperfecz.pidarkiconpack.data.InstalledAppsRepository
import com.nobodyperfecz.pidarkiconpack.data.SettingsRepository
import com.nobodyperfecz.pidarkiconpack.data.model.IconItem
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.THEMED_ACTIVITY
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.THEMED_PACKAGE
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.UNTHEMED_ACTIVITY
import com.nobodyperfecz.pidarkiconpack.integration.TestDevice.Companion.UNTHEMED_PACKAGE
import com.nobodyperfecz.pidarkiconpack.ui.apply.ApplyViewModel
import com.nobodyperfecz.pidarkiconpack.ui.home.HomeViewModel
import com.nobodyperfecz.pidarkiconpack.ui.icons.IconsViewModel
import com.nobodyperfecz.pidarkiconpack.ui.request.RequestViewModel
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ViewModelsTest {

    @get:Rule val viewModels = ViewModelRule()

    private val context: Application = ApplicationProvider.getApplicationContext()
    private val device = TestDevice(context)
    private val iconPack = IconPackRepository(context)
    private val installedApps = InstalledAppsRepository(context, iconPack)

    private fun iconsViewModel() = IconsViewModel(context, iconPack, SettingsRepository(context))

    private fun loadedRequestViewModel(): RequestViewModel {
        val viewModel = RequestViewModel(context, installedApps)
        viewModel.state.await { !it.loading }
        viewModel.awaitIdle()
        return viewModel
    }

    private fun addUnthemedApp() {
        device.addLauncherActivity("Unthemed", UNTHEMED_PACKAGE, UNTHEMED_ACTIVITY)
        device.addLauncherActivity("Unthemed Two", UNTHEMED_PACKAGE, "$UNTHEMED_PACKAGE.Two")
    }

    @Test
    fun homeLoadsBothNumbers() {
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        device.addLauncherActivity("Unthemed", UNTHEMED_PACKAGE, UNTHEMED_ACTIVITY)

        val state = HomeViewModel(iconPack, installedApps).state.await { it.loaded }

        assertEquals(runBlocking { iconPack.iconCount() }, state.iconCount)
        assertEquals(50, state.coverage?.percent)
    }

    @Test
    fun homeRefreshPicksUpANewlyInstalledApp() {
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        val viewModel = HomeViewModel(iconPack, installedApps)
        viewModel.state.await { it.loaded }
        viewModel.awaitIdle()

        device.addLauncherActivity("Unthemed", UNTHEMED_PACKAGE, UNTHEMED_ACTIVITY)
        viewModel.refresh(showIndicator = true)

        val state = viewModel.state.await { it.coverage?.missing == 1 && !it.refreshing }
        assertEquals(2, state.coverage?.total)
    }

    @Test
    fun iconSearchIgnoresCaseAndDropsEmptyCategories() {
        val viewModel = iconsViewModel()
        viewModel.categories.await { it.isNotEmpty() }

        viewModel.onQueryChange("SPOTIFY")

        val categories = viewModel.categories.await { it.size == 1 }
        assertEquals(listOf("Spotify"), categories.single().icons.map { it.displayName })
    }

    @Test
    fun aBlankSearchShowsEverything() {
        val viewModel = iconsViewModel()
        val all = viewModel.categories.await { it.isNotEmpty() }

        viewModel.onQueryChange("spotify")
        viewModel.categories.await { it.size == 1 }
        viewModel.onQueryChange("   ")

        assertEquals(all, viewModel.categories.await { it.size == all.size })
    }

    @Test
    fun aSearchWithNoMatchIsEmpty() {
        val viewModel = iconsViewModel()
        viewModel.categories.await { it.isNotEmpty() }

        viewModel.onQueryChange("no such icon")

        assertTrue(viewModel.categories.await { it.isEmpty() }.isEmpty())
    }

    @Test
    fun aChangeRequestListsTheAppsTheIconThemes() {
        val request = runBlocking { iconsViewModel().changeRequest(IconItem("ic_chrome", 1)) }

        val body = Uri.parse(request.browserUrl).getQueryParameter("body")!!
        assertTrue(body.contains("`com.android.chrome`"))
    }

    @Test
    fun theRequestListHoldsOnlyUnthemedApps() {
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        device.addLauncherActivity("Unthemed", UNTHEMED_PACKAGE, UNTHEMED_ACTIVITY)

        val state = loadedRequestViewModel().state.value

        assertEquals(listOf("Unthemed"), state.apps.map { it.label })
    }

    @Test
    fun selectingAnAppReplacesThePreviousOneAndTappingAgainClearsIt() {
        addUnthemedApp()
        val viewModel = loadedRequestViewModel()
        val (first, second) = viewModel.state.value.apps

        viewModel.toggle(first)
        viewModel.toggle(second)
        assertEquals(second.component, viewModel.state.value.selected)

        viewModel.toggle(second)
        assertNull(viewModel.state.value.selected)
    }

    @Test
    fun nothingSelectedBuildsNoRequest() {
        addUnthemedApp()

        assertNull(loadedRequestViewModel().issueRequest())
    }

    @Test
    fun aRequestCarriesEveryUnthemedActivityOfTheApp() {
        addUnthemedApp()
        device.addLauncherActivity("Other", "org.other", "org.other.Main")
        val viewModel = loadedRequestViewModel()
        viewModel.toggle(viewModel.state.value.apps.first { it.label == "Unthemed" })

        val request = viewModel.issueRequest()!!

        val body = Uri.parse(request.browserUrl).getQueryParameter("body")!!
        assertTrue(body.contains("\"$UNTHEMED_PACKAGE/$UNTHEMED_ACTIVITY\","))
        assertTrue(body.contains("\"$UNTHEMED_PACKAGE/$UNTHEMED_PACKAGE.Two\","))
        assertFalse(body.contains("org.other"))
    }

    @Test
    fun sendingARequestClearsTheSelection() {
        addUnthemedApp()
        val viewModel = loadedRequestViewModel()
        viewModel.toggle(viewModel.state.value.apps.first())

        viewModel.onRequestSent()

        assertNull(viewModel.state.value.selected)
    }

    @Test
    fun theSelectionSurvivesARefreshWhileTheAppIsStillInstalled() {
        addUnthemedApp()
        device.addLauncherActivity("Other", "org.other", "org.other.Main")
        val viewModel = loadedRequestViewModel()
        val selected = viewModel.state.value.apps.first { it.label == "Other" }
        viewModel.toggle(selected)

        device.removeLauncherActivities(UNTHEMED_PACKAGE)
        viewModel.refresh()

        val state = viewModel.state.await { it.apps.size == 1 }
        assertEquals(selected.component, state.selected)
    }

    @Test
    fun uninstallingTheSelectedAppClearsTheSelection() {
        addUnthemedApp()
        val viewModel = loadedRequestViewModel()
        viewModel.toggle(viewModel.state.value.apps.first())

        device.removeLauncherActivities(UNTHEMED_PACKAGE)
        viewModel.refresh()

        assertNull(viewModel.state.await { it.apps.isEmpty() }.selected)
    }

    @Test
    fun installedLaunchersComeFirst() {
        device.installPackage("bitpit.launcher")

        val rows = ApplyViewModel(context).launchers

        assertEquals("Niagara Launcher", rows.first().entry.name)
        assertTrue(rows.first().installed)
        val rest = rows.drop(1)
        assertFalse(rest.any { it.installed })
        assertEquals(rest.map { it.entry.name }.sorted(), rest.map { it.entry.name })
    }
}
