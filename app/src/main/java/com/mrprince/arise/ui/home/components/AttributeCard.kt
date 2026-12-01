package com.mrprince.arise.ui.home.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrprince.arise.ui.home.AttributeType
import com.mrprince.arise.ui.home.PlayerAttribute
import com.mrprince.arise.ui.theme.AriseBackground
import com.mrprince.arise.ui.theme.AriseBorderSubtle
import com.mrprince.arise.ui.theme.AriseCardDark
import com.mrprince.arise.ui.theme.AriseLimeTint
import com.mrprince.arise.ui.theme.AriseSurfaceMuted
import com.mrprince.arise.ui.theme.AriseTextSecondary
import com.mrprince.arise.ui.theme.AriseWhite

/**
 * Minimalist white card representing a single core player attribute.
 */
@Composable
fun AttributeCard(
    attribute: PlayerAttribute,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = AriseWhite,
        shadowElevation = 1.dp,
        border = BorderStroke(0.5.dp, AriseBorderSubtle)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(AriseBackground),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = attribute.type.icon(),
                        contentDescription = attribute.type.displayName,
                        tint = AriseCardDark,
                        modifier = Modifier.size(18.dp)
                    )
                }

                if (attribute.dailyDelta > 0) {
                    Surface(
                        shape = CircleShape,
                        color = AriseLimeTint
                    ) {
                        Text(
                            text = "+${attribute.dailyDelta}",
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontSize = 11.sp,
                                fontFeatureSettings = "tnum"
                            ),
                            color = AriseCardDark,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = attribute.value.toString(),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontFeatureSettings = "tnum"
                ),
                color = AriseCardDark
            )

            Spacer(modifier = Modifier.height(2.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = attribute.type.code,
                    style = MaterialTheme.typography.labelLarge,
                    color = AriseCardDark
                )
                Text(
                    text = attribute.type.displayName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = AriseTextSecondary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .clip(CircleShape)
                    .background(AriseSurfaceMuted)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(attribute.progress.coerceIn(0f, 1f))
                        .fillMaxHeight()
                        .clip(CircleShape)
                        .background(AriseCardDark)
                )
            }
        }
    }
}

private fun AttributeType.icon(): ImageVector = when (this) {
    AttributeType.STR -> AriseIcons.Strength
    AttributeType.AGI -> AriseIcons.Agility
    AttributeType.VIT -> AriseIcons.Vitality
    AttributeType.END -> AriseIcons.Endurance
}
