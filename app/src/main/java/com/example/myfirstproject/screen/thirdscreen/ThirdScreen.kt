package com.example.myfirstproject.screen.thirdscreen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.myfirstproject.R
import com.example.myfirstproject.data.PostRepository
import com.example.myfirstproject.data.PostRepositoryImpl
import com.example.myfirstproject.viewmodel.PostViewModel

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun ThirdScreen(
    navController: NavHostController,
    postViewModel: PostViewModel

){

    val title = remember { mutableStateOf("") }
    val content = remember { mutableStateOf("") }
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        verticalArrangement = Arrangement.Center) {
        Text(text = stringResource(R.string.create_post), fontSize = 35.sp)
        Text(stringResource(R.string.title), modifier = Modifier.padding(10.dp))
        TextField(value = title.value, onValueChange = {text -> title.value = text},
            modifier = Modifier.fillMaxWidth()
                .padding(10.dp))
        Text(stringResource(R.string.content), modifier = Modifier.padding(10.dp))
        TextField(value =content.value, onValueChange = {text -> content.value = text},
            modifier = Modifier.fillMaxWidth().padding(16.dp))
        Button(onClick = {
            if (postViewModel.checkContent(title.value)){
                postViewModel.addPost(title.value,content.value)
                navController.popBackStack()
            }
        }, modifier = Modifier.padding(32.dp)) {Text(stringResource(R.string.create_post_button))}
    }
}