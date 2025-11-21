package com.example.techconference2025companionapp.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.techconference2025companionapp.data.getSpeakerById
import com.example.techconference2025companionapp.ui.components.ReviewCard
import com.example.techconference2025companionapp.ui.components.SessionCard
import com.example.techconference2025companionapp.ui.components.SpeakerCard

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = viewModel()
) {
    // Collect the UI state from the ViewModel
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Tech Conference 2025",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            )
        }
    ) { paddingValues ->
        // Handle loading and error states
        when {
            uiState.isLoading -> LoadingScreen(Modifier.padding(paddingValues))
            uiState.error != null -> ErrorScreen(uiState.error!!, Modifier.padding(paddingValues))
            else -> DashboardContent(uiState, Modifier.padding(paddingValues))
        }
    }
}

// --- Content and Sections ---

@Composable
fun DashboardContent(uiState: DashboardUiState, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Featured Speakers Section
        item {
            SectionHeader("Featured Speakers")
            Spacer(modifier = Modifier.height(8.dp))
            FeaturedSpeakersRow(uiState.featuredSpeakers)
        }

        // 2. Upcoming Sessions Section
        item {
            SectionHeader("Upcoming Sessions")
            Spacer(modifier = Modifier.height(8.dp))
        }
        items(uiState.upcomingSessions) { session ->
            val speaker = getSpeakerById(session.speakerId)
            SessionCard(
                session = session,
                speakerName = speaker?.name ?: "Unknown Speaker"
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // 3. Latest Reviews Section
        item {
            SectionHeader("Latest Reviews")
            Spacer(modifier = Modifier.height(8.dp))
        }
        items(uiState.latestReviews) { review ->
            ReviewCard(review = review)
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Add some bottom padding for the floating action buttons or bottom bar
        item {
            Spacer(modifier = Modifier.height(64.dp))
        }
    }
}

@Composable
fun FeaturedSpeakersRow(speakers: List<Speaker>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 4.dp)
    ) {
        items(speakers) { speaker ->
            SpeakerCard(speaker = speaker, modifier = Modifier.fillMaxHeight())
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground
    )
}

// --- Status Screens ---

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator()
        Spacer(modifier = Modifier.height(16.dp))
        Text("Loading conference data...")
    }
}

@Composable
fun ErrorScreen(errorMessage: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Text("Error", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.error)
        Spacer(modifier = Modifier.height(8.dp))
        Text(errorMessage, color = MaterialTheme.colorScheme.error)
        Text("Please check your connection and try again.", style = MaterialTheme.typography.bodySmall)
    }
}