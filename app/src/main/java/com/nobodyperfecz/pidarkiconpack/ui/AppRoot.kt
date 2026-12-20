/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.appContainer
import com.nobodyperfecz.pidarkiconpack.domain.ReapplyReminder
import com.nobodyperfecz.pidarkiconpack.ui.about.LicensesScreen
import com.nobodyperfecz.pidarkiconpack.ui.apply.ApplyScreen
import com.nobodyperfecz.pidarkiconpack.ui.apply.ApplyViewModel
import com.nobodyperfecz.pidarkiconpack.ui.faqs.FaqsScreen
import com.nobodyperfecz.pidarkiconpack.ui.home.HomeScreen
import com.nobodyperfecz.pidarkiconpack.ui.home.HomeViewModel
import com.nobodyperfecz.pidarkiconpack.ui.icons.IconsScreen
import com.nobodyperfecz.pidarkiconpack.ui.icons.IconsViewModel
import com.nobodyperfecz.pidarkiconpack.ui.request.RequestScreen
import com.nobodyperfecz.pidarkiconpack.ui.request.RequestViewModel
import com.nobodyperfecz.pidarkiconpack.ui.settings.SettingsScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot(
    startDestination: Destination = Destination.HOME,
    onHomeLoaded: () -> Unit = {},
    reapplyRequested: Boolean = false,
    onReapplyHandled: () -> Unit = {},
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val current =
        Destination.entries.firstOrNull { it.route == backStackEntry?.destination?.route }
            ?: Destination.HOME
    val context = LocalContext.current
    val container = context.appContainer
    val appliedPack by container.settings.appliedPack.collectAsStateWithLifecycle()
    val seenVersion by container.settings.seenVersion.collectAsStateWithLifecycle()
    val updated = remember { ReapplyReminder.wasUpdated(context) }
    val updateNotice = ReapplyReminder.pendingNotice(appliedPack, seenVersion, updated)

    val factory = remember {
        viewModelFactory {
            initializer { HomeViewModel(container.iconPack, container.installedApps) }
            initializer {
                IconsViewModel(container.appContext, container.iconPack, container.settings)
            }
        }
    }

    val tab = current in Destination.bottomBar
    val wide = LocalConfiguration.current.screenWidthDp >= WIDE_SCREEN_DP

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            // Beside the rail on a wide screen, so the bar must not start under it.
            TopAppBar(
                modifier = if (tab && wide) Modifier.padding(start = RAIL_WIDTH) else Modifier,
                title = {
                    Text(
                        stringResource(
                            if (current == Destination.HOME) R.string.home_title
                            else current.titleRes
                        )
                    )
                },
                colors =
                    TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        scrolledContainerColor = MaterialTheme.colorScheme.surface,
                    ),
                navigationIcon = {
                    if (!tab) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_action_back),
                                contentDescription = stringResource(R.string.nav_back),
                            )
                        }
                    }
                },
                actions = {
                    if (tab) {
                        IconButton(
                            onClick = { navController.navigate(Destination.SETTINGS.route) }
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_action_settings),
                                contentDescription = stringResource(R.string.nav_settings),
                                tint = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                },
            )
        },
        bottomBar = { if (tab && !wide) BottomBar(current, navController::navigateSingleTop) },
    ) { scaffoldPadding ->
        val direction = LocalLayoutDirection.current
        val padding =
            PaddingValues(
                start =
                    scaffoldPadding.calculateStartPadding(direction) +
                        if (tab && wide) RAIL_WIDTH else 0.dp,
                end = scaffoldPadding.calculateEndPadding(direction),
                top = scaffoldPadding.calculateTopPadding(),
                bottom = scaffoldPadding.calculateBottomPadding(),
            )

        // Start at Home and jump to the shortcut's tab, so Back lands on Home.
        LaunchedEffect(startDestination) {
            if (startDestination != Destination.HOME)
                navController.navigateSingleTop(startDestination)
        }

        // The update popup lives on Home, so the update notification always lands there.
        LaunchedEffect(reapplyRequested) {
            if (reapplyRequested) navController.navigateSingleTop(Destination.HOME)
        }

        NavHost(navController = navController, startDestination = Destination.HOME.route) {
            composable(Destination.HOME.route) {
                HomeScreen(
                    viewModel = viewModel(factory = factory),
                    contentPadding = padding,
                    onLoaded = onHomeLoaded,
                    onOpenApply = { navController.navigateSingleTop(Destination.APPLY) },
                    onOpenIcons = { navController.navigateSingleTop(Destination.ICONS) },
                    onOpenRequest = { navController.navigateSingleTop(Destination.REQUEST) },
                    updateNotice = updateNotice,
                    reapplyRequested = reapplyRequested,
                    onReapplyHandled = onReapplyHandled,
                )
            }
            composable(Destination.ICONS.route) {
                IconsScreen(viewModel(factory = factory), padding)
            }
            composable(Destination.APPLY.route) {
                ApplyScreen(viewModel<ApplyViewModel>(), padding)
            }
            composable(Destination.REQUEST.route) {
                val requestFactory = remember {
                    viewModelFactory {
                        initializer {
                            RequestViewModel(
                                container.appContext,
                                container.installedApps,
                                container.settings,
                            )
                        }
                    }
                }
                RequestScreen(
                    viewModel = viewModel(factory = requestFactory),
                    contentPadding = padding,
                    onOpenIcons = { navController.navigateSingleTop(Destination.ICONS) },
                )
            }
            composable(Destination.SETTINGS.route) {
                SettingsScreen(
                    settings = container.settings,
                    contentPadding = padding,
                    onOpenFaqs = { navController.navigate(Destination.FAQS.route) },
                    onOpenLicenses = { navController.navigate(Destination.LICENSES.route) },
                )
            }
            composable(Destination.FAQS.route) { FaqsScreen(padding) }
            composable(Destination.LICENSES.route) { LicensesScreen(padding) }
        }

        if (tab && wide) Rail(current, navController::navigateSingleTop)
    }
}

