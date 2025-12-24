package com.example.rickandmorty.data.repository

import com.example.rickandmorty.data.mapper.FirebaseUserMapper
import com.example.rickandmorty.domain.model.AuthState
import com.example.rickandmorty.domain.repository.AuthenticationRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class FirebaseAuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val userMapper: FirebaseUserMapper
) : AuthenticationRepository {

    override fun signIn(
        email: String,
        password: String
    ): Flow<AuthState> = flow {
        emit(AuthState.Loading())
        try {
            val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
            val user = userMapper.toUser(result.user)
            if (user != null) {
                emit(AuthState.Authenticated(user))
            } else {
                emit(AuthState.Unauthenticated)
            }
        } catch (e: Exception) {
            emit(AuthState.Error(e.message.toString()))
        }
    }

    override fun signUp(
        email: String,
        password: String
    ): Flow<AuthState> = flow {
        emit(AuthState.Loading())
        try {
            val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            val user = userMapper.toUser(result.user)
            if (user != null) {
                emit(AuthState.Authenticated(user))
            } else {
                emit(AuthState.Unauthenticated)
            }
        } catch (e: Exception) {
            emit(AuthState.Error(e.message.toString()))
        }
    }

    override fun logOut() {
        firebaseAuth.signOut()
    }

    override fun getCurrentUser(): Flow<AuthState> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            val user = userMapper.toUser(auth.currentUser)
            trySend(
                if (user != null) {
                    AuthState.Authenticated(user)
                } else {
                    AuthState.Unauthenticated
                }
            )
        }

        firebaseAuth.addAuthStateListener(listener)

        awaitClose {
            firebaseAuth.removeAuthStateListener(listener)
        }
    }

}

