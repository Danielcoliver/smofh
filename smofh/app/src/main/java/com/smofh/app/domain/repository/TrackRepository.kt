package com.smofh.app.domain.repository

import com.smofh.app.data.local.entity.TrackEntity
import kotlinx.coroutines.flow.Flow

interface TrackRepository {
    suspend fun insertTracks(tracks: List<TrackEntity>)
    suspend fun updateTrack(track: TrackEntity)
    fun observeTrack(id: String): Flow<TrackEntity?>
    fun observeDownloadedTracks(): Flow<List<TrackEntity>>
    suspend fun getRecentTracksForAnalysis(): List<TrackEntity>
}
