package com.example.myfirstproject.presentation.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.AppContainer
import com.example.myfirstproject.domain.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginScreenViewModel : ViewModel() {

    private val userRepository = AppContainer.userRepository

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    fun processCommand(command: LoginCommand) {
        when (command) {
            is LoginCommand.InputEmail -> {
                _state.update { it.copy(email = command.email, error = null) }
            }
            is LoginCommand.InputPassword -> {
                _state.update { it.copy(password = command.password, error = null) }
            }
            is LoginCommand.ChangePasswordVisibility -> {
                _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            }
            is LoginCommand.Login -> {
                login()
            }
        }
    }

    private fun login() {
        val email = _state.value.email.trim()
        val password = _state.value.password

        if (email.isEmpty() || password.isEmpty()) {
            _state.update { it.copy(error = "fill_all_fields") }
            return
        }

        _state.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            userRepository.login(email, password)
                .onSuccess { user ->
                    AppContainer.saveUserId(user.id)
                    if (user.isDeleted) {
                        _state.update { it.copy(isLoading = false, deletedUser = user) }
                    } else {
                        _state.update { it.copy(isLoading = false, isSuccess = true) }
                    }
                }
                .onFailure { e ->
                    _state.update { it.copy(isLoading = false, error = e.message ?: "login_error") }
                }
        }
    }

    fun clearDeletedUser() {
        _state.update { it.copy(deletedUser = null) }
    }
}

data class LoginState(
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false,
    val deletedUser: User? = null
)

sealed interface LoginCommand {
    data class InputEmail(val email: String) : LoginCommand
    data class InputPassword(val password: String) : LoginCommand
    data object ChangePasswordVisibility : LoginCommand
    data object Login : LoginCommand
}

