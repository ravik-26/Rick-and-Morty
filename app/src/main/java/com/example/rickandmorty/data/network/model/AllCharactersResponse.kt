package com.example.rickandmorty.data.network.model

data class AllCharactersResponse(
    val info: Info,
    val results: List<CharacterResponse>
)
