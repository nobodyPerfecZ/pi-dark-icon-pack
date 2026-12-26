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
import com.nobodyperfecz.pidarkiconpack.domain.IconRequests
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
    private val settings = SettingsRepository(context)
    private val requests = IconRequests(context, iconPack, settings)

    private fun iconsViewModel() = IconsViewModel(iconPack, requests, settings)

    private fun loadedRequestViewModel(): RequestViewModel {
        val viewModel = RequestViewModel(installedApps, requests, settings)
        viewModel.state.await { !it.loading }
        viewModel.awaitIdle()
        return viewModel
    }

    private fun addUnthemedApp() {
        device.addLauncherActivity("Unthemed", UNTHEMED_PACKAGE, UNTHEMED_ACTIVITY)
        device.addLauncherActivity("Unthemed Two", UNTHEMED_PACKAGE, "$UNTHEMED_PACKAGE.Two")
    }

    private fun homeViewModel() = HomeViewModel(installedApps)

    private fun iconCount() = runBlocking { iconPack.categories().sumOf { it.icons.size } }

    @Test
    fun homeLoadsTheMissingAndTheCoveredApps() {
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        device.addLauncherActivity("Unthemed", UNTHEMED_PACKAGE, UNTHEMED_ACTIVITY)

        val apps = homeViewModel().state.await { it.apps != null }.apps!!

        assertEquals(listOf("Unthemed"), apps.missing.map { it.label })
        assertEquals(listOf("Chrome"), apps.covered.map { it.label })
    }

    @Test
    fun homeRefreshPicksUpANewlyInstalledApp() {
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        val viewModel = homeViewModel()
        viewModel.state.await { it.apps != null }
        viewModel.awaitIdle()

        device.addLauncherActivity("Unthemed", UNTHEMED_PACKAGE, UNTHEMED_ACTIVITY)
        viewModel.refresh(showIndicator = true)

        val state = viewModel.state.await { it.apps?.missing?.size == 1 && !it.refreshing }
        assertEquals(1, state.apps?.covered?.size)
    }

    private fun loadedIconsViewModel() =
        iconsViewModel().also { vm -> vm.state.await { it.categories.isNotEmpty() } }

    @Test
    fun iconSearchIgnoresCase() {
        val viewModel = loadedIconsViewModel()

        viewModel.onQueryChange("SPOTIFY")

        assertEquals(listOf("Spotify"), viewModel.state.value.icons.map { it.displayName })
    }

    @Test
    fun aBlankSearchShowsEveryIconSortedByName() {
        val viewModel = loadedIconsViewModel()

        viewModel.onQueryChange("   ")

        val names = viewModel.state.value.icons.map { it.displayName.lowercase() }
        assertEquals(iconCount(), names.size)
        assertEquals(names.sorted(), names)
    }

    @Test
    fun aSearchWithNoMatchIsEmpty() {
        val viewModel = loadedIconsViewModel()

        viewModel.onQueryChange("no such icon")

        assertTrue(viewModel.state.value.icons.isEmpty())
    }

    @Test
    fun everyIconKnowsItsCategory() {
        val state = loadedIconsViewModel().state.value
        val category = state.categories.first()

        assertEquals(category.title, state.categoryOf(category.icons.first()))
    }

    @Test
    fun aChangeRequestListsTheAppsTheIconThemes() {
        val request = runBlocking { requests.changeRequest(IconItem("ic_chrome", 1)) }

        val body = Uri.parse(request.browserUrl).getQueryParameter("body")!!
        assertTrue(body.contains("`com.android.chrome`"))
    }

    @Test
    fun theRequestListHoldsOnlyUnthemedApps() {
        device.addLauncherActivity("Chrome", THEMED_PACKAGE, THEMED_ACTIVITY)
        device.addLauncherActivity("Unthemed", UNTHEMED_PACKAGE, UNTHEMED_ACTIVITY)

        val state = loadedRequestViewModel().state.value

        assertEquals(listOf("Unthemed"), state.apps.missing.map { it.label })
    }

    @Test
    fun theRequestSearchMatchesNamesAndPackages() {
        addUnthemedApp()
        device.addLauncherActivity("Other", "org.other", "org.other.Main")
        val viewModel = loadedRequestViewModel()

        viewModel.onQueryChange("OTHER")
        assertEquals(listOf("Other"), viewModel.state.value.missing.map { it.label })

        viewModel.onQueryChange(UNTHEMED_PACKAGE)
        assertEquals(listOf("Unthemed"), viewModel.state.value.missing.map { it.label })

        viewModel.onQueryChange("nothing like it")
        assertTrue(viewModel.state.value.missing.isEmpty())
    }

    @Test
    fun aRequestCarriesEveryUnthemedActivityOfTheApp() {
        addUnthemedApp()
        device.addLauncherActivity("Other", "org.other", "org.other.Main")
        val viewModel = loadedRequestViewModel()

        val request =
            requests.issueRequest(
                viewModel.state.value.apps.missing.first { it.label == "Unthemed" }
            )

        val body = Uri.parse(request.browserUrl).getQueryParameter("body")!!
        assertTrue(body.contains("\"$UNTHEMED_PACKAGE/$UNTHEMED_ACTIVITY\","))
        assertTrue(body.contains("\"$UNTHEMED_PACKAGE/$UNTHEMED_PACKAGE.Two\","))
        assertFalse(body.contains("org.other"))
    }

    @Test
    fun anOpenedRequestIsRemembered() {
        addUnthemedApp()
        val viewModel = loadedRequestViewModel()

        requests.onOpened(viewModel.state.value.apps.missing.first())

        assertEquals(setOf(UNTHEMED_PACKAGE), requests.opened.value)
        assertEquals(setOf(UNTHEMED_PACKAGE), SettingsRepository(context).openedRequests.value)
    }

    @Test
    fun uninstallingAnAppTakesItOffTheRequestList() {
        addUnthemedApp()
        val viewModel = loadedRequestViewModel()

        device.removeLauncherActivities(UNTHEMED_PACKAGE)
        viewModel.refresh()

        assertTrue(viewModel.state.await { it.apps.missing.isEmpty() }.missing.isEmpty())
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
