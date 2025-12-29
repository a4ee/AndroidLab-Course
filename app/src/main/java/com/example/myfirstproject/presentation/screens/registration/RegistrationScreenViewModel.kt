package com.example.myfirstproject.presentation.screens.registration

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.AppContainer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegistrationScreenViewModel : ViewModel() {

    private val userRepository = AppContainer.userRepository

    private val _state = MutableStateFlow(RegistrationState())
    val state = _state.asStateFlow()

    fun processCommand(command: RegistrationCommand) {
        when (command) {
            is RegistrationCommand.InputEmail -> {
                _state.update { it.copy(email = command.email, error = null) }
            }
            is RegistrationCommand.InputPassword -> {
                _state.update { it.copy(password = command.password, error = null) }
            }
            is RegistrationCommand.CreateAccount -> {
                createAccount()
            }
            is RegistrationCommand.ChangeVisiblePassword -> {
                _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            }
        }
    }

    private fun createAccount() {
        val email = _state.value.email.trim()
        val password = _state.value.password

        if (email.isEmpty() || password.isEmpty()) {
            _state.update { it.copy(error = "fill_all_fields") }
            return
        }

        if (password.length < 6) {
            _state.update { it.copy(error = "password_min_length") }
            return
        }

        _state.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            userRepository.register(email, password)
                .onSuccess { user ->
                    AppContainer.saveUserId(user.id)
                    _state.update { it.copy(isLoading = false, isSuccess = true) }
                }
                .onFailure { e ->
                    _state.update { it.copy(isLoading = false, error = e.message ?: "registration_error") }
                }
        }
    }
}

data class RegistrationState(
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false
)

sealed interface RegistrationCommand {
    data class InputEmail(val email: String) : RegistrationCommand
    data class InputPassword(val password: String) : RegistrationCommand
    data object CreateAccount : RegistrationCommand

    data object ChangeVisiblePassword : RegistrationCommand
}