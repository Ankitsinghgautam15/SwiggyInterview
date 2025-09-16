package com.example.interviewswiggy.data.response

import kotlinx.serialization.Serializable

data class MovieResponse (
    val search: List<Search>,
    val totalResults: String? = "",
    val Response: String? = ""
)

data class Search (
    val Title: String,
    val Year: String,
    val imdbID: String,
    val type: String,
    val poster: String
)