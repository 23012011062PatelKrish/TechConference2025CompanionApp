package com.example.techconference2025companionapp.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.delay

/**
 * Interface for the Conference Repository.
 * This contract defines the methods for retrieving all conference-related data,
 * abstracting away the data source (e.g., local cache, remote API, or mock data).
 */
interface ConferenceRepository {
    // Flows are used to provide reactive updates to the ViewModel
    fun getFeaturedSpeakers(): Flow<List<Speaker>>
    fun getFullSchedule(): Flow<List<Session>>
    fun getLatestReviews(): Flow<List<Review>>

    // In a real app, this would handle updates/interactions, e.g.,
    // suspend fun bookmarkSession(sessionId: Int)
}

/**
 * Concrete implementation of the repository using mock/sample data.
 * In a production app, this would be replaced or joined by a Remote/Local data source.
 */
class SampleConferenceRepository : ConferenceRepository {

    // Simple in-memory Flow to emit the static sample data
    override fun getFeaturedSpeakers(): Flow<List<Speaker>> = flowOf(SampleData.featuredSpeakers)

    override fun getFullSchedule(): Flow<List<Session>> = flowOf(SampleData.fullSchedule)

    override fun getLatestReviews(): Flow<List<Review>> = flowOf(SampleData.latestReviews)
}