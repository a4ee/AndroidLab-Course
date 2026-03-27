package com.example.myfirstproject.network

import com.google.gson.annotations.SerializedName

data class GameResponse(
    @SerializedName("results")
    val result: List<GameData>
)

data class GameData(
    @SerializedName("id")
    val id: Long,
    @SerializedName("year")
    val year: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("genre")
    val genre: String,
    @SerializedName("image")
    val image_link: String,
    @SerializedName("link")
    val game_link: String,
    @SerializedName("short_description")
    val discription: String
)

data class GameDataDetails(
    @SerializedName("id")
    val id: Long,
    @SerializedName("release_date")
    val year: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("genre")
    val genre: String,
    @SerializedName("image")
    val image_link: String,
    @SerializedName("link")
    val game_link: String,
    @SerializedName("short_description")
    val discription: String
)
