package com.example.myfirstproject.domain.usecase

import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.domain.repository.GameRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GetGameDetailsUsecase @Inject constructor(
    private val gameRepository: GameRepository
) {
    suspend operator fun invoke(gameId: Long): Result<Game> = withContext(Dispatchers.IO) {
        try {
            val gameDetails = gameRepository.getGameDetails(gameId)
            Result.success(gameDetails)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
