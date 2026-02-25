package com.smofh.app.data.repository

import com.smofh.app.data.remote.SpotifyApiService
import com.smofh.app.data.remote.SpotifyRecommendationsResponse
import com.smofh.app.domain.repository.SpotifyRepository
import javax.inject.Inject

class SpotifyRepositoryImpl @Inject constructor(
    private val apiService: SpotifyApiService
) : SpotifyRepository {
    override suspend fun getRecommendations(
        seedArtists: String,
        targetDanceability: Float,
        targetEnergy: Float
    ): Result<SpotifyRecommendationsResponse> {
        return try {
            val response = apiService.getRecommendations(seedArtists, danceability = targetDanceability, energy = targetEnergy)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
