package com.mrprince.arise.ui.onboarding

import com.mrprince.arise.data.local.FitnessGoal
import com.mrprince.arise.data.local.FitnessLevel
import java.time.LocalDate

/**
 * Guided three-step player registration progression.
 */
enum class OnboardingStep(
    val index: Int,
    val eyebrow: String,
    val title: String,
    val subtitle: String
) {
    IDENTITY(
        index = 0,
        eyebrow = "STEP 01 OF 03",
        title = "Player Identity",
        subtitle = "Establish your personal profile to initialize your system record."
    ),
    METRICS(
        index = 1,
        eyebrow = "STEP 02 OF 03",
        title = "Body Baseline",
        subtitle = "Record your current physical measurements in metric units."
    ),
    FITNESS_PROFILE(
        index = 2,
        eyebrow = "STEP 03 OF 03",
        title = "Training Focus",
        subtitle = "Select your starting fitness tier and primary objective."
    )
}

/**
 * Field-level validation messages shown in the onboarding UI.
 */
data class OnboardingValidationErrors(
    val nameError: String? = null,
    val dateOfBirthError: String? = null,
    val heightError: String? = null,
    val weightError: String? = null,
    val fitnessLevelError: String? = null,
    val primaryGoalError: String? = null
)

/**
 * Immutable UI state for the first-launch onboarding flow.
 */
data class OnboardingUiState(
    val currentStep: OnboardingStep = OnboardingStep.IDENTITY,
    val name: String = "",
    val dateOfBirth: LocalDate? = null,
    val heightInput: String = "",
    val weightInput: String = "",
    val fitnessLevel: FitnessLevel? = null,
    val primaryGoal: FitnessGoal? = null,
    val errors: OnboardingValidationErrors = OnboardingValidationErrors(),
    val isSaving: Boolean = false,
    val saveError: String? = null
) {
    val totalSteps: Int = OnboardingStep.entries.size
    val stepProgress: Float = (currentStep.index + 1).toFloat() / totalSteps.toFloat()
    val isFinalStep: Boolean = currentStep == OnboardingStep.FITNESS_PROFILE
}
