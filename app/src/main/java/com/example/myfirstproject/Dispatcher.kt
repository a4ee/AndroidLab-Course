package com.example.myfirstproject

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

enum class Dispatcher{
    DEFAULT,
    IO,
    MAIN;

    fun toCoroutineDispatcher(): CoroutineDispatcher{
        return when(this){
            DEFAULT -> Dispatchers.Default
            IO -> Dispatchers.IO
            MAIN -> Dispatchers.Main
        }
    }
}
