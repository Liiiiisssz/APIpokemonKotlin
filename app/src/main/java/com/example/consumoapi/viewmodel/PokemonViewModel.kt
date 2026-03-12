package com.example.consumoapi.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.consumoapi.model.PokemonDetail
import com.example.consumoapi.repository.PokemonRepository
import kotlinx.coroutines.launch

class PokemonViewModel: ViewModel() {
    private val repository = PokemonRepository()

    private val _pokemonList = MutableLiveData<List<PokemonDetail>>()
    val pokemonList: LiveData<List<PokemonDetail>> = _pokemonList

    fun fetchPokemons(){
        viewModelScope.launch {
            try {

                val list = repository.getPokemonList()

                val detailedList = list.results.take(151).map {

                    repository.getPokemon(it.name)

                }

                _pokemonList.value = detailedList

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }
}