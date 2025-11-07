package com.example.myfirstproject.presentation.screens.firstscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfirstproject.R
import com.example.myfirstproject.data.NotificationRepository
import com.example.myfirstproject.notiffication.AppNotificationManager


@Composable
fun SettingsScreen(
    notificationManager: AppNotificationManager,
    notificationRepository: NotificationRepository
) {
    val context = LocalContext.current


    val viewModel: SettingsScreenViewModel = viewModel(
        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return SettingsScreenViewModel(context, notificationRepository,) as T
            }
        }
    )


    val uiState = viewModel.uiState.collectAsState().value

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.notification_settings),
                style = MaterialTheme.typography.headlineMedium
            )
            TitleTextField(
                title = uiState.title,
                titleError = uiState.titleError,
                onValueChange = viewModel::updateTitle
            )

            MessageTextField(
                message = uiState.message,
                onValueChange = viewModel::updateMessage
            )

            PriorityDropdown(
                priority = uiState.priority,
                isExpanded = uiState.isPriorityExpanded,
                onExpandedChange = viewModel::updatePriorityExpanded,
                onPrioritySelected = viewModel::updatePriority
            )
            ExpandableSwitch(
                isExpandable = uiState.isExpandable,
                onExpandableChanged = viewModel::updateExpandable,
            )

            OpenAppSwitch(
                shouldOpenApp = uiState.openAppOnClick,
                onOpenAppChanged = viewModel::updateOpenAppOnClick
            )

            ReplyActionSwitch(
                hasReplyAction = uiState.addReplyAction,
                onReplyActionChanged = viewModel::updateAddReplyAction
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))

            CreateNotificationButton(
                onCreateNotification = viewModel::createNotification
            )

            ResultMessage(
                resultMessage = uiState.resultMessage
            )
        }
    }


}

