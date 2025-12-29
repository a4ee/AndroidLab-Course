package com.example.myfirstproject.presentation.screens.recovery

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.AppContainer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AccountRecoveryViewModel : ViewModel() {

    private val userRepository = AppContainer.userRepository
    private val gameRepository = AppContainer.gameRepository
    private val userId = AppContainer.getUserId()

    private val _state = MutableStateFlow(AccountRecoveryState())
    val state = _state.asStateFlow()

    init {
        loadUserInfo()
    }

    private fun loadUserInfo() {
        viewModelScope.launch {
            val user = userRepository.getUserById(userId)
            if (user != null && user.deletionDate != null) {
                val daysLeft = 7 - ((System.currentTimeMillis() - user.deletionDate) / (24 * 60 * 60 * 1000)).toInt()
                _state.update {
                    it.copy(
                        email = user.email,
                        daysLeft = daysLeft.coerceAtLeast(0),
                        isLoading = false
                    )
                }
            }
        }
    }

    fun processCommand(command: AccountRecoveryCommand) {
        when (command) {
            is AccountRecoveryCommand.RestoreAccount -> {
                restoreAccount()
            }
            is AccountRecoveryCommand.DeletePermanently -> {
                deletePermanently()
            }
        }
    }

    private fun restoreAccount() {
        viewModelScope.launch {
            userRepository.restoreAccount(userId)
            _state.update { it.copy(isRestored = true) }
        }
    }

    private fun deletePermanently() {
        viewModelScope.launch {
            gameRepository.deleteAllByUserId(userId)
            userRepository.deleteAccountPermanently(userId)
            AppContainer.clearUserId()
            _state.update { it.copy(isDeleted = true) }
        }
    }
}

data class AccountRecoveryState(
    val email: String = "",
    val daysLeft: Int = 0,
    val isLoading: Boolean = true,
    val isRestored: Boolean = false,
    val isDeleted: Boolean = false
)

sealed interface AccountRecoveryCommand {
    data object RestoreAccount : AccountRecoveryCommand
    data object DeletePermanently : AccountRecoveryCommand
}

