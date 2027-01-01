package com.cryptomg.famsbot.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Stop
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.cryptomg.famsbot.ui.R
import com.cryptomg.famsbot.ui.components.BotStatusIndicator
import com.cryptomg.famsbot.ui.components.GlassButton
import com.cryptomg.famsbot.ui.components.GlassButtonStyle
import com.cryptomg.famsbot.ui.components.GlassSurface
import com.cryptomg.famsbot.ui.theme.FamsColors
import com.cryptomg.famsbot.ui.theme.FamsRadii
import com.cryptomg.famsbot.ui.theme.TabularNumericStyle

/**
 * Écran d'accueil principal affiché obligatoirement au lancement.
 * N'ouvre jamais automatiquement le WebView Fams Up.
 */
@Composable
fun HomeScreen(
    state: HomeUiState,
    onStartBot: () -> Unit,
    onPauseBot: () -> Unit,
    onStopBot: () -> Unit,
    onOpenMenu: () -> Unit,
    onOpenSocialPage: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        FamsColors.OrangePrimary.copy(alpha = 0.16f),
                        FamsColors.CharcoalCanvas
                    ),
                    radius = 900f
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 104.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = state.appName,
                        style = MaterialTheme.typography.headlineSmall,
                        color = FamsColors.TextPrimary
                    )
                    IconButton(onClick = onOpenMenu) {
                        Icon(
                            imageVector = Icons.Outlined.Menu,
                            contentDescription = "Menu principal",
                            tint = FamsColors.TextPrimary
                        )
                    }
                }
            }

            item {
                GlassSurface(
                    modifier = Modifier.fillMaxWidth(),
                    accentBorder = true
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.fams_bot_logo_orange),
                            contentDescription = "Logo officiel FAMS BOT",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(112.dp)
                                .clip(RoundedCornerShape(FamsRadii.Card))
                        )
                        Text(
                            text = state.appName,
                            style = MaterialTheme.typography.displaySmall,
                            color = FamsColors.TextPrimary
                        )
                        Text(
                            text = "Version ${state.versionName} · ${state.signature}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = FamsColors.TextSecondary
                        )
                        BotStatusIndicator(state = state.snapshot.state)
                        Text(
                            text = state.feedbackBanner ?: state.snapshot.statusMessage,
                            style = MaterialTheme.typography.bodyMedium,
                            color = FamsColors.TextSecondary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        GlassButton(
                            text = "Start Bot",
                            icon = Icons.Outlined.PlayArrow,
                            onClick = onStartBot,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            GlassButton(
                                text = "Pause",
                                icon = Icons.Outlined.Pause,
                                style = GlassButtonStyle.SECONDARY_GLASS,
                                onClick = onPauseBot,
                                modifier = Modifier.weight(1f)
                            )
                            GlassButton(
                                text = "Stop Bot",
                                icon = Icons.Outlined.Stop,
                                style = GlassButtonStyle.DESTRUCTIVE_OUTLINE,
                                onClick = onStopBot,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Suivi réel des missions",
                        style = MaterialTheme.typography.titleMedium,
                        color = FamsColors.TextPrimary
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MetricGlassTile(
                            label = "Détectées",
                            value = state.snapshot.detectedCount,
                            modifier = Modifier.weight(1f)
                        )
                        MetricGlassTile(
                            label = "Terminées",
                            value = state.snapshot.completedCount,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MetricGlassTile(
                            label = "En attente",
                            value = state.snapshot.pendingCount,
                            modifier = Modifier.weight(1f)
                        )
                        MetricGlassTile(
                            label = "Intervention",
                            value = state.snapshot.userActionRequiredCount,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            item {
                GlassSurface(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = state.socialPage.displayName,
                            style = MaterialTheme.typography.titleMedium,
                            color = FamsColors.TextPrimary
                        )
                        Text(
                            text = state.socialPage.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = FamsColors.TextSecondary
                        )
                        GlassButton(
                            text = if (state.socialPage.isConfigured) "S'abonner" else "Configurer dans Paramètres",
                            icon = Icons.Outlined.OpenInNew,
                            style = GlassButtonStyle.SECONDARY_GLASS,
                            onClick = onOpenSocialPage,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MetricGlassTile(
    label: String,
    value: Int,
    modifier: Modifier = Modifier
) {
    GlassSurface(modifier = modifier, shape = RoundedCornerShape(18.dp)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = value.toString(),
                style = TabularNumericStyle,
                color = FamsColors.TextPrimary
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = FamsColors.TextSecondary
            )
        }
    }
}
