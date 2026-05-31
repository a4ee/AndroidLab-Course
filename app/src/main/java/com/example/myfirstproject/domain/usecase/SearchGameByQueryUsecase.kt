package com.example.myfirstproject.domain.usecase

import android.util.Log
import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.domain.repository.GameRepository
import com.google.gson.internal.GsonBuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import javax.inject.Inject

class SearchGameByQueryUsecase @Inject constructor(
    private val gameRepository: GameRepository
){

    suspend operator fun invoke(query: String) : List<Game> {
        Log.d("SearchGameByQueryUsecase", "invoke: $query")
        return withContext(Dispatchers.IO){
            gameRepository.searchByQuery(query)

        }
    }
}