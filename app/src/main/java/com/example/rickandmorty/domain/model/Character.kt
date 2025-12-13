package com.example.rickandmorty.domain.model

import com.example.rickandmorty.data.network.model.Location

data class Character(
    val gender: String,
    val id: Int,
    val image: String,
    val location: Location,
    val name: String
)