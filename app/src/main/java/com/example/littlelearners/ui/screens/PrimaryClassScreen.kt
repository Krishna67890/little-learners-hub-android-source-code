package com.example.littlelearners.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.ClassProgressState
import com.example.littlelearners.data.PrimaryChapter
import com.example.littlelearners.data.PrimaryProceduralGenerators
import com.example.littlelearners.data.PrimarySubjectSpec
import com.example.littlelearners.ui.components.ConfettiCelebrationOverlay
import com.example.littlelearners.ui.theme.BrandAmber
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.SuccessGreen

private enum class PrimaryTab(val label: String) {
    DASHBOARD("📊 Dashboard"),
    SUBJECTS("📚 5 Subjects"),
    GAMES("🎮 Games"),
    ASSESSMENTS("📝 Quizzes")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PrimaryClassScreen(
    classLevel: Int,
    childName: String,
    streakDays: Int,
    classState: ClassProgressState,
    reducedMotion: Boolean = false,
    onSpeak: (text: String, lang: String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onSetDifficulty: (Int) -> Unit,
    onRecordPractice: (subjectId: String, chapterId: String, questionId: String, isCorrect: Boolean) -> Unit,
    onMarkChapterComplete: (subjectId: String, chapterId: String) -> Unit,
    onRecordAssessment: (assessmentKey: String, scorePct: Int, starsReward: Int) -> Unit,
    onGameWin: (gameTitle: String, stars: Int) -> Unit
) {
    val subjects = remember(classLevel) { PrimaryProceduralGenerators.subjectsForClass(classLevel) }
    var activeTab by remember(classLevel) { mutableStateOf(PrimaryTab.DASHBOARD) }
    var selectedSubjectId by remember(classLevel) { mutableStateOf(subjects.first().id) }
    var openChapter by remember(classLevel) { mutableStateOf<PrimaryChapter?>(null) }
    var showConfetti by remember { mutableStateOf(false) }

    val classTitle = when (classLevel) {
        1 -> "Class 1 – Foundation (Ages 6–7)"
        2 -> "Class 2 – Core Building (Ages 7–8)"
        else -> "Class 3 – Advanced Primary (Ages 8–9)"
    }

    if (openChapter != null) {
        BackHandler { openChapter = null }
    } else if (activeTab != PrimaryTab.DASHBOARD) {
        BackHandler { activeTab = PrimaryTab.DASHBOARD }
    }

    val activeSubject = subjects.firstOrNull { it.id == selectedSubjectId } ?: subjects.first()
    val nextRecommendedChapter = remember(subjects, classState.completedChapters) {
        subjects.flatMap { it.chapters }.firstOrNull { it.id !in classState.completedChapters }
            ?: subjects.first().chapters.first()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(classTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = BrandIndigo)
                                Text(
                                    "Hi $childName! Level ${classState.unlockedLevel} Open • ⭐ ${classState.starsEarned} • 🔥 $streakDays day streak",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            OutlinedButton(onClick = {
                                onSpeak("Welcome $childName to $classTitle. Let's explore all five subjects!", "en")
                            }) { Text("🔊 Buddy") }
                        }

                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            PrimaryTab.entries.forEach { tab ->
                                FilterChip(
                                    selected = activeTab == tab && openChapter == null,
                                    onClick = {
                                        openChapter = null
                                        activeTab = tab
                                    },
                                    label = { Text(tab.label, fontWeight = FontWeight.Bold) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = BrandIndigo,
                                        selectedLabelColor = Color.White
                                    ),
                                    modifier = Modifier.testTag("primary_tab_${tab.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            }

            if (openChapter != null) {
                item {
                    PrimaryChapterDetailView(
                        chapter = openChapter!!,
                        isCompleted = openChapter!!.id in classState.completedChapters,
                        onBack = { openChapter = null },
                        onSpeak = onSpeak,
                        onPlaySuccess = {
                            showConfetti = true
                            onPlaySuccess()
                        },
                        onPlayError = onPlayError,
                        onRecordPractice = { qId, ok ->
                            onRecordPractice(openChapter!!.subjectId, openChapter!!.id, qId, ok)
                        },
                        onMarkDone = {
                            onMarkChapterComplete(openChapter!!.subjectId, openChapter!!.id)
                            showConfetti = true
                            onPlaySuccess()
                        }
                    )
                }
            } else {
                when (activeTab) {
                    PrimaryTab.DASHBOARD -> {
                        item {
                            PrimaryDashboardSection(
                                classLevel = classLevel,
                                subjects = subjects,
                                classState = classState,
                                nextChapter = nextRecommendedChapter,
                                onSetDifficulty = onSetDifficulty,
                                onOpenNextChapter = {
                                    selectedSubjectId = nextRecommendedChapter.subjectId
                                    activeTab = PrimaryTab.SUBJECTS
                                    openChapter = nextRecommendedChapter
                                },
                                onOpenSubject = { subj ->
                                    selectedSubjectId = subj.id
                                    activeTab = PrimaryTab.SUBJECTS
                                }
                            )
                        }
                    }
                    PrimaryTab.SUBJECTS -> {
                        item {
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                subjects.forEach { subj ->
                                    val c = Color(subj.colorHex)
                                    FilterChip(
                                        selected = subj.id == activeSubject.id,
                                        onClick = { selectedSubjectId = subj.id },
                                        label = { Text("${subj.icon} ${subj.title}", fontWeight = FontWeight.Bold) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = c,
                                            selectedLabelColor = Color.White
                                        ),
                                        modifier = Modifier.testTag("primary_subject_${subj.id}")
                                    )
                                }
                            }
                        }

                        item {
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(activeSubject.colorHex).copy(alpha = 0.12f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text("${activeSubject.icon} ${activeSubject.title}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Text(activeSubject.description, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }

                        items(activeSubject.chapters, key = { it.id }) { chapter ->
                            val isDone = chapter.id in classState.completedChapters
                            val c = Color(activeSubject.colorHex)
                            Card(
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { openChapter = chapter }
                                    .testTag("chapter_card_${chapter.id}")
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(chapter.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                        Text(chapter.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text(
                                            if (isDone) "✅ Completed • Level ${chapter.level}" else "🔓 Level ${chapter.level} Unlocked • ${chapter.questions.size} Practice Qs",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (isDone) SuccessGreen else c,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Button(
                                        onClick = { openChapter = chapter },
                                        colors = ButtonDefaults.buttonColors(containerColor = c)
                                    ) {
                                        Text("Open", color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                    PrimaryTab.GAMES -> {
                        item {
                            PrimaryGamesPanel(
                                classLevel = classLevel,
                                difficultyMode = classState.difficultyMode,
                                onSpeak = onSpeak,
                                onPlaySuccess = {
                                    showConfetti = true
                                    onPlaySuccess()
                                },
                                onPlayError = onPlayError,
                                onGameWin = onGameWin
                            )
                        }
                    }
                    PrimaryTab.ASSESSMENTS -> {
                        item {
                            PrimaryAssessmentPanel(
                                classLevel = classLevel,
                                subjects = subjects,
                                classState = classState,
                                onSpeak = onSpeak,
                                onPlaySuccess = {
                                    showConfetti = true
                                    onPlaySuccess()
                                },
                                onPlayError = onPlayError,
                                onRecordPractice = onRecordPractice,
                                onRecordAssessment = onRecordAssessment
                            )
                        }
                    }
                }
            }
        }

        ConfettiCelebrationOverlay(visible = showConfetti, reducedMotion = reducedMotion)
        if (showConfetti) {
            androidx.compose.runtime.LaunchedEffect(showConfetti) {
                kotlinx.coroutines.delay(1400)
                showConfetti = false
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PrimaryDashboardSection(
    classLevel: Int,
    subjects: List<PrimarySubjectSpec>,
    classState: ClassProgressState,
    nextChapter: PrimaryChapter,
    onSetDifficulty: (Int) -> Unit,
    onOpenNextChapter: () -> Unit,
    onOpenSubject: (PrimarySubjectSpec) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Recommended Next Lesson Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8EAF6)),
            modifier = Modifier.fillMaxWidth().clickable { onOpenNextChapter() }
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("🎯 Buddy Recommends Next", style = MaterialTheme.typography.labelLarge, color = BrandIndigo, fontWeight = FontWeight.Bold)
                    Text(nextChapter.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(nextChapter.subtitle, style = MaterialTheme.typography.bodySmall)
                }
                Button(onClick = onOpenNextChapter, modifier = Modifier.testTag("dashboard_continue_chapter")) {
                    Text("Start →")
                }
            }
        }

        // Parent Difficulty Control
        Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("👨‍👩‍👧 Parent Difficulty Control (Class $classLevel)", fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(1 to "Easy", 2 to "Standard", 3 to "Challenge").forEach { (mode, label) ->
                        FilterChip(
                            selected = classState.difficultyMode == mode,
                            onClick = { onSetDifficulty(mode) },
                            label = { Text(label, fontWeight = FontWeight.SemiBold) },
                            modifier = Modifier.testTag("difficulty_mode_$mode")
                        )
                    }
                }
            }
        }

        // Subject Progress Cards
        Text("5 Subject Progress", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        subjects.forEach { subj ->
            val pct = classState.subjectProgress[subj.id] ?: 0
            val c = Color(subj.colorHex)
            Card(
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth().clickable { onOpenSubject(subj) }
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${subj.icon} ${subj.title}", fontWeight = FontWeight.Bold)
                        Text("$pct% Mastery", fontWeight = FontWeight.Bold, color = c)
                    }
                    LinearProgressIndicator(
                        progress = { pct / 100f },
                        color = c,
                        trackColor = c.copy(alpha = 0.16f),
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50))
                    )
                }
            }
        }

        Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("🏅 Summary & Achievements", fontWeight = FontWeight.Bold)
                Text("Completed Chapters: ${classState.completedChapters.size} • Badges: ${classState.badgesEarned.size} • Pending Review Qs: ${classState.wrongQuestionIds.size}")
            }
        }
    }
}

@Composable
private fun PrimaryChapterDetailView(
    chapter: PrimaryChapter,
    isCompleted: Boolean,
    onBack: () -> Unit,
    onSpeak: (text: String, lang: String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onRecordPractice: (questionId: String, isCorrect: Boolean) -> Unit,
    onMarkDone: () -> Unit
) {
    var writingInput by remember(chapter.id) { mutableStateOf("") }
    var writingChecked by remember(chapter.id) { mutableStateOf(false) }
    var activeQIndex by remember(chapter.id) { mutableIntStateOf(0) }
    var selectedOpt by remember(chapter.id, activeQIndex) { mutableStateOf<Int?>(null) }
    var showHint by remember(chapter.id, activeQIndex) { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(onClick = onBack, modifier = Modifier.testTag("chapter_back_btn")) { Text("← Chapters") }
            Button(
                onClick = onMarkDone,
                colors = ButtonDefaults.buttonColors(containerColor = if (isCompleted) SuccessGreen else BrandIndigo),
                modifier = Modifier.testTag("chapter_complete_btn")
            ) {
                Text(if (isCompleted) "✓ Completed" else "Complete Chapter ⭐", color = Color.White)
            }
        }

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("🤖 Buddy Intro", fontWeight = FontWeight.Bold)
                    OutlinedButton(onClick = { onSpeak(chapter.buddyIntro, chapter.points.firstOrNull()?.langCode ?: "en") }) {
                        Text("🔊 Listen")
                    }
                }
                Text(chapter.buddyIntro)
            }
        }

        chapter.points.forEach { pt ->
            Card(
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSpeak(pt.speakText.ifEmpty { "${pt.title}. ${pt.detail}" }, pt.langCode) }
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.primaryContainer) {
                            Text(pt.badge, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                        }
                        Text("🔊 Tap to hear", style = MaterialTheme.typography.labelSmall, color = BrandIndigo)
                    }
                    Text(pt.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(pt.detail, style = MaterialTheme.typography.bodyMedium)
                    if (pt.example.isNotEmpty()) {
                        Text("Example: ${pt.example}", style = MaterialTheme.typography.bodySmall, color = BrandIndigo, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        // Interactive Writing / Dictation Practice
        Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("✍️ Interactive Writing & Practice", fontWeight = FontWeight.Bold)
                Text(chapter.writingPrompt, style = MaterialTheme.typography.bodyMedium)
                OutlinedTextField(
                    value = writingInput,
                    onValueChange = { writingInput = it },
                    label = { Text("Type your answer here") },
                    modifier = Modifier.fillMaxWidth().testTag("chapter_writing_input")
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        enabled = writingInput.isNotBlank(),
                        onClick = {
                            writingChecked = true
                            onPlaySuccess()
                        }
                    ) { Text("Check Practice ✓") }
                    OutlinedButton(onClick = { writingInput = chapter.writingSample }) { Text("Show Sample") }
                }
                if (writingChecked) {
                    Text(
                        "Great effort! Model answer: ${chapter.writingSample}",
                        color = SuccessGreen,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        // Chapter Practice Questions
        val questions = chapter.questions
        if (questions.isNotEmpty()) {
            val q = questions[activeQIndex.coerceIn(0, questions.lastIndex)]
            Card(shape = RoundedCornerShape(20.dp), elevation = CardDefaults.cardElevation(defaultElevation = 3.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("🧠 Practice ${activeQIndex + 1}/${questions.size}", fontWeight = FontWeight.Bold, color = BrandIndigo)
                        OutlinedButton(onClick = { onSpeak(q.question, q.langCode) }) { Text("🔊 Read") }
                    }
                    Text(q.question, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)

                    if (showHint) {
                        Surface(shape = RoundedCornerShape(10.dp), color = BrandAmber.copy(alpha = 0.2f), modifier = Modifier.fillMaxWidth()) {
                            Text("💡 Hint: ${q.hint}", modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodySmall)
                        }
                    }

                    q.options.forEachIndexed { idx, opt ->
                        val isRight = idx == q.correctIndex
                        val isChosen = selectedOpt == idx
                        Button(
                            onClick = {
                                if (selectedOpt == q.correctIndex) return@Button
                                selectedOpt = idx
                                if (isRight) {
                                    onPlaySuccess()
                                    onRecordPractice(q.id, true)
                                } else {
                                    showHint = true
                                    onPlayError()
                                    onRecordPractice(q.id, false)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = when {
                                    selectedOpt != null && isRight -> SuccessGreen
                                    isChosen && !isRight -> Color(0xFFE53935)
                                    else -> MaterialTheme.colorScheme.secondaryContainer
                                },
                                contentColor = if (selectedOpt != null && (isRight || isChosen)) Color.White else MaterialTheme.colorScheme.onSecondaryContainer
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) { Text(opt) }
                    }

                    if (selectedOpt != null) {
                        Text(
                            text = if (selectedOpt == q.correctIndex) "🎉 ${q.explanation}" else "💡 ${q.explanation}",
                            color = if (selectedOpt == q.correctIndex) SuccessGreen else Color(0xFFD84315),
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        OutlinedButton(onClick = { showHint = true }) { Text("💡 Hint") }
                        if (questions.size > 1) {
                            Button(onClick = {
                                activeQIndex = (activeQIndex + 1) % questions.size
                                selectedOpt = null
                                showHint = false
                            }) { Text("Next Question →") }
                        }
                    }
                }
            }
        }
    }
}
