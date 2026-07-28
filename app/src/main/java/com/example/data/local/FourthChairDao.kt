package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface FourthChairDao {

    // Journal Entries
    @Query("SELECT * FROM journal_entries ORDER BY timestamp DESC")
    fun getAllJournalEntries(): Flow<List<JournalEntryEntity>>

    @Query("SELECT * FROM journal_entries WHERE episodeId = :episodeId ORDER BY timestamp DESC")
    fun getJournalEntriesForEpisode(episodeId: Int): Flow<List<JournalEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJournalEntry(entry: JournalEntryEntity): Long

    @Delete
    suspend fun deleteJournalEntry(entry: JournalEntryEntity)

    // Episode Progress
    @Query("SELECT * FROM episode_progress")
    fun getAllProgress(): Flow<List<EpisodeProgressEntity>>

    @Query("SELECT * FROM episode_progress WHERE episodeId = :episodeId")
    fun getProgressForEpisode(episodeId: Int): Flow<EpisodeProgressEntity?>

    @Query("SELECT * FROM episode_progress WHERE episodeId = :episodeId")
    suspend fun getProgressDirect(episodeId: Int): EpisodeProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProgress(progress: EpisodeProgressEntity)

    @Query("SELECT episodeId FROM episode_progress WHERE isBookmarked = 1")
    fun getBookmarkedEpisodeIds(): Flow<List<Int>>

    @Query("SELECT episodeId FROM episode_progress WHERE isCompleted = 1")
    fun getCompletedEpisodeIds(): Flow<List<Int>>

    // Quiet Stillness Sessions
    @Query("SELECT * FROM quiet_sessions ORDER BY timestamp DESC")
    fun getAllQuietSessions(): Flow<List<QuietSessionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuietSession(session: QuietSessionEntity): Long

    @Query("SELECT SUM(durationSeconds) FROM quiet_sessions")
    fun getTotalQuietSeconds(): Flow<Int?>

    // Cached Episodes
    @Query("SELECT * FROM cached_episodes ORDER BY id ASC")
    fun getAllCachedEpisodes(): Flow<List<CachedEpisodeEntity>>

    @Query("SELECT * FROM cached_episodes WHERE id = :id")
    fun getCachedEpisodeById(id: Int): Flow<CachedEpisodeEntity?>

    @Query("SELECT * FROM cached_episodes WHERE id = :id")
    suspend fun getCachedEpisodeDirect(id: Int): CachedEpisodeEntity?

    @Query("SELECT * FROM cached_episodes WHERE isDownloaded = 1")
    fun getDownloadedEpisodes(): Flow<List<CachedEpisodeEntity>>

    @Query("SELECT id FROM cached_episodes WHERE isDownloaded = 1")
    fun getDownloadedEpisodeIds(): Flow<List<Int>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCachedEpisodes(episodes: List<CachedEpisodeEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCachedEpisode(episode: CachedEpisodeEntity)

    @Query("UPDATE cached_episodes SET isDownloaded = :isDownloaded, offlineFilePath = :filePath WHERE id = :episodeId")
    suspend fun updateDownloadStatus(episodeId: Int, isDownloaded: Boolean, filePath: String?)
}
