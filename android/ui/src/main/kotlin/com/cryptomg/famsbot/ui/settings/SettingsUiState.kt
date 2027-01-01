package com.cryptomg.famsbot.ui.settings

import androidx.compose.runtime.Immutable
import com.cryptomg.famsbot.core.config.AppConstants
import com.cryptomg.famsbot.domain.model.AppSettings

@Immutable
data class SettingsUiState(
    val settings: AppSettings = AppSettings(),
    val versionName: String = AppConstants.VERSION_NAME,
    val savedFeedback: String? = null
)
