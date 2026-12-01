package com.mrprince.arise.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mrprince.arise.data.local.PlayerProfileRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * State holder for the Home Dashboard screen.
 */
class HomeViewModel(
    private val repository: PlayerProfileRepository? = null,
    externalScope: CoroutineScope? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeSampleData.initialUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        if (repository != null) {
            (externalScope ?: viewModelScope).launch {
                repository.observeProfile().collect { profile ->
                    if (profile != null) {
                        _uiState.update { current ->
                            current.copy(
                                player = current.player.copy(playerName = profile.name)
                            )
                        }
                    }
                }
            }
        }
    }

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

    companion object {
        fun factory(repository: PlayerProfileRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return HomeViewModel(repository) as T
                }
            }
    }
}
