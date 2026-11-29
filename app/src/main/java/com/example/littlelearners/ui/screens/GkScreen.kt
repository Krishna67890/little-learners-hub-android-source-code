package com.example.littlelearners.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.example.littlelearners.data.GkAndStoriesData
import com.example.littlelearners.data.GkCategory
import com.example.littlelearners.ui.components.ActivityTileCard
import com.example.littlelearners.ui.components.ConfettiCelebrationOverlay
import com.example.littlelearners.ui.theme.ErrorRed
import com.example.littlelearners.ui.theme.SuccessGreen

@Composable
fun GkScreen(
    isSpeaking: Boolean,
    reducedMotion: Boolean = false,
    onSpeak: (String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onMilestone: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf<GkCategory?>(null) }
    var currentQuestionIdx by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var showResult by remember { mutableStateOf(false) }
    var quizFinished by remember { mutableStateOf(false) }

    BackHandler(enabled = selectedCategory != null) {
        selectedCategory = null
        quizFinished = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        val cat = selectedCategory
        if (cat == null) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Text("🧠 General Knowledge", style = MaterialTheme.typography.headlineMedium)
                    Text(
                        "Choose a category to learn and play!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                items(GkAndStoriesData.gkCategories.chunked(2)) { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        pair.forEach { category ->
                            ActivityTileCard(
                                title = category.name,
                                subtitle = "${category.questions.size} questions",
                                emoji = category.icon,
                                color = category.color,
                                tag = "gk_cat_${category.name}",
                                onClick = {
                                    selectedCategory = category
                                    currentQuestionIdx = 0
                                    score = 0
                                    selectedOption = null
                                    showResult = false
                                    quizFinished = false
                                    onSpeak("Let's learn about ${category.name}!")
                                },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (pair.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
        } else if (quizFinished) {
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Card(shape = RoundedCornerShape(26.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(if (score >= 7) "🏆" else "⭐", fontSize = 56.sp)
                        Text("${cat.name} Quiz Complete!", style = MaterialTheme.typography.headlineSmall)
                        Text(
                            "Score: $score / ${cat.questions.size}",
                            style = MaterialTheme.typography.titleLarge,
                            color = cat.color
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedButton(onClick = {
                                selectedCategory = null
                                quizFinished = false
                            }) { Text("Categories") }
                            Button(onClick = {
                                currentQuestionIdx = 0
                                score = 0
                                selectedOption = null
                                showResult = false
                                quizFinished = false
                            }) { Text("Play Again") }
                        }
                    }
                }
            }
        } else {
            val question = cat.questions[currentQuestionIdx]
            val progress = (currentQuestionIdx + if (showResult) 1 else 0).toFloat() / cat.questions.size
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = { selectedCategory = null },
                            modifier = Modifier.testTag("gk_back_btn")
                        ) {
                            Text("← Back")
                        }
                        Text("${cat.name} Quiz", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "Score: $score/${cat.questions.size}",
                            style = MaterialTheme.typography.labelLarge,
                            color = cat.color
                        )
                    }
                }

                item {
                    LinearProgressIndicator(
                        progress = { progress },
                        color = cat.color,
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50))
                    )
                }

                item {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = cat.color.copy(alpha = 0.14f),
                                modifier = Modifier.clickable { onSpeak(question.question) }
                            ) {
                                Text(
                                    text = question.emoji,
                                    fontSize = 64.sp,
                                    modifier = Modifier.padding(20.dp)
                                )
                            }
                            Text(
                                text = question.question,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            FilledTonalButton(
                                onClick = { onSpeak(question.question) },
                                enabled = !isSpeaking
                            ) {
                                Text(if (isSpeaking) "🔊 Speaking..." else "🔊 Hear Question")
                            }

                            question.options.forEach { option ->
                                val isCorrectOpt = option == question.answer
                                val isPicked = selectedOption == option
                                val btnColor = when {
                                    !showResult -> cat.color
                                    isCorrectOpt -> SuccessGreen
                                    isPicked -> ErrorRed
                                    else -> MaterialTheme.colorScheme.surfaceVariant
                                }
                                Button(
                                    onClick = {
                                        if (!showResult) {
                                            selectedOption = option
                                            showResult = true
                                            if (isCorrectOpt) {
                                                score++
                                                onPlaySuccess()
                                                onSpeak("Correct! Good job!")
                                            } else {
                                                onPlayError()
                                                onSpeak("Oops! The correct answer is ${question.answer}")
                                            }
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = btnColor,
                                        contentColor = if (showResult && !isCorrectOpt && !isPicked) MaterialTheme.colorScheme.onSurface else Color.White
                                    ),
                                    modifier = Modifier.fillMaxWidth().testTag("gk_opt_$option")
                                ) {
                                    Text(option, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                }
                            }

                            if (showResult) {
                                val correct = selectedOption == question.answer
                                Text(
                                    text = if (correct) "✅ Correct! Well done!" else "❌ The correct answer is: ${question.answer}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (correct) SuccessGreen else ErrorRed
                                )
                                Button(
                                    onClick = {
                                        if (currentQuestionIdx < cat.questions.lastIndex) {
                                            currentQuestionIdx++
                                            selectedOption = null
                                            showResult = false
                                        } else {
                                            quizFinished = true
                                            onMilestone()
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth().testTag("gk_next_btn")
                                ) {
                                    Text(if (currentQuestionIdx < cat.questions.lastIndex) "Next Question →" else "Finish Quiz")
                                }
                            }
                        }
                    }
                }
            }
        }

        ConfettiCelebrationOverlay(visible = quizFinished && score >= 5, reducedMotion = reducedMotion)
    }
}
