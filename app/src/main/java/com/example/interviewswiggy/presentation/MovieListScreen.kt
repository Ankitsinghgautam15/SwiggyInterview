package com.example.interviewswiggy.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.interviewswiggy.domain.viewmodel.MovieListViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieListScreen(
    onMovieClick: (Int) -> Unit,
    viewModel: MovieListViewModel = hiltViewModel()
) {

    val movies by viewModel.movieList.collectAsState()

    Scaffold (
        topBar = {
            TopAppBar( title = { Text("Movie List") } )
        }
    ){  paddingValues ->

        LazyColumn (modifier = Modifier.padding(paddingValues)) {

            items(movies.search.size){ movie ->
                Card (modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    //.clickable(onMovieClick(movies.search[movie].imdbID.toInt()))
                ){
                }

                Column  (modifier = Modifier.padding(8.dp)){
                    Image(
                        painter = painterResource(id = movies.search[movie].poster.toInt()),
                        contentDescription = movies.search[movie].Title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(100.dp)
                    )

                    Spacer(modifier = Modifier.padding(16.dp))

                    Row {
                        Text(movies.search[movie].type, style = MaterialTheme.typography.titleMedium)
                        Text(movies.search[movie].Title, style = MaterialTheme.typography.titleMedium)
                    }
                    Spacer(modifier = Modifier.padding(16.dp))
                    Text(movies.search[movie].Year, style = MaterialTheme.typography.bodyMedium)
                }
                }
        }

    }
}