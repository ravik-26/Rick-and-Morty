package com.example.rickandmorty.domain.repository

import com.example.rickandmorty.domain.model.AuthState
import kotlinx.coroutines.flow.Flow

interface AuthenticationRepository {
    fun signIn(email: String, password: String): Flow<AuthState>
    fun signUp(email: String, password: String): Flow<AuthState>
    fun logOut()
    fun getCurrentUser(): Flow<AuthState>
}
