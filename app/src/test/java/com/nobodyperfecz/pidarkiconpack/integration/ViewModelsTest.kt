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

    private fun iconsViewModel() = IconsViewModel(context, iconPack, settings)

    private fun loadedRequestViewModel(): RequestViewModel {
        val viewModel = RequestViewModel(context, installedApps, settings)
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
        assertEquals(runBlocking { iconPack.iconCount() }, names.size)
        assertEquals(names.sorted(), names)
    }

    @Test
    fun aSearchWithNoMatchIsEmpty() {
        val viewModel = loadedIconsViewModel()

        viewModel.onQueryChange("no such icon")

        assertTrue(viewModel.state.value.icons.isEmpty())
    }

    @Test
    fun aCategoryShowsOnlyItsIconsAndNullShowsAllAgain() {
        val viewModel = loadedIconsViewModel()
        val category = viewModel.state.value.categories.first()

        viewModel.onCategoryChange(category.title)
        assertEquals(category.icons.toSet(), viewModel.state.value.icons.toSet())
        assertEquals(category.title, viewModel.state.value.categoryOf(category.icons.first()))

        viewModel.onCategoryChange(null)
        assertEquals(runBlocking { iconPack.iconCount() }, viewModel.state.value.icons.size)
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
    fun theRequestSearchMatchesNamesAndPackages() {
        addUnthemedApp()
        device.addLauncherActivity("Other", "org.other", "org.other.Main")
        val viewModel = loadedRequestViewModel()

        viewModel.onQueryChange("OTHER")
        assertEquals(listOf("Other"), viewModel.state.value.matches.map { it.label })

        viewModel.onQueryChange(UNTHEMED_PACKAGE)
        assertEquals(listOf("Unthemed"), viewModel.state.value.matches.map { it.label })

        viewModel.onQueryChange("nothing like it")
        assertTrue(viewModel.state.value.matches.isEmpty())
    }

    @Test
    fun aRequestCarriesEveryUnthemedActivityOfTheApp() {
        addUnthemedApp()
        device.addLauncherActivity("Other", "org.other", "org.other.Main")
        val viewModel = loadedRequestViewModel()

        val request =
            viewModel.issueRequest(viewModel.state.value.apps.first { it.label == "Unthemed" })

        val body = Uri.parse(request.browserUrl).getQueryParameter("body")!!
        assertTrue(body.contains("\"$UNTHEMED_PACKAGE/$UNTHEMED_ACTIVITY\","))
        assertTrue(body.contains("\"$UNTHEMED_PACKAGE/$UNTHEMED_PACKAGE.Two\","))
        assertFalse(body.contains("org.other"))
    }

    @Test
    fun anOpenedRequestIsRemembered() {
        addUnthemedApp()
        val viewModel = loadedRequestViewModel()

        viewModel.onRequestOpened(viewModel.state.value.apps.first())

        assertEquals(setOf(UNTHEMED_PACKAGE), viewModel.opened.value)
        assertEquals(setOf(UNTHEMED_PACKAGE), SettingsRepository(context).openedRequests.value)
    }

    @Test
    fun uninstallingAnAppTakesItOffTheRequestList() {
        addUnthemedApp()
        val viewModel = loadedRequestViewModel()

        device.removeLauncherActivities(UNTHEMED_PACKAGE)
        viewModel.refresh()

        assertTrue(viewModel.state.await { it.apps.isEmpty() }.matches.isEmpty())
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
