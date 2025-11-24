package com.example.consumoapis.presentation.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.consumoapis.domain.usercase.GetPokemonUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class PokemonViewModel @Inject constructor(
    private val getPokemonUseCase: GetPokemonUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(PokemonUiState())

    val uiState: StateFlow<PokemonUiState> = _uiState.asStateFlow()


    fun loadUsers(){
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isloading = true,
                erroMessage = null
            )


            try {
                val pokemones = getPokemonUseCase()

                _uiState.value = _uiState.value.copy(
                    isloading = false,
                    pokemones = pokemones,
                    erroMessage = null
                )
            }catch (e: Exception) {
                e.printStackTrace()
                _uiState.value = _uiState.value.copy(
                    isloading = false,
                    erroMessage = e.message ?: "Ocurrio un error al cargar los pokemones"
                )

            }
        }
    }






}