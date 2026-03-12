package com.example.consumoapi.repository

import com.example.consumoapi.model.PokemonList
import com.example.consumoapi.network.PokemonApi

class PokemonRepository {

    suspend fun getPokemonList(): PokemonList {
        return PokemonApi.service.getPokemonList(151)
    }

    suspend fun getPokemon(name: String) =
        PokemonApi.service.getPokemon(name)
}