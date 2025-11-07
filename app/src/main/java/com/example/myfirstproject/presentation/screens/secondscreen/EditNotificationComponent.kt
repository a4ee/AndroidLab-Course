package com.example.myfirstproject.presentation.screens.secondscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstproject.R


@Composable
fun NotificationIdTextField(
    notificationId: String,
    onNotificationIdChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = notificationId,
        onValueChange = onNotificationIdChange,
        label = { Text(stringResource(R.string.notification_id)) },
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(stringResource(R.string.enter_id)) }
    )
}

@Composable
fun NewMessageTextField(
    newMessage: String,
    onNewMessageChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = newMessage,
        onValueChange = onNewMessageChange,
        label = { Text(stringResource(R.string.label_new_message)) },
        modifier = modifier.fillMaxWidth(),
        singleLine = false,
        maxLines = 3
    )
}

@Composable
fun ActionButtonsRow(
    onUpdateClick: () -> Unit,
    onCancelAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Button(
            onClick = onUpdateClick,
            modifier = Modifier.weight(1f)
        ) {
            Text(stringResource(R.string.update_notification))
        }

        Spacer(modifier = Modifier.width(16.dp))

        Button(
            onClick = onCancelAllClick,
            modifier = Modifier.weight(1f)
        ) {
            Text(stringResource(R.string.cancel_all))
        }
    }
}

@Composable
fun ResultMessage(
    resultMessage: String,
    modifier: Modifier = Modifier
) {
    if (resultMessage.isNotEmpty()) {
        Text(
            text = resultMessage,
            fontSize = 14.sp,
            color = when {
                resultMessage.contains(stringResource(R.string.error)) -> MaterialTheme.colorScheme.error
                resultMessage.contains(stringResource(R.string.not_found)) -> MaterialTheme.colorScheme.error
                resultMessage.contains(stringResource(R.string.success), ignoreCase = true) -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.onSurface
            },
            modifier = modifier.fillMaxWidth()
        )
    }
}