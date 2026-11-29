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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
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
import com.example.littlelearners.data.ColorItem
import com.example.littlelearners.data.ShapeItem
import com.example.littlelearners.data.ShapesAndRhymesData
import com.example.littlelearners.data.ShapesQuizQuestion
import com.example.littlelearners.ui.components.ConfettiCelebrationOverlay
import com.example.littlelearners.ui.components.ShapeCanvas
import com.example.littlelearners.ui.theme.ColorShapes
import com.example.littlelearners.ui.theme.ErrorRed
import com.example.littlelearners.ui.theme.SuccessGreen

private data class QuizReviewEntry(
    val question: String,
    val userAnswer: String,
    val correctAnswer: String,
    val isCorrect: Boolean
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ShapesColorsScreen(
    isSpeaking: Boolean,
    reducedMotion: Boolean = false,
    onSpeak: (text: String, rate: Float, pitch: Float) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onMilestone: () -> Unit
) {
    var activeTab by remember { mutableStateOf("shapes") }
    var selectedShape by remember { mutableStateOf(ShapesAndRhymesData.shapes.first()) }
    var selectedColor by remember { mutableStateOf(ShapesAndRhymesData.colors.first()) }
    var autoPlay by remember { mutableStateOf(true) }
    var rateMultiplier by remember { mutableFloatStateOf(1.0f) }
    val recentNames = remember { mutableStateListOf<String>() }

    // Quiz states
    var showQuiz by remember { mutableStateOf(false) }
    var showScore by remember { mutableStateOf(false) }
    var quizMode by remember { mutableStateOf("mixed") }
    var difficulty by remember { mutableStateOf("easy") }
    var quizQuestions by remember { mutableStateOf<List<ShapesQuizQuestion>>(emptyList()) }
    var currentQuestionIdx by remember { mutableIntStateOf(0) }
    var quizScore by remember { mutableIntStateOf(0) }
    val reviewEntries = remember { mutableStateListOf<QuizReviewEntry>() }

    BackHandler(enabled = showQuiz || showScore) {
        showQuiz = false
        showScore = false
    }

    fun speakShape(shape: ShapeItem) {
        onSpeak(
            "This is a ${shape.name}. ${shape.fact}",
            shape.voice.rate * rateMultiplier,
            shape.voice.pitch
        )
    }

    fun speakColor(color: ColorItem) {
        onSpeak(
            "This is the color ${color.name}. ${color.fact}",
            color.voice.rate * rateMultiplier,
            color.voice.pitch
        )
    }

    fun startQuiz() {
        var filtered = ShapesAndRhymesData.shapesQuizQuestions
        if (quizMode != "mixed") {
            filtered = filtered.filter { it.type == quizMode }
        }
        filtered = when (difficulty) {
            "easy" -> filtered.take(4)
            "medium" -> filtered.drop(2).take(5)
            else -> filtered
        }
        quizQuestions = filtered.shuffled().take(5)
        currentQuestionIdx = 0
        quizScore = 0
        reviewEntries.clear()
        showScore = false
        showQuiz = true
        onSpeak("Welcome to the quiz! Let's begin!", 1.0f, 1.0f)
    }

    LaunchedEffect(showQuiz, currentQuestionIdx) {
        if (showQuiz && currentQuestionIdx < quizQuestions.size) {
            val q = quizQuestions[currentQuestionIdx]
            onSpeak(q.speakText, 1.0f, 1.0f)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("🟨 Shapes & Colors Learning", style = MaterialTheme.typography.headlineMedium)
            }

            if (showQuiz && currentQuestionIdx < quizQuestions.size) {
                val currentQ = quizQuestions[currentQuestionIdx]
                item {
                    Card(shape = RoundedCornerShape(22.dp)) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Text(
                                "Question ${currentQuestionIdx + 1} of ${quizQuestions.size}",
                                style = MaterialTheme.typography.labelLarge
                            )
                            LinearProgressIndicator(
                                progress = { (currentQuestionIdx + 1).toFloat() / quizQuestions.size },
                                modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50))
                            )
                            Text(currentQ.question, style = MaterialTheme.typography.titleLarge)
                            OutlinedButton(onClick = { onSpeak(currentQ.speakText, 1.0f, 1.0f) }) {
                                Text("🔊 Read Question")
                            }
                            currentQ.options.forEach { option ->
                                Button(
                                    onClick = {
                                        val correct = option == currentQ.answer
                                        if (correct) {
                                            quizScore++
                                            onPlaySuccess()
                                            onSpeak("Correct! $option is right!", 1.0f, 1.1f)
                                        } else {
                                            onPlayError()
                                            onSpeak("The correct answer is ${currentQ.answer}", 1.0f, 1.0f)
                                        }
                                        reviewEntries.add(QuizReviewEntry(currentQ.question, option, currentQ.answer, correct))
                                        if (currentQuestionIdx < quizQuestions.lastIndex) {
                                            currentQuestionIdx++
                                        } else {
                                            showQuiz = false
                                            showScore = true
                                            onMilestone()
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth().testTag("sc_quiz_opt_$option")
                                ) {
                                    Text(option, fontSize = 16.sp)
                                }
                            }
                            OutlinedButton(onClick = { showQuiz = false }) {
                                Text("Cancel Quiz")
                            }
                        }
                    }
                }
            } else if (showScore) {
                item {
                    Card(shape = RoundedCornerShape(24.dp)) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text("Quiz Completed! 🎉", style = MaterialTheme.typography.headlineSmall)
                            Text("You scored $quizScore out of ${quizQuestions.size}", style = MaterialTheme.typography.titleLarge)
                            reviewEntries.forEachIndexed { idx, entry ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (entry.isCorrect) SuccessGreen.copy(alpha = 0.14f) else ErrorRed.copy(alpha = 0.14f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text("Q${idx + 1}: ${entry.question}", fontWeight = FontWeight.Bold)
                                        Text("Your answer: ${entry.userAnswer} ${if (entry.isCorrect) "✅" else "❌"}")
                                        if (!entry.isCorrect) Text("Correct: ${entry.correctAnswer}", color = SuccessGreen)
                                    }
                                }
                            }
                            Button(onClick = { showScore = false }) {
                                Text("Back to Explore")
                            }
                        }
                    }
                }
            } else {
                // Shapes vs Colors Tabs
                item {
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        SegmentedButton(
                            selected = activeTab == "shapes",
                            onClick = {
                                activeTab = "shapes"
                                if (autoPlay) speakShape(selectedShape)
                            },
                            shape = SegmentedButtonDefaults.itemShape(0, 2),
                            modifier = Modifier.testTag("tab_shapes")
                        ) { Text("Shapes (${ShapesAndRhymesData.shapes.size})") }
                        SegmentedButton(
                            selected = activeTab == "colors",
                            onClick = {
                                activeTab = "colors"
                                if (autoPlay) speakColor(selectedColor)
                            },
                            shape = SegmentedButtonDefaults.itemShape(1, 2),
                            modifier = Modifier.testTag("tab_colors")
                        ) { Text("Colors (${ShapesAndRhymesData.colors.size})") }
                    }
                }

                // Display Card
                item {
                    Card(
                        shape = RoundedCornerShape(26.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (activeTab == "shapes") MaterialTheme.colorScheme.surface else selectedColor.color
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        if (activeTab == "shapes") {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                ShapeCanvas(
                                    shapeKey = selectedShape.key,
                                    color = selectedShape.color,
                                    modifier = Modifier.size(120.dp)
                                )
                                Spacer(Modifier.height(12.dp))
                                Text("${selectedShape.emoji} ${selectedShape.name}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                                Text("Sides: ${selectedShape.sides}", style = MaterialTheme.typography.bodyMedium)
                                Spacer(Modifier.height(8.dp))
                                Text("💡 ${selectedShape.fact}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                                Text("Voice personality: ${selectedShape.voice.label}", style = MaterialTheme.typography.labelSmall)
                            }
                        } else {
                            val textColor = if (selectedColor.hex == "#FFFFFF" || selectedColor.hex == "#FFD600" || selectedColor.hex == "#FFD700") {
                                Color(0xFF1F2235)
                            } else Color.White
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(selectedColor.emoji, fontSize = 52.sp)
                                Spacer(Modifier.height(8.dp))
                                Text(selectedColor.name, style = MaterialTheme.typography.headlineMedium, color = textColor, fontWeight = FontWeight.Bold)
                                Text(selectedColor.hex, style = MaterialTheme.typography.bodyMedium, color = textColor.copy(alpha = 0.85f))
                                Spacer(Modifier.height(8.dp))
                                Text("💡 ${selectedColor.fact}", style = MaterialTheme.typography.bodyMedium, color = textColor)
                            }
                        }
                    }
                }

                // Voice & AutoPlay Controls
                item {
                    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Button(
                                    onClick = {
                                        if (activeTab == "shapes") speakShape(selectedShape) else speakColor(selectedColor)
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = ColorShapes)
                                ) {
                                    Text(if (isSpeaking) "🔊 Playing..." else "▶ Play Sound")
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("Auto-play", style = MaterialTheme.typography.bodyMedium)
                                    Spacer(Modifier.width(8.dp))
                                    Switch(checked = autoPlay, onCheckedChange = { autoPlay = it })
                                }
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Speed:", style = MaterialTheme.typography.labelLarge)
                                Slider(
                                    value = rateMultiplier,
                                    onValueChange = { rateMultiplier = it },
                                    valueRange = 0.6f..1.4f,
                                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                                )
                                Text("${String.format("%.1f", rateMultiplier)}x")
                            }
                        }
                    }
                }

                if (recentNames.isNotEmpty()) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Recently Viewed", style = MaterialTheme.typography.titleMedium)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(recentNames) { name ->
                                    Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.secondaryContainer) {
                                        Text(name, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), style = MaterialTheme.typography.labelLarge)
                                    }
                                }
                            }
                        }
                    }
                }

                // Grid of Shapes or Colors
                item {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (activeTab == "shapes") {
                            ShapesAndRhymesData.shapes.forEach { shape ->
                                val selected = shape.name == selectedShape.name
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = if (selected) shape.color.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surface,
                                    tonalElevation = 2.dp,
                                    modifier = Modifier
                                        .width(104.dp)
                                        .testTag("shape_card_${shape.name}")
                                        .clickable {
                                            selectedShape = shape
                                            if (!recentNames.contains(shape.name)) recentNames.add(0, shape.name)
                                            if (autoPlay) speakShape(shape)
                                        }
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        ShapeCanvas(shape.key, shape.color, Modifier.size(40.dp))
                                        Spacer(Modifier.height(4.dp))
                                        Text(shape.name, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                                        Text(shape.voice.label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        } else {
                            ShapesAndRhymesData.colors.forEach { col ->
                                val selected = col.name == selectedColor.name
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = if (selected) col.color.copy(alpha = 0.22f) else MaterialTheme.colorScheme.surface,
                                    tonalElevation = 2.dp,
                                    modifier = Modifier
                                        .width(104.dp)
                                        .testTag("color_card_${col.name}")
                                        .clickable {
                                            selectedColor = col
                                            if (!recentNames.contains(col.name)) recentNames.add(0, col.name)
                                            if (autoPlay) speakColor(col)
                                        }
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(34.dp)
                                                .clip(CircleShape)
                                                .background(col.color)
                                        )
                                        Spacer(Modifier.height(6.dp))
                                        Text(col.name, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                                        Text(col.voice.label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }
                }

                // Quiz Launch Card
                item {
                    Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("🎯 Shapes & Colors Quiz", style = MaterialTheme.typography.titleLarge)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("mixed" to "Mixed", "shapes" to "Shapes", "colors" to "Colors").forEach { (key, label) ->
                                    FilterChip(selected = quizMode == key, onClick = { quizMode = key }, label = { Text(label) })
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("easy" to "Easy", "medium" to "Medium", "hard" to "Hard").forEach { (key, label) ->
                                    FilterChip(selected = difficulty == key, onClick = { difficulty = key }, label = { Text(label) })
                                }
                            }
                            Button(
                                onClick = { startQuiz() },
                                modifier = Modifier.fillMaxWidth().testTag("start_sc_quiz_btn")
                            ) {
                                Text("Start Learning Quiz!")
                            }
                        }
                    }
                }
            }
        }

        ConfettiCelebrationOverlay(
            visible = showScore && quizScore >= (quizQuestions.size / 2),
            reducedMotion = reducedMotion
        )
    }
}
