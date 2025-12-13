package com.example.rickandmorty.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.rickandmorty.ui.detail.DetailScreen
import com.example.rickandmorty.ui.list.ListScreen

@Composable
fun RickAndMortyApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = Screen.List.route,
        modifier = modifier
    ) {
        composable(Screen.List.route) {
            ListScreen(
                onItemClick = { characterId ->
                    navController.navigate(Screen.Detail.createRoute(characterId))
                }
            )
        }
        composable(
            route = Screen.Detail.route,
            arguments = Screen.Detail.navArguments
        ) {
            DetailScreen()
        }
    }
}