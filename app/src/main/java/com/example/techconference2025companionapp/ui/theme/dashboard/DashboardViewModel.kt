package com.example.techconference2025companionapp.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.techconference2025companionapp.data.Review
import com.example.techconference2025companionapp.data.Session
import com.example.techconference2025companionapp.data.Speaker
import com.example.techconference2025companionapp.data.getReviewsForSession
import com.example.techconference2025companionapp.data.getSessions
import com.example.techconference2025companionapp.data.getSpeakers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * State class representing all data needed for the Dashboard screen.
 */
data class DashboardUiState(
    val upcomingSessions: List<Session> = emptyList(),
    val featuredSpeakers: List<Speaker> = emptyList(),
    val latestReviews: List<Review> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

class DashboardViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState

    init {
        loadDashboardData()
    }

    /**
     * Simulates fetching data from a repository/API.
     */
    private fun loadDashboardData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            try {
                // In a real app, these would be suspend functions calling a repository.
                val sessions = getSessions()
                val speakers = getSpeakers().take(3) // Get 3 featured speakers

                // Get latest reviews, focusing on the first session for the demo
                val session201Id = sessions.firstOrNull()?.id ?: -1
                val reviews = getReviewsForSession(session201Id)

                _uiState.update {
                    it.copy(
                        upcomingSessions = sessions,
                        featuredSpeakers = speakers,
                        latestReviews = reviews,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = "Failed to load data: ${e.localizedMessage}"
                    )
                }
            }
        }
    }
}