package com.example.myfirstproject.viewmodel

import androidx.lifecycle.ViewModel
import com.example.myfirstproject.data.PostRepositoryImpl
import com.example.myfirstproject.model.Post

class PostViewModel: ViewModel() {
    private val postRepository = PostRepositoryImpl()
    val posts = postRepository.postList


    fun addPost(title:String, content:String){
        postRepository.addPost(title,content)
    }

    fun checkContent(title: String): Boolean{
        return (title.isNotBlank())
    }

    fun getAllPosts(): List<Post>{
        return posts
    }
}