package com.mrprince.arise.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

/**
 * Data access object for the local player profile.
 */
@Dao
interface PlayerProfileDao {

    @Query("SELECT * FROM player_profile WHERE id = :id LIMIT 1")
    fun observeProfile(id: Int = PlayerProfileEntity.SINGLE_PLAYER_ID): Flow<PlayerProfileEntity?>

    @Query("SELECT * FROM player_profile WHERE id = :id LIMIT 1")
    suspend fun getProfile(id: Int = PlayerProfileEntity.SINGLE_PLAYER_ID): PlayerProfileEntity?

    @Upsert
    suspend fun upsertProfile(profile: PlayerProfileEntity)
}
