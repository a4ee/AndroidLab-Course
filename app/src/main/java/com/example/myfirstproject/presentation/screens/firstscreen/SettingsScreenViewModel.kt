package com.example.myfirstproject.presentation.screens.firstscreen


import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.R
import com.example.myfirstproject.data.NotificationRepository
import com.example.myfirstproject.entity.NotificationPriority
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SettingsScreenViewModel(
    private val context: Context,
    private val notificationRepository: NotificationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    // Actions
    fun updateTitle(title: String) {
        _uiState.value = _uiState.value.copy(
            title = title,
            titleError = title.isEmpty()
        )
    }

    fun updateMessage(message: String) {
        _uiState.value = _uiState.value.copy(
            message = message,
            isExpandableEnabled = message.isNotEmpty()
        )
        if (message.isEmpty()) {
            updateExpandable(false)
        }
    }

    fun updateExpandable(isExpandable: Boolean) {
        _uiState.value = _uiState.value.copy(
            isExpandable = isExpandable
        )
    }

    fun updatePriority(priority: NotificationPriority) {
        _uiState.value = _uiState.value.copy(
            priority = priority
        )
    }

    fun updateOpenAppOnClick(openAppOnClick: Boolean) {
        _uiState.value = _uiState.value.copy(
            openAppOnClick = openAppOnClick
        )
    }

    fun updateAddReplyAction(addReplyAction: Boolean) {
        _uiState.value = _uiState.value.copy(
            addReplyAction = addReplyAction
        )
    }

    fun updatePriorityExpanded(isExpanded: Boolean) {
        _uiState.value = _uiState.value.copy(
            isPriorityExpanded = isExpanded
        )
    }

    fun createNotification() {
        val currentState = _uiState.value
        if (currentState.title.isEmpty()) {
            _uiState.value = currentState.copy(
                titleError = true,
                resultMessage = context.getString(R.string.enter_title)
            )
            return
        }

        viewModelScope.launch {
            try {
                val id = notificationRepository.createNotification(
                    title = currentState.title,
                    content = currentState.message,
                    priority = currentState.priority,
                    isExpandable = currentState.isExpandable && currentState.message.isNotEmpty(),
                    shouldOpenApp = currentState.openAppOnClick,
                    hasReplyAction = currentState.addReplyAction
                )

                _uiState.value = currentState.copy(
                    resultMessage = context.getString(R.string.is_create_notification) + "$id",
                    title = "",
                    message = "",
                    isExpandable = false,
                    priority = NotificationPriority.MEDIUM,
                    openAppOnClick = false,
                    addReplyAction = false,
                    titleError = false,
                    isExpandableEnabled = false
                )

            } catch (e: Exception) {
                _uiState.value = currentState.copy(
                    resultMessage = context.getString(R.string.error_create_notification) + "${e.message}"
                )
            }
        }
    }

}

data class SettingsUiState(
    val title: String = "",
    val message: String = "",
    val isExpandable: Boolean = false,
    val priority: NotificationPriority = NotificationPriority.MEDIUM,
    val openAppOnClick: Boolean = false,
    val addReplyAction: Boolean = false,
    val titleError: Boolean = false,
    val isExpandableEnabled: Boolean = false,
    val isPriorityExpanded: Boolean = false,
    val resultMessage: String = ""
)