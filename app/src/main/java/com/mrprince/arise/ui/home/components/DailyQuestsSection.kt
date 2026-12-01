package com.mrprince.arise.ui.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mrprince.arise.ui.home.DailyQuest
import com.mrprince.arise.ui.theme.AriseCardDark
import com.mrprince.arise.ui.theme.AriseTextSecondary

/**
 * Daily quests section showing header summary and interactive quest items.
 */
@Composable
fun DailyQuestsSection(
    quests: List<DailyQuest>,
    completedCount: Int,
    onToggleQuest: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "DAILY QUESTS",
                style = MaterialTheme.typography.labelSmall,
                color = AriseTextSecondary
            )
            Text(
                text = "$completedCount / ${quests.size} completed",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontFeatureSettings = "tnum"
                ),
                color = AriseCardDark
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            quests.forEach { quest ->
                DailyQuestItem(
                    quest = quest,
                    onToggle = { onToggleQuest(quest.id) }
                )
            }
        }
    }
}
