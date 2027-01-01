package com.cryptomg.famsbot.data.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.cryptomg.famsbot.domain.model.AppSettings
import com.cryptomg.famsbot.domain.model.SocialPageProfile
import com.cryptomg.famsbot.domain.model.TaskCategory
import com.cryptomg.famsbot.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.famsSettingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "famsbot_settings"
)

class DataStoreSettingsRepository(
    private val context: Context
) : SettingsRepository {

    private object Keys {
        val RICH_GLASS = booleanPreferencesKey("enable_rich_glass")
        val REDUCE_MOTION = booleanPreferencesKey("reduce_motion")
        val NOTIFICATIONS = booleanPreferencesKey("notifications_enabled")
        val AUTO_HIDE_OVERLAY = booleanPreferencesKey("auto_hide_overlay")
        val CATEGORIES = stringSetPreferencesKey("selected_categories")
        val SOCIAL_NAME = stringPreferencesKey("social_display_name")
        val SOCIAL_DESC = stringPreferencesKey("social_description")
        val SOCIAL_IMAGE = stringPreferencesKey("social_image_url")
        val SOCIAL_URL = stringPreferencesKey("social_url")
    }

    override val settings: Flow<AppSettings> = context.famsSettingsDataStore.data.map { prefs ->
        val rawCategories = prefs[Keys.CATEGORIES]
        val categories = if (rawCategories == null) {
            TaskCategory.selectableDefaults
        } else {
            rawCategories.mapNotNull { name ->
                runCatching { TaskCategory.valueOf(name) }.getOrNull()
            }.toSet()
        }

        AppSettings(
            enableRichGlass = prefs[Keys.RICH_GLASS] ?: true,
            reduceMotion = prefs[Keys.REDUCE_MOTION] ?: false,
            notificationsEnabled = prefs[Keys.NOTIFICATIONS] ?: true,
            autoHideOverlayOnCapture = prefs[Keys.AUTO_HIDE_OVERLAY] ?: true,
            selectedCategories = categories,
            socialPage = SocialPageProfile(
                displayName = prefs[Keys.SOCIAL_NAME].orEmpty(),
                description = prefs[Keys.SOCIAL_DESC].orEmpty(),
                imageUrl = prefs[Keys.SOCIAL_IMAGE].orEmpty(),
                url = prefs[Keys.SOCIAL_URL].orEmpty()
            )
        )
    }

    override suspend fun setRichGlassEnabled(enabled: Boolean) {
        context.famsSettingsDataStore.edit { it[Keys.RICH_GLASS] = enabled }
    }

    override suspend fun setReduceMotion(enabled: Boolean) {
        context.famsSettingsDataStore.edit { it[Keys.REDUCE_MOTION] = enabled }
    }

    override suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.famsSettingsDataStore.edit { it[Keys.NOTIFICATIONS] = enabled }
    }

    override suspend fun setAutoHideOverlayOnCapture(enabled: Boolean) {
        context.famsSettingsDataStore.edit { it[Keys.AUTO_HIDE_OVERLAY] = enabled }
    }

    override suspend fun toggleCategory(category: TaskCategory) {
        context.famsSettingsDataStore.edit { prefs ->
            val current = (prefs[Keys.CATEGORIES] ?: TaskCategory.selectableDefaults.map { it.name }.toSet())
                .toMutableSet()
            if (!current.add(category.name)) {
                current.remove(category.name)
            }
            prefs[Keys.CATEGORIES] = current
        }
    }

    override suspend fun updateSocialPage(profile: SocialPageProfile) {
        context.famsSettingsDataStore.edit { prefs ->
            prefs[Keys.SOCIAL_NAME] = profile.displayName.trim()
            prefs[Keys.SOCIAL_DESC] = profile.description.trim()
            prefs[Keys.SOCIAL_IMAGE] = profile.imageUrl.trim()
            prefs[Keys.SOCIAL_URL] = profile.url.trim()
        }
    }
}
