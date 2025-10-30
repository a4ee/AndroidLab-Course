package com.example.myfirstproject.data

import com.example.myfirstproject.model.Post

interface PostRepository {

    fun getAllPost(): List<Post>

    fun addPost(title: String, content: String)
}