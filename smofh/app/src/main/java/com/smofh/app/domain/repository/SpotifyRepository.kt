package com.smofh.app.domain.repository

import com.smofh.app.data.remote.SpotifyRecommendationsResponse

interface SpotifyRepository {
    suspend fun getRecommendations(
        seedArtists: String,
        targetDanceability: Float,
        targetEnergy: Float
    ): Result<SpotifyRecommendationsResponse>
}
