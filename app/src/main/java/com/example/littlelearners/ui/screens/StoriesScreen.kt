package com.example.littlelearners.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.R
import com.example.littlelearners.data.GkAndStoriesData
import com.example.littlelearners.data.StoryItem
import com.example.littlelearners.ui.components.ConfettiCelebrationOverlay
import com.example.littlelearners.ui.theme.SuccessGreen

@Composable
fun StoriesScreen(
    isSpeaking: Boolean,
    reducedMotion: Boolean = false,
    onSpeak: (text: String, rate: Float, pitch: Float) -> Unit,
    onStopSpeak: () -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit
) {
    var searchTerm by remember { mutableStateOf("") }
    var selectedLevel by remember { mutableStateOf("All") }
    var currentStory by remember { mutableStateOf<StoryItem?>(null) }
    var showQuestions by remember { mutableStateOf(false) }
    var showQuizComplete by remember { mutableStateOf(false) }
    var questionIdx by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var rate by remember { mutableFloatStateOf(0.9f) }
    var pitch by remember { mutableFloatStateOf(1.1f) }

    var selectedCategory by remember { mutableStateOf("All") }
    val levels = listOf("All", "Nursery", "Kindergarten", "Senior KG", "1st Grade")
    val categories = listOf("All", "Animal", "Moral", "Bedtime")
    val filteredStories = remember(searchTerm, selectedLevel, selectedCategory) {
        GkAndStoriesData.stories.filter { story ->
            val levelOk = selectedLevel == "All" || story.level == selectedLevel
            val catOk = selectedCategory == "All" || story.category == selectedCategory
            val searchOk = story.title.contains(searchTerm, ignoreCase = true) ||
                story.content.contains(searchTerm, ignoreCase = true)
            levelOk && catOk && searchOk
        }
    }

    BackHandler(enabled = currentStory != null) {
        onStopSpeak()
        currentStory = null
        showQuestions = false
        showQuizComplete = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        val story = currentStory
        if (story == null) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Text("📚 Kids Story World", style = MaterialTheme.typography.headlineMedium)
                }
                item {
                    OutlinedTextField(
                        value = searchTerm,
                        onValueChange = { searchTerm = it },
                        placeholder = { Text("Search stories...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("stories_search_input")
                    )
                }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(levels) { lvl ->
                            FilterChip(
                                selected = selectedLevel == lvl,
                                onClick = { selectedLevel = lvl },
                                label = { Text(lvl) }
                            )
                        }
                    }
                }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(categories) { cat ->
                            FilterChip(
                                selected = selectedCategory == cat,
                                onClick = { selectedCategory = cat },
                                label = { Text(if (cat == "All") "All Types" else "$cat Stories") }
                            )
                        }
                    }
                }
                items(filteredStories) { item ->
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("story_card_${item.id}")
                            .clickable {
                                currentStory = item
                                showQuestions = false
                                showQuizComplete = false
                                questionIdx = 0
                                score = 0
                                onSpeak(item.content, rate, pitch)
                            }
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(100.dp)
                                    .background(item.accentColor.copy(alpha = 0.22f))
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = item.emoji,
                                    fontSize = 36.sp,
                                    modifier = Modifier.align(Alignment.CenterStart)
                                )
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = item.accentColor,
                                    modifier = Modifier.align(Alignment.TopEnd)
                                ) {
                                    Text(
                                        item.level,
                                        color = Color.White,
                                        style = MaterialTheme.typography.labelSmall,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(item.title, style = MaterialTheme.typography.titleLarge)
                                Text(
                                    item.content,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text("⏱️ ${item.duration}", style = MaterialTheme.typography.labelLarge)
                                    Text("🎮 Interactive Quiz", style = MaterialTheme.typography.labelLarge, color = item.accentColor)
                                }
                            }
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    val allStories = GkAndStoriesData.stories
                    val currentIdx = allStories.indexOfFirst { it.id == story.id }.coerceAtLeast(0)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        OutlinedButton(
                            onClick = {
                                onStopSpeak()
                                currentStory = null
                            },
                            modifier = Modifier.testTag("story_back_btn")
                        ) {
                            Text("← Stories")
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = {
                                    onStopSpeak()
                                    val prev = allStories[(currentIdx - 1 + allStories.size) % allStories.size]
                                    currentStory = prev
                                    showQuestions = false
                                    showQuizComplete = false
                                },
                                modifier = Modifier.testTag("story_prev_btn")
                            ) { Text("‹ Prev") }
                            OutlinedButton(
                                onClick = {
                                    onStopSpeak()
                                    val next = allStories[(currentIdx + 1) % allStories.size]
                                    currentStory = next
                                    showQuestions = false
                                    showQuizComplete = false
                                },
                                modifier = Modifier.testTag("story_next_btn")
                            ) { Text("Next ›") }
                        }
                    }
                }

                item {
                    Card(shape = RoundedCornerShape(24.dp)) {
                        Box(modifier = Modifier.fillMaxWidth().height(150.dp)) {
                            Image(
                                painter = painterResource(id = R.drawable.img_story_world),
                                contentDescription = story.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = 0.42f))
                            )
                            Column(modifier = Modifier.align(Alignment.BottomStart).padding(18.dp)) {
                                Text(story.emoji, fontSize = 30.sp)
                                Text(story.title, style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Bold)
                                Text("${story.level} • ${story.duration}", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.9f))
                            }
                        }
                    }
                }

                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Button(
                                    onClick = {
                                        if (isSpeaking) onStopSpeak() else onSpeak(story.content, rate, pitch)
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = story.accentColor),
                                    modifier = Modifier.testTag("story_play_pause_btn")
                                ) {
                                    Text(if (isSpeaking) "⏸️ Pause Narration" else "▶️ Listen to Story")
                                }
                                Text("Voice Settings", style = MaterialTheme.typography.labelLarge)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Speed:", style = MaterialTheme.typography.labelLarge)
                                Slider(
                                    value = rate,
                                    onValueChange = { rate = it },
                                    valueRange = 0.5f..1.6f,
                                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                                )
                                Text("${String.format("%.1f", rate)}x")
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Pitch:", style = MaterialTheme.typography.labelLarge)
                                Slider(
                                    value = pitch,
                                    onValueChange = { pitch = it },
                                    valueRange = 0.6f..1.6f,
                                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                                )
                                Text(String.format("%.1f", pitch))
                            }
                        }
                    }
                }

                item {
                    Card(shape = RoundedCornerShape(20.dp)) {
                        Text(
                            text = story.content,
                            style = MaterialTheme.typography.bodyLarge,
                            lineHeight = 26.sp,
                            modifier = Modifier.padding(18.dp)
                        )
                    }
                }

                if (!showQuestions && !showQuizComplete) {
                    item {
                        Button(
                            onClick = {
                                showQuestions = true
                                questionIdx = 0
                                score = 0
                                onSpeak("Get ready for the quiz! ${story.questions.first().text}", rate, pitch)
                            },
                            modifier = Modifier.fillMaxWidth().testTag("story_take_quiz_btn")
                        ) {
                            Text("Take the Quiz! ❓")
                        }
                    }
                } else if (showQuestions && questionIdx < story.questions.size) {
                    val q = story.questions[questionIdx]
                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                        ) {
                            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Question ${questionIdx + 1} of ${story.questions.size}", style = MaterialTheme.typography.labelLarge)
                                    FilledTonalButton(onClick = { onSpeak(q.text, rate, pitch) }) {
                                        Text("🔊")
                                    }
                                }
                                Text(q.text, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                q.options.forEachIndexed { idx, opt ->
                                    Button(
                                        onClick = {
                                            val isRight = idx == q.correctIndex
                                            if (isRight) {
                                                score++
                                                onPlaySuccess()
                                                onSpeak("Correct! Good job!", rate, pitch)
                                            } else {
                                                onPlayError()
                                                onSpeak("The correct answer is ${q.options[q.correctIndex]}", rate, pitch)
                                            }
                                            if (questionIdx < story.questions.lastIndex) {
                                                questionIdx++
                                            } else {
                                                showQuestions = false
                                                showQuizComplete = true
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth().testTag("story_opt_$idx")
                                    ) {
                                        Text(opt)
                                    }
                                }
                            }
                        }
                    }
                } else if (showQuizComplete) {
                    item {
                        Card(shape = RoundedCornerShape(20.dp)) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text("Quiz Completed! 🌟", style = MaterialTheme.typography.headlineSmall)
                                Text(
                                    "You scored $score out of ${story.questions.size}!",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = SuccessGreen
                                )
                                Button(onClick = {
                                    showQuestions = true
                                    showQuizComplete = false
                                    questionIdx = 0
                                    score = 0
                                }) { Text("Try Again 🔄") }
                            }
                        }
                    }
                }
            }
        }

        ConfettiCelebrationOverlay(
            visible = showQuizComplete && (story?.questions?.size ?: 0) > 0 && score == story?.questions?.size,
            reducedMotion = reducedMotion
        )
    }
}
