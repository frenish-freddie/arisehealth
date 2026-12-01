package com.mrprince.arise.ui.onboarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mrprince.arise.data.local.FitnessGoal
import com.mrprince.arise.data.local.FitnessLevel
import com.mrprince.arise.ui.onboarding.components.AriseDateFieldCard
import com.mrprince.arise.ui.onboarding.components.AriseInputCard
import com.mrprince.arise.ui.onboarding.components.OnboardingHeaderBar
import com.mrprince.arise.ui.onboarding.components.SelectableOptionCard
import com.mrprince.arise.ui.onboarding.components.ValidationErrorText
import com.mrprince.arise.ui.theme.AriseAccentLime
import com.mrprince.arise.ui.theme.AriseBackground
import com.mrprince.arise.ui.theme.AriseBorderSubtle
import com.mrprince.arise.ui.theme.AriseCardDark
import com.mrprince.arise.ui.theme.AriseTextSecondary
import com.mrprince.arise.ui.theme.AriseTheme
import com.mrprince.arise.ui.theme.AriseWhite
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

private val DOB_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern("MMM dd, yyyy")

/**
 * Stateful onboarding route wired to [OnboardingViewModel].
 */
@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    OnboardingContent(
        uiState = uiState,
        onNameChanged = viewModel::onNameChanged,
        onDateOfBirthSelected = viewModel::onDateOfBirthSelected,
        onHeightChanged = viewModel::onHeightChanged,
        onWeightChanged = viewModel::onWeightChanged,
        onFitnessLevelSelected = viewModel::onFitnessLevelSelected,
        onPrimaryGoalSelected = viewModel::onPrimaryGoalSelected,
        onPreviousStep = viewModel::onPreviousStep,
        onContinueOrSubmit = viewModel::onContinueOrSubmit,
        modifier = modifier
    )
}

