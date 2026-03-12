package com.example.consumoapi.model


data class PokemonDetail(
    val name: String,
    val sprites: Sprites,
    val types: List<TypeSlot>
)

data class Sprites(
    val front_default: String
)

data class TypeSlot(
    val type: PokemonType
)

data class PokemonType(
    val name: String
)