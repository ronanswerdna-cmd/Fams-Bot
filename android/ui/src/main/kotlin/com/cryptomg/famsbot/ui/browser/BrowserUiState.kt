package com.cryptomg.famsbot.ui.browser

import androidx.compose.runtime.Immutable
import com.cryptomg.famsbot.core.config.AppConstants

@Immutable
data class BrowserUiState(
    val currentUrl: String = AppConstants.FAMS_UP_TASKS_URL,
    val isLoading: Boolean = false,
    val progress: Int = 0,
    val canGoBack: Boolean = false,
    val canGoForward: Boolean = false,
    val errorMessage: String? = null,
    val reloadSignal: Int = 0
)
