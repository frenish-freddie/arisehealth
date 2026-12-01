package com.mrprince.arise.data.local

/**
 * Self-assessed baseline fitness level selected during player registration.
 */
enum class FitnessLevel(val label: String, val description: String) {
    BEGINNER("Beginner", "New to structured training or returning after a break"),
    INTERMEDIATE("Intermediate", "Consistent training 2–4 times per week"),
    ADVANCED("Advanced", "Experienced athlete training 4+ times per week")
}

/**
 * Primary fitness objective selected by the player.
 */
enum class FitnessGoal(val label: String, val description: String) {
    BUILD_STRENGTH("Build Strength", "Increase lean muscle and compound lifting capacity"),
    LOSE_FAT("Lose Fat", "Improve body composition with sustainable conditioning"),
    IMPROVE_ENDURANCE("Improve Endurance", "Boost cardiovascular stamina and daily work capacity"),
    GENERAL_FITNESS("General Fitness", "Balanced strength, mobility, and daily consistency")
}
