package com.example.consumoapis.domain.usercase

import com.example.consumoapis.domain.model.Pokemon
import com.example.consumoapis.domain.repository.PokemonRepository
import javax.inject.Inject


class GetPokemonUseCase @Inject constructor(
    private val pokemonRepository: PokemonRepository
) {
    suspend operator fun invoke(): List<Pokemon>{
        return pokemonRepository.getPokemon()
    }
}