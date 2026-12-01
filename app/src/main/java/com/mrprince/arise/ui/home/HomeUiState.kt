package com.mrprince.arise.ui.home

/**
 * Core RPG fitness attribute identifiers.
 */
enum class AttributeType(val code: String, val displayName: String) {
    STR("STR", "Strength"),
    AGI("AGI", "Agility"),
    VIT("VIT", "Vitality"),
    END("END", "Endurance")
}

/**
 * Top-level navigation destinations displayed in the bottom bar.
 */
enum class DashboardTab(val label: String) {
    HOME("Home"),
    STATUS("Status"),
    QUESTS("Quests"),
    TRAINING("Training"),
    PROFILE("Profile")
}

/**
 * Player identity, rank, and XP progression summary.
 */
data class PlayerProgression(
    val playerName: String,
    val rank: String,
    val level: Int,
    val currentXp: Int,
    val nextLevelXp: Int
) {
    val xpRemaining: Int
        get() = (nextLevelXp - currentXp).coerceAtLeast(0)

    val xpProgress: Float
        get() = if (nextLevelXp <= 0) 0f else (currentXp.toFloat() / nextLevelXp.toFloat()).coerceIn(0f, 1f)

    val xpPercent: Int
        get() = (xpProgress * 100).toInt()
}

/**
 * Single player attribute card model.
 */
data class PlayerAttribute(
    val type: AttributeType,
    val value: Int,
    val dailyDelta: Int,
    val progress: Float
)

/**
 * Single daily quest entry displayed on the Home Dashboard.
 */
data class DailyQuest(
    val id: String,
    val title: String,
    val subtitle: String,
    val xpReward: Int,
    val isCompleted: Boolean
)

/**
 * Immutable UI state for the ARISE Home Dashboard screen.
 */
data class HomeUiState(
    val player: PlayerProgression,
    val attributes: List<PlayerAttribute>,
    val dailyQuests: List<DailyQuest>,
    val selectedTab: DashboardTab = DashboardTab.HOME
) {
    val completedQuestCount: Int
        get() = dailyQuests.count { it.isCompleted }

    val totalAttributeScore: Int
        get() = attributes.sumOf { it.value }
}
