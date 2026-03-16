package com.vishwajeet.cmpproject.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vishwajeet.cmpproject.data.model.GameDto
import com.vishwajeet.cmpproject.data.repository.GameRepository
import com.vishwajeet.cmpproject.util.NetworkResult
import kotlinx.coroutines.launch

class GameViewModel(
    private val repository: GameRepository
): ViewModel() {

var uiState by mutableStateOf(GameUiState())
    private set

    init {
        loadGames()
    }

    fun loadGames(){
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true,error = null)

            when (val result = repository.getGames()) {
                is NetworkResult.Success -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        games = result.data,
                        error = null
                    )
                }
                is NetworkResult.Error -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
                else -> { /* Handle Loading if used in result */ }
            }
        }
    }
}

data class GameUiState(
    val isLoading: Boolean = false,
    val games: List<GameDto> = emptyList(),
    val error: String? = null
)