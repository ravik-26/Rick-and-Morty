package com.example.rickandmorty.data.network

import com.example.rickandmorty.data.network.model.CharacterResponse
import com.example.rickandmorty.data.network.model.AllCharactersResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("character")
    suspend fun getAllCharacters(@Query("page") page: Int): AllCharactersResponse

    @GET("character/{id}")
    suspend fun getCharacter(@Path("id") id: Int): CharacterResponse

    companion object {
        const val BASE_URL = "https://rickandmortyapi.com/api/"
    }

}
