package com.example.myfirstproject.viewmodel

import android.os.Message
import androidx.annotation.StringRes
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.ViewModel
import com.example.myfirstproject.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.regex.Pattern
class LoginViewModel: ViewModel() {

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email.asStateFlow()


    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()

    private val _emailError = MutableStateFlow<String?>("")
    val emailError: StateFlow<String?> = _emailError.asStateFlow()

    private val _passwordError = MutableStateFlow<String?>("")
    val passwordError: StateFlow<String?> = _passwordError.asStateFlow()

    private val _isPasswordVisible = MutableStateFlow(false)
    val isPasswordVisible: StateFlow<Boolean> = _isPasswordVisible.asStateFlow()



    fun validateEmail(email: String): Boolean {
        return when {
        email.isBlank() -> {
            _emailError.value = Status.BLANK.message
            false
        }
            !isValidateEmailFormat(email) -> {
                _emailError.value = Status.EMAIL_FORMAT_ERROR.message
                false
            }
        else ->{

            true
        }
    }
    }

    fun validatePassword(password: String): Boolean {
        return when {
            password.isBlank() -> {
                _passwordError.value = Status.EMPTY_PASSWORD.message
                false
            }
            password.length < 8 -> {
                _passwordError.value = Status.SHORT_PASSWORD.message
                false
            }
            else -> {
                true
            }
        }
    }

    fun validateAll(): Boolean{
        return (
                validateEmail(_email.value) && validatePassword(_password.value)
                )
    }

    fun updateEmail(newEmail: String) {
        _email.value = newEmail

        if (_emailError.value != null){
            _emailError.value = null
        }
    }

    fun updatePassword(newPassword: String) {
        _password.value = newPassword


        if (_passwordError.value != null){
            _emailError.value = null
        }

    }
    fun isValidateEmailFormat(email: String): Boolean{
        val emailRegex = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\$")
        return emailRegex.matcher(email).matches()
    }

    fun togglePasswordVisibility() {
        _isPasswordVisible.value = !_isPasswordVisible.value
    }



}

enum class Status(val message: String){
    BLANK("Поле не может быть пустым"),
    EMAIL_FORMAT_ERROR("Неправильный формат email"),
    EMPTY_PASSWORD("Пустой пароль"),
    SHORT_PASSWORD("Длина пароля минимум 8 символов")


}