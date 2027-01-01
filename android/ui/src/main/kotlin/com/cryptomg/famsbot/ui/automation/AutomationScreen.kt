package com.cryptomg.famsbot.ui.automation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Menu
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
import androidx.compose.ui.unit.dp
import com.cryptomg.famsbot.domain.model.TaskCategory
import com.cryptomg.famsbot.domain.state.SchedulerState
import com.cryptomg.famsbot.ui.components.BotStatusIndicator
import com.cryptomg.famsbot.ui.components.GlassButton
import com.cryptomg.famsbot.ui.components.GlassButtonStyle
import com.cryptomg.famsbot.ui.components.GlassSurface
import com.cryptomg.famsbot.ui.theme.FamsColors
import com.cryptomg.famsbot.ui.theme.FamsRadii

@Composable
fun AutomationScreen(
    state: AutomationUiState,
    onToggleCategory: (TaskCategory) -> Unit,
    onStartBot: () -> Unit,
    onPauseBot: () -> Unit,
    onStopBot: () -> Unit,
    onOpenMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    val categories = listOf(
        TaskCategory.YOUTUBE,
        TaskCategory.TIKTOK,
        TaskCategory.INSTAGRAM,
        TaskCategory.FACEBOOK,
        TaskCategory.OTHER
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
                    text = "Automatisation",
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
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BotStatusIndicator(state = state.snapshot.state)
                    Text(
                        text = state.snapshot.statusMessage,
                        style = MaterialTheme.typography.bodyMedium,
                        color = FamsColors.TextSecondary
                    )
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
                    Text(
                        text = "Modules TaskDetector / AutomationEngine en attente des Étapes 5–6. Aucune interaction sociale artificielle n'est automatisée.",
                        style = MaterialTheme.typography.labelSmall,
                        color = FamsColors.TextMuted
                    )
                }
            }
        }

        item {
            GlassSurface(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Catégories surveillées (persistantes)",
                        style = MaterialTheme.typography.titleMedium,
                        color = FamsColors.TextPrimary
                    )
                    Text(
                        text = "Ces préférences sont sauvegardées via DataStore et seront lues par TaskFilter.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FamsColors.TextSecondary
                    )
                    categories.chunked(2).forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowItems.forEach { category ->
                                val selected = category in state.selectedCategories
                                val shape = RoundedCornerShape(FamsRadii.Control)
                                Row(
                                    modifier = Modifier
                                        .weight(1f)
                                        .defaultMinSize(minHeight = 46.dp)
                                        .clip(shape)
                                        .background(
                                            if (selected) FamsColors.OrangeTint else FamsColors.CharcoalElevated
                                        )
                                        .border(
                                            BorderStroke(
                                                1.dp,
                                                if (selected) FamsColors.OrangeGlow else FamsColors.GlassBorder
                                            ),
                                            shape
                                        )
                                        .clickable { onToggleCategory(category) }
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = category.labelFr,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (selected) FamsColors.White else FamsColors.TextSecondary
                                    )
                                    Text(
                                        text = if (selected) "Actif" else "Off",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (selected) FamsColors.OrangeGlow else FamsColors.TextMuted
                                    )
                                }
                            }
                            if (rowItems.size == 1) {
                                androidx.compose.foundation.layout.Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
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
                        text = "États du moteur (11 états)",
                        style = MaterialTheme.typography.titleMedium,
                        color = FamsColors.TextPrimary
                    )
                    SchedulerState.entries.forEach { entry ->
                        val active = entry == state.snapshot.state
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = entry.name,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (active) FamsColors.OrangeGlow else FamsColors.TextSecondary
                            )
                            Text(
                                text = entry.labelFr,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (active) FamsColors.White else FamsColors.TextMuted
                            )
                        }
                    }
                }
            }
        }
    }
}
