package com.example.consumoapi.model

data class PokemonList(
    val results: List<PokemonResult>
)

data class PokemonResult(
    val name: String,
    val url: String
)
