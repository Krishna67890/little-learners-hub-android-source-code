package com.example.littlelearners.ui.screens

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.R
import com.example.littlelearners.data.RhymeItem
import com.example.littlelearners.data.ShapesAndRhymesData
import com.example.littlelearners.ui.theme.BrandIndigo
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RhymesScreen(
    titleLabel: String,
    isSpeaking: Boolean,
    onSpeak: (text: String, rate: Float, pitch: Float) -> Unit,
    onSpeakLang: ((text: String, lang: String, rate: Float, pitch: Float) -> Unit)? = null,
    onStopSpeak: () -> Unit,
    onMilestone: () -> Unit
) {
    val allRhymes = ShapesAndRhymesData.rhymes
    var selectedLang by remember { mutableStateOf("All") }
    var selectedCategory by remember { mutableStateOf("All") }
    var showFavoritesOnly by remember { mutableStateOf(false) }
    var favoriteSet by remember { mutableStateOf(setOf<String>()) }

    var fontSizeSp by remember { mutableIntStateOf(20) }
    var speechRate by remember { mutableFloatStateOf(0.85f) }
    var speechPitch by remember { mutableFloatStateOf(1.05f) }

    val filteredRhymes = remember(selectedLang, selectedCategory, showFavoritesOnly, favoriteSet) {
        allRhymes.filter { r ->
            val langOk = when (selectedLang) {
                "en" -> r.language == "en"
                "hi" -> r.language == "hi"
                "mr" -> r.language == "mr"
                else -> true
            }
            val catOk = selectedCategory == "All" || r.category == selectedCategory
            val favOk = !showFavoritesOnly || r.id in favoriteSet
            langOk && catOk && favOk
        }
    }

    var currentRhyme by remember(selectedLang, selectedCategory, showFavoritesOnly) {
        mutableStateOf(filteredRhymes.firstOrNull() ?: allRhymes.first())
    }
    var isSingAlong by remember { mutableStateOf(false) }
    var highlightedLine by remember { mutableIntStateOf(0) }

    fun speakText(text: String) {
        if (onSpeakLang != null) {
            onSpeakLang(text, currentRhyme.language, speechRate, speechPitch)
        } else {
            onSpeak(text, speechRate, speechPitch)
        }
    }

    LaunchedEffect(isSingAlong, currentRhyme.id, highlightedLine) {
        if (isSingAlong) {
            val line = currentRhyme.lyrics.getOrElse(highlightedLine) { "" }
            if (line.isNotBlank()) {
                speakText(line)
            }
            delay(3200)
            if (isSingAlong) {
                if (highlightedLine < currentRhyme.lyrics.lastIndex) {
                    highlightedLine++
                } else {
                    isSingAlong = false
                    highlightedLine = 0
                    onMilestone()
                }
            }
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(titleLabel, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        }

        // Language Selector Chips
        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf(
                    "All" to "🌐 All Rhymes",
                    "en" to "🇬🇧 English",
                    "hi" to "🇮🇳 हिंदी बाल कविताएँ",
                    "mr" to "🚩 मराठी बालगीते"
                ).forEach { (code, label) ->
                    FilterChip(
                        selected = selectedLang == code,
                        onClick = {
                            selectedLang = code
                            isSingAlong = false
                            onStopSpeak()
                            highlightedLine = 0
                        },
                        label = { Text(label, fontWeight = FontWeight.Bold) },
                        modifier = Modifier.testTag("rhymes_lang_$code")
                    )
                }
            }
        }

        // Category Selector Chips & Favorites Toggle
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = showFavoritesOnly,
                        onClick = { showFavoritesOnly = !showFavoritesOnly },
                        label = { Text(if (showFavoritesOnly) "⭐ Favorites (${favoriteSet.size})" else "☆ Favorites") }
                    )
                }
                val categories = listOf("All", "Animals", "Numbers", "Nature", "Habits", "Bedtime", "Phonics", "Fruits")
                items(categories) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = {
                            selectedCategory = cat
                            isSingAlong = false
                            onStopSpeak()
                            highlightedLine = 0
                        },
                        label = { Text(cat) }
                    )
                }
            }
        }

        // Rhymes Carousel / Selector
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filteredRhymes) { rhyme ->
                    val selected = rhyme.id == currentRhyme.id
                    FilterChip(
                        selected = selected,
                        onClick = {
                            isSingAlong = false
                            onStopSpeak()
                            currentRhyme = rhyme
                            highlightedLine = 0
                        },
                        label = { Text("${rhyme.emoji} ${rhyme.title}") },
                        modifier = Modifier.testTag("rhyme_chip_${rhyme.id}")
                    )
                }
            }
        }

        // Visual Cover Header Card
        item {
            val isFav = currentRhyme.id in favoriteSet
            Card(
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(modifier = Modifier.fillMaxWidth().height(160.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.img_story_world),
                        contentDescription = currentRhyme.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(currentRhyme.color.copy(alpha = 0.55f))
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .align(Alignment.TopEnd),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Surface(shape = RoundedCornerShape(50), color = Color.White.copy(alpha = 0.9f)) {
                            val langLabel = when (currentRhyme.language) {
                                "hi" -> "हिंदी"
                                "mr" -> "मराठी"
                                else -> "English"
                            }
                            Text(
                                langLabel,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = BrandIndigo,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.align(Alignment.BottomStart).padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(currentRhyme.emoji, fontSize = 38.sp)
                        Spacer(Modifier.height(8.dp))
                        Column(modifier = Modifier.weight(1f).padding(start = 10.dp)) {
                            Text(
                                currentRhyme.title,
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Category: ${currentRhyme.category}",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                        IconButton(
                            onClick = {
                                favoriteSet = if (isFav) favoriteSet - currentRhyme.id else favoriteSet + currentRhyme.id
                            }
                        ) {
                            Text(if (isFav) "⭐" else "☆", fontSize = 28.sp)
                        }
                    }
                }
            }
        }

        // Rhyme Player & Navigation Controls
        item {
            val currentIdx = filteredRhymes.indexOfFirst { it.id == currentRhyme.id }.coerceAtLeast(0)
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Line ${highlightedLine + 1} of ${currentRhyme.lyrics.size}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            OutlinedButton(
                                onClick = {
                                    isSingAlong = false
                                    onStopSpeak()
                                    val prev = filteredRhymes[(currentIdx - 1 + filteredRhymes.size) % filteredRhymes.size]
                                    currentRhyme = prev
                                    highlightedLine = 0
                                }
                            ) { Text("‹ Prev") }
                            OutlinedButton(
                                onClick = {
                                    isSingAlong = false
                                    onStopSpeak()
                                    val next = filteredRhymes[(currentIdx + 1) % filteredRhymes.size]
                                    currentRhyme = next
                                    highlightedLine = 0
                                }
                            ) { Text("Next ›") }
                        }
                    }

                    LinearProgressIndicator(
                        progress = { (highlightedLine + 1).toFloat() / currentRhyme.lyrics.size },
                        color = currentRhyme.color,
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50))
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                if (isSingAlong) {
                                    isSingAlong = false
                                    onStopSpeak()
                                } else {
                                    isSingAlong = true
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = currentRhyme.color),
                            modifier = Modifier.testTag("rhyme_play_btn")
                        ) {
                            Text(if (isSingAlong) "⏸ Pause Sing-Along" else "▶️ Sing Along")
                        }
                        FilledTonalButton(
                            onClick = {
                                isSingAlong = false
                                highlightedLine = 0
                                onStopSpeak()
                            }
                        ) {
                            Text("🔁 Replay")
                        }
                        FilledTonalButton(
                            onClick = { speakText(currentRhyme.lyrics.joinToString(". ")) }
                        ) {
                            Text("🗣️ Read All")
                        }
                        if (isSpeaking || isSingAlong) {
                            OutlinedButton(onClick = {
                                isSingAlong = false
                                onStopSpeak()
                            }) {
                                Text("⏹️ Stop")
                            }
                        }
                    }

                    // Font Size Adjuster Controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Font Size: ${fontSizeSp}sp", style = MaterialTheme.typography.labelLarge)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            OutlinedButton(
                                onClick = { fontSizeSp = (fontSizeSp - 2).coerceAtLeast(16) }
                            ) { Text("A-") }
                            OutlinedButton(
                                onClick = { fontSizeSp = (fontSizeSp + 2).coerceAtMost(32) }
                            ) { Text("A+") }
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Rate:", style = MaterialTheme.typography.labelLarge)
                        Slider(
                            value = speechRate,
                            onValueChange = { speechRate = it },
                            valueRange = 0.5f..1.6f,
                            modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                        )
                        Text("${String.format("%.1f", speechRate)}x")
                    }
                }
            }
        }

        // Full Interactive Lyrics View
        item {
            Card(shape = RoundedCornerShape(22.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Tap any line to hear it in ${when (currentRhyme.language) { "hi" -> "Hindi"; "mr" -> "Marathi"; else -> "English" }}:",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    currentRhyme.lyrics.forEachIndexed { index, line ->
                        val active = index == highlightedLine
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (active) currentRhyme.color.copy(alpha = 0.16f) else Color.Transparent,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    isSingAlong = false
                                    highlightedLine = index
                                    speakText(line)
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = line,
                                    fontSize = fontSizeSp.sp,
                                    lineHeight = (fontSizeSp + 6).sp,
                                    fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
                                    color = if (active) currentRhyme.color else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                Text("🔊", fontSize = 16.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}
