package com.cryptomg.famsbot.ui.home

import androidx.compose.runtime.Immutable
import com.cryptomg.famsbot.domain.state.BotSnapshot

/**
 * Configuration modifiable de la page officielle du créateur.
 * Aucune donnée personnelle n'est inventée par défaut.
 */
@Immutable
data class SocialPageConfig(
    val displayName: String = "Page officielle à configurer",
    val description: String = "Renseignez votre nom, photo, description et lien officiel dans Paramètres.",
    val url: String = "",
    val isConfigured: Boolean = false
)

@Immutable
data class HomeUiState(
    val appName: String = "FAMS BOT",
    val versionName: String = "1.0.0",
    val signature: String = "Designed & Developed by CRYPTO MG",
    val snapshot: BotSnapshot = BotSnapshot(),
    val socialPage: SocialPageConfig = SocialPageConfig(),
    val feedbackBanner: String? = null
)
