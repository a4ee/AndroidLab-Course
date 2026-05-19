package com.example.myfirstproject.presentation.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.domain.usecase.GetGameDetailsUsecase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel(assistedFactory = DetailsViewModel.Factory::class)
class DetailsViewModel @AssistedInject constructor(
    private val getGameDetailsUsecase: GetGameDetailsUsecase,
    @Assisted("gameId") private val gameId: Long
) : ViewModel() {
    private val _state = MutableStateFlow<DetailsState>(DetailsState.Initial)

    val state: StateFlow<DetailsState> = _state.asStateFlow()
    fun onCommand(command: DetailsCommand) {
        when (command) {
            is DetailsCommand.LoadDetails -> loadGameDetails()
        }
    }

    private fun loadGameDetails() {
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

    @AssistedFactory
    interface Factory {
        fun create(
            @Assisted(value = "gameId") gameId: Long
        ): DetailsViewModel
    }

}

sealed interface DetailsCommand {
    data object LoadDetails : DetailsCommand
}
