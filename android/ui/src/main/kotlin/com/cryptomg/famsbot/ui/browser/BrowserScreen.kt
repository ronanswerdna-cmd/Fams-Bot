package com.cryptomg.famsbot.ui.browser

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.net.http.SslError
import android.webkit.CookieManager
import android.webkit.SslErrorHandler
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.cryptomg.famsbot.core.config.AppConstants
import com.cryptomg.famsbot.ui.components.GlassSurface
import com.cryptomg.famsbot.ui.theme.FamsColors
import com.cryptomg.famsbot.ui.theme.FamsRadii

/**
 * Navigateur Android WebView intégré et durci pour Fams Up.
 * - N'est instancié que lorsque l'utilisateur ouvre explicitement cet onglet.
 * - Ne contourne jamais les erreurs TLS / SSL.
 * - L'analyse DOM automatique (TaskDetector) sera branchée à l'Étape 5.
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun BrowserScreen(
    state: BrowserUiState,
    onPageStarted: (String) -> Unit,
    onPageFinished: (String, Boolean, Boolean) -> Unit,
    onProgressChanged: (Int) -> Unit,
    onWebError: (String, String) -> Unit,
    onRefresh: () -> Unit,
    onOpenMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val webView = remember(context) {
        WebView(context).apply {
            settings.apply {
                javaScriptEnabled = true // Requis par l'application web Fams Up
                domStorageEnabled = true
                databaseEnabled = false
                allowFileAccess = false
                allowContentAccess = false
                mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                setSupportMultipleWindows(false)
                builtInZoomControls = false
                displayZoomControls = false
                useWideViewPort = true
                loadWithOverviewMode = true
            }
            CookieManager.getInstance().setAcceptCookie(true)
            webChromeClient = object : WebChromeClient() {
                override fun onProgressChanged(view: WebView?, newProgress: Int) {
                    onProgressChanged(newProgress)
                }
            }
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView?,
                    request: WebResourceRequest?
                ): Boolean {
                    val uri = request?.url ?: return true
                    // Bloque tout schéma non-HTTPS dans la WebView principale
                    if (uri.scheme != "https") {
                        onWebError(
                            "Navigation bloquée : seule une connexion HTTPS sécurisée est autorisée.",
                            "shouldOverrideUrlLoading"
                        )
                        return true
                    }
                    return false
                }

                override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                    if (url != null) onPageStarted(url)
                }

                override fun onPageFinished(view: WebView?, url: String?) {
                    if (url != null) {
                        onPageFinished(url, view?.canGoBack() == true, view?.canGoForward() == true)
                    }
                }

                override fun onReceivedError(
                    view: WebView?,
                    request: WebResourceRequest?,
                    error: WebResourceError?
                ) {
                    if (request?.isForMainFrame == true) {
                        onWebError(
                            error?.description?.toString() ?: "Impossible de charger la page Fams Up.",
                            "onReceivedError"
                        )
                    }
                }

                override fun onReceivedSslError(
                    view: WebView?,
                    handler: SslErrorHandler?,
                    error: SslError?
                ) {
                    // Sécurité stricte : ne jamais appeler handler.proceed()
                    handler?.cancel()
                    onWebError(
                        "Certificat de sécurité invalide. Connexion interrompue pour protéger votre compte.",
                        "onReceivedSslError"
                    )
                }
            }
            loadUrl(AppConstants.FAMS_UP_TASKS_URL)
        }
    }

    LaunchedEffect(state.reloadSignal) {
        if (state.reloadSignal > 0) webView.reload()
    }

    DisposableEffect(Unit) {
        onDispose {
            webView.stopLoading()
            webView.destroy()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(FamsColors.CharcoalCanvas)
            .padding(bottom = 86.dp)
    ) {
        GlassSurface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            shape = RoundedCornerShape(FamsRadii.Control)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { if (webView.canGoBack()) webView.goBack() },
                    enabled = state.canGoBack
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Page précédente",
                        tint = if (state.canGoBack) FamsColors.TextPrimary else FamsColors.TextMuted
                    )
                }
                IconButton(
                    onClick = { if (webView.canGoForward()) webView.goForward() },
                    enabled = state.canGoForward
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                        contentDescription = "Page suivante",
                        tint = if (state.canGoForward) FamsColors.TextPrimary else FamsColors.TextMuted
                    )
                }
                Text(
                    text = state.currentUrl.removePrefix("https://"),
                    style = MaterialTheme.typography.bodyMedium,
                    color = FamsColors.TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onRefresh) {
                    Icon(
                        imageVector = Icons.Outlined.Refresh,
                        contentDescription = "Actualiser",
                        tint = FamsColors.OrangeGlow
                    )
                }
                IconButton(onClick = onOpenMenu) {
                    Icon(
                        imageVector = Icons.Outlined.Menu,
                        contentDescription = "Menu principal",
                        tint = FamsColors.TextPrimary
                    )
                }
            }
        }

        if (state.isLoading) {
            LinearProgressIndicator(
                progress = { (state.progress / 100f).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth(),
                color = FamsColors.OrangePrimary,
                trackColor = FamsColors.CharcoalElevated
            )
        }

        if (state.errorMessage != null) {
            GlassSurface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                shape = RoundedCornerShape(FamsRadii.Control),
                accentBorder = true
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Erreur de navigation",
                        style = MaterialTheme.typography.labelLarge,
                        color = FamsColors.StateError
                    )
                    Text(
                        text = state.errorMessage,
                        style = MaterialTheme.typography.bodyMedium,
                        color = FamsColors.TextPrimary
                    )
                }
            }
        }

        Text(
            text = "WebView sécurisé actif · Détection DOM automatique prévue à l'Étape 5",
            style = MaterialTheme.typography.labelSmall,
            color = FamsColors.TextMuted,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
        )

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            AndroidView(
                factory = { webView },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
