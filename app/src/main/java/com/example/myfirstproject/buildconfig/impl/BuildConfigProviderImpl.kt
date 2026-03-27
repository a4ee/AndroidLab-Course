package com.example.myfirstproject.buildconfig.impl

import com.example.myfirstproject.BuildConfig
import com.example.myfirstproject.buildconfig.api.BuildConfigProvider

class BuildConfigProviderImpl: BuildConfigProvider {

    override fun getApiUrl(): String = BuildConfig.GAME_BRAIN_API_BASE_URL



}