/**
 * Stateless three-step player registration screen matching the ARISE minimalist design system.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingContent(
    uiState: OnboardingUiState,
    onNameChanged: (String) -> Unit,
    onDateOfBirthSelected: (LocalDate) -> Unit,
    onHeightChanged: (String) -> Unit,
    onWeightChanged: (String) -> Unit,
    onFitnessLevelSelected: (FitnessLevel) -> Unit,
    onPrimaryGoalSelected: (FitnessGoal) -> Unit,
    onPreviousStep: () -> Unit,
    onContinueOrSubmit: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showDatePicker by remember { mutableStateOf(false) }

    if (showDatePicker) {
        BirthDatePickerDialog(
            initialDate = uiState.dateOfBirth,
            onDismiss = { showDatePicker = false },
            onConfirm = { date ->
                showDatePicker = false
                onDateOfBirthSelected(date)
            }
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = AriseBackground,
        bottomBar = {
            OnboardingBottomBar(
                canGoBack = uiState.currentStep.index > 0,
                isFinalStep = uiState.isFinalStep,
                isSaving = uiState.isSaving,
                onBack = onPreviousStep,
                onContinue = onContinueOrSubmit
            )
        }
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding())
                .statusBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            val horizontalPadding = if (maxWidth >= 600.dp) 32.dp else 20.dp

            Column(
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = horizontalPadding, vertical = 20.dp)
            ) {
                OnboardingHeaderBar(
                    eyebrow = uiState.currentStep.eyebrow,
                    progress = uiState.stepProgress
                )

                Spacer(modifier = Modifier.height(28.dp))

                Text(
                    text = uiState.currentStep.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = AriseCardDark
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = uiState.currentStep.subtitle,
                    style = MaterialTheme.typography.bodyLarge,
                    color = AriseTextSecondary
                )

                Spacer(modifier = Modifier.height(28.dp))

                AnimatedContent(
                    targetState = uiState.currentStep,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "onboarding_step_content"
                ) { step ->
                    when (step) {
                        OnboardingStep.IDENTITY -> IdentityStepContent(
                            uiState = uiState,
                            onNameChanged = onNameChanged,
                            onOpenDatePicker = { showDatePicker = true },
                            onContinue = onContinueOrSubmit
                        )

                        OnboardingStep.METRICS -> MetricsStepContent(
                            uiState = uiState,
                            onHeightChanged = onHeightChanged,
                            onWeightChanged = onWeightChanged,
                            onContinue = onContinueOrSubmit
                        )

                        OnboardingStep.FITNESS_PROFILE -> FitnessProfileStepContent(
                            uiState = uiState,
                            onFitnessLevelSelected = onFitnessLevelSelected,
                            onPrimaryGoalSelected = onPrimaryGoalSelected
                        )
                    }
                }

                if (uiState.saveError != null) {
                    Spacer(modifier = Modifier.height(16.dp))
                    ValidationErrorText(message = uiState.saveError)
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun IdentityStepContent(
    uiState: OnboardingUiState,
    onNameChanged: (String) -> Unit,
    onOpenDatePicker: () -> Unit,
    onContinue: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        AriseInputCard(
            label = "Player Name",
            value = uiState.name,
            onValueChange = onNameChanged,
            placeholder = "e.g. Frenish",
            errorMessage = uiState.errors.nameError,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(onDone = { onContinue() })
        )

        AriseDateFieldCard(
            label = "Date of Birth",
            formattedDate = uiState.dateOfBirth?.format(DOB_FORMATTER),
            placeholder = "Select date of birth",
            errorMessage = uiState.errors.dateOfBirthError,
            onClick = onOpenDatePicker
        )
    }
}

@Composable
private fun MetricsStepContent(
    uiState: OnboardingUiState,
    onHeightChanged: (String) -> Unit,
    onWeightChanged: (String) -> Unit,
    onContinue: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        AriseInputCard(
            label = "Height",
            value = uiState.heightInput,
            onValueChange = onHeightChanged,
            placeholder = "175",
            suffix = "cm",
            errorMessage = uiState.errors.heightError,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal,
                imeAction = ImeAction.Next
            )
        )

        AriseInputCard(
            label = "Current Weight",
            value = uiState.weightInput,
            onValueChange = onWeightChanged,
            placeholder = "70.0",
            suffix = "kg",
            errorMessage = uiState.errors.weightError,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(onDone = { onContinue() })
        )
    }
}

@Composable
private fun FitnessProfileStepContent(
    uiState: OnboardingUiState,
    onFitnessLevelSelected: (FitnessLevel) -> Unit,
    onPrimaryGoalSelected: (FitnessGoal) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "FITNESS LEVEL",
                style = MaterialTheme.typography.labelSmall,
                color = AriseTextSecondary
            )

            FitnessLevel.entries.forEach { level ->
                SelectableOptionCard(
                    title = level.label,
                    subtitle = level.description,
                    isSelected = uiState.fitnessLevel == level,
                    onClick = { onFitnessLevelSelected(level) }
                )
            }

            ValidationErrorText(message = uiState.errors.fitnessLevelError)
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "PRIMARY FITNESS GOAL",
                style = MaterialTheme.typography.labelSmall,
                color = AriseTextSecondary
            )

            FitnessGoal.entries.forEach { goal ->
                SelectableOptionCard(
                    title = goal.label,
                    subtitle = goal.description,
                    isSelected = uiState.primaryGoal == goal,
                    onClick = { onPrimaryGoalSelected(goal) }
                )
            }

            ValidationErrorText(message = uiState.errors.primaryGoalError)
        }
    }
}

@Composable
private fun OnboardingBottomBar(
    canGoBack: Boolean,
    isFinalStep: Boolean,
    isSaving: Boolean,
    onBack: () -> Unit,
    onContinue: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .imePadding()
    ) {
        HorizontalDivider(thickness = 0.5.dp, color = AriseBorderSubtle)
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (canGoBack) {
                    OutlinedButton(
                        onClick = onBack,
                        enabled = !isSaving,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, AriseBorderSubtle),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = AriseWhite,
                            contentColor = AriseCardDark
                        ),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 15.dp),
                        modifier = Modifier.height(52.dp)
                    ) {
                        Text(
                            text = "Back",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }

                Button(
                    onClick = onContinue,
                    enabled = !isSaving,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AriseCardDark,
                        contentColor = AriseWhite
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                ) {
                    if (isSaving) {
                        CircularProgressIndicator(
                            color = AriseAccentLime,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(20.dp)
                        )
                    } else {
                        Text(
                            text = if (isFinalStep) "Complete Setup" else "Continue",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BirthDatePickerDialog(
    initialDate: LocalDate?,
    onDismiss: () -> Unit,
    onConfirm: (LocalDate) -> Unit
) {
    val today = remember { LocalDate.now() }
    val todayUtcMillis = remember(today) {
        today.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
    }
    val initialUtcMillis = remember(initialDate, today) {
        val defaultDate = initialDate ?: today.minusYears(22)
        defaultDate.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = initialUtcMillis,
        yearRange = (today.year - OnboardingValidator.MAX_AGE_YEARS)..today.year,
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                return utcTimeMillis <= todayUtcMillis
            }

            override fun isSelectableYear(year: Int): Boolean {
                return year <= today.year
            }
        }
    )

    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = {
                    val millis = datePickerState.selectedDateMillis ?: return@TextButton
                    val pickedDate = Instant.ofEpochMilli(millis)
                        .atZone(ZoneOffset.UTC)
                        .toLocalDate()
                    onConfirm(pickedDate)
                }
            ) {
                Text(
                    text = "Confirm",
                    color = AriseCardDark,
                    fontWeight = FontWeight.SemiBold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = "Cancel",
                    color = AriseTextSecondary
                )
            }
        },
        colors = DatePickerDefaults.colors(containerColor = AriseWhite)
    ) {
        DatePicker(
            state = datePickerState,
            colors = DatePickerDefaults.colors(
                containerColor = AriseWhite,
                selectedDayContainerColor = AriseCardDark,
                selectedDayContentColor = AriseAccentLime,
                todayDateBorderColor = AriseCardDark,
                todayContentColor = AriseCardDark
            )
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun OnboardingStepOnePreview() {
    AriseTheme {
        OnboardingContent(
            uiState = OnboardingUiState(name = "Frenish"),
            onNameChanged = {},
            onDateOfBirthSelected = {},
            onHeightChanged = {},
            onWeightChanged = {},
            onFitnessLevelSelected = {},
            onPrimaryGoalSelected = {},
            onPreviousStep = {},
            onContinueOrSubmit = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun OnboardingStepThreePreview() {
    AriseTheme {
        OnboardingContent(
            uiState = OnboardingUiState(
                currentStep = OnboardingStep.FITNESS_PROFILE,
                fitnessLevel = FitnessLevel.INTERMEDIATE,
                primaryGoal = FitnessGoal.BUILD_STRENGTH
            ),
            onNameChanged = {},
            onDateOfBirthSelected = {},
            onHeightChanged = {},
            onWeightChanged = {},
            onFitnessLevelSelected = {},
            onPrimaryGoalSelected = {},
            onPreviousStep = {},
            onContinueOrSubmit = {}
        )
    }
}
