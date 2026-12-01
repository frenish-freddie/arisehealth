package com.mrprince.arise.ui.onboarding.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrprince.arise.ui.home.components.AriseIcons
import com.mrprince.arise.ui.theme.AriseAccentLime
import com.mrprince.arise.ui.theme.AriseBorderSubtle
import com.mrprince.arise.ui.theme.AriseCardDark
import com.mrprince.arise.ui.theme.AriseSurfaceMuted
import com.mrprince.arise.ui.theme.AriseTextSecondary
import com.mrprince.arise.ui.theme.AriseWhite

private val AriseErrorColor = Color(0xFFB3261E)

/**
 * Top branding row and animated step progress bar for onboarding.
 */
@Composable
fun OnboardingHeaderBar(
    eyebrow: String,
    progress: Float,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
        label = "onboarding_progress"
    )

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

            Text(
                text = eyebrow,
                style = MaterialTheme.typography.labelSmall,
                color = AriseTextSecondary
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(CircleShape)
                .background(AriseSurfaceMuted)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedProgress)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(AriseCardDark)
            )
        }
    }
}

/**
 * Minimalist white rounded input card matching the ARISE design language.
 */
@Composable
fun AriseInputCard(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    errorMessage: String? = null,
    suffix: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    modifier: Modifier = Modifier
) {
    val borderColor = if (errorMessage != null) AriseErrorColor else AriseBorderSubtle

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = AriseTextSecondary
        )
        Spacer(modifier = Modifier.height(8.dp))

        Surface(
            shape = RoundedCornerShape(18.dp),
            color = AriseWhite,
            shadowElevation = 1.dp,
            border = BorderStroke(if (errorMessage != null) 1.dp else 0.5.dp, borderColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Normal
                            ),
                            color = AriseTextSecondary.copy(alpha = 0.7f)
                        )
                    }
                    BasicTextField(
                        value = value,
                        onValueChange = onValueChange,
                        singleLine = true,
                        textStyle = MaterialTheme.typography.titleMedium.copy(
                            color = AriseCardDark,
                            fontWeight = FontWeight.Medium
                        ),
                        cursorBrush = SolidColor(AriseCardDark),
                        keyboardOptions = keyboardOptions,
                        keyboardActions = keyboardActions,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                if (suffix != null) {
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = suffix,
                        style = MaterialTheme.typography.labelLarge,
                        color = AriseTextSecondary
                    )
                }
            }
        }

        if (errorMessage != null) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = errorMessage,
                style = MaterialTheme.typography.bodyMedium,
                color = AriseErrorColor
            )
        }
    }
}

/**
 * Tappable minimalist white card that opens a date picker for date of birth selection.
 */
@Composable
fun AriseDateFieldCard(
    label: String,
    formattedDate: String?,
    placeholder: String,
    errorMessage: String? = null,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = if (errorMessage != null) AriseErrorColor else AriseBorderSubtle

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = AriseTextSecondary
        )
        Spacer(modifier = Modifier.height(8.dp))

        Surface(
            onClick = onClick,
            shape = RoundedCornerShape(18.dp),
            color = AriseWhite,
            shadowElevation = 1.dp,
            border = BorderStroke(if (errorMessage != null) 1.dp else 0.5.dp, borderColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = formattedDate ?: placeholder,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = if (formattedDate != null) FontWeight.Medium else FontWeight.Normal
                    ),
                    color = if (formattedDate != null) AriseCardDark else AriseTextSecondary.copy(alpha = 0.7f)
                )

                Icon(
                    imageVector = AriseIcons.Calendar,
                    contentDescription = "Select date of birth",
                    tint = AriseCardDark,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        if (errorMessage != null) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = errorMessage,
                style = MaterialTheme.typography.bodyMedium,
                color = AriseErrorColor
            )
        }
    }
}

/**
 * Selectable minimalist white card for fitness level and primary goal options.
 */
@Composable
fun SelectableOptionCard(
    title: String,
    subtitle: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) AriseCardDark else AriseBorderSubtle,
        animationSpec = tween(durationMillis = 200),
        label = "option_border"
    )
    val indicatorColor by animateColorAsState(
        targetValue = if (isSelected) AriseAccentLime else AriseWhite,
        animationSpec = tween(durationMillis = 200),
        label = "option_indicator"
    )

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = AriseWhite,
        shadowElevation = if (isSelected) 2.dp else 1.dp,
        border = BorderStroke(if (isSelected) 1.5.dp else 0.5.dp, borderColor),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = AriseCardDark
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = AriseTextSecondary
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(CircleShape)
                    .background(indicatorColor)
                    .border(
                        width = 1.25.dp,
                        color = if (isSelected) AriseAccentLime else AriseTextSecondary,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Icon(
                        imageVector = AriseIcons.Check,
                        contentDescription = "Selected",
                        tint = AriseCardDark,
                        modifier = Modifier.size(13.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ValidationErrorText(
    message: String?,
    modifier: Modifier = Modifier
) {
    if (message != null) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = AriseErrorColor,
            modifier = modifier
        )
    }
}
