package com.example.interviewswiggy.domain.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interviewswiggy.data.MovieConstants
import com.example.interviewswiggy.data.response.MovieResponse
import com.example.interviewswiggy.domain.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieListViewModel @Inject constructor(private  val movieRepository: MovieRepository) : ViewModel() {

    private val _movieList = MutableStateFlow<MovieResponse>(MovieResponse(search = emptyList()))
    val movieList : StateFlow<MovieResponse> = _movieList

    init{
        getMovieList("John wick")
    }

    fun getMovieList(searchValue: String){
        viewModelScope.launch {
            try {
                val response =
                    movieRepository.getMovieList(apiKey = MovieConstants.API_KEY, search = searchValue, pageNo = "1")
                _movieList.value = response.body()!!
            }catch (e: Exception){
                e.message?.let {
                    Log.e("MovieListViewModel", it)
                }
            }
        }
    }
}