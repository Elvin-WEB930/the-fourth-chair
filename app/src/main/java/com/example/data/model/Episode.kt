package com.example.data.model

data class Season(
    val id: Int,
    val title: String,
    val subtitle: String,
    val episodeRange: String,
    val description: String
)

data class Episode(
    val id: Int,
    val seasonId: Int,
    val episodeNumberInSeason: Int,
    val title: String,
    val seasonTitle: String,
    val symbolicCompanion: String = "Me, Myself, and I",
    val symbolicLocation: String = "The Room Without Walls",
    val summary: String,
    val keyLesson: String,
    val reflectionQuestions: List<String>,
    val exerciseTitle: String,
    val exerciseDescription: String,
    val quote: String,
    val quoteAuthor: String = "The Fourth Chair",
    val scriptureOrWisdom: String? = null,
    val videoUrl: String = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
    val videoDuration: String = "12:45"
)
