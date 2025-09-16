package com.example.interviewswiggy.domain.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interviewswiggy.data.MovieConstants
import com.example.interviewswiggy.data.response.MovieDetailResponse
import com.example.interviewswiggy.domain.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel(){
    private val _detailState = MutableStateFlow<MovieDetailResponse?>(null)
    val detailState: StateFlow<MovieDetailResponse?> = _detailState.asStateFlow()

    fun fetchMovieDetail(imdbId: String){
        viewModelScope.launch {
        try {
            val res = repository.getMovieDetails(apiKey = MovieConstants.API_KEY, imdbId = imdbId)
            _detailState.value = res.body()
        }     catch (e: Exception) {
            e.printStackTrace()
        }
        }
    }

}