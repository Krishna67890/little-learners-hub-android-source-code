package com.example.littlelearners.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable
data class CategoryProgress(
    val alphabet: Int = 35,
    val numbers: Int = 40,
    val shapes: Int = 25,
    val rhymes: Int = 50,
    val gk: Int = 20
) {
    fun overallPercentage(): Int = (alphabet + numbers + shapes + rhymes + gk) / 5
}

@Serializable
data class GameHistoryEntry(
    val gameName: String,
    val score: Int,
    val level: Int,
    val date: String
)

@Serializable
data class ChildProfile(
    val id: Int,
    val name: String,
    val age: Int,
    val avatar: String,
    val grade: String
)

@Serializable
data class HubRewardsState(
    val stars: Int = 24,
    val streakDays: Int = 3,
    val lastActiveDate: String = "",
    val dailyMissionsDone: Set<String> = emptySet(),
    val completedLessons: Set<String> = setOf("Nursery: Alphabet Intro"),
    val unlockedWorlds: Set<String> = setOf(
        "number_kingdom", "math_adventure", "animal_safari",
        "color_shape_world", "storyland", "art_studio"
    ),
    val earnedBadges: Set<String> = setOf("first_star", "abc_explorer"),
    val preferredLanguage: String = "en",
    val reducedMotion: Boolean = false,
    val lastContinueTitle: String = "Alphabet Adventure",
    val lastContinueRouteKey: String = "alphabet"
)

@Serializable
data class BarakhadiProgressState(
    val unlockedLevel: Int = 1,
    val completedConsonants: Set<String> = emptySet(),
    val completedCombinations: Set<String> = emptySet(),
    val starsEarned: Int = 0,
    val lastConsonant: String = "क"
) {
    fun progressPercentage(totalConsonants: Int): Int {
        if (totalConsonants <= 0) return 0
        val totalCells = totalConsonants * 13
        return ((completedCombinations.size * 100f) / totalCells).toInt().coerceIn(0, 100)
    }
}

class LocalProgressRepository(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("little_learners_prefs", Context.MODE_PRIVATE)
    private val json = Json { ignoreUnknownKeys = true }

    fun getAgeGroup(): String = when (val raw = prefs.getString("age_group", "Nursery") ?: "Nursery") {
        "Junior KG" -> "LKG"
        "Senior KG" -> "UKG"
        "1st Grade" -> "Class 1"
        else -> raw
    }

    fun saveAgeGroup(ageGroup: String) {
        prefs.edit().putString("age_group", ageGroup).apply()
    }

    fun isOnboardingCompleted(): Boolean =
        prefs.getBoolean("onboarding_completed", false) || getChildren(emptyList()).isNotEmpty()

    fun setOnboardingCompleted(done: Boolean) {
        prefs.edit().putBoolean("onboarding_completed", done).apply()
    }

    fun getSoundEnabled(): Boolean = prefs.getBoolean("sound_enabled", true)
    fun saveSoundEnabled(enabled: Boolean) {
        prefs.edit().putBoolean("sound_enabled", enabled).apply()
    }

    fun getCategoryProgress(): CategoryProgress {
        val raw = prefs.getString("category_progress", null) ?: return CategoryProgress()
        return runCatching { json.decodeFromString<CategoryProgress>(raw) }
            .getOrDefault(CategoryProgress())
    }

    fun saveCategoryProgress(progress: CategoryProgress) {
        prefs.edit().putString("category_progress", json.encodeToString(progress)).apply()
    }

    fun getGameHistory(): List<GameHistoryEntry> {
        val raw = prefs.getString("game_history", null) ?: return emptyList()
        return runCatching { json.decodeFromString<List<GameHistoryEntry>>(raw) }
            .getOrDefault(emptyList())
    }

    fun saveGameHistory(history: List<GameHistoryEntry>) {
        prefs.edit().putString("game_history", json.encodeToString(history)).apply()
    }

    fun getChildren(defaultChildren: List<ChildProfile> = emptyList()): List<ChildProfile> {
        val raw = prefs.getString("children_profiles", null) ?: return defaultChildren
        return runCatching { json.decodeFromString<List<ChildProfile>>(raw) }
            .getOrNull() ?: defaultChildren
    }

    fun saveChildren(children: List<ChildProfile>) {
        prefs.edit().putString("children_profiles", json.encodeToString(children)).apply()
    }

    fun getHubRewardsState(): HubRewardsState {
        val raw = prefs.getString("hub_rewards_state", null) ?: return HubRewardsState()
        return runCatching { json.decodeFromString<HubRewardsState>(raw) }
            .getOrDefault(HubRewardsState())
    }

    fun saveHubRewardsState(state: HubRewardsState) {
        prefs.edit().putString("hub_rewards_state", json.encodeToString(state)).apply()
    }

    fun getBarakhadiProgress(isMarathi: Boolean): BarakhadiProgressState {
        val key = if (isMarathi) "marathi_barakhadi_progress" else "hindi_barakhadi_progress"
        val raw = prefs.getString(key, null) ?: return BarakhadiProgressState()
        return runCatching { json.decodeFromString<BarakhadiProgressState>(raw) }
            .getOrDefault(BarakhadiProgressState())
            .let { if (it.unlockedLevel < 1) it.copy(unlockedLevel = 1) else it }
    }

    fun saveBarakhadiProgress(isMarathi: Boolean, state: BarakhadiProgressState) {
        val key = if (isMarathi) "marathi_barakhadi_progress" else "hindi_barakhadi_progress"
        prefs.edit().putString(key, json.encodeToString(state)).apply()
    }

    fun getClassProgress(classLevel: Int): ClassProgressState {
        val key = "primary_class_${classLevel}_progress"
        val defaultState = ClassProgressState(classLevel = classLevel, unlockedLevel = 1)
        val raw = prefs.getString(key, null) ?: return defaultState
        return runCatching { json.decodeFromString<ClassProgressState>(raw) }
            .getOrDefault(defaultState)
            .let { if (it.unlockedLevel < 1) it.copy(unlockedLevel = 1) else it }
    }

    fun saveClassProgress(classLevel: Int, state: ClassProgressState) {
        val key = "primary_class_${classLevel}_progress"
        prefs.edit().putString(key, json.encodeToString(state)).apply()
    }
}
