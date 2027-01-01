package com.cryptomg.famsbot.ui.navigation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.cryptomg.famsbot.ui.about.AboutScreen
import com.cryptomg.famsbot.ui.automation.AutomationScreen
import com.cryptomg.famsbot.ui.automation.AutomationViewModel
import com.cryptomg.famsbot.ui.browser.BrowserScreen
import com.cryptomg.famsbot.ui.browser.BrowserViewModel
import com.cryptomg.famsbot.ui.components.FamsDestination
import com.cryptomg.famsbot.ui.components.GlassNavigationBar
import com.cryptomg.famsbot.ui.components.MainMenuSheet
import com.cryptomg.famsbot.ui.guide.GuideScreen
import com.cryptomg.famsbot.ui.history.HistoryScreen
import com.cryptomg.famsbot.ui.history.HistoryViewModel
import com.cryptomg.famsbot.ui.home.HomeScreen
import com.cryptomg.famsbot.ui.home.HomeViewModel
import com.cryptomg.famsbot.ui.settings.SettingsScreen
import com.cryptomg.famsbot.ui.settings.SettingsViewModel

/**
 * Graphe de navigation principal reliant les 7 pages de FAMS BOT.
 * L'écran de démarrage est obligatoirement HOME (jamais BROWSER).
 */
@Composable
fun FamsNavGraph(
    homeViewModel: HomeViewModel,
    browserViewModel: BrowserViewModel,
    automationViewModel: AutomationViewModel,
    historyViewModel: HistoryViewModel,
    settingsViewModel: SettingsViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val context = LocalContext.current
    var showMenu by remember { mutableStateOf(false) }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: FamsDestination.HOME.route
    val currentDestination = FamsDestination.entries.firstOrNull { it.route == currentRoute }
        ?: FamsDestination.HOME

    val navigateTo: (FamsDestination) -> Unit = { dest ->
        showMenu = false
        navController.navigate(dest.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = FamsDestination.HOME.route,
            modifier = Modifier.fillMaxSize()
        ) {
            composable(FamsDestination.HOME.route) {
                val state by homeViewModel.uiState.collectAsState()
                HomeScreen(
                    state = state,
                    onStartBot = homeViewModel::onStartBot,
                    onPauseBot = homeViewModel::onPauseBot,
                    onStopBot = homeViewModel::onStopBot,
                    onOpenMenu = { showMenu = true },
                    onOpenSocialPage = {
                        val url = state.socialPage.url
                        if (state.socialPage.isConfigured && url.startsWith("https://", ignoreCase = true)) {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                            runCatching { context.startActivity(intent) }
                        } else {
                            navigateTo(FamsDestination.SETTINGS)
                        }
                    }
                )
            }

            composable(FamsDestination.BROWSER.route) {
                val state by browserViewModel.uiState.collectAsState()
                BrowserScreen(
                    state = state,
                    onPageStarted = browserViewModel::onPageStarted,
                    onPageFinished = browserViewModel::onPageFinished,
                    onProgressChanged = browserViewModel::onProgressChanged,
                    onWebError = browserViewModel::onWebError,
                    onRefresh = browserViewModel::onRefresh,
                    onOpenMenu = { showMenu = true }
                )
            }

            composable(FamsDestination.AUTOMATION.route) {
                val state by automationViewModel.uiState.collectAsState()
                AutomationScreen(
                    state = state,
                    onToggleCategory = automationViewModel::onToggleCategory,
                    onStartBot = automationViewModel::onStartBot,
                    onPauseBot = automationViewModel::onPauseBot,
                    onStopBot = automationViewModel::onStopBot,
                    onOpenMenu = { showMenu = true }
                )
            }

            composable(FamsDestination.HISTORY.route) {
                val state by historyViewModel.uiState.collectAsState()
                HistoryScreen(
                    state = state,
                    onSelectFilter = historyViewModel::onSelectFilter,
                    onSelectTask = historyViewModel::onSelectTask,
                    onClearHistory = historyViewModel::onClearHistory,
                    onOpenMenu = { showMenu = true }
                )
            }

            composable(FamsDestination.GUIDE.route) {
                GuideScreen(onOpenMenu = { showMenu = true })
            }

            composable(FamsDestination.SETTINGS.route) {
                val state by settingsViewModel.uiState.collectAsState()
                SettingsScreen(
                    state = state,
                    onToggleRichGlass = settingsViewModel::onToggleRichGlass,
                    onToggleReduceMotion = settingsViewModel::onToggleReduceMotion,
                    onToggleNotifications = settingsViewModel::onToggleNotifications,
                    onToggleAutoHideOverlay = settingsViewModel::onToggleAutoHideOverlay,
                    onToggleCategory = settingsViewModel::onToggleCategory,
                    onSaveSocialPage = settingsViewModel::onSaveSocialPage,
                    onOpenMenu = { showMenu = true }
                )
            }

            composable(FamsDestination.ABOUT.route) {
                AboutScreen(onOpenMenu = { showMenu = true })
            }
        }

        GlassNavigationBar(
            current = currentDestination,
            onNavigate = navigateTo,
            modifier = Modifier.align(Alignment.BottomCenter)
        )

        if (showMenu) {
            MainMenuSheet(
                current = currentDestination,
                onSelect = navigateTo,
                onDismiss = { showMenu = false }
            )
        }
    }
}
