package com.cryptomg.famsbot.ui.browser

import androidx.lifecycle.ViewModel
import com.cryptomg.famsbot.core.config.AppConstants
import com.cryptomg.famsbot.core.logger.CentralErrorLogger
import com.cryptomg.famsbot.domain.engine.TaskScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class BrowserViewModel(
    private val taskScheduler: TaskScheduler,
    private val errorLogger: CentralErrorLogger
) : ViewModel() {

    private val _uiState = MutableStateFlow(BrowserUiState())
    val uiState: StateFlow<BrowserUiState> = _uiState.asStateFlow()

    fun onPageStarted(url: String) {
        _uiState.update {
            it.copy(
                currentUrl = url,
                isLoading = true,
                errorMessage = null
            )
        }
    }

    fun onPageFinished(url: String, canGoBack: Boolean, canGoForward: Boolean) {
        val onTargetDomain = url.startsWith("https://${AppConstants.FAMS_UP_ALLOWED_HOST}")
        taskScheduler.updateBrowserConnection(onTargetDomain)
        _uiState.update {
            it.copy(
                currentUrl = url,
                isLoading = false,
                progress = 100,
                canGoBack = canGoBack,
                canGoForward = canGoForward
            )
        }
    }

    fun onProgressChanged(progress: Int) {
        _uiState.update {
            it.copy(progress = progress, isLoading = progress in 1..99)
        }
    }

    fun onWebError(message: String, step: String) {
        errorLogger.log(
            module = "Browser",
            step = step,
            message = message,
            suggestedAction = "Vérifiez votre connexion Internet et réessayez."
        )
        _uiState.update { it.copy(isLoading = false, errorMessage = message) }
    }

    fun onRefresh() {
        _uiState.update { it.copy(errorMessage = null, reloadSignal = it.reloadSignal + 1) }
    }

    fun onDismissError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}
