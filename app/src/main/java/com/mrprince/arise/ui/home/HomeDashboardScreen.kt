package com.mrprince.arise.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mrprince.arise.ui.home.components.AriseBottomBar
import com.mrprince.arise.ui.home.components.AttributeGrid
import com.mrprince.arise.ui.home.components.DailyQuestsSection
import com.mrprince.arise.ui.home.components.DashboardHeader
import com.mrprince.arise.ui.home.components.PlayerProgressionCard
import com.mrprince.arise.ui.theme.AriseBackground
import com.mrprince.arise.ui.theme.AriseTheme
import kotlinx.coroutines.launch

/**
 * Stateful route connecting [HomeViewModel] to the stateless [HomeDashboardContent].
 */
@Composable
fun HomeDashboardScreen(
    viewModel: HomeViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    HomeDashboardContent(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onToggleQuest = viewModel::onToggleQuest,
        onSelectTab = { tab ->
            if (tab != DashboardTab.HOME) {
                scope.launch {
                    snackbarHostState.currentSnackbarData?.dismiss()
                    snackbarHostState.showSnackbar("${tab.label} module is scheduled for a later phase.")
                }
            }
        },
        onProfileClick = {
            scope.launch {
                snackbarHostState.currentSnackbarData?.dismiss()
                snackbarHostState.showSnackbar("Profile module is scheduled for a later phase.")
            }
        },
        modifier = modifier
    )
}

/**
 * Stateless Home Dashboard layout featuring generous whitespace and adaptive width constraints.
 */
@Composable
fun HomeDashboardContent(
    uiState: HomeUiState,
    snackbarHostState: SnackbarHostState,
    onToggleQuest: (String) -> Unit,
    onSelectTab: (DashboardTab) -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = AriseBackground,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            AriseBottomBar(
                selectedTab = uiState.selectedTab,
                onSelectTab = onSelectTab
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

            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(
                    start = horizontalPadding,
                    end = horizontalPadding,
                    top = 20.dp,
                    bottom = 28.dp
                ),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                item(key = "header") {
                    DashboardHeader(
                        playerName = uiState.player.playerName,
                        onProfileClick = onProfileClick
                    )
                }

                item(key = "progression") {
                    PlayerProgressionCard(progression = uiState.player)
                }

                item(key = "attributes") {
                    AttributeGrid(
                        attributes = uiState.attributes,
                        totalScore = uiState.totalAttributeScore
                    )
                }

                item(key = "quests") {
                    DailyQuestsSection(
                        quests = uiState.dailyQuests,
                        completedCount = uiState.completedQuestCount,
                        onToggleQuest = onToggleQuest
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun HomeDashboardPhonePreview() {
    AriseTheme {
        HomeDashboardContent(
            uiState = HomeSampleData.initialUiState(),
            snackbarHostState = remember { SnackbarHostState() },
            onToggleQuest = {},
            onSelectTab = {},
            onProfileClick = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 720, heightDp = 900)
@Composable
private fun HomeDashboardTabletPreview() {
    AriseTheme {
        HomeDashboardContent(
            uiState = HomeSampleData.initialUiState(),
            snackbarHostState = remember { SnackbarHostState() },
            onToggleQuest = {},
            onSelectTab = {},
            onProfileClick = {}
        )
    }
}
