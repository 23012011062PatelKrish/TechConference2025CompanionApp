package com.example.techconference2025companionapp.data

// --- Data Models for Conference App ---

data class Speaker(
    val id: Int,
    val name: String,
    val title: String,
    val company: String,
    val avatarChar: Char
)

data class Session(
    val id: Int,
    val time: String,
    val type: String, // e.g., "ALL", "KEYNOTE", "WORKSHOP"
    val title: String,
    val speaker: String,
    val details: String,
    val room: String? = null,
    // State for progressive disclosure (should ideally be in ViewModel state, but added here for simplicity if treated as display state)
    val isExpanded: Boolean = false
)

data class Review(
    val id: Int,
    val user: String,
    val comment: String,
    val rating: Int, // 1-5 stars
    val avatarChar: Char
)