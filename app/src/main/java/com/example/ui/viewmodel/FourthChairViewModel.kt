package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.example.data.local.JournalEntryEntity
import com.example.data.local.QuietSessionEntity
import com.example.data.model.Episode
import com.example.data.model.Season
import com.example.data.repository.EpisodeProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class EpisodeFilter {
    ALL, BOOKMARKED, COMPLETED, UNREAD
}

data class UiState(
    val seasons: List<Season> = EpisodeProvider.seasons,
    val selectedSeasonId: Int? = null,
    val searchQuery: String = "",
    val activeFilter: EpisodeFilter = EpisodeFilter.ALL,
    val selectedThemeId: String? = null,
    val bookmarkedIds: Set<Int> = emptySet(),
    val completedIds: Set<Int> = emptySet(),
    val downloadedIds: Set<Int> = emptySet(),
    val filteredEpisodes: List<Episode> = EpisodeProvider.episodes,
    val totalQuietSeconds: Int = 0,
    val journalEntries: List<JournalEntryEntity> = emptyList(),
    val quietSessions: List<QuietSessionEntity> = emptyList()
)

private data class FilterState(
    val seasonId: Int?,
    val query: String,
    val filter: EpisodeFilter,
    val themeId: String?
)

private data class DbState(
    val bookmarks: List<Int>,
    val completed: List<Int>,
    val downloaded: List<Int>,
    val journals: List<JournalEntryEntity>,
    val sessions: List<QuietSessionEntity>,
    val quietSecs: Int
)

/**
 * Main application ViewModel for The Fourth Chair experience.
 * Inherits from [BaseFourthChairViewModel] and connects all UI screens to the local Room database.
 * Holds references to specialized ViewModels ([QuietChairViewModel], [JournalViewModel], [EpisodesExplorerViewModel]).
 */
class FourthChairViewModel(application: Application) : BaseFourthChairViewModel(application) {

    // Specialized ViewModels for domain-specific state management
    val quietChairViewModel = QuietChairViewModel(application)
    val journalViewModel = JournalViewModel(application)
    val episodesExplorerViewModel = EpisodesExplorerViewModel(application)

    init {
        viewModelScope.launch {
            repository.ensureEpisodesCached(EpisodeProvider.episodes)
        }
    }

    private val _selectedSeasonId = MutableStateFlow<Int?>(null)
    private val _searchQuery = MutableStateFlow("")
    private val _activeFilter = MutableStateFlow(EpisodeFilter.ALL)
    private val _selectedThemeId = MutableStateFlow<String?>(null)

    private val filterState = combine(_selectedSeasonId, _searchQuery, _activeFilter, _selectedThemeId) { seasonId, query, filter, themeId ->
        FilterState(seasonId, query, filter, themeId)
    }

    private val dbState = combine(
        repository.bookmarkedEpisodeIds,
        repository.completedEpisodeIds,
        repository.downloadedEpisodeIds,
        repository.allJournalEntries,
        repository.quietSessions,
        repository.totalQuietSeconds
    ) { args: Array<Any?> ->
        @Suppress("UNCHECKED_CAST")
        DbState(
            bookmarks = args[0] as List<Int>,
            completed = args[1] as List<Int>,
            downloaded = args[2] as List<Int>,
            journals = args[3] as List<JournalEntryEntity>,
            sessions = args[4] as List<QuietSessionEntity>,
            quietSecs = args[5] as Int
        )
    }

