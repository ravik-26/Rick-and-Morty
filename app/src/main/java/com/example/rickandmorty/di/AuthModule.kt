package com.example.rickandmorty.di

import com.example.rickandmorty.data.mapper.FirebaseUserMapper
import com.example.rickandmorty.data.repository.FirebaseAuthRepositoryImpl
import com.example.rickandmorty.domain.repository.AuthenticationRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AuthModule {
    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun bindFirebaseAuthRepository(
        firebaseAuth: FirebaseAuth,
        userMapper: FirebaseUserMapper
    ): AuthenticationRepository {
        return FirebaseAuthRepositoryImpl(firebaseAuth, userMapper)
    }
}