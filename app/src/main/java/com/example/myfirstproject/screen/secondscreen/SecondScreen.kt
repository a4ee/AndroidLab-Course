package com.example.myfirstproject.screen.secondscreen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.myfirstproject.R
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.myfirstproject.model.Post
import com.example.myfirstproject.navigation.JetpackNavigationIds
import com.example.myfirstproject.viewmodel.PostViewModel


@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun SecondScreen(
    email: String,
    navController: NavHostController,
    postViewModel: PostViewModel
){
    Scaffold(floatingActionButton =
        {
            Button(onClick = {
        navController.navigate(route = JetpackNavigationIds.ThirdScreen.destination)
    },
        modifier = Modifier.padding(16.dp)
        .fillMaxWidth()) {Text(text = stringResource(R.string.to_third_screen))}},
        floatingActionButtonPosition = FabPosition.Center
    ){
        paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp)) {
            Text(
                text = email,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            if (postViewModel.posts.isEmpty()) {
                Text(
                    text = stringResource(R.string.empty_post),
                    modifier = Modifier.padding(32.dp)
                )
            } else {
                LazyColumn {
                    items(postViewModel.posts) { post ->
                        Post(post = post)
                        Spacer(modifier = Modifier.height(8.dp))

                    }
                }

            }
        }

    }
}

@Composable
fun Post(post: Post){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = post.title,
                fontSize = 25.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            if (post.content.isNotBlank()) {
                Text(
                    text = post.content,
                )
            }
        }
    }
}