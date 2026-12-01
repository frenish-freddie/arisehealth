package com.mrprince.arise

import com.mrprince.arise.data.local.FitnessGoal
import com.mrprince.arise.data.local.FitnessLevel
import com.mrprince.arise.data.local.PlayerProfileDao
import com.mrprince.arise.data.local.PlayerProfileEntity
import com.mrprince.arise.data.local.PlayerProfileRepository
import com.mrprince.arise.ui.app.AppEntryViewModel
import com.mrprince.arise.ui.app.AppLaunchState
import com.mrprince.arise.ui.home.HomeViewModel
import com.mrprince.arise.ui.onboarding.OnboardingStep
import com.mrprince.arise.ui.onboarding.OnboardingViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class Phase02IntegrationTest {

    private class FakePlayerProfileDao(
        initialProfile: PlayerProfileEntity? = null
    ) : PlayerProfileDao {
        private val profileFlow = MutableStateFlow(initialProfile)

        override fun observeProfile(id: Int): Flow<PlayerProfileEntity?> = profileFlow

        override suspend fun getProfile(id: Int): PlayerProfileEntity? = profileFlow.value

        override suspend fun upsertProfile(profile: PlayerProfileEntity) {
            profileFlow.value = profile
        }
    }

    @Test
    fun firstLaunch_showsOnboarding_savesProfile_andTransitionsToDashboard() = runBlocking {
        val dao = FakePlayerProfileDao()
        val repository = PlayerProfileRepository(dao)
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)

        try {
            val appEntryViewModel = AppEntryViewModel(repository, scope)
            val collectorJob = scope.launch { appEntryViewModel.launchState.collect {} }

            assertEquals(AppLaunchState.NeedsOnboarding, appEntryViewModel.launchState.value)

            val onboardingViewModel = OnboardingViewModel(repository, scope)
            onboardingViewModel.onNameChanged("  Sung Jinwoo  ")
            onboardingViewModel.onDateOfBirthSelected(LocalDate.of(2000, 3, 10))
            onboardingViewModel.onContinueOrSubmit()
            assertEquals(OnboardingStep.METRICS, onboardingViewModel.uiState.value.currentStep)

            onboardingViewModel.onHeightChanged("178")
            onboardingViewModel.onWeightChanged("71.5")
            onboardingViewModel.onContinueOrSubmit()
            assertEquals(OnboardingStep.FITNESS_PROFILE, onboardingViewModel.uiState.value.currentStep)

            onboardingViewModel.onFitnessLevelSelected(FitnessLevel.INTERMEDIATE)
            onboardingViewModel.onPrimaryGoalSelected(FitnessGoal.BUILD_STRENGTH)
            onboardingViewModel.onContinueOrSubmit()

            val readyState = appEntryViewModel.launchState.first { it is AppLaunchState.Ready } as AppLaunchState.Ready
            assertEquals("Sung Jinwoo", readyState.profile.name)
            assertEquals(178f, readyState.profile.heightCm)
            assertEquals(71.5f, readyState.profile.weightKg)
            assertEquals(FitnessLevel.INTERMEDIATE.name, readyState.profile.fitnessLevel)
            assertEquals(FitnessGoal.BUILD_STRENGTH.name, readyState.profile.primaryGoal)
            assertFalse(onboardingViewModel.uiState.value.isSaving)

            collectorJob.cancel()
        } finally {
            scope.cancel()
        }
    }

    @Test
    fun returningUser_bypassesOnboarding_andEntersDashboardDirectly() = runBlocking {
        val persisted = PlayerProfileEntity(
            name = "Frenish",
            dateOfBirthEpochDay = LocalDate.of(2001, 6, 15).toEpochDay(),
            heightCm = 175f,
            weightKg = 70f,
            fitnessLevel = FitnessLevel.BEGINNER.name,
            primaryGoal = FitnessGoal.GENERAL_FITNESS.name,
            createdAtEpochMillis = 1_000L,
            updatedAtEpochMillis = 1_000L
        )
        val dao = FakePlayerProfileDao(persisted)
        val repository = PlayerProfileRepository(dao)
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)

        try {
            val restartedAppEntry = AppEntryViewModel(repository, scope)
            val observedStates = mutableListOf<AppLaunchState>()
            val collectorJob = scope.launch {
                restartedAppEntry.launchState.collect { observedStates.add(it) }
            }

            val readyState = restartedAppEntry.launchState.first { it is AppLaunchState.Ready } as AppLaunchState.Ready
            assertEquals("Frenish", readyState.profile.name)
            assertFalse(observedStates.any { it is AppLaunchState.NeedsOnboarding })

            collectorJob.cancel()
        } finally {
            scope.cancel()
        }
    }

    @Test
    fun homeViewModel_observesSavedPlayerName_andPreservesQuestBehavior() = runBlocking {
        val persisted = PlayerProfileEntity(
            name = "Jinwoo",
            dateOfBirthEpochDay = LocalDate.of(2000, 1, 1).toEpochDay(),
            heightCm = 180f,
            weightKg = 75f,
            fitnessLevel = FitnessLevel.INTERMEDIATE.name,
            primaryGoal = FitnessGoal.BUILD_STRENGTH.name,
            createdAtEpochMillis = 1_000L,
            updatedAtEpochMillis = 1_000L
        )
        val dao = FakePlayerProfileDao(persisted)
        val repository = PlayerProfileRepository(dao)
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)

        try {
            val homeViewModel = HomeViewModel(repository, scope)

            val initial = homeViewModel.uiState.value
            assertEquals("Jinwoo", initial.player.playerName)
            assertEquals("E-Rank", initial.player.rank)
            assertEquals(1, initial.player.level)
            assertEquals(125, initial.player.currentXp)
            assertEquals(500, initial.player.nextLevelXp)
            assertEquals(4, initial.attributes.size)
            assertEquals(3, initial.dailyQuests.size)

            homeViewModel.onToggleQuest("quest_workout")
            val afterToggle = homeViewModel.uiState.value
            assertEquals(275, afterToggle.player.currentXp)
            assertEquals(2, afterToggle.completedQuestCount)
            assertTrue(afterToggle.dailyQuests.first { it.id == "quest_workout" }.isCompleted)

            repository.saveProfile(
                name = "Frenish Prime",
                dateOfBirthEpochDay = persisted.dateOfBirthEpochDay,
                heightCm = persisted.heightCm,
                weightKg = persisted.weightKg,
                fitnessLevel = FitnessLevel.ADVANCED,
                primaryGoal = FitnessGoal.IMPROVE_ENDURANCE,
                nowMillis = 5_000L
            )

            val afterProfileUpdate = homeViewModel.uiState.value
            assertEquals("Frenish Prime", afterProfileUpdate.player.playerName)
            assertEquals(275, afterProfileUpdate.player.currentXp)
        } finally {
            scope.cancel()
        }
    }

    @Test
    fun repositorySaveProfile_preservesCreatedAtTimestampOnUpdate() = runBlocking {
        val dao = FakePlayerProfileDao()
        val repository = PlayerProfileRepository(dao)

        repository.saveProfile(
            name = "Frenish",
            dateOfBirthEpochDay = LocalDate.of(2001, 5, 20).toEpochDay(),
            heightCm = 175f,
            weightKg = 70f,
            fitnessLevel = FitnessLevel.BEGINNER,
            primaryGoal = FitnessGoal.GENERAL_FITNESS,
            nowMillis = 1_000L
        )

        repository.saveProfile(
            name = "Frenish Updated",
            dateOfBirthEpochDay = LocalDate.of(2001, 5, 20).toEpochDay(),
            heightCm = 176f,
            weightKg = 71f,
            fitnessLevel = FitnessLevel.INTERMEDIATE,
            primaryGoal = FitnessGoal.BUILD_STRENGTH,
            nowMillis = 5_000L
        )

        val updated = repository.getProfile()!!
        assertEquals("Frenish Updated", updated.name)
        assertEquals(1_000L, updated.createdAtEpochMillis)
        assertEquals(5_000L, updated.updatedAtEpochMillis)
    }
}
