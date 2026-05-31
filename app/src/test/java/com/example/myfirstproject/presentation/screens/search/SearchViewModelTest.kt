package com.example.myfirstproject.presentation.screens.search

import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.domain.usecase.SearchGameByQueryUsecase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {

    private val searchGameByQueryUsecase: SearchGameByQueryUsecase = mockk()

    private lateinit var viewModel: SearchViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = SearchViewModel(searchGameByQueryUsecase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun whenSearchGamesReturnsListThenStateIsSuccess() = runTest {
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

        viewModel.onQueryChange(query)
        coEvery { searchGameByQueryUsecase(query) } returns expectedList

        viewModel.searchGames()
        testDispatcher.scheduler.advanceUntilIdle()

        val currentState = viewModel.state.value
        assertEquals(SearchState.Success(expectedList), currentState)
    }

    @Test
    fun whenSearchGamesThrowsExceptionThenStateIsError() = runTest {
        val query = "error_query"
        val errorMessage = "Network error"

        viewModel.onQueryChange(query)
        coEvery { searchGameByQueryUsecase(query) } throws Exception(errorMessage)

        viewModel.searchGames()
        testDispatcher.scheduler.advanceUntilIdle()

        val currentState = viewModel.state.value
        assertEquals(SearchState.Error(errorMessage), currentState)
    }
}
