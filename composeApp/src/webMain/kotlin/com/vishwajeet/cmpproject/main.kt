package com.vishwajeet.cmpproject

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.vishwajeet.cmpproject.di.appModule
import org.koin.core.context.startKoin


@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport {
       /* startKoin {
            modules(appModule(Js))
        }*/
        App()
    }
}