package com.example.myfirstproject.presentation.screens.search

import com.example.myfirstproject.domain.model.Game

sealed class SearchState {
    object Idle : SearchState()
    object Loading : SearchState()
    data class Success(val games: List<Game>) : SearchState()
    data class Error(val message: String) : SearchState()
}