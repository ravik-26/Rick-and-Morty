package com.example.rickandmorty.domain.model

sealed class AuthState {
    class Loading : AuthState()
    object Unauthenticated : AuthState()
    data class Authenticated(val user: User) : AuthState()
    data class Error(val message: String) : AuthState()
}