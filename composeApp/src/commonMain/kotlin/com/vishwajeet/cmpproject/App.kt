package com.vishwajeet.cmpproject

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.vishwajeet.cmpproject.navigation.AppNavigation
import com.vishwajeet.cmpproject.ui.screens.GameScreen
import com.vishwajeet.cmpproject.viewmodel.GameViewModel

import org.koin.compose.viewmodel.koinViewModel


@Composable
fun App() {

        MaterialTheme {
            val viewModel: GameViewModel = koinViewModel()

            AppNavigation(viewModel)
        }

}