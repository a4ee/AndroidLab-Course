package com.example.myfirstproject.presentation.screens.thirdscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.myfirstproject.entity.Message
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale



@Composable
fun MessageInputRow(
    newMessage: String,
    onNewMessageChange: (String) -> Unit,
    onAddMessage: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = newMessage,
            onValueChange = onNewMessageChange,
            label = { Text(stringResource(R.string.label_new_message)) },
            modifier = Modifier.weight(1f),
            singleLine = true,
            placeholder = { Text(stringResource(R.string.type_your_message)) }
        )

        Button(
            onClick = onAddMessage
        ) {
            Text("Add")
        }
    }
}

@Composable
fun MessagesList(
    messages: List<Message>,
    modifier: Modifier = Modifier
) {
    if (messages.isEmpty()) {
        Text(
            text = stringResource(R.string.no_yet),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    } else {
        LazyColumn(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages.reversed()) { message ->
                MessageItem(message = message)
            }
        }
    }
}

@Composable
fun MessageItem(
    message: Message,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Text(
                text = message.content,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun ClearMessagesButton(
    onClearClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClearClick,
        modifier = modifier.fillMaxWidth(),
        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.errorContainer,
            contentColor = MaterialTheme.colorScheme.onErrorContainer
        )
    ) {
        Text(stringResource(R.string.clear_all_messages))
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
            fontSize = 14.dp.value.sp,
            color = when {
                resultMessage.contains(stringResource(R.string.error), ignoreCase = true) -> MaterialTheme.colorScheme.error
                resultMessage.contains(stringResource(R.string.success), ignoreCase = true) -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.onSurface
            },
            modifier = modifier.fillMaxWidth()
        )
    }
}

