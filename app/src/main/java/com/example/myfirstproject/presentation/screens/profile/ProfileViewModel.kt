package com.example.myfirstproject.presentation.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.AppContainer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {

    private val userRepository = AppContainer.userRepository
    private val gameRepository = AppContainer.gameRepository
    private val userId = AppContainer.getUserId()

    private val _state = MutableStateFlow(ProfileState())
    val state = _state.asStateFlow()

    init {
        loadUserInfo()
    }

    private fun loadUserInfo() {
        viewModelScope.launch {
            val user = userRepository.getUserById(userId)
            if (user != null) {
                _state.update { it.copy(email = user.email, isLoading = false) }
            }
        }
    }

    fun processCommand(command: ProfileCommand) {
        when (command) {
            is ProfileCommand.Logout -> {
                AppContainer.clearUserId()
                _state.update { it.copy(isLoggedOut = true) }
            }
            is ProfileCommand.DeleteAccount -> {
                deleteAccount()
            }
            is ProfileCommand.ShowDeleteDialog -> {
                _state.update { it.copy(showDeleteDialog = true) }
            }
            is ProfileCommand.HideDeleteDialog -> {
                _state.update { it.copy(showDeleteDialog = false) }
            }
        }
    }

    private fun deleteAccount() {
        viewModelScope.launch {
            userRepository.markAsDeleted(userId)
            gameRepository.deleteAllByUserId(userId)
            AppContainer.clearUserId()
            _state.update { it.copy(isLoggedOut = true, showDeleteDialog = false) }
        }
    }
}

data class ProfileState(
    val email: String = "",
    val isLoading: Boolean = true,
    val isLoggedOut: Boolean = false,
    val showDeleteDialog: Boolean = false
)

sealed interface ProfileCommand {
    data object Logout : ProfileCommand
    data object DeleteAccount : ProfileCommand
    data object ShowDeleteDialog : ProfileCommand
    data object HideDeleteDialog : ProfileCommand
}

