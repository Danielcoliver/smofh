package com.smofh.app.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

data class SpotifyRecommendationsResponse(
    val tracks: List<SpotifyTrackDto>
)

data class SpotifyTrackDto(
    val id: String,
    val name: String,
    val artists: List<SpotifyArtistDto>,
    val album: SpotifyAlbumDto?,
    val duration_ms: Long
)

data class SpotifyArtistDto(
    val id: String,
    val name: String
)

data class SpotifyAlbumDto(
    val images: List<SpotifyImageDto>?
)

data class SpotifyImageDto(
    val url: String
)

interface SpotifyApiService {
    @GET("v1/recommendations")
    suspend fun getRecommendations(
        @Query("seed_artists") seedArtists: String,
        @Query("target_danceability") danceability: Float,
        @Query("target_energy") energy: Float
    ): SpotifyRecommendationsResponse
}
