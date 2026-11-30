package com.example.littlelearners.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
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
import androidx.compose.material3.IconButton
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
import com.example.littlelearners.ui.theme.BrandAmber
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StoriesScreen(
    isSpeaking: Boolean,
    reducedMotion: Boolean = false,
    onSpeak: (text: String, rate: Float, pitch: Float) -> Unit,
    onSpeakLang: ((text: String, lang: String, rate: Float, pitch: Float) -> Unit)? = null,
    onStopSpeak: () -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit
) {
    var searchTerm by remember { mutableStateOf("") }
    var selectedLang by remember { mutableStateOf("All") }
    var selectedLevel by remember { mutableStateOf("All") }
    var selectedCategory by remember { mutableStateOf("All") }
    var showFavoritesOnly by remember { mutableStateOf(false) }
    var favoriteSet by remember { mutableStateOf(setOf<Int>()) }

    var currentStory by remember { mutableStateOf<StoryItem?>(null) }
    var showQuestions by remember { mutableStateOf(false) }
    var showQuizComplete by remember { mutableStateOf(false) }
    var questionIdx by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }

    var fontSizeSp by remember { mutableIntStateOf(20) }
    var rate by remember { mutableFloatStateOf(0.9f) }
    var pitch by remember { mutableFloatStateOf(1.05f) }

    val languages = listOf("All" to "🌐 All Stories", "en" to "🇬🇧 English", "hi" to "🇮🇳 हिंदी कहानियाँ", "mr" to "🚩 मराठी गोष्टी")
    val levels = listOf("All", "Nursery", "Junior KG", "Senior KG", "Class 1", "Class 2", "Class 3")
    val categories = listOf("All", "Moral", "Animal", "Panchatantra", "Bedtime", "Folk")

    val filteredStories = remember(searchTerm, selectedLang, selectedLevel, selectedCategory, showFavoritesOnly, favoriteSet) {
        GkAndStoriesData.stories.filter { story ->
            val langOk = when (selectedLang) {
                "en" -> story.language == "en"
                "hi" -> story.language == "hi"
                "mr" -> story.language == "mr"
                else -> true
            }
            val levelOk = selectedLevel == "All" || story.level == selectedLevel
            val catOk = selectedCategory == "All" || story.category == selectedCategory
            val favOk = !showFavoritesOnly || story.id in favoriteSet
            val searchOk = story.title.contains(searchTerm, ignoreCase = true) ||
                story.content.contains(searchTerm, ignoreCase = true)
            langOk && levelOk && catOk && favOk && searchOk
        }
    }

    fun speakStoryText(text: String, langCode: String = currentStory?.language ?: "en") {
        if (onSpeakLang != null) {
            onSpeakLang(text, langCode, rate, pitch)
        } else {
            onSpeak(text, rate, pitch)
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
                    Text("📚 Kids Story World", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                }

                // Search Bar
                item {
                    OutlinedTextField(
                        value = searchTerm,
                        onValueChange = { searchTerm = it },
                        placeholder = { Text("Search English, Hindi, or Marathi stories...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("stories_search_input")
                    )
                }

                // Language Filter Chips
                item {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        languages.forEach { (code, label) ->
                            FilterChip(
                                selected = selectedLang == code,
                                onClick = { selectedLang = code },
                                label = { Text(label, fontWeight = FontWeight.Bold) }
                            )
                        }
                    }
                }

                // Category & Grade Filters + Favorites Toggle
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = showFavoritesOnly,
                                onClick = { showFavoritesOnly = !showFavoritesOnly },
                                label = { Text(if (showFavoritesOnly) "⭐ Favorites (${favoriteSet.size})" else "☆ Favorites") }
                            )
                        }
                        items(categories) { cat ->
                            FilterChip(
                                selected = selectedCategory == cat,
                                onClick = { selectedCategory = cat },
                                label = { Text(if (cat == "All") "All Categories" else "$cat Stories") }
                            )
                        }
                        items(levels) { lvl ->
                            FilterChip(
                                selected = selectedLevel == lvl,
                                onClick = { selectedLevel = lvl },
                                label = { Text(lvl) }
                            )
                        }
                    }
                }

                items(filteredStories) { item ->
                    val isFav = item.id in favoriteSet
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
                                speakStoryText(item.content, item.language)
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
                                Row(
                                    modifier = Modifier.align(Alignment.TopEnd),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = item.accentColor
                                    ) {
                                        val langText = when (item.language) {
                                            "hi" -> "हिंदी"
                                            "mr" -> "मराठी"
                                            else -> "English"
                                        }
                                        Text(
                                            "$langText • ${item.level}",
                                            color = Color.White,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            favoriteSet = if (isFav) favoriteSet - item.id else favoriteSet + item.id
                                        }
                                    ) {
                                        Text(if (isFav) "⭐" else "☆", fontSize = 22.sp)
                                    }
                                }
                            }
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(item.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                Text(
                                    item.content,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text("⏱️ ${item.duration}", style = MaterialTheme.typography.labelLarge)
                                    Text("💡 Moral: ${item.moral.take(30)}...", style = MaterialTheme.typography.labelLarge, color = item.accentColor)
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // Advanced Story Reader View
            val isFav = story.id in favoriteSet
            val allStories = GkAndStoriesData.stories
            val currentIdx = allStories.indexOfFirst { it.id == story.id }.coerceAtLeast(0)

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
                            onClick = {
                                onStopSpeak()
                                currentStory = null
                            },
                            modifier = Modifier.testTag("story_back_btn")
                        ) {
                            Text("← Stories List")
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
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

                // Story Cover Header Card
                item {
                    Card(shape = RoundedCornerShape(24.dp)) {
                        Box(modifier = Modifier.fillMaxWidth().height(160.dp)) {
                            Image(
                                painter = painterResource(id = R.drawable.img_story_world),
                                contentDescription = story.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(story.accentColor.copy(alpha = 0.5f))
                            )
                            Row(
                                modifier = Modifier.align(Alignment.TopEnd).padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(shape = RoundedCornerShape(50), color = Color.White) {
                                    val langLabel = when (story.language) {
                                        "hi" -> "हिंदी"
                                        "mr" -> "मराठी"
                                        else -> "English"
                                    }
                                    Text(
                                        "$langLabel • ${story.category}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = BrandIndigo,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                    )
                                }
                                Spacer(Modifier.height(4.dp))
                                IconButton(onClick = { favoriteSet = if (isFav) favoriteSet - story.id else favoriteSet + story.id }) {
                                    Text(if (isFav) "⭐" else "☆", fontSize = 28.sp)
                                }
                            }
                            Column(modifier = Modifier.align(Alignment.BottomStart).padding(18.dp)) {
                                Text(story.emoji, fontSize = 32.sp)
                                Text(story.title, style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Bold)
                                Text("${story.level} • ${story.duration}", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.9f))
                            }
                        }
                    }
                }

                // Voice & Font Settings Bar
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
                                        if (isSpeaking) onStopSpeak() else speakStoryText(story.content, story.language)
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = story.accentColor),
                                    modifier = Modifier.testTag("story_play_pause_btn")
                                ) {
                                    Text(if (isSpeaking) "⏸️ Pause Voice" else "▶️ Read Aloud")
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    OutlinedButton(onClick = { fontSizeSp = (fontSizeSp - 2).coerceAtLeast(16) }) { Text("A-") }
                                    OutlinedButton(onClick = { fontSizeSp = (fontSizeSp + 2).coerceAtMost(32) }) { Text("A+") }
                                }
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
                        }
                    }
                }

                // Complete Story Body Card
                item {
                    Card(shape = RoundedCornerShape(20.dp)) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = story.content,
                                fontSize = fontSizeSp.sp,
                                lineHeight = (fontSizeSp + 8).sp,
                                fontWeight = FontWeight.Normal
                            )
                        }
                    }
                }

                // Moral of Story Card
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = BrandAmber.copy(alpha = 0.18f))
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("💡", fontSize = 32.sp)
                            Spacer(Modifier.height(8.dp))
                            Column(modifier = Modifier.padding(start = 12.dp)) {
                                Text("Moral of the Story:", style = MaterialTheme.typography.labelLarge, color = BrandIndigo, fontWeight = FontWeight.Bold)
                                Text(story.moral, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }

                // Interactive Story Quiz Section
                if (!showQuestions && !showQuizComplete) {
                    item {
                        Button(
                            onClick = {
                                showQuestions = true
                                questionIdx = 0
                                score = 0
                                speakStoryText("Quiz Time! ${story.questions.first().text}", story.language)
                            },
                            modifier = Modifier.fillMaxWidth().testTag("story_take_quiz_btn")
                        ) {
                            Text("Take Story Quiz ❓", fontSize = 18.sp, fontWeight = FontWeight.Bold)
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
                                    FilledTonalButton(onClick = { speakStoryText(q.text, story.language) }) {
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
                                                speakStoryText("Correct! Good job!", story.language)
                                            } else {
                                                onPlayError()
                                                speakStoryText("The correct answer is ${q.options[q.correctIndex]}", story.language)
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
                                        Text(opt, fontSize = 16.sp)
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
                                Text("Quiz Completed! 🌟", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                                Text(
                                    "You scored $score out of ${story.questions.size}!",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = SuccessGreen,
                                    fontWeight = FontWeight.Bold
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
