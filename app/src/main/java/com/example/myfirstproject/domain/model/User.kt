package com.example.myfirstproject.domain.model

data class User(
    val id: Long = 0,
    val email: String,
    val isDeleted: Boolean = false,
    val deletionDate: Long? = null
)

