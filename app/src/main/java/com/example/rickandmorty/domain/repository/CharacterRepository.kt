package com.example.rickandmorty.domain.repository

import com.example.rickandmorty.domain.model.Character
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    fun getAllCharacters(): Flow<List<Character>>
    fun getCharacter(id: Int): Flow<Character>
}