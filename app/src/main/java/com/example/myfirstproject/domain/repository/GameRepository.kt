package com.example.myfirstproject.domain.repository

import com.example.myfirstproject.domain.model.Game

interface GameRepository {

    suspend fun searchByQuery(query: String): List<Game>
    suspend fun getGameDetails(gameId: Long): Game

}