package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.example.data.local.JournalEntryEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class JournalUiState(
    val searchQuery: String = "",
    val selectedFilterCategory: String = "All",
    val journalEntries: List<JournalEntryEntity> = emptyList(),
    val filteredEntries: List<JournalEntryEntity> = emptyList()
)

/**
 * Specialized ViewModel for managing personal space reflections and journal notes in Room DB.
 */
class JournalViewModel(application: Application) : BaseFourthChairViewModel(application) {

    private val _searchQuery = MutableStateFlow("")
    private val _selectedFilterCategory = MutableStateFlow("All")

    val journalUiState: StateFlow<JournalUiState> = combine(
        _searchQuery,
        _selectedFilterCategory,
        repository.allJournalEntries
    ) { query, category, entries ->
        val filtered = entries.filter { entry ->
            val matchesSearch = query.isBlank() ||
                    entry.userReflection.contains(query, ignoreCase = true) ||
                    entry.promptQuestion.contains(query, ignoreCase = true) ||
                    (entry.episodeTitle?.contains(query, ignoreCase = true) == true)

            val matchesCategory = when (category) {
                "Episodes" -> entry.episodeId != null
                "Chairs & Tools" -> entry.episodeId == null
                else -> true
            }

            matchesSearch && matchesCategory
        }

        JournalUiState(
            searchQuery = query,
            selectedFilterCategory = category,
            journalEntries = entries,
            filteredEntries = filtered
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = JournalUiState()
    )

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setFilterCategory(category: String) {
        _selectedFilterCategory.value = category
    }

    fun saveJournalEntry(
        episodeId: Int? = null,
        episodeTitle: String? = null,
        promptQuestion: String,
        userReflection: String,
        mood: String = "Peaceful"
    ) {
        if (userReflection.isBlank()) return
        viewModelScope.launch {
            repository.saveJournalEntry(
                JournalEntryEntity(
                    episodeId = episodeId,
                    episodeTitle = episodeTitle,
                    promptQuestion = promptQuestion,
                    userReflection = userReflection,
                    mood = mood
                )
            )
        }
    }

    fun deleteJournalEntry(entry: JournalEntryEntity) {
        viewModelScope.launch {
            repository.deleteJournalEntry(entry)
        }
    }
}
