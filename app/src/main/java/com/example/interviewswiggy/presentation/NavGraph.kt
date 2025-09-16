package com.example.interviewswiggy.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavGraph(navController: NavHostController = rememberNavController()){
    NavHost(navController = navController, startDestination = "movie_list") {

        composable("movie_list") {
            MovieListScreen(
                onMovieClick = { movieId ->
                    navController.navigate("movie_detail/$movieId")
                }
            )
        }

//        composable { "movie_detail/{movieId}" } { backStackEntry ->
//            val movieId = backStackEntry.arguments?.getString("movieId")
//            MovieDetailScreen(movieId = movieId)
//        }
    }
}