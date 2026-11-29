package com.example.littlelearners.data

import androidx.compose.ui.graphics.Color

data class CurriculumLesson(
    val id: String,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val routeKey: String,
    val color: Color
)

data class DailyMission(
    val id: String,
    val title: String,
    val rewardStars: Int,
    val routeKey: String
)

data class RewardBadgeInfo(
    val id: String,
    val title: String,
    val description: String,
    val emoji: String,
    val routeKey: String = "alphabet",
    val accentColor: Color = Color(0xFFFFA000)
)

object CurriculumAndRewardsData {
    val kindergartenLevels = listOf("Nursery", "LKG", "UKG", "Class 1", "Class 2", "Class 3")

    val defaultChildren = emptyList<ChildProfile>()

    val curriculumByLevel = mapOf(
        "Nursery" to listOf(
            CurriculumLesson("nur_abc", "Basic Alphabet", "Recognize A–Z & letters", "🔤", "alphabet", Color(0xFF3498DB)),
            CurriculumLesson("nur_123", "Numbers 1–20", "Count objects 1 to 20", "🔢", "numbers", Color(0xFFE74C3C)),
            CurriculumLesson("nur_col", "Primary Colors & Shapes", "Red, Blue, Yellow & Circles", "🟨", "shapes", Color(0xFFF39C12)),
            CurriculumLesson("nur_ani", "Friendly Animals", "Common animals & sounds", "🦁", "animals", Color(0xFF4CAF50)),
            CurriculumLesson("nur_games", "Little Kids Games", "Bubbles, Big/Small & Matching", "🧩", "games", Color(0xFFE91E63)),
            CurriculumLesson("nur_art", "Finger Art Studio", "Color, doodle & save to Photos", "🖌️", "art", Color(0xFFAB47BC))
        ),
        "LKG" to listOf(
            CurriculumLesson("lkg_abc", "Alphabet & Phonics", "A–Z sounds & letter tracing", "✏️", "alphabet", Color(0xFF3498DB)),
            CurriculumLesson("lkg_hi_bk", "Hindi Barakhadi", "हिंदी बाराखड़ी क से ज्ञ तक", "🪷", "hindi_barakhadi", Color(0xFFE65100)),
            CurriculumLesson("lkg_mr_bk", "Marathi Barakhadi", "मराठी बाराखडी क ते ज्ञ", "🚩", "marathi_barakhadi", Color(0xFF00897B)),
            CurriculumLesson("lkg_100", "Numbers 1–100", "Counting & early addition", "➕", "numbers", Color(0xFFE74C3C)),
            CurriculumLesson("lkg_shapes", "Colors & Shapes Quiz", "Explore 15 shapes & colors", "🎨", "shapes", Color(0xFFF39C12)),
            CurriculumLesson("lkg_voice", "Voice Speaking Practice", "Listen and repeat aloud", "🎤", "voice", Color(0xFF5C6BC0))
        ),
        "UKG" to listOf(
            CurriculumLesson("ukg_hi_bk", "Hindi Barakhadi Mastery", "मात्राएँ, अभ्यास व खेल", "🪷", "hindi_barakhadi", Color(0xFFE65100)),
            CurriculumLesson("ukg_mr_bk", "Marathi Barakhadi Mastery", "बाराखडी, जोडाक्षरे व खेळ", "🚩", "marathi_barakhadi", Color(0xFF00897B)),
            CurriculumLesson("ukg_words", "Word Formation", "Spell & read simple sentences", "📖", "games", Color(0xFFFF7043)),
            CurriculumLesson("ukg_1000", "Numbers 1–1000 & Logic", "Comparisons, order & +/-", "🧮", "numbers", Color(0xFFE74C3C)),
            CurriculumLesson("ukg_story", "Story Comprehension", "Read & answer questions", "📚", "stories", Color(0xFFFF7043)),
            CurriculumLesson("ukg_gk", "General Knowledge", "40 logic & world questions", "🧠", "gk", Color(0xFF9B59B6))
        ),
        "Class 1" to listOf(
            CurriculumLesson("c1_main", "Class 1 Academy", "English, Hindi, Marathi, Math & EVS", "1️⃣", "first_std", Color(0xFF3F51B5)),
            CurriculumLesson("c1_hi_bk", "Hindi Barakhadi & Matras", "मात्राएँ, शब्द व वाक्य", "🪷", "hindi_barakhadi", Color(0xFFE65100)),
            CurriculumLesson("c1_mr_bk", "Marathi Barakhadi & ळ", "बाराखडी व शब्दरचना", "🚩", "marathi_barakhadi", Color(0xFF00897B)),
            CurriculumLesson("c1_num", "Numbers 1–500 & Tables", "Place value, +/- & 2,3,4,5,10", "🔢", "numbers", Color(0xFFE74C3C))
        ),
        "Class 2" to listOf(
            CurriculumLesson("c2_main", "Class 2 Academy", "5 Subjects, Games & Assessments", "2️⃣", "second_std", Color(0xFF1E88E5)),
            CurriculumLesson("c2_num", "Numbers 1–10,000 & ×/÷", "Tables 2–12, Fractions & Money", "🧮", "numbers", Color(0xFFE74C3C)),
            CurriculumLesson("c2_hi_bk", "Hindi Sanyukt & Grammar", "संयुक्ताक्षर, संज्ञा व मुहावरे", "🪷", "hindi_barakhadi", Color(0xFFE65100)),
            CurriculumLesson("c2_mr_bk", "Marathi Grammar & म्हणी", "जोडाक्षरे, काळ व गोष्टी", "🚩", "marathi_barakhadi", Color(0xFF00897B))
        ),
        "Class 3" to listOf(
            CurriculumLesson("c3_main", "Class 3 Academy", "Advanced 5 Subjects & Science", "3️⃣", "third_std", Color(0xFF6A1B9A)),
            CurriculumLesson("c3_math", "Numbers 1–1,00,000 & Tables 20", "Fractions, Geometry & Olympiad", "📐", "numbers", Color(0xFFE74C3C)),
            CurriculumLesson("c3_lang", "Trilingual Fluency", "Essays, Letters & Comprehension", "🗣️", "languages", Color(0xFF00ACC1)),
            CurriculumLesson("c3_gk", "Science & General Knowledge", "Matter, Water Cycle & Space", "🔬", "gk", Color(0xFF9B59B6))
        )
    )

