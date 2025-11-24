package com.example.consumoapis.presentation.user

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.consumoapis.domain.model.Pokemon


@Composable
fun PokemonScreen(
    modifier: Modifier = Modifier,
    viewModel: PokemonViewModel = hiltViewModel()
) {
    // Observamos el StateFlow<UserUiState> como estado de Compose.
    // Esto hace que la Composable se recomponga cuando el estado cambie.
    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // --- Manejo de Estados de la UI ---

        // 1) Estado de Carga (Loading)
        if (uiState.isloading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // 2) Estado de Error (Error)
        uiState.erroMessage?.let { error ->
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // 3) Estado de Éxito (Success - Lista de usuarios)
        // Se muestra solo si no está cargando Y no hay mensaje de error.
        if (!uiState.isloading && uiState.erroMessage == null) {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                // Iteramos sobre la lista de usuarios en el estado
                items(uiState.pokemones) { pokemon ->
                    PokemonItem(pokemon = pokemon)
                }
            }
        }
    }
}

@Composable
fun PokemonItem(
    pokemon: Pokemon,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Nombre del usuario (título)
            Text(
                text = pokemon.name,
                style = MaterialTheme.typography.titleMedium
            )
            // URL o información adicional (cuerpo)
            Text(
                text = pokemon.url,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}
