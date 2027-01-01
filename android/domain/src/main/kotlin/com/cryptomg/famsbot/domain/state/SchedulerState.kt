package com.cryptomg.famsbot.domain.state

/**
 * Machine à états officielle du gestionnaire de tâches FAMS BOT.
 */
enum class SchedulerState(val labelFr: String) {
    IDLE("En veille"),
    SCANNING("Exploration"),
    DETECTING("Détection"),
    ANALYZING("Analyse"),
    RUNNING("En cours"),
    WAITING_USER("Action requise"),
    CAPTURING("Capture"),
    PROOF_READY("Preuves prêtes"),
    COMPLETED("Terminé"),
    FAILED("Erreur"),
    PAUSED("En pause")
}

/**
 * Instantané temps réel exposé par TaskScheduler vers la couche présentation.
 * Aucune statistique fictive : toutes les valeurs proviennent de Room et du moteur réel.
 */
data class BotSnapshot(
    val state: SchedulerState = SchedulerState.IDLE,
    val detectedCount: Int = 0,
    val completedCount: Int = 0,
    val pendingCount: Int = 0,
    val userActionRequiredCount: Int = 0,
    val statusMessage: String = "Moteur prêt. Connectez Fams Up pour lancer l'analyse.",
    val activeTaskTitle: String? = null,
    val isBrowserConnected: Boolean = false
)
