package com.example.rickandmorty.ui

import androidx.navigation.NavType
import androidx.navigation.navArgument

sealed class Screen(val route: String) {
    data object Login : Screen("login")
    data object List : Screen("list")
    data object Detail : Screen("detail/{characterId}") {
        val navArguments = listOf(navArgument("characterId") { type = NavType.IntType })
        fun createRoute(characterId: Int) = "detail/$characterId"
    }
}
