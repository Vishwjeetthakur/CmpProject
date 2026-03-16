package com.vishwajeet.cmpproject.ui.screens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.vishwajeet.cmpproject.data.model.GameDto
import com.vishwajeet.cmpproject.ui.screens.components.GameItem
import com.vishwajeet.cmpproject.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(viewModel: GameViewModel,onGameClick: (GameDto) -> Unit) {
    val state = viewModel.uiState

    Scaffold(
        topBar = { TopAppBar(title = { Text("Game Explorer") }) }
    ) { padding ->
        if (state.isLoading) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        } else if (state.error != null) {
            Text("Error: ${state.error}")
        } else {
            LazyColumn(contentPadding = padding) {
                items(state.games) { game ->
                    GameItem(game = game, onClick = { onGameClick(game) })
                }
            }
        }
    }
}