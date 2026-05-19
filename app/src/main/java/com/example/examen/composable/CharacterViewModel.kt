package com.example.examen.composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {
    // Estado que guarda la lista de personajes
    var characters by mutableStateOf<List<Character>>(emptyList())
        private set

    var errorMessage by mutableStateOf("")
        private set

    init {
        fetchCharacters()
    }

    private fun fetchCharacters() {
        viewModelScope.launch {
            try {
                // Llamada a la API
                val response = RetrofitClient.apiService.getCharacters()
                characters = response
            } catch (e: Exception) {
                // Si la API falla
                errorMessage = "Error al conectar: ${e.message}"
            }
        }
    }
}