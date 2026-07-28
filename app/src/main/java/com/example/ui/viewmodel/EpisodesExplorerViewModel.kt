package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.example.data.model.Episode
import com.example.data.model.Season
import com.example.data.repository.EpisodeProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class EpisodesExplorerUiState(
    val seasons: List<Season> = EpisodeProvider.seasons,
    val selectedSeasonId: Int? = null,
    val searchQuery: String = "",
    val activeFilter: EpisodeFilter = EpisodeFilter.ALL,
    val selectedThemeId: String? = null,
    val bookmarkedIds: Set<Int> = emptySet(),
    val completedIds: Set<Int> = emptySet(),
    val filteredEpisodes: List<Episode> = EpisodeProvider.episodes
)

private data class ExplorerFilterParams(
    val seasonId: Int?,
    val query: String,
    val filter: EpisodeFilter,
    val themeId: String?
)

/**
 * Specialized ViewModel for managing book series episodes, season navigation,
 * filtering, bookmarks, and completion tracking synced with Room DB.
 */
class EpisodesExplorerViewModel(application: Application) : BaseFourthChairViewModel(application) {

    private val _selectedSeasonId = MutableStateFlow<Int?>(null)
    private val _searchQuery = MutableStateFlow("")
    private val _activeFilter = MutableStateFlow(EpisodeFilter.ALL)
    private val _selectedThemeId = MutableStateFlow<String?>(null)

    private val filterParamsFlow = combine(_selectedSeasonId, _searchQuery, _activeFilter, _selectedThemeId) { seasonId, query, filter, themeId ->
        ExplorerFilterParams(seasonId, query, filter, themeId)
    }

    val explorerUiState: StateFlow<EpisodesExplorerUiState> = combine(
        filterParamsFlow,
        repository.bookmarkedEpisodeIds,
        repository.completedEpisodeIds
    ) { params, bookmarkedList, completedList ->
        val bookmarkedSet = bookmarkedList.toSet()
        val completedSet = completedList.toSet()

        var episodes = if (params.seasonId != null) {
            EpisodeProvider.getEpisodesForSeason(params.seasonId)
        } else {
            EpisodeProvider.episodes
        }

        if (params.query.isNotBlank()) {
            val q = params.query.trim()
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

        if (!params.themeId.isNullOrEmpty() && params.themeId != "all") {
            val keywords = getThemeKeywords(params.themeId)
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

        episodes = when (params.filter) {
            EpisodeFilter.ALL -> episodes
            EpisodeFilter.BOOKMARKED -> episodes.filter { bookmarkedSet.contains(it.id) }
            EpisodeFilter.COMPLETED -> episodes.filter { completedSet.contains(it.id) }
            EpisodeFilter.UNREAD -> episodes.filter { !completedSet.contains(it.id) }
        }

        EpisodesExplorerUiState(
            seasons = EpisodeProvider.seasons,
            selectedSeasonId = params.seasonId,
            searchQuery = params.query,
            activeFilter = params.filter,
            selectedThemeId = params.themeId,
            bookmarkedIds = bookmarkedSet,
            completedIds = completedSet,
            filteredEpisodes = episodes
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = EpisodesExplorerUiState()
    )

    fun selectSeason(seasonId: Int?) {
        _selectedSeasonId.value = seasonId
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setFilter(filter: EpisodeFilter) {
        _activeFilter.value = filter
    }

    fun selectTheme(themeId: String?) {
        _selectedThemeId.value = if (_selectedThemeId.value == themeId) null else themeId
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

    fun updateVideoPlaybackProgress(episodeId: Int, positionMs: Long) {
        viewModelScope.launch {
            repository.saveVideoPlaybackPosition(episodeId, positionMs)
        }
    }
}
