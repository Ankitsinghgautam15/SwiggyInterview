package com.example.interviewswiggy.domain.di

import com.example.interviewswiggy.data.MovieConstants.BASE_URL
import com.example.interviewswiggy.domain.api.RetroApi
import com.squareup.moshi.KotlinJsonAdapterFactory
import com.squareup.moshi.Moshi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MovieNetworkModule {

    @Provides
    @Singleton
    fun provideMoshi(): Moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    @Provides
    @Singleton
    fun provideOkHttpClient(): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(MoshiConverterFactory.create(provideMoshi()))
        .build()


    @Provides
    @Singleton
    fun provideRetroApi(retrofit: Retrofit): RetroApi = retrofit.create(RetroApi::class.java)
}
