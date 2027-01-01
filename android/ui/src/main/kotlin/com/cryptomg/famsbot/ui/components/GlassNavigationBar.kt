package com.cryptomg.famsbot.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.SettingsInputComponent
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.cryptomg.famsbot.ui.theme.FamsColors
import com.cryptomg.famsbot.ui.theme.FamsRadii

enum class FamsDestination(
    val route: String,
    val labelFr: String,
    val icon: ImageVector? = null
) {
    HOME("home", "Accueil", Icons.Outlined.Home),
    BROWSER("browser", "Navigateur", Icons.Outlined.Language),
    AUTOMATION("automation", "Automate", Icons.Outlined.SettingsInputComponent),
    HISTORY("history", "Historique", Icons.Outlined.History),
    GUIDE("guide", "Guide"),
    SETTINGS("settings", "Paramètres"),
    ABOUT("about", "À propos")
}

private val PrimaryTabs = listOf(
    FamsDestination.HOME,
    FamsDestination.BROWSER,
    FamsDestination.AUTOMATION,
    FamsDestination.HISTORY
)

/**
 * Barre de navigation vitrée en zone pouce (4 destinations principales).
 * Les 3 pages secondaires (Guide, Paramètres, À propos) sont accessibles via le menu principal.
 */
@Composable
fun GlassNavigationBar(
    current: FamsDestination,
    onNavigate: (FamsDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    GlassSurface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        shape = RoundedCornerShape(FamsRadii.Card),
        elevation = 10.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            PrimaryTabs.forEach { tab ->
                val selected = tab == current
                val tint = if (selected) FamsColors.OrangeGlow else FamsColors.TextSecondary
                val interaction = remember { MutableInteractionSource() }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .clickable(
                            role = Role.Tab,
                            interactionSource = interaction,
                            indication = null,
                            onClick = { onNavigate(tab) }
                        )
                        .padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    tab.icon?.let {
                        Icon(
                            imageVector = it,
                            contentDescription = tab.labelFr,
                            tint = tint,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Text(
                        text = tab.labelFr,
                        style = MaterialTheme.typography.labelSmall,
                        color = tint,
                        maxLines = 1
                    )
                }
            }
        }
    }
}
