package com.cryptomg.famsbot.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.SettingsInputComponent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.cryptomg.famsbot.ui.theme.FamsColors
import com.cryptomg.famsbot.ui.theme.FamsRadii

private data class MenuEntry(
    val destination: FamsDestination,
    val icon: ImageVector
)

private val AllMenuEntries = listOf(
    MenuEntry(FamsDestination.HOME, Icons.Outlined.Home),
    MenuEntry(FamsDestination.BROWSER, Icons.Outlined.Language),
    MenuEntry(FamsDestination.AUTOMATION, Icons.Outlined.SettingsInputComponent),
    MenuEntry(FamsDestination.HISTORY, Icons.Outlined.History),
    MenuEntry(FamsDestination.GUIDE, Icons.Outlined.Book),
    MenuEntry(FamsDestination.SETTINGS, Icons.Outlined.Settings),
    MenuEntry(FamsDestination.ABOUT, Icons.Outlined.Info)
)

/**
 * Menu principal vitré donnant accès aux 7 pages de FAMS BOT.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainMenuSheet(
    current: FamsDestination,
    onSelect: (FamsDestination) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = FamsColors.CharcoalElevated,
        contentColor = FamsColors.TextPrimary,
        shape = RoundedCornerShape(topStart = FamsRadii.Sheet, topEnd = FamsRadii.Sheet)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Menu principal",
                style = MaterialTheme.typography.headlineSmall,
                color = FamsColors.TextPrimary,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            AllMenuEntries.forEach { entry ->
                val selected = entry.destination == current
                val tint = if (selected) FamsColors.OrangeGlow else FamsColors.TextPrimary
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(FamsRadii.Control))
                        .clickable { onSelect(entry.destination) }
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Icon(
                        imageVector = entry.icon,
                        contentDescription = null,
                        tint = tint,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = entry.destination.labelFr,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (selected) FamsColors.OrangeGlow else Color(0xFFE5E7EB)
                    )
                }
            }
            Text(
                text = "FAMS BOT · Designed & Developed by CRYPTO MG",
                style = MaterialTheme.typography.bodyMedium,
                color = FamsColors.TextMuted,
                modifier = Modifier.padding(top = 12.dp, bottom = 24.dp, start = 12.dp)
            )
        }
    }
}
