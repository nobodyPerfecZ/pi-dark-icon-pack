/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.nobodyperfecz.pidarkiconpack.R
import com.nobodyperfecz.pidarkiconpack.appContainer
import com.nobodyperfecz.pidarkiconpack.domain.ReapplyReminder
import com.nobodyperfecz.pidarkiconpack.ui.about.AboutScreen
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

    var moreExpanded by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(current.titleRes)) },
                colors =
                    TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        titleContentColor = MaterialTheme.colorScheme.onBackground,
                    ),
                actions = {
                    IconButton(onClick = { moreExpanded = true }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_drawer_more),
                            contentDescription = stringResource(R.string.start_more),
                        )
                    }
                    DropdownMenu(
                        expanded = moreExpanded,
                        onDismissRequest = { moreExpanded = false },
                    ) {
                        // Settings is the hub: FAQs and About are reached from inside it.
                        DropdownMenuItem(
                            text = { Text(stringResource(Destination.SETTINGS.titleRes)) },
                            onClick = {
                                moreExpanded = false
                                navController.navigateSingleTop(Destination.SETTINGS)
                            },
                        )
                    }
                },
            )
        },
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                for (destination in Destination.bottomBar) {
                    NavigationBarItem(
                        selected = current == destination,
                        onClick = { navController.navigateSingleTop(destination) },
                        icon = {
                            Icon(
                                painter = painterResource(destination.iconRes!!),
                                contentDescription = stringResource(destination.titleRes),
                            )
                        },
                        label = { Text(stringResource(destination.titleRes)) },
                    )
                }
            }
        },
    ) { padding ->
        // The NavHost always starts at Home; a launcher shortcut then jumps straight to its tab, so
        // that Back from the shortcut still lands on Home rather than leaving the app.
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
                            RequestViewModel(container.appContext, container.installedApps)
                        }
                    }
                }
                RequestScreen(viewModel(factory = requestFactory), padding)
            }
            composable(Destination.SETTINGS.route) {
                SettingsScreen(
                    settings = container.settings,
                    contentPadding = padding,
                    onOpenFaqs = { navController.navigate(Destination.FAQS.route) },
                    onOpenAbout = { navController.navigate(Destination.ABOUT.route) },
                    onOpenLicenses = { navController.navigate(Destination.LICENSES.route) },
                )
            }
            composable(Destination.FAQS.route) { FaqsScreen(padding) }
            composable(Destination.ABOUT.route) { AboutScreen(padding) }
            composable(Destination.LICENSES.route) { LicensesScreen(padding) }
        }
    }
}

/**
 * Tapping the same tab twice should be a no-op, not a growing back stack. Drill-downs (Settings →
 * About → Licenses) navigate plainly instead, so Back walks back up to the parent screen.
 */
private fun androidx.navigation.NavHostController.navigateSingleTop(destination: Destination) {
    navigate(destination.route) {
        launchSingleTop = true
        restoreState = true
        popUpTo(graph.startDestinationId) { saveState = true }
    }
}
