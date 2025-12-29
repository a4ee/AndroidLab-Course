package com.example.myfirstproject.presentation.screens.gamelist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.AppContainer
import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.domain.repository.SortType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameListViewModel : ViewModel() {

    private val gameRepository = AppContainer.gameRepository
    private val userId = AppContainer.getUserId()

    private val _state = MutableStateFlow(GameListState())
    val state = _state.asStateFlow()

    init {
        loadGames()
    }

    fun processCommand(command: GameListCommand) {
        when (command) {
            is GameListCommand.ChangeSortType -> {
                _state.update { it.copy(sortType = command.sortType, showSortSheet = false) }
                loadGames()
            }
            is GameListCommand.ShowSortSheet -> {
                _state.update { it.copy(showSortSheet = true) }
            }
            is GameListCommand.HideSortSheet -> {
                _state.update { it.copy(showSortSheet = false) }
            }
            is GameListCommand.DeleteGame -> {
                deleteGame(command.game)
            }
        }
    }

    private fun loadGames() {
        viewModelScope.launch {
            gameRepository.getGames(userId, _state.value.sortType).collect { games ->
                _state.update { it.copy(games = games, isLoading = false) }
            }
        }
    }

    private fun deleteGame(game: Game) {
        viewModelScope.launch {
            gameRepository.deleteGame(game)
        }
    }
}

data class GameListState(
    val games: List<Game> = emptyList(),
    val isLoading: Boolean = true,
    val sortType: SortType = SortType.DEFAULT,
    val showSortSheet: Boolean = false
)

sealed interface GameListCommand {
    data class ChangeSortType(val sortType: SortType) : GameListCommand
    data object ShowSortSheet : GameListCommand
    data object HideSortSheet : GameListCommand
    data class DeleteGame(val game: Game) : GameListCommand
}

