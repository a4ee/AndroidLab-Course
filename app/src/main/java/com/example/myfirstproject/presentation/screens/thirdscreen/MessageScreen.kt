package com.example.myfirstproject.presentation.screens.thirdscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfirstproject.R
import com.example.myfirstproject.data.MessageRepository
@Composable
fun MessageScreen(
){

    val context = LocalContext.current

    val viewModel: MessageScreenViewModel = viewModel(
        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return MessageScreenViewModel(context) as T
            }
        }
    )

    val uiState = viewModel.uiState.collectAsState().value
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.user_message),
                style = MaterialTheme.typography.headlineMedium
            )
            MessageInputRow(
                newMessage = uiState.message,
                onNewMessageChange = viewModel::updateMessage,
                onAddMessage = viewModel::addMessage
            )

            ResultMessage(
                resultMessage = uiState.resultMessage
            )

            Spacer(modifier = Modifier.height(8.dp))

            MessagesList(
                messages = uiState.messageList,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            ClearMessagesButton(
                onClearClick = viewModel::clearMessages
            )
        }
    }
}
