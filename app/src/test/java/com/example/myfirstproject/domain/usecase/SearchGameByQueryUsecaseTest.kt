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

class SearchGameByQueryUsecaseTest {

    private val repository: GameRepository = mockk()
    private val useCase = SearchGameByQueryUsecase(repository)

    @Test
    fun shouldCallRepositoryAndReturnCorrectList() = runTest {
        val query = "witcher"
        val expectedList = listOf(Game(
            id = 1,
            name = "The Witcher 3",
            thumbnail = "",
            year = 2015,
            description = "RPG",
            gameUrl = "",
            genre = "Action"
        ))

        coEvery { repository.searchByQuery(query) } returns expectedList

        val result = useCase(query)

        assertEquals(expectedList, result)
        coVerify(exactly = 1) { repository.searchByQuery(query) }
    }

    @Test
    fun shouldReturnEmptyListWhenRepositoryReturnsEmpty() = runTest {
        val query = "unknown_game_123"
        coEvery { repository.searchByQuery(query) } returns emptyList()

        val result = useCase(query)

        assertTrue(result.isEmpty())
        coVerify(exactly = 1) { repository.searchByQuery(query) }
    }
}
