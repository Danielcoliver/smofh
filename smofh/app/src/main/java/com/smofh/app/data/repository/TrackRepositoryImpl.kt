package com.smofh.app.data.repository

import com.smofh.app.data.local.dao.TrackDao
import com.smofh.app.data.local.entity.TrackEntity
import com.smofh.app.domain.repository.TrackRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TrackRepositoryImpl @Inject constructor(
    private val trackDao: TrackDao
) : TrackRepository {

    override suspend fun insertTracks(tracks: List<TrackEntity>) {
        trackDao.insertTracks(tracks)
    }

    override suspend fun updateTrack(track: TrackEntity) {
        trackDao.updateTrack(track)
    }

    override fun observeTrack(id: String): Flow<TrackEntity?> {
        return trackDao.observeTrack(id)
    }

    override fun observeDownloadedTracks(): Flow<List<TrackEntity>> {
        return trackDao.observeDownloadedTracks()
    }

    override suspend fun getRecentTracksForAnalysis(): List<TrackEntity> {
        return trackDao.getRecentTracksForAnalysis()
    }
}
