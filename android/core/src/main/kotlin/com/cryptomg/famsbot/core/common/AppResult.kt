package com.cryptomg.famsbot.core.common

/**
 * Enveloppe typée pour la gestion d'erreurs explicite entre couches.
 */
sealed interface AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>
    data class Failure(
        val module: String,
        val userMessage: String,
        val technicalMessage: String? = null,
        val cause: Throwable? = null
    ) : AppResult<Nothing>
}
