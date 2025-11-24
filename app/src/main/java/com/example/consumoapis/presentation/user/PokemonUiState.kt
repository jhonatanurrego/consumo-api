package com.example.consumoapis.presentation.user

import com.example.consumoapis.domain.model.Pokemon

data class PokemonUiState (
    val isloading: Boolean = false,
    val pokemones: List<Pokemon> = emptyList(),
    val erroMessage: String? = null
)