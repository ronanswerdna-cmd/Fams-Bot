package com.cryptomg.famsbot.engine.scheduler

import com.cryptomg.famsbot.core.logger.CentralErrorLogger
import com.cryptomg.famsbot.domain.engine.TaskScheduler
import com.cryptomg.famsbot.domain.model.Task
import com.cryptomg.famsbot.domain.model.TaskStatus
import com.cryptomg.famsbot.domain.repository.HistoryRepository
import com.cryptomg.famsbot.domain.state.BotSnapshot
import com.cryptomg.famsbot.domain.state.SchedulerState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Implémentation honnête de la machine à états (Étape 3).
 *
 * - Calcule les compteurs en temps réel depuis la base Room (HistoryRepository).
 * - Transitions réelles START / PAUSE / STOP sans aucune simulation fictive :
 *   tant que TaskDetector (Étape 5) et AutomationEngine (Étape 6) ne sont pas branchés,
 *   START bascule sur WAITING_USER avec un message explicite.
 */
class DefaultTaskScheduler(
    historyRepository: HistoryRepository,
    private val errorLogger: CentralErrorLogger,
    scope: CoroutineScope
) : TaskScheduler {

    private val _snapshot = MutableStateFlow(BotSnapshot())
    override val snapshot: StateFlow<BotSnapshot> = _snapshot.asStateFlow()

    init {
        scope.launch {
            historyRepository.observeTasks().collect { tasks ->
                applyCounts(tasks)
            }
        }
    }

    private fun applyCounts(tasks: List<Task>) {
        _snapshot.update { current ->
            current.copy(
                detectedCount = tasks.size,
                completedCount = tasks.count { it.status == TaskStatus.COMPLETED },
                pendingCount = tasks.count {
                    it.status == TaskStatus.PENDING || it.status == TaskStatus.DETECTED
                },
                userActionRequiredCount = tasks.count { it.status == TaskStatus.WAITING_USER }
            )
        }
    }

    override fun requestStart() {
        _snapshot.update { current ->
            if (!current.isBrowserConnected) {
                errorLogger.log(
                    module = "TaskScheduler",
                    step = "requestStart",
                    message = "Démarrage demandé sans session WebView active.",
                    suggestedAction = "Ouvrez l'onglet Navigateur pour connecter Fams Up."
                )
                current.copy(
                    state = SchedulerState.WAITING_USER,
                    statusMessage = "Connectez-vous sur Fams Up dans l'onglet Navigateur. TaskDetector sera raccordé à l'Étape 5."
                )
            } else {
                current.copy(
                    state = SchedulerState.WAITING_USER,
                    statusMessage = "Session WebView prête. Les modules TaskDetector et AutomationEngine seront connectés aux Étapes 5 et 6."
                )
            }
        }
    }

    override fun requestPause() {
        _snapshot.update { current ->
            if (current.state == SchedulerState.IDLE) {
                current.copy(
                    statusMessage = "Le moteur est déjà en veille."
                )
            } else {
                current.copy(
                    state = SchedulerState.PAUSED,
                    statusMessage = "Moteur mis en pause manuellement."
                )
            }
        }
    }

    override fun requestStop() {
        _snapshot.update { current ->
            current.copy(
                state = SchedulerState.IDLE,
                activeTaskTitle = null,
                statusMessage = "Moteur arrêté proprement. Aucune opération en cours."
            )
        }
    }

    override fun updateBrowserConnection(connected: Boolean) {
        _snapshot.update { current ->
            current.copy(isBrowserConnected = connected)
        }
    }
}
