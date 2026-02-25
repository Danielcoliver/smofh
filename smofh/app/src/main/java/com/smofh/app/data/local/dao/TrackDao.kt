package com.smofh.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.smofh.app.data.local.entity.TrackEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TrackDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTracks(tracks: List<TrackEntity>)

    @Update
    suspend fun updateTrack(track: TrackEntity)

    @Query("SELECT * FROM tracks WHERE spotifyId = :id")
    fun observeTrack(id: String): Flow<TrackEntity?>

    @Query("SELECT * FROM tracks WHERE is_downloaded = 1 ORDER BY title ASC")
    fun observeDownloadedTracks(): Flow<List<TrackEntity>>

    @Query("SELECT * FROM tracks ORDER BY last_played_at DESC LIMIT 50")
    suspend fun getRecentTracksForAnalysis(): List<TrackEntity>
}