@Composable
private fun BottomBar(current: Destination, onOpen: (Destination) -> Unit) {
    NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceContainer) {
        for (destination in Destination.bottomBar) {
            NavigationBarItem(
                selected = current == destination,
                onClick = { onOpen(destination) },
                icon = { DestinationIcon(destination, current == destination) },
                label = { Text(stringResource(destination.titleRes)) },
                colors =
                    NavigationBarItemDefaults.colors(
                        indicatorColor = MaterialTheme.colorScheme.primary,
                        selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                        selectedTextColor = MaterialTheme.colorScheme.onSurface,
                    ),
            )
        }
    }
}

/** The bottom bar's counterpart on tablets and in landscape. */
@Composable
private fun Rail(current: Destination, onOpen: (Destination) -> Unit) {
    NavigationRail(
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        modifier = Modifier.width(RAIL_WIDTH),
    ) {
        for (destination in Destination.bottomBar) {
            NavigationRailItem(
                selected = current == destination,
                onClick = { onOpen(destination) },
                icon = { DestinationIcon(destination, current == destination) },
                label = { Text(stringResource(destination.titleRes)) },
                colors =
                    NavigationRailItemDefaults.colors(
                        indicatorColor = MaterialTheme.colorScheme.primary,
                        selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                        selectedTextColor = MaterialTheme.colorScheme.onSurface,
                    ),
            )
        }
    }
}

/** Decorative: the label below it already names the destination. */
@Composable
private fun DestinationIcon(destination: Destination, selected: Boolean) {
    val icon = if (selected) destination.selectedIconRes else destination.iconRes
    Icon(painter = painterResource(icon!!), contentDescription = null)
}

private const val WIDE_SCREEN_DP = 600
private val RAIL_WIDTH = 96.dp

/** Navigates without stacking a tab on itself. Drill-downs navigate plainly instead. */
private fun NavHostController.navigateSingleTop(destination: Destination) {
    navigate(destination.route) {
        launchSingleTop = true
        restoreState = true
        popUpTo(graph.startDestinationId) { saveState = true }
    }
}
