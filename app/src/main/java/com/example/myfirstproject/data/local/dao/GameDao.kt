package com.example.myfirstproject.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.myfirstproject.data.local.entity.GameEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {

    @Insert
    suspend fun insert(game: GameEntity): Long

    @Delete
    suspend fun delete(game: GameEntity)

    @Query("SELECT * FROM games WHERE userId = :userId")
    fun getGamesByUserId(userId: Long): Flow<List<GameEntity>>

    @Query("SELECT * FROM games WHERE userId = :userId ORDER BY title ASC")
    fun getGamesByUserIdSortedByTitle(userId: Long): Flow<List<GameEntity>>

    @Query("SELECT * FROM games WHERE userId = :userId ORDER BY createYear DESC")
    fun getGamesByUserIdSortedByYear(userId: Long): Flow<List<GameEntity>>

    @Query("SELECT * FROM games WHERE userId = :userId ORDER BY score DESC")
    fun getGamesByUserIdSortedByScore(userId: Long): Flow<List<GameEntity>>

    @Query("DELETE FROM games WHERE userId = :userId")
    suspend fun deleteAllByUserId(userId: Long)
}

