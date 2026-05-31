package com.example.myfirstproject.di

import com.example.myfirstproject.BuildConfig
import com.example.myfirstproject.data.repository.GameRepositoryImpl
import com.example.myfirstproject.domain.repository.GameRepository
import com.example.myfirstproject.network.GameBrainApi
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
interface DataModule {

    @Binds
    @Singleton
    fun bindGameRepository(
        impl: GameRepositoryImpl
    ): GameRepository


    companion object {


        @Provides
        @Singleton
        fun provideOkHttpClient(): OkHttpClient {
            return OkHttpClient.Builder()
                .connectTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .addInterceptor { chain ->
                    val request = chain.request()
                        .newBuilder()
                        .addHeader("Authorization", value = "Bearer ${BuildConfig.API_KEY}")
                        .build()
                    chain.proceed(request)
                }
                .build()

        }

        @Provides
        @Singleton
        fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
            return Retrofit.Builder()
                .baseUrl(BuildConfig.GAME_BRAIN_API_BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }

        @Provides
        @Singleton
        fun provideGameApi(retrofit: Retrofit): GameBrainApi {
            return retrofit.create(GameBrainApi::class.java)
        }
    }



}