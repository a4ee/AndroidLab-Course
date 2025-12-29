package com.example.myfirstproject.domain.repository

import com.example.myfirstproject.domain.model.Game
import kotlinx.coroutines.flow.Flow

enum class SortType {
    DEFAULT,
    BY_TITLE,
    BY_YEAR,
    BY_SCORE
}

interface GameRepository {
    fun getGames(userId: Long, sortType: SortType): Flow<List<Game>>
    suspend fun addGame(userId: Long, game: Game)
    suspend fun deleteGame(game: Game)
    suspend fun deleteAllByUserId(userId: Long)
}

