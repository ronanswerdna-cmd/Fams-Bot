package com.cryptomg.famsbot.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.ViewModelProvider
import com.cryptomg.famsbot.domain.model.AppSettings
import com.cryptomg.famsbot.ui.automation.AutomationViewModel
import com.cryptomg.famsbot.ui.browser.BrowserViewModel
import com.cryptomg.famsbot.ui.history.HistoryViewModel
import com.cryptomg.famsbot.ui.home.HomeViewModel
import com.cryptomg.famsbot.ui.navigation.FamsNavGraph
import com.cryptomg.famsbot.ui.settings.SettingsViewModel
import com.cryptomg.famsbot.ui.theme.FamsBotTheme
import com.cryptomg.famsbot.ui.theme.GlassPreferences

/**
 * Point d'entrée minimal : héberge uniquement le thème, les préférences visuelles
 * et le graphe de navigation FamsNavGraph. Aucune logique métier ici.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val container = (application as FamsBotApplication).container
        val factory = container.viewModelFactory

        val homeViewModel = ViewModelProvider(this, factory)[HomeViewModel::class.java]
        val browserViewModel = ViewModelProvider(this, factory)[BrowserViewModel::class.java]
        val automationViewModel = ViewModelProvider(this, factory)[AutomationViewModel::class.java]
        val historyViewModel = ViewModelProvider(this, factory)[HistoryViewModel::class.java]
        val settingsViewModel = ViewModelProvider(this, factory)[SettingsViewModel::class.java]

        setContent {
            val appSettings by container.settingsRepository.settings.collectAsState(
                initial = AppSettings()
            )
            FamsBotTheme(
                glassPreferences = GlassPreferences(
                    enableRichGlass = appSettings.enableRichGlass,
                    reduceMotion = appSettings.reduceMotion
                )
            ) {
                FamsNavGraph(
                    homeViewModel = homeViewModel,
                    browserViewModel = browserViewModel,
                    automationViewModel = automationViewModel,
                    historyViewModel = historyViewModel,
                    settingsViewModel = settingsViewModel,
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                )
            }
        }
    }
}
