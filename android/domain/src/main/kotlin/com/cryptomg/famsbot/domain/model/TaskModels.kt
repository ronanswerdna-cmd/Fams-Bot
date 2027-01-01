package com.cryptomg.famsbot.domain.model

enum class TaskCategory(val labelFr: String) {
    YOUTUBE("YouTube"),
    TIKTOK("TikTok"),
    INSTAGRAM("Instagram"),
    FACEBOOK("Facebook"),
    OTHER("Autres"),
    UNKNOWN("Inconnue");

    companion object {
        val selectableDefaults: Set<TaskCategory> = setOf(
            YOUTUBE, TIKTOK, INSTAGRAM, FACEBOOK, OTHER
        )
    }
}

enum class TaskStatus(val labelFr: String) {
    DETECTED("Détectée"),
    PENDING("En attente"),
    WAITING_USER("Action requise"),
    COMPLETED("Terminée"),
    INTERRUPTED("Interrompue"),
    FAILED("Échouée")
}

/**
 * Modèle de mission Fams Up — aucune valeur fictive par défaut.
 */
data class Task(
    val taskId: String,
    val title: String,
    val category: TaskCategory,
    val description: String,
    val taskLink: String?,
    val instructions: String,
    val proofRequirements: String,
    val status: TaskStatus,
    val errorMessage: String? = null,
    val createdAtMillis: Long,
    val updatedAtMillis: Long = createdAtMillis
)
