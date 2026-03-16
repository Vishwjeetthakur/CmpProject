package com.vishwajeet.cmpproject.di

import com.vishwajeet.cmpproject.data.remote.ApiService
import com.vishwajeet.cmpproject.data.remote.KtorClientFactory
import com.vishwajeet.cmpproject.data.repository.GameRepository
import com.vishwajeet.cmpproject.viewmodel.GameViewModel
import io.ktor.client.engine.HttpClientEngine
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun appModule(engine: HttpClientEngine) = module {

    single { KtorClientFactory.create(engine) }

    single { ApiService(get()) }

    single { GameRepository(get()) }

    viewModel { GameViewModel(get()) }
}