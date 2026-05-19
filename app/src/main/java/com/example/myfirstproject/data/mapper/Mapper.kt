package com.example.myfirstproject.data.mapper

import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.network.GameDataDetails
import com.example.myfirstproject.network.GameResponse


fun GameResponse.toDomainModel(): List<Game> {
    return this.result.map {
            gameData ->
        Game(
            id = gameData.id ?: 0L,
            name = gameData.name ?: "",
            thumbnail = gameData.image_link ?: "",
            year = gameData.year ?: 1,
            description = gameData.discription ?: "",
            gameUrl = gameData.game_link ?: "",
            genre = gameData.genre ?: "",
        )
    }
}

fun GameDataDetails.toDomainModel(): Game {
    return Game(
        id = this.id ?: 0L,
        name = this.name ?: "",
        thumbnail = this.image_link ?: "",
        year = this.year.substring(0,4).toInt(),
        description = this.discription ?: "",
        gameUrl = this.game_link ?: "",
        genre = this.genre ?: "",
    )
}
