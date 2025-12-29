package com.example.myfirstproject.domain.model

data class Game(
    val id: Long = 0,
    val title: String,
    val createYear: Int,
    val score: Int,
    val description: String
)

