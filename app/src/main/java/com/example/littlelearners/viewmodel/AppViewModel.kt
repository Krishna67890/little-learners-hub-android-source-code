package com.example.littlelearners.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.littlelearners.audio.SpeechAndSoundManager
import com.example.littlelearners.audio.TtsLanguageStatus
import com.example.littlelearners.data.BarakhadiProgressState
import com.example.littlelearners.data.CategoryProgress
import com.example.littlelearners.data.ChildProfile
import com.example.littlelearners.data.ClassProgressState
import com.example.littlelearners.data.CurriculumAndRewardsData
import com.example.littlelearners.data.GameHistoryEntry
import com.example.littlelearners.data.HindiBarakhadiData
import com.example.littlelearners.data.HubRewardsState
import com.example.littlelearners.data.LocalProgressRepository
import com.example.littlelearners.data.MarathiBarakhadiData
import com.example.littlelearners.data.PrimaryProceduralGenerators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = LocalProgressRepository(application)
    val audioManager = SpeechAndSoundManager(application)

    private val _selectedAgeGroup = MutableStateFlow(repository.getAgeGroup())
    val selectedAgeGroup: StateFlow<String> = _selectedAgeGroup.asStateFlow()

    private val _isOnboarded = MutableStateFlow(repository.isOnboardingCompleted())
    val isOnboarded: StateFlow<Boolean> = _isOnboarded.asStateFlow()

    private val _soundEnabled = MutableStateFlow(repository.getSoundEnabled())
    val soundEnabled: StateFlow<Boolean> = _soundEnabled.asStateFlow()

    private val _categoryProgress = MutableStateFlow(repository.getCategoryProgress())
    val categoryProgress: StateFlow<CategoryProgress> = _categoryProgress.asStateFlow()

    private val _gameHistory = MutableStateFlow(repository.getGameHistory())
    val gameHistory: StateFlow<List<GameHistoryEntry>> = _gameHistory.asStateFlow()

    private val _hubState = MutableStateFlow(repository.getHubRewardsState())
    val hubState: StateFlow<HubRewardsState> = _hubState.asStateFlow()

    private val _children = MutableStateFlow(repository.getChildren(CurriculumAndRewardsData.defaultChildren))
    val children: StateFlow<List<ChildProfile>> = _children.asStateFlow()

    private val _activeChildId = MutableStateFlow(_children.value.firstOrNull()?.id ?: 0)
    val activeChildId: StateFlow<Int> = _activeChildId.asStateFlow()

    private val _hindiBarakhadiState = MutableStateFlow(repository.getBarakhadiProgress(isMarathi = false))
    val hindiBarakhadiState: StateFlow<BarakhadiProgressState> = _hindiBarakhadiState.asStateFlow()

    private val _marathiBarakhadiState = MutableStateFlow(repository.getBarakhadiProgress(isMarathi = true))
    val marathiBarakhadiState: StateFlow<BarakhadiProgressState> = _marathiBarakhadiState.asStateFlow()

    private val _class1State = MutableStateFlow(repository.getClassProgress(1))
    val class1State: StateFlow<ClassProgressState> = _class1State.asStateFlow()

    private val _class2State = MutableStateFlow(repository.getClassProgress(2))
    val class2State: StateFlow<ClassProgressState> = _class2State.asStateFlow()

    private val _class3State = MutableStateFlow(repository.getClassProgress(3))
    val class3State: StateFlow<ClassProgressState> = _class3State.asStateFlow()

    val isSpeaking: StateFlow<Boolean> = audioManager.isSpeaking
    val ttsLanguageStatus: StateFlow<TtsLanguageStatus> = audioManager.ttsLanguageStatus

    init {
        audioManager.soundEnabled = _soundEnabled.value
        updateDailyStreakIfNeeded()
    }

    private fun todayString(): String = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

    private fun updateDailyStreakIfNeeded() {
        val today = todayString()
        val current = _hubState.value
        if (current.lastActiveDate != today) {
            val nextStreak = if (current.lastActiveDate.isEmpty()) current.streakDays else current.streakDays + 1
            val updated = current.copy(streakDays = nextStreak, lastActiveDate = today)
            _hubState.value = updated
            repository.saveHubRewardsState(updated)
        }
    }

    fun classStateFlow(classLevel: Int): StateFlow<ClassProgressState> = when (classLevel) {
        1 -> class1State
        2 -> class2State
        else -> class3State
    }

    private fun setClassState(classLevel: Int, state: ClassProgressState) {
        when (classLevel) {
            1 -> _class1State.value = state
            2 -> _class2State.value = state
            else -> _class3State.value = state
        }
        repository.saveClassProgress(classLevel, state)
    }

    fun completeOnboarding(name: String, age: Int, classLabel: String, avatar: String) {
        val cleanName = name.trim().ifEmpty { "Learner" }
        val normalizedClass = when (classLabel) {
            "Junior KG", "LKG (Junior KG)" -> "LKG"
            "Senior KG", "UKG (Senior KG)" -> "UKG"
            "1st Grade", "1st Standard" -> "Class 1"
            "2nd Standard" -> "Class 2"
            "3rd Standard" -> "Class 3"
            else -> classLabel
        }
        val nextId = (_children.value.maxOfOrNull { it.id } ?: 0) + 1
        val newChild = ChildProfile(
            id = nextId,
            name = cleanName,
            age = age.coerceIn(2, 12),
            avatar = avatar,
            grade = normalizedClass
        )
        val updatedChildren = _children.value + newChild
        _children.value = updatedChildren
        _activeChildId.value = newChild.id
        _selectedAgeGroup.value = normalizedClass
        _isOnboarded.value = true
        repository.saveChildren(updatedChildren)
        repository.saveAgeGroup(normalizedClass)
        repository.setOnboardingCompleted(true)
        audioManager.playSuccessTone()
        speak("Welcome $cleanName! Let's learn $normalizedClass together with Buddy!", "en")
    }

    fun selectAgeGroup(ageGroup: String) {
        _selectedAgeGroup.value = ageGroup
        repository.saveAgeGroup(ageGroup)
        val active = _children.value.firstOrNull { it.id == _activeChildId.value }
        if (active != null && active.grade != ageGroup) {
            val updated = _children.value.map { if (it.id == active.id) it.copy(grade = ageGroup) else it }
            _children.value = updated
            repository.saveChildren(updated)
        }
        audioManager.playTapTone()
    }

    fun selectActiveChild(childId: Int) {
        _activeChildId.value = childId
        val selectedChild = _children.value.firstOrNull { it.id == childId }
        if (selectedChild != null) {
            _selectedAgeGroup.value = selectedChild.grade
            repository.saveAgeGroup(selectedChild.grade)
        }
        audioManager.playTapTone()
    }

    fun addChildProfile(name: String, age: Int, grade: String, avatar: String) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        val nextId = (_children.value.maxOfOrNull { it.id } ?: 0) + 1
        val newChild = ChildProfile(
            id = nextId,
            name = cleanName,
            age = age.coerceIn(2, 12),
            avatar = avatar,
            grade = grade
        )
        val updated = _children.value + newChild
        _children.value = updated
        _activeChildId.value = newChild.id
        _selectedAgeGroup.value = grade
        _isOnboarded.value = true
        repository.saveChildren(updated)
        repository.saveAgeGroup(grade)
        repository.setOnboardingCompleted(true)
        audioManager.playSuccessTone()
    }

    fun toggleSound() {
        val next = !_soundEnabled.value
        _soundEnabled.value = next
        audioManager.soundEnabled = next
        repository.saveSoundEnabled(next)
        if (!next) {
            audioManager.stopSpeaking()
        } else {
            audioManager.playTapTone()
        }
    }

    fun setPreferredLanguage(langCode: String) {
        val updated = _hubState.value.copy(preferredLanguage = langCode)
        _hubState.value = updated
        repository.saveHubRewardsState(updated)
    }

    fun setReducedMotion(enabled: Boolean) {
        val updated = _hubState.value.copy(reducedMotion = enabled)
        _hubState.value = updated
        repository.saveHubRewardsState(updated)
    }

    fun setContinueLearning(title: String, routeKey: String) {
        val updated = _hubState.value.copy(lastContinueTitle = title, lastContinueRouteKey = routeKey)
        _hubState.value = updated
        repository.saveHubRewardsState(updated)
    }

    fun completeDailyMission(missionId: String, starReward: Int = 5) {
        val current = _hubState.value
        if (missionId in current.dailyMissionsDone) return
        val nextStars = current.stars + starReward
        val nextBadges = current.earnedBadges.toMutableSet()
        if (nextStars >= 50) nextBadges.add("star_collector")
        val updated = current.copy(
            stars = nextStars,
            dailyMissionsDone = current.dailyMissionsDone + missionId,
            earnedBadges = nextBadges
        )
        _hubState.value = updated
        repository.saveHubRewardsState(updated)
        audioManager.playSuccessTone()
    }

    fun unlockWorld(worldId: String) {
        val current = _hubState.value
        if (worldId in current.unlockedWorlds) return
        val updated = current.copy(unlockedWorlds = current.unlockedWorlds + worldId, stars = current.stars + 3)
        _hubState.value = updated
        repository.saveHubRewardsState(updated)
    }

    fun awardLessonAndStars(lessonTitle: String, starsToAdd: Int = 3, badgeId: String? = null) {
        val current = _hubState.value
        val nextBadges = current.earnedBadges.toMutableSet()
        if (badgeId != null) nextBadges.add(badgeId)
        val nextStars = current.stars + starsToAdd
        if (nextStars >= 50) nextBadges.add("star_collector")
        if (nextStars >= 100) nextBadges.add("super_learner")
        if (nextStars >= 200) nextBadges.add("galaxy_legend")
        if (current.streakDays >= 5) nextBadges.add("streak_keeper")
        if (lessonTitle.contains("Voice", ignoreCase = true)) nextBadges.add("voice_champion")
        if (lessonTitle.contains("Rhymes", ignoreCase = true) || lessonTitle.contains("Story", ignoreCase = true)) {
            nextBadges.add("rhyme_singer")
        }
        val nextWorlds = current.unlockedWorlds.toMutableSet()
        if (nextStars >= 30) nextWorlds.add("dinosaur_valley")
        if (nextStars >= 35) nextWorlds.add("ocean_world")
        if (nextStars >= 40) nextWorlds.add("space_explorer")
        if (nextStars >= 45) nextWorlds.add("nature_garden")
        if (nextStars >= 50) nextWorlds.add("english_town")
        if (nextStars >= 55) nextWorlds.add("science_discovery")
        if (nextWorlds.size >= 8) nextBadges.add("world_traveler")

        val updated = current.copy(
            stars = nextStars,
            completedLessons = current.completedLessons + lessonTitle,
            earnedBadges = nextBadges,
            unlockedWorlds = nextWorlds
        )
        _hubState.value = updated
        repository.saveHubRewardsState(updated)
    }

    fun updateCategoryProgress(category: String, delta: Int) {
        val current = _categoryProgress.value
        val updated = when (category) {
            "alphabet" -> current.copy(alphabet = (current.alphabet + delta).coerceIn(0, 100))
            "numbers" -> current.copy(numbers = (current.numbers + delta).coerceIn(0, 100))
            "shapes" -> current.copy(shapes = (current.shapes + delta).coerceIn(0, 100))
            "rhymes" -> current.copy(rhymes = (current.rhymes + delta).coerceIn(0, 100))
            "gk" -> current.copy(gk = (current.gk + delta).coerceIn(0, 100))
            else -> current
        }
        _categoryProgress.value = updated
        repository.saveCategoryProgress(updated)
    }

    fun recordLearningMilestone(category: String, boost: Int = 5) {
        updateCategoryProgress(category, boost)
        val missionId = when (category) {
            "alphabet" -> "mission_abc"
            "numbers" -> "mission_123"
            else -> "mission_explore"
        }
        val categoryBadge = when (category) {
            "alphabet" -> "abc_explorer"
            "numbers" -> "number_wizard"
            "shapes" -> "shape_detective"
            "rhymes" -> "rhyme_singer"
            "gk" -> "safari_ranger"
            else -> null
        }
        completeDailyMission(missionId, starReward = 3)
        awardLessonAndStars("Milestone: $category", starsToAdd = 2, badgeId = categoryBadge)
    }

    fun addGameHistory(gameName: String, score: Int, level: Int) {
        if (score <= 0) return
        val dateStr = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date())
        val entry = GameHistoryEntry(gameName = gameName, score = score, level = level, date = dateStr)
        val updated = (listOf(entry) + _gameHistory.value).take(20)
        _gameHistory.value = updated
        repository.saveGameHistory(updated)
        awardLessonAndStars("Game: $gameName", starsToAdd = 4, badgeId = "game_hero")
    }

    fun selectBarakhadiConsonant(isMarathi: Boolean, consonant: String) {
        val current = if (isMarathi) _marathiBarakhadiState.value else _hindiBarakhadiState.value
        val updated = current.copy(lastConsonant = consonant)
        if (isMarathi) _marathiBarakhadiState.value = updated else _hindiBarakhadiState.value = updated
        repository.saveBarakhadiProgress(isMarathi, updated)
    }

    fun recordBarakhadiPractice(isMarathi: Boolean, cellId: String, consonant: String, starsReward: Int = 1) {
        val current = if (isMarathi) _marathiBarakhadiState.value else _hindiBarakhadiState.value
        val isNewCell = cellId !in current.completedCombinations
        val nextCombos = current.completedCombinations + cellId
        val rowCount = nextCombos.count { it.startsWith("${consonant}_") }
        val nextCompletedConsonants = if (rowCount >= 4) current.completedConsonants + consonant else current.completedConsonants

        val groups = if (isMarathi) MarathiBarakhadiData.consonantGroups else HindiBarakhadiData.consonantGroups
        val currentGroup = groups.firstOrNull { consonant in it.consonants }
        val groupDone = currentGroup != null && currentGroup.consonants.count { it in nextCompletedConsonants } >= 2
        val targetUnlocked = if (groupDone && currentGroup != null) {
            maxOf(current.unlockedLevel, (currentGroup.level + 1).coerceAtMost(groups.size))
        } else current.unlockedLevel

        val actualStars = if (isNewCell) starsReward else 0
        val updated = current.copy(
            unlockedLevel = targetUnlocked,
            completedConsonants = nextCompletedConsonants,
            completedCombinations = nextCombos,
            starsEarned = current.starsEarned + actualStars,
            lastConsonant = consonant
        )
        if (isMarathi) _marathiBarakhadiState.value = updated else _hindiBarakhadiState.value = updated
        repository.saveBarakhadiProgress(isMarathi, updated)

        if (actualStars > 0) {
            val langTitle = if (isMarathi) "Marathi Barakhadi: $consonant" else "Hindi Barakhadi: $consonant"
            val bBadge = if (isMarathi) "marathi_barakhadi_star" else "hindi_barakhadi_star"
            awardLessonAndStars(langTitle, starsToAdd = actualStars, badgeId = bBadge)
            updateCategoryProgress("alphabet", 2)
        }
    }

    fun recordBarakhadiGameWin(isMarathi: Boolean, gameName: String, starsReward: Int = 3) {
        val current = if (isMarathi) _marathiBarakhadiState.value else _hindiBarakhadiState.value
        val maxGroup = if (isMarathi) MarathiBarakhadiData.consonantGroups.size else HindiBarakhadiData.consonantGroups.size
        val nextUnlocked = if (current.starsEarned + starsReward >= current.unlockedLevel * 5) {
            (current.unlockedLevel + 1).coerceAtMost(maxGroup)
        } else current.unlockedLevel
        val updated = current.copy(unlockedLevel = nextUnlocked, starsEarned = current.starsEarned + starsReward)
        if (isMarathi) _marathiBarakhadiState.value = updated else _hindiBarakhadiState.value = updated
        repository.saveBarakhadiProgress(isMarathi, updated)
        val bBadge = if (isMarathi) "marathi_barakhadi_star" else "hindi_barakhadi_star"
        awardLessonAndStars(gameName, starsToAdd = starsReward, badgeId = bBadge)
    }

    // --- Primary Classes 1, 2 & 3 Management ---

    fun setClassDifficulty(classLevel: Int, difficultyMode: Int) {
        val current = classStateFlow(classLevel).value
        val updated = current.copy(difficultyMode = difficultyMode.coerceIn(1, 3))
        setClassState(classLevel, updated)
        audioManager.playTapTone()
    }

    fun recordPrimaryPractice(
        classLevel: Int,
        subjectId: String,
        chapterId: String,
        questionId: String,
        isCorrect: Boolean,
        starsReward: Int = 2
    ) {
        val current = classStateFlow(classLevel).value
        val nextWrong = if (isCorrect) current.wrongQuestionIds - questionId else current.wrongQuestionIds + questionId
        val nextMap = current.subjectProgress.toMutableMap()
        if (isCorrect) {
            nextMap[subjectId] = ((nextMap[subjectId] ?: 0) + 12).coerceIn(0, 100)
        }
        val nextStars = if (isCorrect) current.starsEarned + starsReward else current.starsEarned
        val updated = current.copy(
            subjectProgress = nextMap,
            wrongQuestionIds = nextWrong,
            starsEarned = nextStars,
            lastRecommendedChapterId = chapterId
        )
        setClassState(classLevel, updated)
        if (isCorrect) {
            awardLessonAndStars("Class $classLevel: $subjectId", starsToAdd = starsReward)
        }
    }

    fun markPrimaryChapterComplete(classLevel: Int, subjectId: String, chapterId: String) {
        val current = classStateFlow(classLevel).value
        val nextCompleted = current.completedChapters + chapterId
        val nextMap = current.subjectProgress.toMutableMap()
        val totalChaptersInSubject = PrimaryProceduralGenerators.subjectsForClass(classLevel)
            .firstOrNull { it.id == subjectId }?.chapters?.size?.coerceAtLeast(1) ?: 3
        val doneInSubject = PrimaryProceduralGenerators.subjectsForClass(classLevel)
            .firstOrNull { it.id == subjectId }?.chapters?.count { it.id in nextCompleted } ?: 1
        val pctFromChapters = ((doneInSubject * 100f) / totalChaptersInSubject).toInt().coerceIn(0, 100)
        nextMap[subjectId] = maxOf(nextMap[subjectId] ?: 0, pctFromChapters)

        val nextUnlocked = if (nextCompleted.size >= 2) maxOf(current.unlockedLevel, 2) else current.unlockedLevel
        val nextBadges = current.badgesEarned.toMutableSet()
        if (nextCompleted.size >= 3) nextBadges.add("class${classLevel}_scholar")
        if (nextCompleted.size >= 8) nextBadges.add("class${classLevel}_champion")

        val isNewChapter = chapterId !in current.completedChapters
        val bonus = if (isNewChapter) 5 else 0
        val updated = current.copy(
            unlockedLevel = nextUnlocked,
            subjectProgress = nextMap,
            completedChapters = nextCompleted,
            starsEarned = current.starsEarned + bonus,
            badgesEarned = nextBadges,
            lastRecommendedChapterId = chapterId
        )
        setClassState(classLevel, updated)
        if (bonus > 0) {
            awardLessonAndStars("Class $classLevel Chapter $chapterId", starsToAdd = bonus, badgeId = "class${classLevel}_scholar")
        }
    }

    fun recordPrimaryAssessment(classLevel: Int, assessmentKey: String, scorePct: Int, starsReward: Int) {
        val current = classStateFlow(classLevel).value
        val nextScores = current.assessmentScores.toMutableMap()
        nextScores[assessmentKey] = maxOf(nextScores[assessmentKey] ?: 0, scorePct.coerceIn(0, 100))
        val nextUnlocked = if (scorePct >= 60) maxOf(current.unlockedLevel, 2) else current.unlockedLevel
        val nextBadges = current.badgesEarned.toMutableSet()
        if (scorePct >= 80) nextBadges.add("quiz_whiz_c$classLevel")
        val updated = current.copy(
            unlockedLevel = nextUnlocked,
            assessmentScores = nextScores,
            starsEarned = current.starsEarned + starsReward,
            badgesEarned = nextBadges
        )
        setClassState(classLevel, updated)
        val hubBadge = if (scorePct >= 80) "quiz_whiz" else null
        awardLessonAndStars("Class $classLevel Assessment: $assessmentKey", starsToAdd = starsReward, badgeId = hubBadge)
    }

    fun recordPrimaryGameWin(classLevel: Int, gameTitle: String, starsReward: Int = 3) {
        val current = classStateFlow(classLevel).value
        val nextBadges = current.badgesEarned + "game_star_c$classLevel"
        val updated = current.copy(
            starsEarned = current.starsEarned + starsReward,
            badgesEarned = nextBadges
        )
        setClassState(classLevel, updated)
        addGameHistory("Class $classLevel: $gameTitle", score = starsReward * 10, level = classLevel)
    }

    fun speak(
        text: String,
        languageCode: String = "en",
        rate: Float = 0.9f,
        pitch: Float = 1.0f,
        phoneticFallback: String? = null,
        onComplete: (() -> Unit)? = null
    ) {
        audioManager.speak(text, languageCode, rate, pitch, phoneticFallback, onComplete)
    }

    fun stopSpeaking() {
        audioManager.stopSpeaking()
    }

    override fun onCleared() {
        super.onCleared()
        audioManager.release()
    }
}
