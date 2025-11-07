package com.example.myfirstproject.presentation.screens.firstscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstproject.R
import com.example.myfirstproject.entity.NotificationPriority


@Composable
fun TitleTextField(
    title: String,
    titleError: Boolean,
    onValueChange:(String) -> Unit,
    modifier: Modifier = Modifier
){
    OutlinedTextField(
        value = title,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        label  = {Text(stringResource(R.string.title_label))},
        isError = titleError,
        supportingText = {
            if (titleError){
                Text(stringResource(R.string.empty_title))
            }
        }
    )
}


@Composable
fun MessageTextField(
    message: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
){
    OutlinedTextField(
        value = message,
        onValueChange = onValueChange,
        label = {Text(stringResource(R.string.content_label))},
        modifier = modifier.fillMaxWidth(),
        singleLine = false,
        maxLines = 3
    )

}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PriorityDropdown(
    priority: NotificationPriority,
    isExpanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onPrioritySelected: (NotificationPriority) -> Unit,
    modifier: Modifier = Modifier
) {
    ExposedDropdownMenuBox(
        expanded = isExpanded,
        onExpandedChange = onExpandedChange,
        modifier = modifier
    ) {
        OutlinedTextField(
            value = priority.name,
            onValueChange = {},
            label = { Text(stringResource(R.string.notification_priority)) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(),
            readOnly = true,
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded)
            }
        )

        ExposedDropdownMenu(
            expanded = isExpanded,
            onDismissRequest = { onExpandedChange(false) }
        ) {
            NotificationPriority.entries.forEach { priorityOption ->
                DropdownMenuItem(
                    text = { Text(priorityOption.name) },
                    onClick = {
                        onPrioritySelected(priorityOption)
                        onExpandedChange(false)
                    }
                )
            }
        }
    }
}

@Composable
fun ExpandableSwitch(
    modifier: Modifier = Modifier,
    isExpandable: Boolean,
    onExpandableChanged: (Boolean) -> Unit,
    enabled: Boolean = true
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.expandable_text),
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = isExpandable,
            onCheckedChange = onExpandableChanged,
            enabled = enabled
        )
    }
}

@Composable
fun OpenAppSwitch(
    onOpenAppChanged: (Boolean) -> Unit,
    shouldOpenApp: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.open_app),
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = shouldOpenApp,
            onCheckedChange = onOpenAppChanged
        )
    }
}

@Composable
fun ReplyActionSwitch(
    modifier: Modifier = Modifier,
    hasReplyAction: Boolean,
    onReplyActionChanged: (Boolean) -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.reply_action),
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = hasReplyAction,
            onCheckedChange = onReplyActionChanged
        )
    }
}


@Composable
fun CreateNotificationButton(
    onCreateNotification: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onCreateNotification,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
    ) {
        Text(stringResource(R.string.create_notification), style = MaterialTheme.typography.titleMedium)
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
            color = if (resultMessage.contains(stringResource(R.string.error))) {
                MaterialTheme.colorScheme.error
            } else {
                MaterialTheme.colorScheme.primary
            },
            modifier = modifier.fillMaxWidth()
        )
    }
}