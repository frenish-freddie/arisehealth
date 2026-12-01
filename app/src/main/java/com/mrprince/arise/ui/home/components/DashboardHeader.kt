package com.mrprince.arise.ui.home.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrprince.arise.ui.theme.AriseAccentLime
import com.mrprince.arise.ui.theme.AriseBorderSubtle
import com.mrprince.arise.ui.theme.AriseCardDark
import com.mrprince.arise.ui.theme.AriseTextSecondary
import com.mrprince.arise.ui.theme.AriseWhite

/**
 * Top dashboard header displaying ARISE branding, welcome greeting, player name, and profile trigger.
 */
@Composable
fun DashboardHeader(
    playerName: String,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(AriseAccentLime)
                )
                Text(
                    text = "ARISE",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.4.sp
                    ),
                    color = AriseCardDark
                )
            }

            Surface(
                onClick = onProfileClick,
                shape = CircleShape,
                color = AriseWhite,
                shadowElevation = 1.dp,
                border = BorderStroke(0.5.dp, AriseBorderSubtle),
                modifier = Modifier
                    .size(44.dp)
                    .semantics { contentDescription = "Player profile" }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = AriseIcons.Profile,
                        contentDescription = null,
                        tint = AriseCardDark,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Welcome back,",
            style = MaterialTheme.typography.bodyLarge,
            color = AriseTextSecondary
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = playerName,
            style = MaterialTheme.typography.headlineMedium,
            color = AriseCardDark
        )
    }
}
