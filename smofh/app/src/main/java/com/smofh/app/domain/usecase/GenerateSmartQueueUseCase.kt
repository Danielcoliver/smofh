package com.smofh.app.domain.usecase

import com.smofh.app.data.local.entity.TrackEntity
import com.smofh.app.domain.repository.SpotifyRepository
import com.smofh.app.domain.repository.TrackRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GenerateSmartQueueUseCase @Inject constructor(
    private val trackRepository: TrackRepository,
    private val spotifyRepository: SpotifyRepository
) {

    suspend operator fun invoke(): Result<List<TrackEntity>> = withContext(Dispatchers.IO) {
        try {
            val recentTracks = trackRepository.getRecentTracksForAnalysis().take(20)
            
            if (recentTracks.isEmpty()) {
                return@withContext Result.success(emptyList()) 
            }

            val avgDanceability = recentTracks.map { it.danceability }.average().toFloat()
            val avgEnergy = recentTracks.map { it.energy }.average().toFloat()
            
            val seedArtists = recentTracks
                .groupBy { it.artistName }
                .toList()
                .sortedByDescending { it.second.size }
                .take(3)
                .joinToString(",") { "artist_id_mock" } // Replace with real artist ID extraction

            val recommendationsResult = spotifyRepository.getRecommendations(
                seedArtists = seedArtists,
                targetDanceability = avgDanceability,
                targetEnergy = avgEnergy
            )

            val newTracksToSave = recommendationsResult.getOrThrow().tracks.map { dto ->
                TrackEntity(
                    spotifyId = dto.id,
                    title = dto.name,
                    artistName = dto.artists.firstOrNull()?.name ?: "Unknown",
                    albumCoverUrl = dto.album?.images?.firstOrNull()?.url ?: "",
                    durationMs = dto.duration_ms,
                    danceability = avgDanceability, // Normally from audio features
                    energy = avgEnergy,
                    valence = 0.5f,
                    isDownloaded = false
                )
            }

            trackRepository.insertTracks(newTracksToSave)
            Result.success(newTracksToSave)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
