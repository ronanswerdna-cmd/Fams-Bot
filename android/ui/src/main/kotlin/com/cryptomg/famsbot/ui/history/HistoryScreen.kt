package com.cryptomg.famsbot.ui.history

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.unit.dp
import com.cryptomg.famsbot.domain.model.Task
import com.cryptomg.famsbot.domain.model.TaskStatus
import com.cryptomg.famsbot.ui.components.GlassButton
import com.cryptomg.famsbot.ui.components.GlassButtonStyle
import com.cryptomg.famsbot.ui.components.GlassSurface
import com.cryptomg.famsbot.ui.theme.FamsColors
import com.cryptomg.famsbot.ui.theme.FamsRadii
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(
    state: HistoryUiState,
    onSelectFilter: (TaskStatus?) -> Unit,
    onSelectTask: (Task?) -> Unit,
    onClearHistory: () -> Unit,
    onOpenMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.FRANCE)
    val filterOptions: List<TaskStatus?> = listOf(
        null,
        TaskStatus.DETECTED,
        TaskStatus.PENDING,
        TaskStatus.WAITING_USER,
        TaskStatus.COMPLETED,
        TaskStatus.FAILED
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(FamsColors.CharcoalCanvas),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Historique",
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
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filterOptions.forEach { option ->
                    val selected = state.selectedFilter == option
                    val label = option?.labelFr ?: "Toutes"
                    GlassButton(
                        text = label,
                        style = if (selected) GlassButtonStyle.PRIMARY_ORANGE else GlassButtonStyle.SECONDARY_GLASS,
                        onClick = { onSelectFilter(option) }
                    )
                }
            }
        }

        if (state.filteredTasks.isEmpty()) {
            item {
                GlassSurface(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Aucune mission enregistrée",
                            style = MaterialTheme.typography.titleMedium,
                            color = FamsColors.TextPrimary
                        )
                        Text(
                            text = "Base Room prête à recevoir vos vraies missions dès la connexion de TaskDetector (Étape 5).",
                            style = MaterialTheme.typography.bodyMedium,
                            color = FamsColors.TextSecondary
                        )
                    }
                }
            }
        } else {
            items(state.filteredTasks, key = { it.taskId }) { task ->
                GlassSurface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectTask(task) },
                    shape = RoundedCornerShape(FamsRadii.Card)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = task.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = FamsColors.TextPrimary
                        )
                        Text(
                            text = "${task.category.labelFr} · ${task.status.labelFr} · ${
                                dateFormat.format(Date(task.updatedAtMillis))
                            }",
                            style = MaterialTheme.typography.bodyMedium,
                            color = FamsColors.TextSecondary
                        )
                        task.errorMessage?.let { err ->
                            Text(
                                text = err,
                                style = MaterialTheme.typography.bodyMedium,
                                color = FamsColors.StateError
                            )
                        }
                    }
                }
            }

            item {
                GlassButton(
                    text = "Effacer l'historique",
                    style = GlassButtonStyle.DESTRUCTIVE_OUTLINE,
                    onClick = onClearHistory,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        state.selectedTask?.let { task ->
            item {
                GlassSurface(
                    modifier = Modifier.fillMaxWidth(),
                    accentBorder = true
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Détail de la mission",
                            style = MaterialTheme.typography.labelLarge,
                            color = FamsColors.OrangeGlow
                        )
                        Text(
                            text = task.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = FamsColors.TextPrimary
                        )
                        Text(
                            text = task.description.ifBlank { "Aucune description fournie." },
                            style = MaterialTheme.typography.bodyMedium,
                            color = FamsColors.TextSecondary
                        )
                        Text(
                            text = "Instructions : ${task.instructions.ifBlank { "Non renseignées" }}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = FamsColors.TextSecondary
                        )
                        Text(
                            text = "Preuves requises : ${task.proofRequirements.ifBlank { "Non renseignées" }}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = FamsColors.TextSecondary
                        )
                        task.taskLink?.let { link ->
                            Text(
                                text = "Lien : $link",
                                style = MaterialTheme.typography.labelSmall,
                                color = FamsColors.OrangeGlow
                            )
                        }
                        GlassButton(
                            text = "Fermer le détail",
                            style = GlassButtonStyle.SECONDARY_GLASS,
                            onClick = { onSelectTask(null) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
