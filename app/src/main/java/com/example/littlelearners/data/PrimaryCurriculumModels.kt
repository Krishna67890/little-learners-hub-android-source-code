package com.example.littlelearners.data

import kotlinx.serialization.Serializable

data class PrimaryLessonPoint(
    val badge: String,
    val title: String,
    val detail: String,
    val example: String = "",
    val speakText: String = "",
    val langCode: String = "en"
)

data class PrimaryQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val hint: String,
    val explanation: String,
    val langCode: String = "en",
    val difficulty: Int = 1
)

data class PrimaryChapter(
    val id: String,
    val subjectId: String,
    val title: String,
    val subtitle: String,
    val level: Int = 1,
    val buddyIntro: String,
    val points: List<PrimaryLessonPoint>,
    val writingPrompt: String,
    val writingSample: String,
    val questions: List<PrimaryQuestion>
)

data class PrimarySubjectSpec(
    val id: String,
    val title: String,
    val icon: String,
    val colorHex: Long,
    val description: String,
    val chapters: List<PrimaryChapter>
)

data class PrimaryGameSpec(
    val id: String,
    val title: String,
    val category: String,
    val icon: String,
    val description: String,
    val colorHex: Long
)

@Serializable
data class ClassProgressState(
    val classLevel: Int = 1,
    val unlockedLevel: Int = 1,
    val difficultyMode: Int = 2,
    val subjectProgress: Map<String, Int> = mapOf(
        "english" to 0,
        "hindi" to 0,
        "marathi" to 0,
        "math" to 0,
        "evs" to 0
    ),
    val completedChapters: Set<String> = emptySet(),
    val wrongQuestionIds: Set<String> = emptySet(),
    val assessmentScores: Map<String, Int> = emptyMap(),
    val starsEarned: Int = 0,
    val badgesEarned: Set<String> = emptySet(),
    val lastRecommendedChapterId: String = ""
) {
    fun overallMastery(): Int {
        if (subjectProgress.isEmpty()) return 0
        return subjectProgress.values.sum() / subjectProgress.size
    }
}
