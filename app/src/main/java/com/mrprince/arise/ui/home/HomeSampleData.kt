package com.mrprince.arise.ui.home

/**
 * Offline-first sample dataset for the initial Home Dashboard milestone.
 */
object HomeSampleData {

    fun initialUiState(): HomeUiState = HomeUiState(
        player = PlayerProgression(
            playerName = "Frenish",
            rank = "E-Rank",
            level = 1,
            currentXp = 125,
            nextLevelXp = 500
        ),
        attributes = listOf(
            PlayerAttribute(
                type = AttributeType.STR,
                value = 14,
                dailyDelta = 1,
                progress = 0.56f
            ),
            PlayerAttribute(
                type = AttributeType.AGI,
                value = 16,
                dailyDelta = 2,
                progress = 0.64f
            ),
            PlayerAttribute(
                type = AttributeType.VIT,
                value = 15,
                dailyDelta = 1,
                progress = 0.60f
            ),
            PlayerAttribute(
                type = AttributeType.END,
                value = 13,
                dailyDelta = 0,
                progress = 0.52f
            )
        ),
        dailyQuests = listOf(
            DailyQuest(
                id = "quest_workout",
                title = "Complete workout",
                subtitle = "45 min resistance & core session",
                xpReward = 150,
                isCompleted = false
            ),
            DailyQuest(
                id = "quest_steps",
                title = "Reach daily step target",
                subtitle = "8,420 / 10,000 steps logged",
                xpReward = 100,
                isCompleted = false
            ),
            DailyQuest(
                id = "quest_recovery",
                title = "Complete recovery objective",
                subtitle = "10 min mobility & hydration check",
                xpReward = 75,
                isCompleted = true
            )
        )
    )
}
