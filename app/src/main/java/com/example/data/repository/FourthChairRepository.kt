package com.example.data.repository

import com.example.data.local.FourthChairDao
import com.example.data.local.JournalEntryEntity
import com.example.data.local.EpisodeProgressEntity
import com.example.data.local.QuietSessionEntity
import com.example.data.local.CachedEpisodeEntity
import com.example.data.model.Episode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FourthChairRepository(private val dao: FourthChairDao) {

    // Offline Journal Entries & Progress
    val allJournalEntries: Flow<List<JournalEntryEntity>> = dao.getAllJournalEntries()
    val allProgress: Flow<List<EpisodeProgressEntity>> = dao.getAllProgress()
    val bookmarkedEpisodeIds: Flow<List<Int>> = dao.getBookmarkedEpisodeIds()
    val completedEpisodeIds: Flow<List<Int>> = dao.getCompletedEpisodeIds()
    val quietSessions: Flow<List<QuietSessionEntity>> = dao.getAllQuietSessions()
    val totalQuietSeconds: Flow<Int> = dao.getTotalQuietSeconds().map { it ?: 0 }

    // Offline Episode Content Caching
    val allCachedEpisodes: Flow<List<Episode>> = dao.getAllCachedEpisodes().map { entities ->
        entities.map { it.toEpisode() }
    }
    val downloadedEpisodeIds: Flow<List<Int>> = dao.getDownloadedEpisodeIds()
    val downloadedEpisodes: Flow<List<Episode>> = dao.getDownloadedEpisodes().map { entities ->
        entities.map { it.toEpisode() }
    }

    /**
     * Seeds or syncs local episode content cache in Room for offline access.
     */
    suspend fun ensureEpisodesCached(episodes: List<Episode>) {
        val existingCount = dao.getCachedEpisodeDirect(episodes.firstOrNull()?.id ?: 1)
        if (existingCount == null) {
            val entities = episodes.map { it.toEntity(isDownloaded = false) }
            dao.insertCachedEpisodes(entities)
        }
    }

    /**
     * Downloads an episode into the offline Room cache.
     */
    suspend fun downloadEpisodeForOffline(episode: Episode) {
        val existing = dao.getCachedEpisodeDirect(episode.id)
        val entity = episode.toEntity(
            isDownloaded = true,
            offlineFilePath = existing?.offlineFilePath ?: "offline_cache_ep_${episode.id}.mp4"
        )
        dao.insertCachedEpisode(entity)
    }

    /**
     * Removes downloaded offline state from the Room cache.
     */
    suspend fun removeOfflineDownload(episodeId: Int) {
        dao.updateDownloadStatus(episodeId, isDownloaded = false, filePath = null)
    }

    suspend fun saveJournalEntry(entry: JournalEntryEntity): Long {
        return dao.insertJournalEntry(entry)
    }

    suspend fun deleteJournalEntry(entry: JournalEntryEntity) {
        dao.deleteJournalEntry(entry)
    }

    fun getJournalEntriesForEpisode(episodeId: Int): Flow<List<JournalEntryEntity>> {
        return dao.getJournalEntriesForEpisode(episodeId)
    }

    fun getProgressForEpisode(episodeId: Int): Flow<EpisodeProgressEntity?> {
        return dao.getProgressForEpisode(episodeId)
    }

    suspend fun toggleBookmark(episodeId: Int, currentStatus: Boolean) {
        val existing = dao.getProgressDirect(episodeId)
        val progress = existing?.copy(
            isBookmarked = !currentStatus,
            lastReadTimestamp = System.currentTimeMillis()
        ) ?: EpisodeProgressEntity(
            episodeId = episodeId,
            isBookmarked = !currentStatus,
            lastReadTimestamp = System.currentTimeMillis()
        )
        dao.saveProgress(progress)
    }

    suspend fun markCompleted(episodeId: Int, completed: Boolean) {
        val existing = dao.getProgressDirect(episodeId)
        val progress = existing?.copy(
            isCompleted = completed,
            lastReadTimestamp = System.currentTimeMillis()
        ) ?: EpisodeProgressEntity(
            episodeId = episodeId,
            isCompleted = completed,
            lastReadTimestamp = System.currentTimeMillis()
        )
        dao.saveProgress(progress)
    }

    suspend fun saveVideoPlaybackPosition(episodeId: Int, positionMs: Long) {
        val existing = dao.getProgressDirect(episodeId)
        val progress = existing?.copy(
            lastVideoPositionMs = positionMs,
            lastReadTimestamp = System.currentTimeMillis()
        ) ?: EpisodeProgressEntity(
            episodeId = episodeId,
            lastVideoPositionMs = positionMs,
            lastReadTimestamp = System.currentTimeMillis()
        )
        dao.saveProgress(progress)
    }

    suspend fun saveQuietSession(durationSeconds: Int, ambientMode: String, reflection: String) {
        val session = QuietSessionEntity(
            durationSeconds = durationSeconds,
            ambientMode = ambientMode,
            ReflectionThought = reflection
        )
        dao.insertQuietSession(session)
    }
}

private fun Episode.toEntity(isDownloaded: Boolean = false, offlineFilePath: String? = null): CachedEpisodeEntity {
    return CachedEpisodeEntity(
        id = id,
        seasonId = seasonId,
        episodeNumberInSeason = episodeNumberInSeason,
        title = title,
        seasonTitle = seasonTitle,
        symbolicCompanion = symbolicCompanion,
        symbolicLocation = symbolicLocation,
        summary = summary,
        keyLesson = keyLesson,
        reflectionQuestions = reflectionQuestions.joinToString("||"),
        exerciseTitle = exerciseTitle,
        exerciseDescription = exerciseDescription,
        quote = quote,
        quoteAuthor = quoteAuthor,
        scriptureOrWisdom = scriptureOrWisdom,
        videoUrl = videoUrl,
        videoDuration = videoDuration,
        isDownloaded = isDownloaded,
        offlineFilePath = offlineFilePath
    )
}

private fun CachedEpisodeEntity.toEpisode(): Episode {
    return Episode(
        id = id,
        seasonId = seasonId,
        episodeNumberInSeason = episodeNumberInSeason,
        title = title,
        seasonTitle = seasonTitle,
        symbolicCompanion = symbolicCompanion,
        symbolicLocation = symbolicLocation,
        summary = summary,
        keyLesson = keyLesson,
        reflectionQuestions = if (reflectionQuestions.isNotBlank()) reflectionQuestions.split("||") else emptyList(),
        exerciseTitle = exerciseTitle,
        exerciseDescription = exerciseDescription,
        quote = quote,
        quoteAuthor = quoteAuthor,
        scriptureOrWisdom = scriptureOrWisdom,
        videoUrl = offlineFilePath ?: videoUrl,
        videoDuration = videoDuration
    )
}
