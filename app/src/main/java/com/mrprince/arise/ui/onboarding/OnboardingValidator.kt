package com.mrprince.arise.ui.onboarding

import com.mrprince.arise.data.local.FitnessGoal
import com.mrprince.arise.data.local.FitnessLevel
import java.time.LocalDate
import java.time.Period

/**
 * Pure Kotlin validation rules for player registration inputs.
 */
object OnboardingValidator {

    const val MIN_NAME_LENGTH = 2
    const val MAX_NAME_LENGTH = 30
    const val MIN_AGE_YEARS = 13
    const val MAX_AGE_YEARS = 100
    const val MIN_HEIGHT_CM = 100f
    const val MAX_HEIGHT_CM = 250f
    const val MIN_WEIGHT_KG = 30f
    const val MAX_WEIGHT_KG = 300f

    private val NAME_REGEX = Regex("^[\\p{L}][\\p{L}\\s'-]*$")

    fun validateName(rawName: String): String? {
        val trimmed = rawName.trim()
        return when {
            trimmed.isEmpty() -> "Enter your player name"
            trimmed.length < MIN_NAME_LENGTH -> "Name must be at least $MIN_NAME_LENGTH characters"
            trimmed.length > MAX_NAME_LENGTH -> "Name must be at most $MAX_NAME_LENGTH characters"
            !NAME_REGEX.matches(trimmed) -> "Use letters, spaces, hyphens, or apostrophes only"
            else -> null
        }
    }

    fun validateDateOfBirth(
        dateOfBirth: LocalDate?,
        today: LocalDate = LocalDate.now()
    ): String? {
        if (dateOfBirth == null) return "Select your date of birth"
        if (dateOfBirth.isAfter(today)) return "Date of birth cannot be in the future"

        val age = Period.between(dateOfBirth, today).years
        return when {
            age < MIN_AGE_YEARS -> "Minimum age is $MIN_AGE_YEARS years"
            age > MAX_AGE_YEARS -> "Enter a valid date of birth (max age $MAX_AGE_YEARS)"
            else -> null
        }
    }

    fun parseHeightCm(rawHeight: String): Float? =
        rawHeight.trim().replace(',', '.').toFloatOrNull()?.takeIf { it.isFinite() }

    fun validateHeight(rawHeight: String): String? {
        val trimmed = rawHeight.trim()
        if (trimmed.isEmpty()) return "Enter your height in cm"
        val parsed = parseHeightCm(trimmed) ?: return "Enter a valid numeric height"
        if (parsed < MIN_HEIGHT_CM || parsed > MAX_HEIGHT_CM) {
            return "Height must be between ${MIN_HEIGHT_CM.toInt()} and ${MAX_HEIGHT_CM.toInt()} cm"
        }
        return null
    }

    fun parseWeightKg(rawWeight: String): Float? =
        rawWeight.trim().replace(',', '.').toFloatOrNull()?.takeIf { it.isFinite() }

    fun validateWeight(rawWeight: String): String? {
        val trimmed = rawWeight.trim()
        if (trimmed.isEmpty()) return "Enter your current weight in kg"
        val parsed = parseWeightKg(trimmed) ?: return "Enter a valid numeric weight"
        if (parsed < MIN_WEIGHT_KG || parsed > MAX_WEIGHT_KG) {
            return "Weight must be between ${MIN_WEIGHT_KG.toInt()} and ${MAX_WEIGHT_KG.toInt()} kg"
        }
        return null
    }

    fun validateFitnessLevel(level: FitnessLevel?): String? =
        if (level == null) "Select your current fitness level" else null

    fun validatePrimaryGoal(goal: FitnessGoal?): String? =
        if (goal == null) "Select your primary fitness goal" else null

    fun validateStep(
        state: OnboardingUiState,
        today: LocalDate = LocalDate.now()
    ): OnboardingValidationErrors {
        return when (state.currentStep) {
            OnboardingStep.IDENTITY -> state.errors.copy(
                nameError = validateName(state.name),
                dateOfBirthError = validateDateOfBirth(state.dateOfBirth, today)
            )

            OnboardingStep.METRICS -> state.errors.copy(
                heightError = validateHeight(state.heightInput),
                weightError = validateWeight(state.weightInput)
            )

            OnboardingStep.FITNESS_PROFILE -> state.errors.copy(
                fitnessLevelError = validateFitnessLevel(state.fitnessLevel),
                primaryGoalError = validatePrimaryGoal(state.primaryGoal)
            )
        }
    }

    fun validateAll(
        state: OnboardingUiState,
        today: LocalDate = LocalDate.now()
    ): OnboardingValidationErrors = OnboardingValidationErrors(
        nameError = validateName(state.name),
        dateOfBirthError = validateDateOfBirth(state.dateOfBirth, today),
        heightError = validateHeight(state.heightInput),
        weightError = validateWeight(state.weightInput),
        fitnessLevelError = validateFitnessLevel(state.fitnessLevel),
        primaryGoalError = validatePrimaryGoal(state.primaryGoal)
    )

    fun hasErrorsForStep(
        step: OnboardingStep,
        errors: OnboardingValidationErrors
    ): Boolean = when (step) {
        OnboardingStep.IDENTITY -> errors.nameError != null || errors.dateOfBirthError != null
        OnboardingStep.METRICS -> errors.heightError != null || errors.weightError != null
        OnboardingStep.FITNESS_PROFILE -> errors.fitnessLevelError != null || errors.primaryGoalError != null
    }

    fun hasAnyErrors(errors: OnboardingValidationErrors): Boolean =
        errors.nameError != null ||
            errors.dateOfBirthError != null ||
            errors.heightError != null ||
            errors.weightError != null ||
            errors.fitnessLevelError != null ||
            errors.primaryGoalError != null
}
