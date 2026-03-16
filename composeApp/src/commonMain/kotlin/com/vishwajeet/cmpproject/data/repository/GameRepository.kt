package com.vishwajeet.cmpproject.data.repository

import com.vishwajeet.cmpproject.data.model.GameDto
import com.vishwajeet.cmpproject.data.remote.ApiService
import com.vishwajeet.cmpproject.util.NetworkResult

class GameRepository(
    private val apiService: ApiService
) {

    suspend fun getGames(): NetworkResult<List<GameDto>> {

        return try {
            val games = apiService.getAllGames()
            NetworkResult.Success(games)
        } catch (e: Exception) {

            NetworkResult.Error(e.message ?: "Unknown Error")

        }

    }

}