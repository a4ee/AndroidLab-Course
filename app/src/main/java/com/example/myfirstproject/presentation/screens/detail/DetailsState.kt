package com.example.myfirstproject.presentation.screens.detail

import com.example.myfirstproject.domain.model.Game

sealed class DetailsState {
    object Initial : DetailsState()
    object Loading : DetailsState()
    data class Success(val game: Game) : DetailsState()
    data class Error(val message: String) : DetailsState()
}