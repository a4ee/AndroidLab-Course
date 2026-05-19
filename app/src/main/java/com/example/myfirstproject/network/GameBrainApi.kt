package com.example.myfirstproject.network

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GameBrainApi {

    @GET("v1/games")
    suspend fun getGamesByQuery(
        @Query("query") query: String,
    ): GameResponse

    @GET("v1/games/{id}")
    suspend fun getGameDetails(
        @Path("id") id: Long,
    ): GameDataDetails
}