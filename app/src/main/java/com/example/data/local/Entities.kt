package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "journal_entries")
data class JournalEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val episodeId: Int?,
    val episodeTitle: String?,
    val timestamp: Long = System.currentTimeMillis(),
    val promptQuestion: String,
    val userReflection: String,
    val mood: String = "Peaceful"
)

@Entity(tableName = "episode_progress")
data class EpisodeProgressEntity(
    @PrimaryKey val episodeId: Int,
    val isCompleted: Boolean = false,
    val isBookmarked: Boolean = false,
    val lastReadTimestamp: Long = System.currentTimeMillis(),
    val reflectionNotesCount: Int = 0,
    val lastVideoPositionMs: Long = 0L
)

@Entity(tableName = "quiet_sessions")
data class QuietSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val durationSeconds: Int,
    val timestamp: Long = System.currentTimeMillis(),
    val ambientMode: String = "Quiet Chime",
    val ReflectionThought: String = ""
)

@Entity(tableName = "cached_episodes")
data class CachedEpisodeEntity(
    @PrimaryKey val id: Int,
    val seasonId: Int,
    val episodeNumberInSeason: Int,
    val title: String,
    val seasonTitle: String,
    val symbolicCompanion: String,
    val symbolicLocation: String,
    val summary: String,
    val keyLesson: String,
    val reflectionQuestions: String, // Comma or pipe separated questions
    val exerciseTitle: String,
    val exerciseDescription: String,
    val quote: String,
    val quoteAuthor: String,
    val scriptureOrWisdom: String?,
    val videoUrl: String,
    val videoDuration: String,
    val isDownloaded: Boolean = false,
    val cachedTimestamp: Long = System.currentTimeMillis(),
    val offlineFilePath: String? = null
)
