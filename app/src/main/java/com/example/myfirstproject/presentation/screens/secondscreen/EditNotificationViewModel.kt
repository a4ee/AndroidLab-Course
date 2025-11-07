package com.example.myfirstproject.presentation.screens.secondscreen

import android.content.Context
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.R
import com.example.myfirstproject.data.NotificationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EditNotificationViewModel(
    val context: Context,
    private val notificationRepository: NotificationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditNotificationUiState())
    val uiState: StateFlow<EditNotificationUiState> = _uiState.asStateFlow()

    fun updateNotificationId(notificationId: String) {
        _uiState.value = _uiState.value.copy(
            notificationId = notificationId
        )
    }

    fun updateNewMessage(newMessage: String) {
        _uiState.value = _uiState.value.copy(
            newMessage = newMessage
        )
    }

    fun updateNotification() {
        val currentState = _uiState.value
        val id = currentState.notificationId.toIntOrNull()

        if (id == null || currentState.newMessage.isEmpty()) {
            _uiState.value = currentState.copy(
                resultMessage = context.getString(R.string.enter_valid_id)
            )
            return
        }

        viewModelScope.launch {
            try {
                val success = notificationRepository.updateNotification(id, currentState.newMessage)
                _uiState.value = currentState.copy(
                    resultMessage = if (success) {
                        context.getString(R.string.update_notification_success)
                    } else {
                        context.getString(R.string.notification_not_found) + "$id"
                    }
                )
            } catch (e: Exception) {
                _uiState.value = currentState.copy(
                    resultMessage = context.getString(R.string.error_update) + "${e.message}"
                )
            }
        }
    }

    fun cancelAllNotifications() {
        viewModelScope.launch {
            try {
                notificationRepository.cancelAllNotifications()
                _uiState.value = _uiState.value.copy(
                    resultMessage = context.getString(R.string.all_notification_canceled)
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    resultMessage = context.getString(R.string.canceled_error)
                )
            }
        }
    }


}
data class EditNotificationUiState(
    val notificationId: String = "",
    val newMessage: String = "",
    val resultMessage: String = ""
)