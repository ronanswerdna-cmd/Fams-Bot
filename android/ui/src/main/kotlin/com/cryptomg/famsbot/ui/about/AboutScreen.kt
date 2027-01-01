package com.cryptomg.famsbot.ui.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.cryptomg.famsbot.core.config.AppConstants
import com.cryptomg.famsbot.ui.R
import com.cryptomg.famsbot.ui.components.GlassSurface
import com.cryptomg.famsbot.ui.theme.FamsColors
import com.cryptomg.famsbot.ui.theme.FamsRadii

@Composable
fun AboutScreen(
    onOpenMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(FamsColors.CharcoalCanvas),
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
                    text = "À propos",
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
            GlassSurface(modifier = Modifier.fillMaxWidth(), accentBorder = true) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.fams_bot_launcher_icon),
                        contentDescription = "Icône officielle FAMS BOT",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(92.dp)
                            .clip(RoundedCornerShape(FamsRadii.Card))
                    )
                    Text(
                        text = AppConstants.APP_NAME,
                        style = MaterialTheme.typography.displaySmall,
                        color = FamsColors.TextPrimary
                    )
                    Text(
                        text = "Version ${AppConstants.VERSION_NAME} · minSdk 26",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FamsColors.TextSecondary
                    )
                    Text(
                        text = AppConstants.SIGNATURE,
                        style = MaterialTheme.typography.labelLarge,
                        color = FamsColors.OrangeGlow
                    )
                }
            }
        }

        item {
            GlassSurface(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Architecture technique",
                        style = MaterialTheme.typography.titleMedium,
                        color = FamsColors.TextPrimary
                    )
                    Text("· Kotlin & Jetpack Compose (Material 3)", style = MaterialTheme.typography.bodyMedium, color = FamsColors.TextSecondary)
                    Text("· Clean Architecture + MVVM + StateFlow", style = MaterialTheme.typography.bodyMedium, color = FamsColors.TextSecondary)
                    Text("· Room, DataStore Preferences, WorkManager", style = MaterialTheme.typography.bodyMedium, color = FamsColors.TextSecondary)
                    Text("· WebView Android sécurisé & AppContainer manuel", style = MaterialTheme.typography.bodyMedium, color = FamsColors.TextSecondary)
                    Text("· Logo original bleu/violet conservé dans res/drawable/", style = MaterialTheme.typography.bodyMedium, color = FamsColors.TextSecondary)
                }
            }
        }

        item {
            GlassSurface(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Sécurité et conformité",
                        style = MaterialTheme.typography.titleMedium,
                        color = FamsColors.TextPrimary
                    )
                    Text(
                        text = "Google Play Protect reste activé. Les connexions non chiffrées sont bloquées et aucune interaction sociale artificielle rémunérée n'est automatisée.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FamsColors.TextSecondary
                    )
                }
            }
        }
    }
}
