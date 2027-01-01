package com.cryptomg.famsbot.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cryptomg.famsbot.domain.model.SocialPageProfile
import com.cryptomg.famsbot.domain.model.TaskCategory
import com.cryptomg.famsbot.ui.components.GlassButton
import com.cryptomg.famsbot.ui.components.GlassButtonStyle
import com.cryptomg.famsbot.ui.components.GlassSurface
import com.cryptomg.famsbot.ui.theme.FamsColors

@Composable
fun SettingsScreen(
    state: SettingsUiState,
    onToggleRichGlass: () -> Unit,
    onToggleReduceMotion: () -> Unit,
    onToggleNotifications: () -> Unit,
    onToggleAutoHideOverlay: () -> Unit,
    onToggleCategory: (TaskCategory) -> Unit,
    onSaveSocialPage: (SocialPageProfile) -> Unit,
    onOpenMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf(state.settings.socialPage.displayName) }
    var description by remember { mutableStateOf(state.settings.socialPage.description) }
    var imageUrl by remember { mutableStateOf(state.settings.socialPage.imageUrl) }
    var url by remember { mutableStateOf(state.settings.socialPage.url) }

    LaunchedEffect(state.settings.socialPage) {
        name = state.settings.socialPage.displayName
        description = state.settings.socialPage.description
        imageUrl = state.settings.socialPage.imageUrl
        url = state.settings.socialPage.url
    }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = FamsColors.OrangeGlow,
        unfocusedBorderColor = FamsColors.GlassBorder,
        focusedTextColor = FamsColors.TextPrimary,
        unfocusedTextColor = FamsColors.TextPrimary,
        focusedLabelColor = FamsColors.OrangeGlow,
        unfocusedLabelColor = FamsColors.TextSecondary,
        cursorColor = FamsColors.OrangeGlow
    )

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
                    text = "Paramètres",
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
            GlassSurface(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Apparence, confort et notifications",
                        style = MaterialTheme.typography.titleMedium,
                        color = FamsColors.TextPrimary
                    )
                    SettingSwitchRow(
                        title = "Flou Glassmorphism avancé",
                        subtitle = "Android 12+ uniquement. Désactivez pour un mode léger.",
                        checked = state.settings.enableRichGlass,
                        onToggle = onToggleRichGlass
                    )
                    SettingSwitchRow(
                        title = "Réduire les animations",
                        subtitle = "Économise la batterie et améliore le confort visuel.",
                        checked = state.settings.reduceMotion,
                        onToggle = onToggleReduceMotion
                    )
                    SettingSwitchRow(
                        title = "Notifications",
                        subtitle = "Alertes discrètes en cas d'action utilisateur requise.",
                        checked = state.settings.notificationsEnabled,
                        onToggle = onToggleNotifications
                    )
                    SettingSwitchRow(
                        title = "Masquer les contrôles en capture",
                        subtitle = "Appliqué lors des captures de preuves (Étape 7).",
                        checked = state.settings.autoHideOverlayOnCapture,
                        onToggle = onToggleAutoHideOverlay
                    )
                }
            }
        }

        item {
            GlassSurface(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Catégories surveillées",
                        style = MaterialTheme.typography.titleMedium,
                        color = FamsColors.TextPrimary
                    )
                    listOf(
                        TaskCategory.YOUTUBE,
                        TaskCategory.TIKTOK,
                        TaskCategory.INSTAGRAM,
                        TaskCategory.FACEBOOK,
                        TaskCategory.OTHER
                    ).forEach { category ->
                        SettingSwitchRow(
                            title = category.labelFr,
                            subtitle = "Inclure cette catégorie dans TaskFilter.",
                            checked = category in state.settings.selectedCategories,
                            onToggle = { onToggleCategory(category) }
                        )
                    }
                }
            }
        }

        item {
            GlassSurface(modifier = Modifier.fillMaxWidth(), accentBorder = true) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Page sociale officielle du créateur",
                        style = MaterialTheme.typography.titleMedium,
                        color = FamsColors.TextPrimary
                    )
                    Text(
                        text = "Ces champs sont modifiables à tout moment et affichés sur l'écran d'accueil.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FamsColors.TextSecondary
                    )
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Nom de la page") },
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Description / bienvenue") },
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = imageUrl,
                        onValueChange = { imageUrl = it },
                        label = { Text("URL photo de profil (optionnel)") },
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = url,
                        onValueChange = { url = it },
                        label = { Text("Lien officiel (https://)") },
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth()
                    )
                    GlassButton(
                        text = "Enregistrer",
                        style = GlassButtonStyle.PRIMARY_ORANGE,
                        onClick = {
                            onSaveSocialPage(
                                SocialPageProfile(
                                    displayName = name,
                                    description = description,
                                    imageUrl = imageUrl,
                                    url = url
                                )
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    state.savedFeedback?.let { msg ->
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.bodyMedium,
                            color = FamsColors.StateSuccess
                        )
                    }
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
                        text = "Mises à jour de l'application",
                        style = MaterialTheme.typography.titleMedium,
                        color = FamsColors.TextPrimary
                    )
                    Text(
                        text = "Version installée : ${state.versionName}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FamsColors.TextSecondary
                    )
                    Text(
                        text = "Canaux Google Play In-App Updates et APK direct vérifié (SHA-256 + certificat) prévus à l'Étape 8.",
                        style = MaterialTheme.typography.labelSmall,
                        color = FamsColors.TextMuted
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 52.dp)
            .clickable { onToggle() }
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = FamsColors.TextPrimary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = FamsColors.TextSecondary
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = { onToggle() },
            colors = SwitchDefaults.colors(
                checkedThumbColor = FamsColors.OnOrange,
                checkedTrackColor = FamsColors.OrangePrimary,
                uncheckedThumbColor = FamsColors.TextSecondary,
                uncheckedTrackColor = FamsColors.CharcoalPressed
            )
        )
    }
}
