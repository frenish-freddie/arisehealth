package com.mrprince.arise.ui.home.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.mrprince.arise.ui.home.DailyQuest
import com.mrprince.arise.ui.theme.AriseAccentLime
import com.mrprince.arise.ui.theme.AriseBackground
import com.mrprince.arise.ui.theme.AriseBorderSubtle
import com.mrprince.arise.ui.theme.AriseCardDark
import com.mrprince.arise.ui.theme.AriseLimeTint
import com.mrprince.arise.ui.theme.AriseTextSecondary
import com.mrprince.arise.ui.theme.AriseWhite

/**
 * Minimalist card for a single daily quest with completion status and XP reward badge.
 */
@Composable
fun DailyQuestItem(
    quest: DailyQuest,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val indicatorColor by animateColorAsState(
        targetValue = if (quest.isCompleted) AriseAccentLime else AriseWhite,
        animationSpec = tween(durationMillis = 240),
        label = "quest_indicator"
    )
    val rewardContainerColor by animateColorAsState(
        targetValue = if (quest.isCompleted) AriseLimeTint else AriseBackground,
        animationSpec = tween(durationMillis = 240),
        label = "quest_reward_bg"
    )

    Surface(
        onClick = onToggle,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = AriseWhite,
        shadowElevation = 1.dp,
        border = BorderStroke(0.5.dp, AriseBorderSubtle)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(indicatorColor)
                        .border(
                            width = 1.25.dp,
                            color = if (quest.isCompleted) AriseAccentLime else AriseTextSecondary,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (quest.isCompleted) {
                        Icon(
                            imageVector = AriseIcons.Check,
                            contentDescription = "Completed",
                            tint = AriseCardDark,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = quest.title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            textDecoration = if (quest.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                        ),
                        color = if (quest.isCompleted) AriseTextSecondary else AriseCardDark
                    )
                    Text(
                        text = if (quest.isCompleted) "Completed" else quest.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = AriseTextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Surface(
                shape = CircleShape,
                color = rewardContainerColor
            ) {
                Text(
                    text = "+${quest.xpReward} XP",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.SemiBold,
                        fontFeatureSettings = "tnum"
                    ),
                    color = AriseCardDark,
                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                )
            }
        }
    }
}
