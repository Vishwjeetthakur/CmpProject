package com.vishwajeet.cmpproject.navigation

import kotlinx.serialization.Serializable

sealed class Routes {
    @kotlinx.serialization.Serializable
    data object Splash : Routes()

    @kotlinx.serialization.Serializable
    data object Home : Routes()

    @Serializable
    data class Detail(
        val title: String,
        val thumbnail: String,
        val genre: String,
        val description: String
    ) : Routes()
}