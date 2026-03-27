package com.example.myfirstproject.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.domain.usecase.GetGameDetailsUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class DetailsState {
    object Initial : DetailsState()
    object Loading : DetailsState()
    data class Success(val game: Game) : DetailsState()
    data class Error(val message: String) : DetailsState()
}

sealed interface DetailsCommand {
    data class LoadDetails(val gameId: Long) : DetailsCommand
}

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getGameDetailsUsecase: GetGameDetailsUsecase
) : ViewModel() {

    private val _state = MutableStateFlow<DetailsState>(DetailsState.Initial)
    val state: StateFlow<DetailsState> = _state.asStateFlow()

    fun onCommand(command: DetailsCommand) {
        when (command) {
            is DetailsCommand.LoadDetails -> loadGameDetails(command.gameId)
        }
    }

    private fun loadGameDetails(gameId: Long) {
        viewModelScope.launch {
            _state.value = DetailsState.Loading
            val result = getGameDetailsUsecase(gameId)

            result.fold(
                onSuccess = { game ->
                    _state.value = DetailsState.Success(game)
                },
                onFailure = { error ->
                    _state.value = DetailsState.Error(error.localizedMessage ?: "Unknown error")
                }
            )
        }
    }
}
