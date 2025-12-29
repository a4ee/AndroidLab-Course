package com.example.myfirstproject.presentation.screens.login

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfirstproject.R

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    viewModel: LoginScreenViewModel = viewModel(),
    onNavigateToRegistration: () -> Unit,
    onLoginSuccess: () -> Unit,
    onNavigateToRecovery: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess) {
            onLoginSuccess()
        }
    }

    LaunchedEffect(state.deletedUser) {
        if (state.deletedUser != null) {
            viewModel.clearDeletedUser()
            onNavigateToRecovery()
        }
    }

    Column(
        modifier = modifier
            .padding(top = 48.dp, start = 16.dp, end = 16.dp)
            .fillMaxHeight()
    ) {
        Text(
            text = stringResource(R.string.login_title),
            fontSize = 32.sp,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        Column {
            Text(
                text = stringResource(R.string.email_label),
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.primary
            )
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.email,
                onValueChange = {
                    viewModel.processCommand(LoginCommand.InputEmail(it))
                }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column {
            Text(
                text = stringResource(R.string.password_label),
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.primary
            )
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.password,
                onValueChange = {
                    viewModel.processCommand(LoginCommand.InputPassword(it))
                },
                visualTransformation = if (!state.isPasswordVisible) {
                    PasswordVisualTransformation()
                } else {
                    VisualTransformation.None
                },
                trailingIcon = {
                    Icon(
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable {
                                viewModel.processCommand(LoginCommand.ChangePasswordVisibility)
                            },
                        imageVector = Icons.Default.Check,
                        contentDescription = stringResource(R.string.show_password)
                    )
                }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (state.error != null) {
            val errorText = when (state.error) {
                "fill_all_fields" -> stringResource(R.string.fill_all_fields)
                "wrong_credentials" -> stringResource(R.string.wrong_credentials)
                "login_error" -> stringResource(R.string.login_error)
                else -> state.error!!
            }
            Text(
                text = errorText,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            modifier = Modifier.clip(CircleShape),
            onClick = {
                viewModel.processCommand(LoginCommand.Login)
            },
            enabled = !state.isLoading
        ) {
            if (state.isLoading) {
                CircularProgressIndicator()
            } else {
                Text(text = stringResource(R.string.login_button))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(
            onClick = onNavigateToRegistration,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(text = stringResource(R.string.no_account))
        }
    }
}

