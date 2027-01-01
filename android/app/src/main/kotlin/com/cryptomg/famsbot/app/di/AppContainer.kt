package com.cryptomg.famsbot.app.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.cryptomg.famsbot.core.logger.CentralErrorLogger
import com.cryptomg.famsbot.core.logger.InMemoryErrorLogger
import com.cryptomg.famsbot.data.local.db.FamsBotDatabase
import com.cryptomg.famsbot.data.prefs.DataStoreSettingsRepository
import com.cryptomg.famsbot.data.repository.RoomHistoryRepository
import com.cryptomg.famsbot.domain.engine.TaskScheduler
import com.cryptomg.famsbot.domain.repository.HistoryRepository
import com.cryptomg.famsbot.domain.repository.SettingsRepository
import com.cryptomg.famsbot.engine.scheduler.DefaultTaskScheduler
import com.cryptomg.famsbot.ui.automation.AutomationViewModel
import com.cryptomg.famsbot.ui.browser.BrowserViewModel
import com.cryptomg.famsbot.ui.history.HistoryViewModel
import com.cryptomg.famsbot.ui.home.HomeViewModel
import com.cryptomg.famsbot.ui.settings.SettingsViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

/**
 * Conteneur manuel d'injection de dépendances (validé à l'Étape 1).
 * Léger, lisible dans VS Code et rapide à compiler sur GitHub Actions.
 */
class AppContainer(context: Context) {

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val errorLogger: CentralErrorLogger by lazy {
        InMemoryErrorLogger()
    }

    private val database: FamsBotDatabase by lazy {
        FamsBotDatabase.create(context.applicationContext)
    }

    val historyRepository: HistoryRepository by lazy {
        RoomHistoryRepository(database.taskDao())
    }

    val settingsRepository: SettingsRepository by lazy {
        DataStoreSettingsRepository(context.applicationContext)
    }

    val taskScheduler: TaskScheduler by lazy {
        DefaultTaskScheduler(
            historyRepository = historyRepository,
            errorLogger = errorLogger,
            scope = appScope
        )
    }

    val viewModelFactory: ViewModelProvider.Factory by lazy {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return when {
                    modelClass.isAssignableFrom(HomeViewModel::class.java) ->
                        HomeViewModel(taskScheduler, settingsRepository) as T

                    modelClass.isAssignableFrom(BrowserViewModel::class.java) ->
                        BrowserViewModel(taskScheduler, errorLogger) as T

                    modelClass.isAssignableFrom(AutomationViewModel::class.java) ->
                        AutomationViewModel(taskScheduler, settingsRepository) as T

                    modelClass.isAssignableFrom(HistoryViewModel::class.java) ->
                        HistoryViewModel(historyRepository) as T

                    modelClass.isAssignableFrom(SettingsViewModel::class.java) ->
                        SettingsViewModel(settingsRepository) as T

                    else -> throw IllegalArgumentException("ViewModel inconnu : ${modelClass.name}")
                }
            }
        }
    }
}
