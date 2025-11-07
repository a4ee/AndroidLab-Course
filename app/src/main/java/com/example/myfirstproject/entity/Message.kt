package com.example.myfirstproject.entity

import java.sql.Timestamp

data class Message(
    val id: Int,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)
