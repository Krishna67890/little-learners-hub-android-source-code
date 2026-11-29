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
import com.example.littlelearners.data.ShapesAndRhymesData
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RhymesScreen(
    titleLabel: String,
    isSpeaking: Boolean,
    onSpeak: (text: String, rate: Float, pitch: Float) -> Unit,
    onStopSpeak: () -> Unit,
    onMilestone: () -> Unit
) {
    val rhymes = ShapesAndRhymesData.rhymes
    var currentRhyme by remember { mutableStateOf(rhymes.first()) }
    var isSingAlong by remember { mutableStateOf(false) }
    var highlightedLine by remember { mutableIntStateOf(0) }
    var speechRate by remember { mutableFloatStateOf(0.85f) }
    var speechPitch by remember { mutableFloatStateOf(1.05f) }

    LaunchedEffect(isSingAlong, currentRhyme.id) {
        if (isSingAlong) {
            while (isSingAlong) {
                val line = currentRhyme.lyrics.getOrElse(highlightedLine) { "" }
                if (line.isNotBlank()) {
                    onSpeak(line, speechRate, speechPitch)
                }
                delay(2800)
                if (!isSingAlong) break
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
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(titleLabel, style = MaterialTheme.typography.headlineMedium)
        }

        // Rhyme Selector Chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(rhymes) { rhyme ->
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

        // Visual Header Card
        item {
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
                    Column(
                        modifier = Modifier.align(Alignment.BottomStart).padding(18.dp)
                    ) {
                        Text(currentRhyme.emoji, fontSize = 36.sp)
                        Text(
                            currentRhyme.title,
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Player & Speech Controls
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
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
                            onClick = { onSpeak(currentRhyme.title, speechRate, speechPitch) }
                        ) {
                            Text("🗣️ Title")
                        }
                        FilledTonalButton(
                            onClick = { onSpeak(currentRhyme.lyrics.joinToString(". "), speechRate, speechPitch) }
                        ) {
                            Text("🗣️ All Lyrics")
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
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Pitch:", style = MaterialTheme.typography.labelLarge)
                        Slider(
                            value = speechPitch,
                            onValueChange = { speechPitch = it },
                            valueRange = 0.6f..1.6f,
                            modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                        )
                        Text(String.format("%.1f", speechPitch))
                    }
                }
            }
        }

        // Interactive Lyrics
        item {
            Card(shape = RoundedCornerShape(22.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Tap any line to hear it:", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                                    onSpeak(line, speechRate, speechPitch)
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = line,
                                    style = MaterialTheme.typography.bodyLarge,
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

        // Sing Along Banner
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = currentRhyme.color.copy(alpha = 0.15f))
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Sing Along!", style = MaterialTheme.typography.titleMedium, color = currentRhyme.color)
                        Text(currentRhyme.lyrics.getOrElse(highlightedLine) { "" }, style = MaterialTheme.typography.bodyLarge)
                    }
                    FilledTonalButton(onClick = {
                        onSpeak(currentRhyme.lyrics.getOrElse(highlightedLine) { "" }, speechRate, speechPitch)
                    }) {
                        Text("🗣️")
                    }
                }
            }
        }
    }
}
