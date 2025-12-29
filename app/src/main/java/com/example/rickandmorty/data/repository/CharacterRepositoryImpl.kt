package com.example.rickandmorty.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.rickandmorty.data.mapper.toCharacter
import com.example.rickandmorty.data.network.ApiService
import com.example.rickandmorty.data.paging.CharacterPagingSource
import com.example.rickandmorty.domain.model.Character
import com.example.rickandmorty.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : CharacterRepository {
    override fun getAllCharacters(): Flow<PagingData<Character>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = { CharacterPagingSource(apiService) }
        ).flow
    }

    override fun getCharacter(id: Int): Flow<Character> = flow {
        val character = apiService.getCharacter(id)
        emit(character.toCharacter())
    }
}
