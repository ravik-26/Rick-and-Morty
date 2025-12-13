package com.example.rickandmorty.data.repository

import com.example.rickandmorty.data.mapper.toCharacter
import com.example.rickandmorty.data.network.ApiService
import com.example.rickandmorty.domain.model.Character
import com.example.rickandmorty.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : CharacterRepository {
    override fun getAllCharacters(): Flow<List<Character>> = flow {
        val characters = apiService.getAllCharacters()
        emit(characters.results.map { it.toCharacter() })
    }

    override fun getCharacter(id: Int): Flow<Character> = flow {
        val character = apiService.getCharacter(id)
        emit(character.toCharacter())
    }
}