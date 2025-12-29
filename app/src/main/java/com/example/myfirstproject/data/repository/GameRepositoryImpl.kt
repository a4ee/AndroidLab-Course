package com.example.myfirstproject.data.repository

import com.example.myfirstproject.data.local.dao.GameDao
import com.example.myfirstproject.data.local.entity.GameEntity
import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.domain.repository.GameRepository
import com.example.myfirstproject.domain.repository.SortType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GameRepositoryImpl(
    private val gameDao: GameDao
) : GameRepository {

    override fun getGames(userId: Long, sortType: SortType): Flow<List<Game>> {
        val flow = when (sortType) {
            SortType.DEFAULT -> gameDao.getGamesByUserId(userId)
            SortType.BY_TITLE -> gameDao.getGamesByUserIdSortedByTitle(userId)
            SortType.BY_YEAR -> gameDao.getGamesByUserIdSortedByYear(userId)
            SortType.BY_SCORE -> gameDao.getGamesByUserIdSortedByScore(userId)
        }
        return flow.map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun addGame(userId: Long, game: Game) {
        gameDao.insert(
            GameEntity(
                userId = userId,
                title = game.title,
                createYear = game.createYear,
                score = game.score,
                description = game.description
            )
        )
    }

    override suspend fun deleteGame(game: Game) {
        gameDao.delete(
            GameEntity(
                id = game.id,
                userId = 0,
                title = game.title,
                createYear = game.createYear,
                score = game.score,
                description = game.description
            )
        )
    }

    override suspend fun deleteAllByUserId(userId: Long) {
        gameDao.deleteAllByUserId(userId)
    }

    private fun GameEntity.toDomain(): Game = Game(
        id = id,
        title = title,
        createYear = createYear,
        score = score,
        description = description
    )
}

