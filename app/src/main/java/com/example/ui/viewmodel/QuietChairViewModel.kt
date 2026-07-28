package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.example.data.local.JournalEntryEntity
import com.example.data.local.QuietSessionEntity
import com.example.ui.screens.ChairType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class QuietChairUiState(
    val selectedChair: ChairType = ChairType.FOURTH_CHAIR,
    val isTimerRunning: Boolean = false,
    val selectedMinutes: Int = 3,
    val remainingSeconds: Int = 3 * 60,
    val isAudioPlaying: Boolean = false,
    val riverBurdenText: String = "",
    val isBurdenReleased: Boolean = false,
    val mirrorTruthText: String = "",
    val isMirrorSaved: Boolean = false,
    val quietSessions: List<QuietSessionEntity> = emptyList(),
    val totalQuietSeconds: Int = 0
)

private data class TimerAudioState(
    val selectedChair: ChairType,
    val isTimerRunning: Boolean,
    val selectedMinutes: Int,
    val remainingSeconds: Int,
    val isAudioPlaying: Boolean
)

private data class ReflectionToolsState(
    val riverBurdenText: String,
    val isBurdenReleased: Boolean,
    val mirrorTruthText: String,
    val isMirrorSaved: Boolean
)

/**
 * Specialized ViewModel for managing the 'Room Without Walls' experience,
 * companion chair selections, stillness breathing timers, and symbolic reflection tools.
 */
class QuietChairViewModel(application: Application) : BaseFourthChairViewModel(application) {

    private val _selectedChair = MutableStateFlow(ChairType.FOURTH_CHAIR)
    private val _isTimerRunning = MutableStateFlow(false)
    private val _selectedMinutes = MutableStateFlow(3)
    private val _remainingSeconds = MutableStateFlow(3 * 60)
    private val _isAudioPlaying = MutableStateFlow(false)
    private val _riverBurdenText = MutableStateFlow("")
    private val _isBurdenReleased = MutableStateFlow(false)
    private val _mirrorTruthText = MutableStateFlow("")
    private val _isMirrorSaved = MutableStateFlow(false)

    private val timerAudioFlow = combine(
        _selectedChair,
        _isTimerRunning,
        _selectedMinutes,
        _remainingSeconds,
        _isAudioPlaying
    ) { chair, isRunning, mins, remSecs, isAudio ->
        TimerAudioState(chair, isRunning, mins, remSecs, isAudio)
    }

    private val reflectionToolsFlow = combine(
        _riverBurdenText,
        _isBurdenReleased,
        _mirrorTruthText,
        _isMirrorSaved
    ) { riverText, released, mirrorText, mirrorSaved ->
        ReflectionToolsState(riverText, released, mirrorText, mirrorSaved)
    }

    val quietChairUiState: StateFlow<QuietChairUiState> = combine(
        timerAudioFlow,
        reflectionToolsFlow,
        repository.quietSessions,
        repository.totalQuietSeconds
    ) { timerState, toolsState, sessions, totalSecs ->
        QuietChairUiState(
            selectedChair = timerState.selectedChair,
            isTimerRunning = timerState.isTimerRunning,
            selectedMinutes = timerState.selectedMinutes,
            remainingSeconds = timerState.remainingSeconds,
            isAudioPlaying = timerState.isAudioPlaying,
            riverBurdenText = toolsState.riverBurdenText,
            isBurdenReleased = toolsState.isBurdenReleased,
            mirrorTruthText = toolsState.mirrorTruthText,
            isMirrorSaved = toolsState.isMirrorSaved,
            quietSessions = sessions,
            totalQuietSeconds = totalSecs
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = QuietChairUiState()
    )

    fun selectChair(chair: ChairType) {
        _selectedChair.value = chair
    }

    fun setTimerMinutes(minutes: Int) {
        _selectedMinutes.value = minutes
        _remainingSeconds.value = minutes * 60
    }

    fun toggleTimer() {
        _isTimerRunning.value = !_isTimerRunning.value
    }

    fun tickTimer() {
        if (_remainingSeconds.value > 0) {
            _remainingSeconds.value -= 1
        } else {
            _isTimerRunning.value = false
        }
    }

    fun resetTimer() {
        _isTimerRunning.value = false
        _remainingSeconds.value = _selectedMinutes.value * 60
    }

    fun setAudioPlaying(isPlaying: Boolean) {
        _isAudioPlaying.value = isPlaying
    }

    fun logQuietSession(durationSeconds: Int, ambientMode: String, reflection: String) {
        viewModelScope.launch {
            repository.saveQuietSession(durationSeconds, ambientMode, reflection)
        }
    }

    fun releaseBurdenIntoRiver(burdenText: String) {
        _riverBurdenText.value = burdenText
        _isBurdenReleased.value = true
        viewModelScope.launch {
            repository.saveJournalEntry(
                JournalEntryEntity(
                    episodeId = null,
                    episodeTitle = "River of Change",
                    promptQuestion = "What burden do you want to surrender to the river?",
                    userReflection = burdenText,
                    mood = "Surrendered"
                )
            )
        }
    }

    fun recordMirrorTruth(truthText: String) {
        _mirrorTruthText.value = truthText
        _isMirrorSaved.value = true
        viewModelScope.launch {
            repository.saveJournalEntry(
                JournalEntryEntity(
                    episodeId = null,
                    episodeTitle = "Mirror That Never Lies",
                    promptQuestion = "What truth does the Mirror reveal to you today?",
                    userReflection = truthText,
                    mood = "Honest"
                )
            )
        }
    }
}
