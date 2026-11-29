package com.example.littlelearners.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.AchievementBadge
import com.example.littlelearners.data.GradeCurriculumData
import com.example.littlelearners.data.GradeSubject
import com.example.littlelearners.ui.components.ConfettiCelebrationOverlay
import com.example.littlelearners.ui.theme.BrandAmber
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.ErrorRed
import com.example.littlelearners.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GradeLevelScreen(
    standardLevel: Int,
    reducedMotion: Boolean = false,
    onSpeak: (String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onMilestone: () -> Unit
) {
    val subjects = remember(standardLevel) {
        when (standardLevel) {
            1 -> GradeCurriculumData.firstStdSubjects
            2 -> GradeCurriculumData.secondStdSubjects
            else -> GradeCurriculumData.thirdStdSubjects
        }
    }
    val quizzes = remember(standardLevel) {
        when (standardLevel) {
            1 -> GradeCurriculumData.firstStdQuizzes
            2 -> GradeCurriculumData.secondStdQuizzes
            else -> GradeCurriculumData.thirdStdQuizzes
        }
    }

    val gradeTitle = when (standardLevel) {
        1 -> "1️⃣ First Standard"
        2 -> "2️⃣ Second Standard"
        else -> "3️⃣ Third Standard"
    }
    val gradeSubtitle = when (standardLevel) {
        1 -> "English, Mathematics & Environmental Science"
        2 -> "Grammar, Multiplication & Science Exploration"
        else -> "Advanced Skills, Badges & Mastery"
    }

    var selectedSubject by remember(standardLevel) { mutableStateOf(subjects.first()) }
    var selectedTopicIdx by remember(standardLevel) { mutableIntStateOf(0) }
    var activeQuizSubject by remember(standardLevel) { mutableStateOf<GradeSubject?>(null) }
    var quizIdx by remember { mutableIntStateOf(0) }
    var quizScore by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableStateOf<Int?>(null) }
    var showQuizResult by remember { mutableStateOf(false) }

    val subjectProgress = remember(standardLevel) {
        mutableStateMapOf<String, Int>().apply {
            subjects.forEach { put(it.id, if (standardLevel == 2) 25 else if (standardLevel == 3) 40 else 20) }
        }
    }
    val completedTopics = remember(standardLevel) { mutableStateMapOf<String, Boolean>() }
    var showCertificate by remember { mutableStateOf(false) }

    // 3rd Std Student Profile & Badges
    var studentPoints by remember(standardLevel) { mutableIntStateOf(120) }
    val unlockedBadges = remember(standardLevel) { mutableStateMapOf<Int, Boolean>() }
    var recentlyUnlockedBadge by remember { mutableStateOf<AchievementBadge?>(null) }

    BackHandler(enabled = activeQuizSubject != null || showCertificate) {
        if (showCertificate) {
            showCertificate = false
        } else {
            activeQuizSubject = null
            showQuizResult = false
            selectedAnswer = null
        }
    }

    fun awardProgress(subjectId: String, delta: Int) {
        val prev = subjectProgress[subjectId] ?: 0
        val next = (prev + delta).coerceIn(0, 100)
        subjectProgress[subjectId] = next
        if (standardLevel == 3) {
            studentPoints += delta
            if (next >= 80) {
                val badge = GradeCurriculumData.thirdStdBadges.firstOrNull { it.subjectHint == subjectId }
                if (badge != null && unlockedBadges[badge.id] != true) {
                    unlockedBadges[badge.id] = true
                    recentlyUnlockedBadge = badge
                }
            }
            if (unlockedBadges[5] != true && completedTopics.size >= 2) {
                val quickBadge = GradeCurriculumData.thirdStdBadges.first { it.id == 5 }
                unlockedBadges[5] = true
                recentlyUnlockedBadge = quickBadge
            }
        }
    }

    val currentTopic = selectedSubject.topics.getOrElse(selectedTopicIdx) { selectedSubject.topics.first() }
    val allAverage = if (subjectProgress.isEmpty()) 0 else subjectProgress.values.sum() / subjectProgress.size

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Card
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = BrandIndigo)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(gradeTitle, style = MaterialTheme.typography.headlineMedium, color = Color.White)
                        Text(gradeSubtitle, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.9f))
                        if (standardLevel >= 2) {
                            Spacer(Modifier.height(4.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Overall Mastery: $allAverage%", color = Color.White, fontWeight = FontWeight.Bold)
                                OutlinedButton(
                                    onClick = { showCertificate = true },
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                                    modifier = Modifier.testTag("view_certificate_button")
                                ) {
                                    Text("🎓 Certificate")
                                }
                            }
                            LinearProgressIndicator(
                                progress = { allAverage / 100f },
                                modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)),
                                color = BrandAmber,
                                trackColor = Color.White.copy(alpha = 0.25f)
                            )
                        }
                    }
                }
            }

            // 3rd Std Profile & Achievement Badges
            if (standardLevel == 3) {
                item {
                    Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("🌟 Student Profile", style = MaterialTheme.typography.titleMedium)
                                Surface(shape = RoundedCornerShape(50), color = BrandAmber) {
                                    Text(
                                        "$studentPoints pts",
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black
                                    )
                                }
                            }
                            recentlyUnlockedBadge?.let { unlocked ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = SuccessGreen.copy(alpha = 0.16f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("${unlocked.icon} Badge Unlocked: ${unlocked.name}!", fontWeight = FontWeight.Bold)
                                        TextButton(onClick = { recentlyUnlockedBadge = null }) { Text("Yay!") }
                                    }
                                }
                            }
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                items(GradeCurriculumData.thirdStdBadges) { badge ->
                                    val earned = unlockedBadges[badge.id] == true
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = if (earned) BrandAmber.copy(alpha = 0.25f) else MaterialTheme.colorScheme.surface,
                                        tonalElevation = if (earned) 3.dp else 1.dp,
                                        modifier = Modifier.width(126.dp)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(if (earned) badge.icon else "🔒", fontSize = 24.sp)
                                            Text(badge.name, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                                            Text(
                                                badge.description,
                                                style = MaterialTheme.typography.labelSmall,
                                                textAlign = TextAlign.Center,
                                                maxLines = 2
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Quiz Mode View OR Subject Lessons View
            val quizSub = activeQuizSubject
            if (quizSub != null) {
                val questionList = quizzes[quizSub.id].orEmpty()
                if (showQuizResult) {
                    item {
                        val pct = if (questionList.isEmpty()) 0 else (quizScore * 100) / questionList.size
                        Card(shape = RoundedCornerShape(24.dp)) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text("${quizSub.icon} ${quizSub.title} Quiz Complete!", style = MaterialTheme.typography.headlineSmall)
                                Box(
                                    modifier = Modifier.size(100.dp).clip(CircleShape).background(quizSub.color.copy(alpha = 0.18f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("$pct%", style = MaterialTheme.typography.headlineMedium, color = quizSub.color, fontWeight = FontWeight.Bold)
                                }
                                Text("You answered $quizScore out of ${questionList.size} correctly!", style = MaterialTheme.typography.titleMedium)
                                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                    OutlinedButton(onClick = {
                                        quizIdx = 0
                                        quizScore = 0
                                        selectedAnswer = null
                                        showQuizResult = false
                                    }) {
                                        Text("Retry Quiz")
                                    }
                                    Button(onClick = {
                                        activeQuizSubject = null
                                        showQuizResult = false
                                        selectedAnswer = null
                                    }) {
                                        Text("Back to Lessons")
                                    }
                                }
                            }
                        }
                    }
                } else if (quizIdx < questionList.size) {
                    val q = questionList[quizIdx]
                    item {
                        Card(shape = RoundedCornerShape(24.dp)) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("${quizSub.icon} ${quizSub.title} Quiz", style = MaterialTheme.typography.titleMedium)
                                    Text("Question ${quizIdx + 1}/${questionList.size}", style = MaterialTheme.typography.labelLarge)
                                }
                                LinearProgressIndicator(
                                    progress = { (quizIdx + 1).toFloat() / questionList.size },
                                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50))
                                )
                                Text(q.question, style = MaterialTheme.typography.titleLarge)
                                OutlinedButton(onClick = { onSpeak(q.question) }) {
                                    Text("🔊 Read Question")
                                }
                                q.options.forEachIndexed { idx, opt ->
                                    val isChosen = selectedAnswer == idx
                                    val isRight = idx == q.correctAnswer
                                    val container = when {
                                        selectedAnswer == null -> MaterialTheme.colorScheme.surfaceVariant
                                        isRight -> SuccessGreen.copy(alpha = 0.25f)
                                        isChosen -> ErrorRed.copy(alpha = 0.25f)
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = container,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("grade_quiz_opt_$idx")
                                            .clickable(enabled = selectedAnswer == null) {
                                                selectedAnswer = idx
                                                if (idx == q.correctAnswer) {
                                                    quizScore++
                                                    onPlaySuccess()
                                                    onSpeak("Great job!")
                                                } else {
                                                    onPlayError()
                                                    onSpeak("The answer is ${q.options[q.correctAnswer]}")
                                                }
                                            }
                                    ) {
                                        Text(
                                            text = opt,
                                            modifier = Modifier.padding(16.dp),
                                            style = MaterialTheme.typography.titleMedium
                                        )
                                    }
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    OutlinedButton(onClick = {
                                        activeQuizSubject = null
                                        selectedAnswer = null
                                    }) { Text("Exit Quiz") }
                                    Button(
                                        enabled = selectedAnswer != null,
                                        onClick = {
                                            if (quizIdx < questionList.lastIndex) {
                                                quizIdx++
                                                selectedAnswer = null
                                            } else {
                                                showQuizResult = true
                                                awardProgress(quizSub.id, 30)
                                                if (standardLevel == 3 && quizScore == questionList.size) {
                                                    val champ = GradeCurriculumData.thirdStdBadges.first { it.id == 6 }
                                                    if (unlockedBadges[6] != true) {
                                                        unlockedBadges[6] = true
                                                        recentlyUnlockedBadge = champ
                                                    }
                                                }
                                                onMilestone()
                                            }
                                        },
                                        modifier = Modifier.testTag("grade_quiz_next")
                                    ) {
                                        Text(if (quizIdx < questionList.lastIndex) "Next →" else "Finish")
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                // Subject Selector Tabs
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(subjects) { subj ->
                            val isSelected = subj.id == selectedSubject.id
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    selectedSubject = subj
                                    selectedTopicIdx = 0
                                },
                                label = { Text("${subj.icon} ${subj.title} (${subjectProgress[subj.id] ?: 0}%)") },
                                modifier = Modifier.testTag("subject_chip_${subj.id}")
                            )
                        }
                    }
                }

                // Selected Subject Card + Topics
                item {
                    ElevatedCard(shape = RoundedCornerShape(22.dp)) {
                        Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("${selectedSubject.icon} ${selectedSubject.title}", style = MaterialTheme.typography.titleLarge, color = selectedSubject.color)
                                    Text(selectedSubject.description, style = MaterialTheme.typography.bodyMedium)
                                }
                                Button(
                                    onClick = {
                                        activeQuizSubject = selectedSubject
                                        quizIdx = 0
                                        quizScore = 0
                                        selectedAnswer = null
                                        showQuizResult = false
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = selectedSubject.color),
                                    modifier = Modifier.testTag("start_subject_quiz_${selectedSubject.id}")
                                ) {
                                    Text("Take Quiz")
                                }
                            }
                            LinearProgressIndicator(
                                progress = { (subjectProgress[selectedSubject.id] ?: 0) / 100f },
                                modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)),
                                color = selectedSubject.color
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                selectedSubject.topics.forEachIndexed { idx, topic ->
                                    val done = completedTopics["${selectedSubject.id}_$idx"] == true
                                    FilterChip(
                                        selected = selectedTopicIdx == idx,
                                        onClick = { selectedTopicIdx = idx },
                                        label = { Text("${if (done) "✅ " else ""}${topic.title}") },
                                        modifier = Modifier.testTag("topic_chip_${selectedSubject.id}_$idx")
                                    )
                                }
                            }
                        }
                    }
                }

                // Topic Lessons
                item {
                    Card(shape = RoundedCornerShape(22.dp)) {
                        Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(currentTopic.title, style = MaterialTheme.typography.headlineSmall)
                            Text(currentTopic.content, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            currentTopic.lessons.forEach { lesson ->
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = selectedSubject.color.copy(alpha = 0.1f),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onSpeak(lesson.content) }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                lesson.type.uppercase(),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = selectedSubject.color
                                            )
                                            Text(lesson.content, style = MaterialTheme.typography.bodyLarge)
                                        }
                                        Text("🔊", fontSize = 20.sp)
                                    }
                                }
                            }
                            val topicKey = "${selectedSubject.id}_$selectedTopicIdx"
                            val isDone = completedTopics[topicKey] == true
                            Button(
                                onClick = {
                                    if (!isDone) {
                                        completedTopics[topicKey] = true
                                        awardProgress(selectedSubject.id, 20)
                                        onPlaySuccess()
                                        onMilestone()
                                    }
                                    onSpeak("Great job completing ${currentTopic.title}!")
                                },
                                modifier = Modifier.fillMaxWidth().testTag("complete_topic_btn")
                            ) {
                                Text(if (isDone) "✅ Topic Completed" else "Mark Topic Complete (+20%)")
                            }
                        }
                    }
                }
            }
        }

        ConfettiCelebrationOverlay(visible = showQuizResult && quizScore >= 2, reducedMotion = reducedMotion)
    }

    if (showCertificate) {
        AlertDialog(
            onDismissRequest = { showCertificate = false },
            title = { Text("🎓 Certificate of Achievement") },
            text = {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Little Learners Academy", style = MaterialTheme.typography.titleMedium, color = BrandIndigo)
                    Text("This certifies outstanding progress in", style = MaterialTheme.typography.bodyMedium)
                    Text(gradeTitle, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("Overall Mastery: $allAverage%", style = MaterialTheme.typography.titleLarge, color = SuccessGreen)
                    if (standardLevel == 3) {
                        Text("Total Points Earned: $studentPoints pts 🌟", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    onSpeak("Congratulations on your $gradeTitle certificate! Your overall mastery is $allAverage percent.")
                }) { Text("🔊 Announce") }
            },
            dismissButton = {
                TextButton(onClick = { showCertificate = false }) { Text("Close") }
            }
        )
    }
}
