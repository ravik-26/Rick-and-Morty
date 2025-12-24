package com.example.rickandmorty.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.rickandmorty.domain.model.AuthState
import com.example.rickandmorty.ui.session.SessionViewModel
import com.example.rickandmorty.ui.detail.DetailScreen
import com.example.rickandmorty.ui.list.ListScreen
import com.example.rickandmorty.ui.login.LoginScreen

@Composable
fun RickAndMortyApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    sessionViewModel: SessionViewModel = hiltViewModel()
) {
    val authState by sessionViewModel.authState.collectAsState()

    LaunchedEffect(authState) {
        if (authState is AuthState.Unauthenticated) {
            navController.navigate(Screen.Login.route) {
                popUpTo(navController.graph.id) {
                    inclusive = true
                }
                launchSingleTop = true
            }
        } else if (authState is AuthState.Authenticated) {
            navController.navigate(Screen.List.route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    inclusive = true
                }
                launchSingleTop = true
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route,
        modifier = modifier
    ) {
        composable(Screen.Login.route) {
            LoginScreen()
        }
        composable(Screen.List.route) {
            ListScreen(
                onItemClick = { characterId ->
                    navController.navigate(Screen.Detail.createRoute(characterId))
                },
                onLogoutClick = {
                    sessionViewModel.onLogoutClick()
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