    val uiState: StateFlow<UiState> = combine(filterState, dbState) { filter, dbData ->
        val bookmarkedSet = dbData.bookmarks.toSet()
        val completedSet = dbData.completed.toSet()
        val downloadedSet = dbData.downloaded.toSet()

        var episodes = if (filter.seasonId != null) {
            EpisodeProvider.getEpisodesForSeason(filter.seasonId)
        } else {
            EpisodeProvider.episodes
        }

        if (filter.query.isNotBlank()) {
            val q = filter.query.trim()
            episodes = episodes.filter {
                it.title.contains(q, ignoreCase = true) ||
                it.seasonTitle.contains(q, ignoreCase = true) ||
                it.summary.contains(q, ignoreCase = true) ||
                it.keyLesson.contains(q, ignoreCase = true) ||
                it.symbolicCompanion.contains(q, ignoreCase = true) ||
                it.symbolicLocation.contains(q, ignoreCase = true) ||
                it.exerciseTitle.contains(q, ignoreCase = true) ||
                it.quote.contains(q, ignoreCase = true)
            }
        }

        if (!filter.themeId.isNullOrEmpty() && filter.themeId != "all") {
            val keywords = getThemeKeywords(filter.themeId)
            if (keywords.isNotEmpty()) {
                episodes = episodes.filter { ep ->
                    keywords.any { kw ->
                        ep.title.contains(kw, ignoreCase = true) ||
                        ep.seasonTitle.contains(kw, ignoreCase = true) ||
                        ep.summary.contains(kw, ignoreCase = true) ||
                        ep.keyLesson.contains(kw, ignoreCase = true) ||
                        ep.quote.contains(kw, ignoreCase = true) ||
                        ep.exerciseTitle.contains(kw, ignoreCase = true) ||
                        ep.symbolicCompanion.contains(kw, ignoreCase = true) ||
                        ep.symbolicLocation.contains(kw, ignoreCase = true)
                    }
                }
            }
        }

        episodes = when (filter.filter) {
            EpisodeFilter.ALL -> episodes
            EpisodeFilter.BOOKMARKED -> episodes.filter { bookmarkedSet.contains(it.id) }
            EpisodeFilter.COMPLETED -> episodes.filter { completedSet.contains(it.id) }
            EpisodeFilter.UNREAD -> episodes.filter { !completedSet.contains(it.id) }
        }

        UiState(
            seasons = EpisodeProvider.seasons,
            selectedSeasonId = filter.seasonId,
            searchQuery = filter.query,
            activeFilter = filter.filter,
            selectedThemeId = filter.themeId,
            bookmarkedIds = bookmarkedSet,
            completedIds = completedSet,
            downloadedIds = downloadedSet,
            filteredEpisodes = episodes,
            totalQuietSeconds = dbData.quietSecs,
            journalEntries = dbData.journals,
            quietSessions = dbData.sessions
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UiState()
    )

    fun selectSeason(seasonId: Int?) {
        _selectedSeasonId.value = seasonId
        episodesExplorerViewModel.selectSeason(seasonId)
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        episodesExplorerViewModel.updateSearchQuery(query)
    }

    fun setFilter(filter: EpisodeFilter) {
        _activeFilter.value = filter
        episodesExplorerViewModel.setFilter(filter)
    }

    fun selectTheme(themeId: String?) {
        val newTheme = if (_selectedThemeId.value == themeId) null else themeId
        _selectedThemeId.value = newTheme
        episodesExplorerViewModel.selectTheme(themeId)
    }

    private fun getThemeKeywords(themeId: String): List<String> {
        return when (themeId.lowercase()) {
            "resilience" -> listOf("resilience", "courage", "overcome", "strength", "endure", "boundary", "adversity", "hardship", "grit", "trial", "resilient")
            "relationships" -> listOf("relationship", "connection", "love", "friend", "family", "together", "belong", "companion", "empathy", "trust", "people", "bond")
            "gratitude" -> listOf("gratitude", "thankful", "appreciation", "blessing", "gift", "joy", "contentment", "grace", "abundance", "grateful")
            "purpose" -> listOf("purpose", "meaning", "calling", "destiny", "path", "direction", "focus", "vision", "aim", "future")
            "healing" -> listOf("healing", "grief", "loss", "heartbreak", "forgive", "mourn", "comfort", "solace", "rebuild", "pain", "heal")
            "peace" -> listOf("peace", "quiet", "stillness", "calm", "silence", "rest", "serenity", "breath", "presence", "tranquil")
            "mindfulness" -> listOf("mindfulness", "awareness", "present", "reflection", "listen", "space", "mindful", "thought", "soul")
            else -> emptyList()
        }
    }

    fun toggleBookmark(episodeId: Int, isCurrentlyBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleBookmark(episodeId, isCurrentlyBookmarked)
        }
    }

    fun markEpisodeCompleted(episodeId: Int, isCompleted: Boolean) {
        viewModelScope.launch {
            repository.markCompleted(episodeId, isCompleted)
        }
    }

    fun saveJournalEntry(
        episodeId: Int?,
        episodeTitle: String?,
        prompt: String,
        userReflection: String
    ) {
        if (userReflection.isBlank()) return
        viewModelScope.launch {
            repository.saveJournalEntry(
                JournalEntryEntity(
                    episodeId = episodeId,
                    episodeTitle = episodeTitle,
                    promptQuestion = prompt,
                    userReflection = userReflection
                )
            )
        }
    }

    fun deleteJournalEntry(entry: JournalEntryEntity) {
        viewModelScope.launch {
            repository.deleteJournalEntry(entry)
        }
    }

    fun logQuietSession(durationSeconds: Int, ambientMode: String, reflection: String) {
        viewModelScope.launch {
            repository.saveQuietSession(
                durationSeconds = durationSeconds,
                ambientMode = ambientMode,
                reflection = reflection
            )
        }
    }

    fun updateVideoPlaybackProgress(episodeId: Int, positionMs: Long) {
        viewModelScope.launch {
            repository.saveVideoPlaybackPosition(episodeId, positionMs)
        }
        episodesExplorerViewModel.updateVideoPlaybackProgress(episodeId, positionMs)
    }

    fun downloadEpisodeForOffline(episode: Episode) {
        viewModelScope.launch {
            repository.downloadEpisodeForOffline(episode)
        }
    }

    fun removeOfflineDownload(episodeId: Int) {
        viewModelScope.launch {
            repository.removeOfflineDownload(episodeId)
        }
    }
}
