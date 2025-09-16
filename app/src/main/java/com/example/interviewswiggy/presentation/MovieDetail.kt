package com.example.interviewswiggy.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import com.example.interviewswiggy.domain.viewmodel.MovieDetailViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MovieDetailScreen(
    movieId: String,
    viewModel: MovieDetailViewModel
){

    val movieDetail by viewModel.detailState.collectAsState()

    LaunchedEffect(movieId) {
        viewModel.fetchMovieDetail(movieId)
    }
    movieDetail?.let {
        Scaffold (topBar = {
            TopAppBar(title = { Text(it.Title) })
        }){ paddingValues ->
            Column(modifier = Modifier.padding(paddingValues)
                .padding(16.dp)) {
                Text(text = movieDetail?.Title ?: "")
                Text(text = movieDetail?.Plot ?: "")
            }
        }
    }

}