package com.example.littlelearners.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.littlelearners.data.ClassProgressState
import com.example.littlelearners.data.PrimaryQuestion
import com.example.littlelearners.data.PrimarySubjectSpec
import com.example.littlelearners.ui.theme.BrandAmber
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.SuccessGreen
import kotlinx.coroutines.delay

private enum class AssessmentMode(val key: String, val label: String, val desc: String) {
    REVISION("revision", "Revision Quiz", "Mixed questions from all 5 subjects"),
    WEEKLY("weekly", "Weekly Check", "10-question balanced checkpoint"),
    EXAM("exam", "Class Assessment", "Full Class-level mastery test"),
    REVIEW_WRONG("review_wrong", "Review Mistakes", "Gentle retry of tricky questions with Buddy hints")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PrimaryAssessmentPanel(
    classLevel: Int,
    subjects: List<PrimarySubjectSpec>,
    classState: ClassProgressState,
    onSpeak: (String, String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onRecordPractice: (subjectId: String, chapterId: String, questionId: String, isCorrect: Boolean) -> Unit,
    onRecordAssessment: (assessmentKey: String, scorePct: Int, starsReward: Int) -> Unit
) {
    var mode by remember { mutableStateOf(AssessmentMode.REVISION) }
    var timedMode by remember { mutableStateOf(false) }
    var secondsLeft by remember { mutableIntStateOf(30) }
    var sessionSeed by remember { mutableIntStateOf(0) }
    var qIndex by remember(mode, sessionSeed) { mutableIntStateOf(0) }
    var correctCount by remember(mode, sessionSeed) { mutableIntStateOf(0) }
    var selectedOption by remember(mode, sessionSeed, qIndex) { mutableStateOf<Int?>(null) }
    var showHint by remember(mode, sessionSeed, qIndex) { mutableStateOf(false) }
    var finished by remember(mode, sessionSeed) { mutableStateOf(false) }

    val allTriples = remember(subjects) {
        subjects.flatMap { subj ->
            subj.chapters.flatMap { ch ->
                ch.questions.map { q -> Triple(subj.id, ch.id, q) }
            }
        }
    }

    val activeQuestions: List<Triple<String, String, PrimaryQuestion>> = remember(mode, allTriples, classState.wrongQuestionIds, sessionSeed) {
        when (mode) {
            AssessmentMode.REVIEW_WRONG -> allTriples.filter { it.third.id in classState.wrongQuestionIds }
            AssessmentMode.REVISION -> allTriples.take(6)
            AssessmentMode.WEEKLY -> allTriples.take(10)
            AssessmentMode.EXAM -> allTriples
        }
    }

    LaunchedEffect(timedMode, qIndex, selectedOption, finished, activeQuestions.size) {
        if (!timedMode || finished || selectedOption != null || activeQuestions.isEmpty()) return@LaunchedEffect
        secondsLeft = 30
        while (secondsLeft > 0) {
            delay(1000)
            secondsLeft--
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("📝 Assessments, Review & Progress Report", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)

        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AssessmentMode.entries.forEach { m ->
                val labelText = if (m == AssessmentMode.REVIEW_WRONG) {
                    "${m.label} (${classState.wrongQuestionIds.size})"
                } else m.label
                FilterChip(
                    selected = mode == m,
                    onClick = { mode = m },
                    label = { Text(labelText, fontWeight = FontWeight.SemiBold) },
                    modifier = Modifier.testTag("assessment_mode_${m.key}")
                )
            }
        }

        Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Optional Timed Challenge", fontWeight = FontWeight.SemiBold)
                    Text(if (timedMode) "⏱️ $secondsLeft seconds helper clock" else "Untimed relaxed mode (recommended)", style = MaterialTheme.typography.bodySmall)
                }
                Switch(checked = timedMode, onCheckedChange = { timedMode = it })
            }
        }

