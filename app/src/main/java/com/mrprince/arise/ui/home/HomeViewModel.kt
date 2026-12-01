package com.mrprince.arise.ui.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * State holder for the Home Dashboard screen.
 */
class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeSampleData.initialUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    /**
     * Toggles completion of a daily quest and updates preview XP accordingly.
     */
    fun onToggleQuest(questId: String) {
        _uiState.update { current ->
            val target = current.dailyQuests.find { it.id == questId } ?: return@update current
            val nowCompleted = !target.isCompleted
            val xpDelta = if (nowCompleted) target.xpReward else -target.xpReward
            val updatedXp = (current.player.currentXp + xpDelta)
                .coerceIn(0, current.player.nextLevelXp)

            current.copy(
                player = current.player.copy(currentXp = updatedXp),
                dailyQuests = current.dailyQuests.map { quest ->
                    if (quest.id == questId) quest.copy(isCompleted = nowCompleted) else quest
                }
            )
        }
    }
}
