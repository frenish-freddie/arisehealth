package com.mrprince.arise.ui.onboarding

import com.mrprince.arise.data.local.FitnessGoal
import com.mrprince.arise.data.local.FitnessLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class OnboardingValidatorTest {

    private val fixedToday = LocalDate.of(2026, 12, 1)

    @Test
    fun validateName_acceptsValidNames() {
        assertNull(OnboardingValidator.validateName("Frenish"))
        assertNull(OnboardingValidator.validateName("Jean-Luc O'Connor"))
        assertNull(OnboardingValidator.validateName("  Aria  "))
    }

    @Test
    fun validateName_rejectsBlankShortLongAndSymbols() {
        assertNotNull(OnboardingValidator.validateName("   "))
        assertNotNull(OnboardingValidator.validateName("A"))
        assertNotNull(OnboardingValidator.validateName("A".repeat(31)))
        assertNotNull(OnboardingValidator.validateName("Frenish123"))
    }

    @Test
    fun validateDateOfBirth_enforcesBounds() {
        assertNotNull(OnboardingValidator.validateDateOfBirth(null, fixedToday))
        assertNotNull(OnboardingValidator.validateDateOfBirth(fixedToday.plusDays(1), fixedToday))
        assertNotNull(OnboardingValidator.validateDateOfBirth(fixedToday.minusYears(12), fixedToday))
        assertNotNull(OnboardingValidator.validateDateOfBirth(fixedToday.minusYears(101), fixedToday))
        assertNull(OnboardingValidator.validateDateOfBirth(fixedToday.minusYears(22), fixedToday))
    }

    @Test
    fun validateHeightAndWeight_enforcesMetricRanges() {
        assertNull(OnboardingValidator.validateHeight("175"))
        assertNull(OnboardingValidator.validateHeight("175.5"))
        assertEquals(175.5f, OnboardingValidator.parseHeightCm("175,5"))
        assertNotNull(OnboardingValidator.validateHeight(""))
        assertNotNull(OnboardingValidator.validateHeight("99.9"))
        assertNotNull(OnboardingValidator.validateHeight("250.1"))

        assertNull(OnboardingValidator.validateWeight("70"))
        assertNull(OnboardingValidator.validateWeight("68.4"))
        assertNotNull(OnboardingValidator.validateWeight(""))
        assertNotNull(OnboardingValidator.validateWeight("29.5"))
        assertNotNull(OnboardingValidator.validateWeight("301"))
    }

    @Test
    fun validateAll_passesWhenCompleteAndFailsWhenMissingSelections() {
        val incomplete = OnboardingUiState(
            name = "Frenish",
            dateOfBirth = fixedToday.minusYears(24),
            heightInput = "178",
            weightInput = "72.5"
        )
        val incompleteErrors = OnboardingValidator.validateAll(incomplete, fixedToday)
        assertTrue(OnboardingValidator.hasAnyErrors(incompleteErrors))

        val complete = incomplete.copy(
            fitnessLevel = FitnessLevel.INTERMEDIATE,
            primaryGoal = FitnessGoal.BUILD_STRENGTH
        )
        val completeErrors = OnboardingValidator.validateAll(complete, fixedToday)
        assertFalse(OnboardingValidator.hasAnyErrors(completeErrors))
    }
}
