package com.smofh.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tracks")
data class TrackEntity(
    @PrimaryKey val spotifyId: String,
    val title: String,
    val artistName: String,
    val albumCoverUrl: String,
    val durationMs: Long,
    
    val danceability: Float,
    val energy: Float,
    val valence: Float,
    
    @ColumnInfo(name = "is_downloaded") val isDownloaded: Boolean = false,
    @ColumnInfo(name = "local_file_path") val localFilePath: String? = null,
    
    @ColumnInfo(name = "last_played_at") val lastPlayedAt: Long = 0L
)
