package com.vishwajeet.cmpproject

import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.vishwajeet.cmpproject.di.appModule
import io.ktor.client.engine.cio.CIO
import org.koin.core.context.startKoin

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "CmpProject",
    ) {

        startKoin {
            modules(appModule(CIO.create()))
        }

        App()
    }
}