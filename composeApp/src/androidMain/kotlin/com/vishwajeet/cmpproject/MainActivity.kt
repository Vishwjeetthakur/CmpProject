package com.vishwajeet.cmpproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.vishwajeet.cmpproject.di.appModule
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.core.context.GlobalContext.startKoin


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        startKoin {
            modules(appModule(OkHttp.create()))
        }

        setContent {

            App()
        }
    }
}

