package com.example.rickandmorty.data.network.model

data class CharacterResponse(
    val gender: String,
    val id: Int,
    val image: String,
    val location: Location,
    val name: String,
    val species: String,
    val status: String,
    val type: String,
    val url: String
)