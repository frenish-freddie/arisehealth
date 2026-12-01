package com.mrprince.arise.ui.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mrprince.arise.data.local.PlayerProfileEntity
import com.mrprince.arise.data.local.PlayerProfileRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * Top-level launch destination determined by local profile existence.
 */
sealed interface AppLaunchState {
    data object Loading : AppLaunchState
    data object NeedsOnboarding : AppLaunchState
    data class Ready(val profile: PlayerProfileEntity) : AppLaunchState
}

/**
 * Root ViewModel deciding whether to present first-launch onboarding or the Home Dashboard.
 */
class AppEntryViewModel(
    repository: PlayerProfileRepository,
    externalScope: CoroutineScope? = null
) : ViewModel() {

    val launchState: StateFlow<AppLaunchState> = repository.observeProfile()
        .map { profile ->
            if (profile == null) {
                AppLaunchState.NeedsOnboarding
            } else {
                AppLaunchState.Ready(profile)
            }
        }
        .stateIn(
            scope = externalScope ?: viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = AppLaunchState.Loading
        )

    companion object {
        fun factory(repository: PlayerProfileRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return AppEntryViewModel(repository) as T
                }
            }
    }
}
