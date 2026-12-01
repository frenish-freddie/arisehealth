package com.mrprince.arise.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mrprince.arise.data.local.FitnessGoal
import com.mrprince.arise.data.local.FitnessLevel
import com.mrprince.arise.data.local.PlayerProfileRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

/**
 * State holder for the first-launch ARISE player registration flow.
 */
class OnboardingViewModel(
    private val repository: PlayerProfileRepository,
    private val externalScope: CoroutineScope? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    fun onNameChanged(value: String) {
        _uiState.update { state ->
            state.copy(
                name = value,
                errors = state.errors.copy(
                    nameError = if (state.errors.nameError != null) {
                        OnboardingValidator.validateName(value)
                    } else {
                        null
                    }
                ),
                saveError = null
            )
        }
    }

    fun onDateOfBirthSelected(date: LocalDate) {
        _uiState.update { state ->
            state.copy(
                dateOfBirth = date,
                errors = state.errors.copy(
                    dateOfBirthError = OnboardingValidator.validateDateOfBirth(date)
                ),
                saveError = null
            )
        }
    }

    fun onHeightChanged(value: String) {
        val filtered = filterMetricInput(value)
        _uiState.update { state ->
            state.copy(
                heightInput = filtered,
                errors = state.errors.copy(
                    heightError = if (state.errors.heightError != null) {
                        OnboardingValidator.validateHeight(filtered)
                    } else {
                        null
                    }
                ),
                saveError = null
            )
        }
    }

    fun onWeightChanged(value: String) {
        val filtered = filterMetricInput(value)
        _uiState.update { state ->
            state.copy(
                weightInput = filtered,
                errors = state.errors.copy(
                    weightError = if (state.errors.weightError != null) {
                        OnboardingValidator.validateWeight(filtered)
                    } else {
                        null
                    }
                ),
                saveError = null
            )
        }
    }

    fun onFitnessLevelSelected(level: FitnessLevel) {
        _uiState.update { state ->
            state.copy(
                fitnessLevel = level,
                errors = state.errors.copy(fitnessLevelError = null),
                saveError = null
            )
        }
    }

    fun onPrimaryGoalSelected(goal: FitnessGoal) {
        _uiState.update { state ->
            state.copy(
                primaryGoal = goal,
                errors = state.errors.copy(primaryGoalError = null),
                saveError = null
            )
        }
    }

    fun onPreviousStep() {
        _uiState.update { state ->
            val previousIndex = (state.currentStep.index - 1).coerceAtLeast(0)
            state.copy(
                currentStep = OnboardingStep.entries[previousIndex],
                saveError = null
            )
        }
    }

    fun onContinueOrSubmit() {
        val snapshot = _uiState.value
        if (snapshot.isSaving) return

        val stepErrors = OnboardingValidator.validateStep(snapshot)
        if (OnboardingValidator.hasErrorsForStep(snapshot.currentStep, stepErrors)) {
            _uiState.update { it.copy(errors = stepErrors) }
            return
        }

        if (!snapshot.isFinalStep) {
            val nextIndex = snapshot.currentStep.index + 1
            _uiState.update {
                it.copy(
                    currentStep = OnboardingStep.entries[nextIndex],
                    errors = stepErrors
                )
            }
            return
        }

        submitRegistration(snapshot)
    }

    private fun submitRegistration(snapshot: OnboardingUiState) {
        val allErrors = OnboardingValidator.validateAll(snapshot)
        if (OnboardingValidator.hasAnyErrors(allErrors)) {
            _uiState.update { it.copy(errors = allErrors) }
            return
        }

        val dob = snapshot.dateOfBirth ?: return
        val heightCm = OnboardingValidator.parseHeightCm(snapshot.heightInput) ?: return
        val weightKg = OnboardingValidator.parseWeightKg(snapshot.weightInput) ?: return
        val level = snapshot.fitnessLevel ?: return
        val goal = snapshot.primaryGoal ?: return

        (externalScope ?: viewModelScope).launch {
            _uiState.update { it.copy(isSaving = true, saveError = null) }
            try {
                repository.saveProfile(
                    name = snapshot.name,
                    dateOfBirthEpochDay = dob.toEpochDay(),
                    heightCm = heightCm,
                    weightKg = weightKg,
                    fitnessLevel = level,
                    primaryGoal = goal
                )
                _uiState.update { it.copy(isSaving = false) }
            } catch (_: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        saveError = "Unable to save your profile locally. Please try again."
                    )
                }
            }
        }
    }

    private fun filterMetricInput(raw: String): String {
        val normalized = raw.replace(',', '.')
        var dotSeen = false
        return buildString {
            for (ch in normalized) {
                when {
                    ch.isDigit() -> append(ch)
                    ch == '.' && !dotSeen -> {
                        dotSeen = true
                        append(ch)
                    }
                }
            }
        }.take(6)
    }

    companion object {
        fun factory(repository: PlayerProfileRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return OnboardingViewModel(repository) as T
                }
            }
    }
}
