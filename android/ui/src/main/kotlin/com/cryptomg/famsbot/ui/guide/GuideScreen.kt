package com.cryptomg.famsbot.ui.guide

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cryptomg.famsbot.ui.components.GlassSurface
import com.cryptomg.famsbot.ui.theme.FamsColors

private data class GuideItem(
    val id: String,
    val title: String,
    val body: String
)

private val OfficialGuideItems = listOf(
    GuideItem(
        id = "connect",
        title = "1. Comment connecter Fams Up",
        body = "Ouvrez l'onglet Navigateur depuis le menu principal et connectez-vous manuellement sur https://famsuptasks.com/dashboard/tasks. La session reste strictement stockée sur votre téléphone."
    ),
    GuideItem(
        id = "categories",
        title = "2. Comment sélectionner les catégories",
        body = "Dans Automatisation ou Paramètres, activez uniquement les plateformes souhaitées (YouTube, TikTok, Instagram, Facebook, Autres). Les choix sont enregistrés localement via DataStore."
    ),
    GuideItem(
        id = "detection",
        title = "3. Comment fonctionne la détection",
        body = "Le module TaskDetector (Étape 5) analysera la liste visible des missions et identifiera See All, Start Task, les titres, liens et instructions sans inventer de données manquantes."
    ),
    GuideItem(
        id = "instructions",
        title = "4. Comment les instructions sont analysées",
        body = "InstructionReader classera chaque opération entre tâche administrative automatisable, action nécessitant votre intervention, ou opération non prise en charge."
    ),
    GuideItem(
        id = "screenshots",
        title = "5. Comment fonctionnent les captures",
        body = "ScreenshotManager (Étape 7) masquera temporairement les contrôles FAMS BOT avant de capturer l'écran, vérifiera l'intégrité PNG/JPEG puis restaurera l'interface."
    ),
    GuideItem(
        id = "history",
        title = "6. Comment consulter l'historique",
        body = "La page Historique lit la base Room locale pour afficher les missions détectées, terminées, en attente, interrompues ou échouées avec leur date et message technique."
    ),
    GuideItem(
        id = "stop",
        title = "7. Comment arrêter le moteur",
        body = "Utilisez Pause pour suspendre temporairement la session ou Stop Bot pour revenir proprement à l'état IDLE. Aucune tâche n'est marquée terminée sans confirmation réelle."
    ),
    GuideItem(
        id = "errors",
        title = "8. Comment résoudre les erreurs",
        body = "Si la session expire, si le site change de structure ou si un fichier est absent, un message explicite indique le module concerné et l'action recommandée."
    )
)

@Composable
fun GuideScreen(
    onOpenMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expandedId by remember { mutableStateOf("connect") }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(FamsColors.CharcoalCanvas),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Guide d'utilisation",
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
            Text(
                text = "Documentation hors-ligne intégrée pour prendre en main FAMS BOT en toute autonomie.",
                style = MaterialTheme.typography.bodyMedium,
                color = FamsColors.TextSecondary
            )
        }

        items(OfficialGuideItems, key = { it.id }) { item ->
            val expanded = expandedId == item.id
            GlassSurface(
                modifier = Modifier.fillMaxWidth(),
                accentBorder = expanded
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 54.dp)
                            .clickable { expandedId = if (expanded) "" else item.id }
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = FamsColors.TextPrimary,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = if (expanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                            contentDescription = if (expanded) "Réduire" else "Développer",
                            tint = if (expanded) FamsColors.OrangeGlow else FamsColors.TextSecondary
                        )
                    }
                    AnimatedVisibility(visible = expanded) {
                        Text(
                            text = item.body,
                            style = MaterialTheme.typography.bodyMedium,
                            color = FamsColors.TextSecondary,
                            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                        )
                    }
                }
            }
        }
    }
}
