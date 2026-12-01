package com.mrprince.arise

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.mrprince.arise.data.local.AriseDatabase
import com.mrprince.arise.data.local.PlayerProfileRepository
import com.mrprince.arise.ui.app.AppEntryViewModel
import com.mrprince.arise.ui.app.AppLaunchState
import com.mrprince.arise.ui.home.HomeDashboardScreen
import com.mrprince.arise.ui.home.HomeViewModel
import com.mrprince.arise.ui.onboarding.OnboardingScreen
import com.mrprince.arise.ui.onboarding.OnboardingViewModel
import com.mrprince.arise.ui.theme.AriseBackground
import com.mrprince.arise.ui.theme.AriseTheme

class MainActivity : ComponentActivity() {

    private val profileRepository by lazy {
        val database = AriseDatabase.getInstance(applicationContext)
        PlayerProfileRepository(database.playerProfileDao())
    }

    private val appEntryViewModel: AppEntryViewModel by viewModels {
        AppEntryViewModel.factory(profileRepository)
    }

    private val onboardingViewModel: OnboardingViewModel by viewModels {
        OnboardingViewModel.factory(profileRepository)
    }

    private val homeViewModel: HomeViewModel by viewModels {
        HomeViewModel.factory(profileRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContent {
            AriseTheme {
                val launchState by appEntryViewModel.launchState.collectAsState()
                val routeKey = when (launchState) {
                    AppLaunchState.Loading -> 0
                    AppLaunchState.NeedsOnboarding -> 1
                    is AppLaunchState.Ready -> 2
                }

                Crossfade(
                    targetState = routeKey,
                    animationSpec = tween(durationMillis = 260),
                    label = "app_entry_route"
                ) { destination ->
                    when (destination) {
                        0 -> Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(AriseBackground)
                        )

                        1 -> OnboardingScreen(viewModel = onboardingViewModel)

                        else -> HomeDashboardScreen(viewModel = homeViewModel)
                    }
                }
            }
        }
    }
}
