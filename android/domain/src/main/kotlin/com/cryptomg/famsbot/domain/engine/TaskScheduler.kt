package com.cryptomg.famsbot.domain.engine

import com.cryptomg.famsbot.domain.state.BotSnapshot
import kotlinx.coroutines.flow.StateFlow

/**
 * Contrat du gestionnaire d'états des missions.
 * Aucune automatisation fictive ne doit être simulée derrière cette interface.
 */
interface TaskScheduler {
    val snapshot: StateFlow<BotSnapshot>

    fun requestStart()
    fun requestPause()
    fun requestStop()
    fun updateBrowserConnection(connected: Boolean)
}
