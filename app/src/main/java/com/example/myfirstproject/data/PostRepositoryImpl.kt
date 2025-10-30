package com.example.myfirstproject.data

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import com.example.myfirstproject.model.Post

class PostRepositoryImpl: PostRepository {

    private val posts = mutableStateListOf<Post>()
    val postList: List<Post> get() = posts


    override fun getAllPost(): List<Post> {
        return posts
    }

    override fun addPost(title: String, content: String) {
        val post = Post(
            title,
            content)
        posts.add(post)

    }

}