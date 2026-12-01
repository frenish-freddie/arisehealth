package com.mrprince.arise.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Persisted local player registration profile.
 */
@Entity(tableName = "player_profile")
data class PlayerProfileEntity(
    @PrimaryKey
    val id: Int = SINGLE_PLAYER_ID,
    val name: String,
    val dateOfBirthEpochDay: Long,
    val heightCm: Float,
    val weightKg: Float,
    val fitnessLevel: String,
    val primaryGoal: String,
    val createdAtEpochMillis: Long,
    val updatedAtEpochMillis: Long
) {
    companion object {
        const val SINGLE_PLAYER_ID = 1
    }
}
