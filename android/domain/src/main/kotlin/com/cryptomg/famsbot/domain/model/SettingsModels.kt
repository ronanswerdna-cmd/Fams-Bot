package com.cryptomg.famsbot.domain.model

/**
 * Profil officiel du créateur modifiable depuis Paramètres.
 * Aucune donnée personnelle n'est inventée.
 */
data class SocialPageProfile(
    val displayName: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val url: String = ""
) {
    val isConfigured: Boolean
        get() = displayName.isNotBlank() && url.isNotBlank() && url.startsWith("https://", ignoreCase = true)
}

/**
 * Préférences utilisateur persistées via DataStore.
 */
data class AppSettings(
    val enableRichGlass: Boolean = true,
    val reduceMotion: Boolean = false,
    val notificationsEnabled: Boolean = true,
    val autoHideOverlayOnCapture: Boolean = true,
    val selectedCategories: Set<TaskCategory> = TaskCategory.selectableDefaults,
    val socialPage: SocialPageProfile = SocialPageProfile()
)
