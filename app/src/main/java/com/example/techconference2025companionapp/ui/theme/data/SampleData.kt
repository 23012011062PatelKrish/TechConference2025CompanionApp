package com.example.techconference2025companionapp.data

// --- Sample Data for Conference App ---

object SampleData {
    val featuredSpeakers = listOf(
        Speaker(1, "Dr. Emily Chen", "AI Researcher", "Google AI", 'E'),
        Speaker(2, "Jake Wharton", "Android GDE", "Square", 'J'),
        Speaker(3, "Sarah Connor", "Security Expert", "Cyberdyne", 'S'),
        Speaker(4, "Markus Persson", "Game Designer", "Mojang Studios", 'M'),
    )

    val fullSchedule = listOf(
        Session(1, "9:00 AM", "ALL", "Opening Ceremony", "Various", "Welcome and opening remarks for Tech Conference 2025. Get ready for an exciting day!", room = "Main Stage"),
        Session(2, "10:00 AM", "KEYNOTE", "The Future of AI", "Dr. Emily Chen", "A groundbreaking keynote on the advancements and ethical considerations of Artificial Intelligence.", room = "Main Stage - West Hall"),
        Session(3, "11:30 AM", "WORKSHOP", "Kotlin Multiplatform", "Jake Wharton", "An interactive workshop exploring the benefits and challenges of Kotlin Multiplatform development.", room = "Room 201 - Mobile Track"),
        Session(4, "1:00 PM", "NETWORKING", "Lunch & Connect", "Various", "Gourmet lunch provided for all attendees. Network with peers and speakers.", room = "Grand Ballroom"),
        Session(5, "2:30 PM", "WORKSHOP", "Cloud Scalability", "Sarah Connor", "Learn best practices for building scalable cloud-native applications and ensuring security.", room = "Room 304 - East Wing"),
        Session(6, "4:00 PM", "KEYNOTE", "Metaverse Design", "Markus Persson", "Exploring the creative challenges and technical hurdles of building large-scale virtual worlds.", room = "Main Stage - West Hall"),
    )

    val latestReviews = listOf(
        Review(1, "Alice Johnson", "Great event! Well-organized.", 5, 'A'),
        Review(2, "Bob Smith", "Loved the keynote!", 4, 'B'),
        Review(3, "Charlie Davis", "Workshops were crowded, but content was solid.", 3, 'C'),
        Review(4, "Diana Prince", "The networking lunch was the best part!", 5, 'D'),
    )
}