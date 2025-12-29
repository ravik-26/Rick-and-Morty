package com.example.rickandmorty.data.mapper

import com.example.rickandmorty.data.network.model.CharacterResponse
import com.example.rickandmorty.domain.model.Character
import com.example.rickandmorty.data.network.model.Location

fun CharacterResponse.toCharacter(): Character {
    return Character(
        id = id,
        name = name,
        gender = gender,
        image = image,
        location = Location(name = location.name, url = location.url)
    )
}
