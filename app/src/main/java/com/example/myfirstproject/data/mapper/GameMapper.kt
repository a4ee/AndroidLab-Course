package com.example.myfirstproject.data.mapper

import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.network.GameData
import com.example.myfirstproject.network.GameResponse

class GameMapper {

    fun map(input: GameResponse): List<Game> {
        return input.result.map {
            gameData ->
                Game(
                    id = gameData.id,
                    name = gameData.name,
                    thumbnail = gameData.image_link,
                    year = gameData.year,
                    description = gameData.discription,
                    gameUrl = gameData.game_link,
                    genre = gameData.genre,
                )
        }
    }
}