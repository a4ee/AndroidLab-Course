package com.example.myfirstproject.domain.usecase

import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.domain.repository.GameRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetGameDetailsUsecaseTest {

    private val repository: GameRepository = mockk()
    private val useCase = GetGameDetailsUsecase(repository)

    @Test
    fun shouldCallRepositoryAndReturnGameDetails() = runTest {
        val gameId = 1L
        val expectedGame = Game(
            id = gameId,
            name = "The Witcher 3",
            thumbnail = "",
            year = 2015,
            description = "RPG",
            gameUrl = "",
            genre = "Action"
        )

        coEvery { repository.getGameDetails(gameId) } returns expectedGame

        val result = useCase(gameId)

        assertTrue(result.isSuccess)
        assertEquals(expectedGame, result.getOrNull())
        coVerify(exactly = 1) { repository.getGameDetails(gameId) }
    }
}
