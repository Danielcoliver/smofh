package com.smofh.app.di

import android.app.Application
import androidx.room.Room
import com.smofh.app.data.local.MusicDatabase
import com.smofh.app.data.local.dao.TrackDao
import com.smofh.app.data.remote.SpotifyApiService
import com.smofh.app.data.repository.SpotifyRepositoryImpl
import com.smofh.app.data.repository.TrackRepositoryImpl
import com.smofh.app.domain.repository.SpotifyRepository
import com.smofh.app.domain.repository.TrackRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideMusicDatabase(app: Application): MusicDatabase {
        return Room.databaseBuilder(
            app,
            MusicDatabase::class.java,
            "music_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideTrackDao(db: MusicDatabase): TrackDao {
        return db.trackDao()
    }

    @Provides
    @Singleton
    fun provideSpotifyApi(): SpotifyApiService {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("Authorization", "Bearer MOCK_TOKEN")
                    .build()
                chain.proceed(request)
            }
            .build()
            
        return Retrofit.Builder()
            .baseUrl("https://api.spotify.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SpotifyApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideTrackRepository(dao: TrackDao): TrackRepository {
        return TrackRepositoryImpl(dao)
    }

    @Provides
    @Singleton
    fun provideSpotifyRepository(api: SpotifyApiService): SpotifyRepository {
        return SpotifyRepositoryImpl(api)
    }
}
