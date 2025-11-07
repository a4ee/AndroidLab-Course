package com.example.myfirstproject.presentation.screens.secondscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfirstproject.R
import com.example.myfirstproject.data.NotificationRepository
import com.example.myfirstproject.notiffication.AppNotificationManager
@Composable
fun EditNotificationScreen(notificationManager: AppNotificationManager,notificationRepository: NotificationRepository){
    val context = LocalContext.current



    val viewModel: EditNotificationViewModel = viewModel(
        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return EditNotificationViewModel(context,notificationRepository) as T
            }
        }
    )

    val uiState = viewModel.uiState.collectAsState().value


    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.edit_notification),
                style = MaterialTheme.typography.headlineMedium
            )
            NotificationIdTextField(
                notificationId = uiState.notificationId,
                onNotificationIdChange = viewModel::updateNotificationId
            )

            NewMessageTextField(
                newMessage = uiState.newMessage,
                onNewMessageChange = viewModel::updateNewMessage
            )

            ActionButtonsRow(
                onUpdateClick = viewModel::updateNotification,
                onCancelAllClick = viewModel::cancelAllNotifications
            )


            Spacer(modifier = Modifier.height(16.dp))

            ResultMessage(
                resultMessage = uiState.resultMessage
            )
        }
    }
}