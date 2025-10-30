package com.example.myfirstproject.screen.firstscreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.myfirstproject.Keys
import com.example.myfirstproject.R
import com.example.myfirstproject.navigation.JetpackNavigationIds
import com.example.myfirstproject.viewmodel.LoginViewModel

@Composable
fun FirstScreen(
    navController: NavHostController,
    viewModel: LoginViewModel = viewModel()
){
    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val isPasswordVisible by viewModel.isPasswordVisible.collectAsState()
    val passwordError by viewModel.passwordError.collectAsState()
    val emailError by viewModel.emailError.collectAsState()

    Scaffold(
        floatingActionButton =  {
            Button(onClick = {
                if (viewModel.validateAll()){
                    navController.navigate(route ="${JetpackNavigationIds.SecondScreen.destination}?${Keys.PROFILE_EMAIL}=${email}")
                }
            },modifier = Modifier
                .fillMaxWidth().padding(16.dp).imePadding())
            {
                Text(text = stringResource(R.string.post_button))}
        },
        floatingActionButtonPosition = FabPosition.Center
    ) {
        paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)) {
            OutlinedTextField(value = email,
                onValueChange = {
                    text -> viewModel.updateEmail(text)
            }, modifier = Modifier.
                fillMaxWidth() ,
                label = {Text(stringResource(R.string.email))}
                ,
                supportingText = {
                    if (emailError != null) {
                        Text(
                            text = emailError!!,
                        )
                    }
                }, singleLine = true,)
            OutlinedTextField(
                value = password,
                onValueChange = { text ->
                    viewModel.updatePassword(text)
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Пароль") },
                supportingText = {
                    if (passwordError != null) {
                        Text(
                            text = passwordError!!,
                        )
                    }
                    }
                ,
                visualTransformation = if (isPasswordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                trailingIcon = {
                    IconButton(onClick = viewModel::togglePasswordVisibility) {
                        Icon(
                            imageVector = if (isPasswordVisible) {
                                Icons.Default.Close
                            } else {
                                Icons.Default.Check
                            },
                            contentDescription = if (isPasswordVisible) {
                                "Скрыть пароль"
                            } else {
                                "Показать пароль"
                            }
                        )
                    }
                },
                singleLine = true
            )



        }
    }
}