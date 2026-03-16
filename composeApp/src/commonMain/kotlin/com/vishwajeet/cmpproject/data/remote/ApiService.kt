package com.vishwajeet.cmpproject.data.remote

import com.vishwajeet.cmpproject.data.model.GameDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get


class ApiService(private val client: HttpClient) {

    suspend fun getAllGames(): List<GameDto> {
        return client.get("games").body()
    }

}