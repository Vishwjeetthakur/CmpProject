package com.vishwajeet.cmpproject

import androidx.compose.ui.window.ComposeUIViewController
import com.vishwajeet.cmpproject.di.appModule
import io.ktor.client.engine.darwin.Darwin
import org.koin.core.context.startKoin

fun MainViewController() = ComposeUIViewController {

    startKoin {
        modules(appModule(Darwin.create()))
    }
    App() }