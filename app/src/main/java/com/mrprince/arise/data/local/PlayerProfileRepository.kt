package com.mrprince.arise.data.local

import kotlinx.coroutines.flow.Flow

/**
 * Offline-first repository for reading and persisting the player's registration profile.
 */
class PlayerProfileRepository(
    private val dao: PlayerProfileDao
) {
    fun observeProfile(): Flow<PlayerProfileEntity?> = dao.observeProfile()

    suspend fun getProfile(): PlayerProfileEntity? = dao.getProfile()

    /**
     * Inserts or updates the single local player profile while preserving creation timestamp.
     */
    suspend fun saveProfile(
        name: String,
        dateOfBirthEpochDay: Long,
        heightCm: Float,
        weightKg: Float,
        fitnessLevel: FitnessLevel,
        primaryGoal: FitnessGoal,
        nowMillis: Long = System.currentTimeMillis()
    ) {
        val existing = dao.getProfile()
        dao.upsertProfile(
            PlayerProfileEntity(
                id = PlayerProfileEntity.SINGLE_PLAYER_ID,
                name = name.trim(),
                dateOfBirthEpochDay = dateOfBirthEpochDay,
                heightCm = heightCm,
                weightKg = weightKg,
                fitnessLevel = fitnessLevel.name,
                primaryGoal = primaryGoal.name,
                createdAtEpochMillis = existing?.createdAtEpochMillis ?: nowMillis,
                updatedAtEpochMillis = nowMillis
            )
        )
    }
}
