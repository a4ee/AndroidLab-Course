package com.example.myfirstproject.domain.model

data class Game(
    val id: Long,
    val name: String,
    val thumbnail: String,
    val year: Int,
    val description: String,
    val gameUrl: String,
    val genre: String
)
