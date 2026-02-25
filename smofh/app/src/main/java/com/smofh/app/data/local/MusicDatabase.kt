package com.smofh.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.smofh.app.data.local.dao.TrackDao
import com.smofh.app.data.local.entity.TrackEntity

@Database(entities = [TrackEntity::class], version = 1, exportSchema = false)
abstract class MusicDatabase : RoomDatabase() {
    abstract fun trackDao(): TrackDao
}