        if (activeQuestions.isEmpty()) {
            Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🌟 Zero Pending Mistakes!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = SuccessGreen)
                    Text("Awesome! You don't have any missed questions waiting in Review Mistakes. Try Weekly Check or Class Assessment!")
                }
            }
        } else if (finished) {
            val pct = ((correctCount * 100f) / activeQuestions.size).toInt()
            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("🎉 Assessment Complete!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = BrandIndigo)
                    Text("Score: $correctCount / ${activeQuestions.size} ($pct%)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(if (pct >= 80) "Outstanding mastery! Buddy awarded bonus stars!" else "Great effort! Use Review Mistakes anytime to strengthen tricky spots.")
                    Button(onClick = { sessionSeed++ }) { Text("Take Again ↻") }
                }
            }
        } else {
            val (subjId, chId, q) = activeQuestions[qIndex.coerceIn(0, activeQuestions.lastIndex)]
            Card(shape = RoundedCornerShape(22.dp), elevation = CardDefaults.cardElevation(defaultElevation = 3.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${mode.label} • Q${qIndex + 1}/${activeQuestions.size}", fontWeight = FontWeight.Bold, color = BrandIndigo)
                        OutlinedButton(onClick = { onSpeak(q.question, q.langCode) }) { Text("🔊 Speak") }
                    }
                    Text(q.question, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)

                    if (showHint) {
                        Surface(shape = RoundedCornerShape(12.dp), color = BrandAmber.copy(alpha = 0.2f), modifier = Modifier.fillMaxWidth()) {
                            Text("💡 Buddy Hint: ${q.hint}", modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodySmall)
                        }
                    }

                    q.options.forEachIndexed { idx, opt ->
                        val isChosen = selectedOption == idx
                        val isRight = idx == q.correctIndex
                        Button(
                            onClick = {
                                if (selectedOption == q.correctIndex) return@Button
                                selectedOption = idx
                                if (isRight) {
                                    correctCount++
                                    onPlaySuccess()
                                    onRecordPractice(subjId, chId, q.id, true)
                                } else {
                                    showHint = true
                                    onPlayError()
                                    onRecordPractice(subjId, chId, q.id, false)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = when {
                                    selectedOption != null && isRight -> SuccessGreen
                                    isChosen && !isRight -> Color(0xFFE53935)
                                    else -> MaterialTheme.colorScheme.secondaryContainer
                                },
                                contentColor = if (selectedOption != null && (isRight || isChosen)) Color.White else MaterialTheme.colorScheme.onSecondaryContainer
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(opt)
                        }
                    }

                    if (selectedOption != null) {
                        val rightNow = selectedOption == q.correctIndex
                        Text(
                            text = if (rightNow) "✅ ${q.explanation}" else "Buddy explains: ${q.explanation} (Tap the right answer or Next!)",
                            color = if (rightNow) SuccessGreen else Color(0xFFD84315),
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        OutlinedButton(onClick = { showHint = true }) { Text("💡 Hint") }
                        if (selectedOption != null) {
                            Button(onClick = {
                                if (qIndex + 1 >= activeQuestions.size) {
                                    finished = true
                                    val pct = ((correctCount * 100f) / activeQuestions.size).toInt()
                                    onRecordAssessment(mode.key, pct, (correctCount.coerceAtLeast(1)))
                                } else {
                                    qIndex++
                                    selectedOption = null
                                    showHint = false
                                }
                            }) {
                                Text(if (qIndex + 1 >= activeQuestions.size) "Finish" else "Next →")
                            }
                        }
                    }
                }
            }
        }

        // Class Progress Report Card
        Card(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("📊 Class $classLevel Progress Report", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                subjects.forEach { subj ->
                    val pct = classState.subjectProgress[subj.id] ?: 0
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${subj.icon} ${subj.title}", style = MaterialTheme.typography.bodyMedium)
                        Text("$pct%", fontWeight = FontWeight.Bold)
                    }
                    LinearProgressIndicator(
                        progress = { pct / 100f },
                        color = Color(subj.colorHex),
                        trackColor = Color(subj.colorHex).copy(alpha = 0.16f),
                        modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(50))
                    )
                }
                if (classState.assessmentScores.isNotEmpty()) {
                    Text(
                        "Best Scores: " + classState.assessmentScores.entries.joinToString(" • ") { "${it.key}: ${it.value}%" },
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
