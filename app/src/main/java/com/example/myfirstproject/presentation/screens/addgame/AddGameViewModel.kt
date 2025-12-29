package com.example.myfirstproject.presentation.screens.addgame

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.AppContainer
import com.example.myfirstproject.domain.model.Game
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddGameViewModel : ViewModel() {

    private val gameRepository = AppContainer.gameRepository
    private val userId = AppContainer.getUserId()

    private val _state = MutableStateFlow(AddGameState())
    val state = _state.asStateFlow()

    fun processCommand(command: AddGameCommand) {
        when (command) {
            is AddGameCommand.InputTitle -> {
                _state.update { it.copy(title = command.title, error = null) }
            }
            is AddGameCommand.InputYear -> {
                _state.update { it.copy(year = command.year, error = null) }
            }
            is AddGameCommand.InputScore -> {
                _state.update { it.copy(score = command.score, error = null) }
            }
            is AddGameCommand.InputDescription -> {
                _state.update { it.copy(description = command.description) }
            }
            is AddGameCommand.SaveGame -> {
                saveGame()
            }
        }
    }

    private fun saveGame() {
        val title = _state.value.title.trim()
        val yearStr = _state.value.year
        val scoreStr = _state.value.score

        if (title.isEmpty()) {
            _state.update { it.copy(error = "enter_game_title") }
            return
        }

        val year = yearStr.toIntOrNull()
        if (year == null || year < 1970 || year > 2025) {
            _state.update { it.copy(error = "enter_valid_year") }
            return
        }

        val score = scoreStr.toIntOrNull()
        if (score == null || score < 1 || score > 10) {
            _state.update { it.copy(error = "enter_valid_score") }
            return
        }

        _state.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            val game = Game(
                title = title,
                createYear = year,
                score = score,
                description = _state.value.description.trim()
            )
            gameRepository.addGame(userId, game)
            _state.update { it.copy(isLoading = false, isSuccess = true) }
        }
    }
}

data class AddGameState(
    val title: String = "",
    val year: String = "",
    val score: String = "",
    val description: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false
)

sealed interface AddGameCommand {
    data class InputTitle(val title: String) : AddGameCommand
    data class InputYear(val year: String) : AddGameCommand
    data class InputScore(val score: String) : AddGameCommand
    data class InputDescription(val description: String) : AddGameCommand
    data object SaveGame : AddGameCommand
}

