package com.example.interviewswiggy.domain.api

import com.example.interviewswiggy.data.response.MovieDetailResponse
import com.example.interviewswiggy.data.response.MovieResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface RetroApi {

    @GET
    fun getMovieList(
        @Query("apikey") apiKey: String,
        @Query("s") searchValue: String,
        @Query ("page") pageNumber: String
    ): Response<MovieResponse>

    @GET
    fun getMovieDetails(
        @Query("apikey") apiKey: String,
        @Query("imdbId") imdbId: String
    ): Response<MovieDetailResponse>
}


