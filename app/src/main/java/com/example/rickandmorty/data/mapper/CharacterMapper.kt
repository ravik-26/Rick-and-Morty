package com.example.rickandmorty.data.mapper

import com.example.rickandmorty.data.network.model.CharacterResponse
import com.example.rickandmorty.domain.model.Character

fun CharacterResponse.toCharacter(): Character {
    return Character(
        gender = gender,
        id = id,
        image = image,
        location = location,
        name = name
    )
}