    val dailyMissions = listOf(
        DailyMission("mission_abc", "Trace or explore letters in Alphabet Adventure", 5, "alphabet"),
        DailyMission("mission_123", "Count or solve a quiz in Number Kingdom", 5, "numbers"),
        DailyMission("mission_explore", "Practice Hindi/Marathi or explore a Discovery World", 5, "worlds")
    )

    val badges = listOf(
        RewardBadgeInfo("first_star", "First Shiny Star", "Started your learning adventure with Buddy", "⭐", "alphabet", Color(0xFFFFB300)),
        RewardBadgeInfo("abc_explorer", "Alphabet Explorer", "Practiced A–Z letters, tracing & phonics", "🔤", "alphabet", Color(0xFF1E88E5)),
        RewardBadgeInfo("number_wizard", "Number Wizard", "Solved counting & math challenges in Number Kingdom", "🔢", "numbers", Color(0xFFE53935)),
        RewardBadgeInfo("hindi_barakhadi_star", "हिन्दी बाराखड़ी वीर", "Practiced Hindi Barakhadi letters & matras", "🪷", "hindi_barakhadi", Color(0xFFE65100)),
        RewardBadgeInfo("marathi_barakhadi_star", "मराठी बाराखडी तारा", "Practiced Marathi Barakhadi & ळ syllables", "🚩", "marathi_barakhadi", Color(0xFF00897B)),
        RewardBadgeInfo("shape_detective", "Shape & Color Pro", "Mastered shapes, patterns & colors", "🟨", "shapes", Color(0xFFF39C12)),
        RewardBadgeInfo("rhyme_singer", "Music & Story Star", "Listened to rhymes, songs or bedtime stories", "🎵", "stories", Color(0xFFEC407A)),
        RewardBadgeInfo("safari_ranger", "Safari & GK Ranger", "Explored Animal Safari or General Knowledge", "🦁", "animals", Color(0xFF43A047)),
        RewardBadgeInfo("voice_champion", "Voice Champion", "Practiced clear speaking in Voice Academy", "🎤", "voice", Color(0xFF5C6BC0)),
        RewardBadgeInfo("art_creator", "Little Artist", "Created & saved artwork to Photos Gallery", "🎨", "art", Color(0xFFAB47BC)),
        RewardBadgeInfo("game_hero", "Playful Thinker", "Won stars in an educational mini-game", "🎮", "games", Color(0xFFE91E63)),
        RewardBadgeInfo("world_traveler", "World Explorer", "Unlocked 8+ magical Discovery Worlds", "🌍", "worlds", Color(0xFF00ACC1)),
        RewardBadgeInfo("class1_scholar", "Class 1 Scholar", "Completed chapters in Class 1 Academy", "1️⃣", "first_std", Color(0xFF3F51B5)),
        RewardBadgeInfo("class2_scholar", "Class 2 Achiever", "Completed chapters in Class 2 Academy", "2️⃣", "second_std", Color(0xFF1976D2)),
        RewardBadgeInfo("class3_scholar", "Class 3 Master", "Completed chapters in Class 3 Academy", "3️⃣", "third_std", Color(0xFF6A1B9A)),
        RewardBadgeInfo("quiz_whiz", "Quiz Whiz", "Scored 80%+ in a Class 1–3 Assessment", "🧠", "class_selection", Color(0xFF00838F)),
        RewardBadgeInfo("streak_keeper", "5-Day Streak Hero", "Learned 5 days in a row with Buddy", "🔥", "class_selection", Color(0xFFFF5722)),
        RewardBadgeInfo("star_collector", "Star Collector", "Earned 50+ learning stars", "🌟", "games", Color(0xFFFFA000)),
        RewardBadgeInfo("super_learner", "Super Hero", "Earned 100+ learning stars", "🏆", "worlds", Color(0xFFD84315)),
        RewardBadgeInfo("galaxy_legend", "Galaxy Legend", "Earned 200+ learning stars!", "👑", "class_selection", Color(0xFF7B1FA2))
    )
}
