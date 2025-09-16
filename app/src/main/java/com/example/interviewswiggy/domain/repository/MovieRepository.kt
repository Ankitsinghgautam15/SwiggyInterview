package com.example.interviewswiggy.domain.repository

import com.example.interviewswiggy.domain.api.RetroApi
import javax.inject.Inject

class MovieRepository @Inject constructor(
    private val retroApi: RetroApi
) {

    suspend fun getMovieList(apiKey: String, search: String, pageNo: String) =
        retroApi.getMovieList(apiKey, search, pageNo)

    suspend fun getMovieDetails(apiKey: String, imdbId: String) =
        retroApi.getMovieDetails(apiKey, imdbId)
}