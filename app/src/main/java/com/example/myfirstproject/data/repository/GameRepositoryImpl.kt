package com.example.myfirstproject.data.repository

import com.example.myfirstproject.data.mapper.toDomainModel
import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.domain.repository.GameRepository
import com.example.myfirstproject.network.GameBrainApi
import javax.inject.Inject

class GameRepositoryImpl @Inject constructor(
    private val gameApi: GameBrainApi,
): GameRepository {


    override suspend fun searchByQuery(query: String): List<Game> {
        val response = gameApi.getGamesByQuery(query)
        return response.toDomainModel()
    }

    override suspend fun getGameDetails(gameId: Long): Game {
        val response = gameApi.getGameDetails(gameId)
        return response.toDomainModel()
    }
}