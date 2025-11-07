package com.example.myfirstproject.presentation.screens.thirdscreen

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.R
import com.example.myfirstproject.data.MessageRepository
import com.example.myfirstproject.entity.Message
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MessageScreenViewModel(
    val context: Context
): ViewModel() {

    val _uiState = MutableStateFlow(MessageState())
    val uiState: StateFlow<MessageState> = _uiState.asStateFlow()



    init {
        loadMessages()
    }
    fun updateMessage(message: String){
        _uiState.value = _uiState.value.copy(
            message=message
        )

    }

    fun addMessage(){
        val currentState = _uiState.value

        if (currentState.message.isNotEmpty()){
            viewModelScope.launch {
                try {
                    val newMessage = Message(
                        id = System.currentTimeMillis().toInt(),
                        content = currentState.message
                    )
                    MessageRepository.addMessage(newMessage)

                    _uiState.value = currentState.copy(
                        message = "",
                        resultMessage = context.getString(R.string.message_add_success)
                    )
                }

                catch (e: Exception){
                    _uiState.value = currentState.copy(
                        resultMessage = context.getString(R.string.error_add_message) + "${e.message}"
                    )

                }
            }
        }
        else{
            _uiState.value = currentState.copy(
                resultMessage = context.getString(R.string.text_message)
            )
        }
    }
    fun clearMessages() {
        viewModelScope.launch {
            try {
                MessageRepository.clearMessages()
                _uiState.value = _uiState.value.copy(
                    resultMessage = context.getString(R.string.all_messages_cleared)
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    resultMessage =context.getString(R.string.error_cleaning_message)  + "${e.message}"
                )
            }
        }
    }

    private fun loadMessages() {
        viewModelScope.launch {
            MessageRepository.messages.collect { messages ->
                _uiState.value = _uiState.value.copy(
                    messageList = messages.sortedBy { it.timestamp }
                )
            }
        }
    }
}


data class MessageState(
    val message: String = "",
    val messageList: List<Message> = emptyList(),
    val resultMessage: String = ""
    )