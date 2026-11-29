package com.example.littlelearners.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.width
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.AlphabetAndNumbersData
import com.example.littlelearners.ui.components.NumberTracingDialog
import com.example.littlelearners.ui.theme.ColorNumbers
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class, ExperimentalFoundationApi::class)
@Composable
fun NumbersScreen(
    isSpeaking: Boolean,
    onSpeak: (text: String, lang: String) -> Unit,
    onPlaySuccess: () -> Unit = {},
    onPlayError: () -> Unit = {},
    onMilestone: () -> Unit
) {
    var currentNumber by remember { mutableIntStateOf(1) }
    var maxLoadedNumber by remember { mutableIntStateOf(40) }
    var language by remember { mutableStateOf("english") }
    var showSpelling by remember { mutableStateOf(true) }
    var autoPlay by remember { mutableStateOf(false) }
    var showDailyRoutine by remember { mutableStateOf(false) }
    var showNumberTracing by remember { mutableStateOf(false) }
    var currentTimeStr by remember { mutableStateOf("09:00") }

    LaunchedEffect(Unit) {
        while (true) {
            currentTimeStr = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
            delay(30_000)
        }
    }

    fun getSpelling(num: Int, lang: String = language): String = when (lang) {
        "marathi" -> AlphabetAndNumbersData.getMarathiNumberSpelling(num)
        "hindi" -> AlphabetAndNumbersData.getHindiNumberSpelling(num)
        else -> AlphabetAndNumbersData.getEnglishNumberSpelling(num)
    }

    fun speakNumber(num: Int, lang: String = language) {
        val text = getSpelling(num, lang)
        val code = when (lang) {
            "marathi" -> "mr"
            "hindi" -> "hi"
            else -> "en"
        }
        onSpeak(text, code)
    }

    LaunchedEffect(autoPlay, currentNumber, language) {
        if (autoPlay && currentNumber < 1000) {
            speakNumber(currentNumber)
            delay(1600)
            if (autoPlay) {
                currentNumber += 1
                if (currentNumber > maxLoadedNumber) maxLoadedNumber = currentNumber + 20
            }
        }
    }

    val quickNumbers = listOf(1, 10, 50, 100, 200, 500, 1000)
    val rangeStart = maxOf(1, currentNumber - 15)
    val rangeEnd = maxOf(maxLoadedNumber, currentNumber + 20)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("🏰 Number Kingdom", style = MaterialTheme.typography.headlineMedium)
                Surface(
                    shape = RoundedCornerShape(50),
                    color = ColorNumbers.copy(alpha = 0.14f)
                ) {
                    Text(
                        text = currentTimeStr,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelLarge,
                        color = ColorNumbers
                    )
                }
            }
        }

        // Big Number Display Card + Visual Counting Stars
        item {
            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = currentNumber.toString(),
                        fontSize = 64.sp,
                        fontWeight = FontWeight.Bold,
                        color = ColorNumbers
                    )
                    if (currentNumber <= 20) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "⭐".repeat(currentNumber),
                            fontSize = 18.sp
                        )
                    }
                    if (showSpelling) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = getSpelling(currentNumber),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        if (language == "english") {
                            Text(
                                text = "हिन्दी: ${getSpelling(currentNumber, "hindi")}  •  मराठी: ${getSpelling(currentNumber, "marathi")}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Quick Jump Chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(quickNumbers) { num ->
                    FilterChip(
                        selected = currentNumber == num,
                        onClick = {
                            autoPlay = false
                            currentNumber = num
                            if (num > maxLoadedNumber) maxLoadedNumber = num + 20
                            speakNumber(num)
                        },
                        label = { Text(num.toString(), fontWeight = FontWeight.Bold) },
                        modifier = Modifier.testTag("quick_num_$num")
                    )
                }
            }
        }

        // Controls Panel
        item {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { speakNumber(currentNumber) },
                    colors = ButtonDefaults.buttonColors(containerColor = ColorNumbers),
                    modifier = Modifier.testTag("numbers_hear_btn")
                ) {
                    Text(if (isSpeaking) "🔊 Speaking..." else "🔊 Hear Number")
                }
                FilledTonalButton(
                    onClick = {
                        val nextLang = when (language) {
                            "english" -> "hindi"
                            "hindi" -> "marathi"
                            else -> "english"
                        }
                        speakNumber(currentNumber, nextLang)
                    },
                    modifier = Modifier.testTag("numbers_hear_other_btn")
                ) {
                    Text(
                        when (language) {
                            "english" -> "🔄 Hear in Hindi"
                            "hindi" -> "🔄 Hear in Marathi"
                            else -> "🔄 Hear in English"
                        }
                    )
                }
                FilledTonalButton(
                    onClick = { showNumberTracing = true },
                    modifier = Modifier.testTag("numbers_trace_btn")
                ) {
                    Text("✏️ Trace 0–20")
                }
                OutlinedButton(
                    onClick = { showSpelling = !showSpelling },
                    modifier = Modifier.testTag("numbers_spelling_toggle")
                ) {
                    Text(if (showSpelling) "🙈 Hide Spelling" else "👁️ Show Spelling")
                }
                OutlinedButton(
                    onClick = {
                        language = when (language) {
                            "english" -> "hindi"
                            "hindi" -> "marathi"
                            else -> "english"
                        }
                    },
                    modifier = Modifier.testTag("numbers_lang_toggle")
                ) {
                    Text(
                        when (language) {
                            "english" -> "🌐 EN → हिन्दी"
                            "hindi" -> "🌐 हिन्दी → मराठी"
                            else -> "🌐 मराठी → EN"
                        }
                    )
                }
                FilledTonalButton(
                    onClick = { autoPlay = !autoPlay },
                    modifier = Modifier.testTag("numbers_autoplay_btn")
                ) {
                    Text(if (autoPlay) "⏸ Stop Auto" else "▶ Auto Play")
                }
                FilledTonalButton(
                    onClick = { showDailyRoutine = !showDailyRoutine },
                    modifier = Modifier.testTag("numbers_routine_btn")
                ) {
                    Text(if (showDailyRoutine) "📅 Hide Routine" else "📅 Daily Routine")
                }
            }
        }

        // Daily Routine Section
        if (showDailyRoutine) {
            item {
                val activeRoutine = AlphabetAndNumbersData.dailyRoutine.lastOrNull {
                    currentTimeStr >= it.time
                } ?: AlphabetAndNumbersData.dailyRoutine.last()

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            "📅 Daily Routine (Now: ${activeRoutine.activity})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        AlphabetAndNumbersData.dailyRoutine.forEach { item ->
                            val isCurrent = item.time == activeRoutine.time
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (isCurrent) ColorNumbers.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surface
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        item.time,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = ColorNumbers,
                                        modifier = Modifier.width(56.dp)
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(item.activity, fontWeight = FontWeight.Bold)
                                        val secondaryText = if (language == "hindi" && item.hindi.isNotBlank()) item.hindi else item.marathi
                                        Text(secondaryText, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    IconButton(onClick = {
                                        val (txt, code) = when (language) {
                                            "hindi" -> (item.hindi.ifBlank { item.activity }) to "hi"
                                            "marathi" -> item.marathi to "mr"
                                            else -> item.activity to "en"
                                        }
                                        onSpeak(txt, code)
                                    }) {
                                        Text("🔊")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Number Kingdom Lab (Before/After, Compare, Visual Math, Ascending/Descending)
        item {
            NumberKingdomLabCard(
                currentNumber = currentNumber,
                onSpeak = onSpeak,
                onPlaySuccess = onPlaySuccess,
                onPlayError = onPlayError,
                onMilestone = onMilestone
            )
        }

        // Number Grid
        item {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (num in rangeStart..rangeEnd) {
                    val isSelected = num == currentNumber
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSelected) ColorNumbers else MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp,
                        modifier = Modifier
                            .width(102.dp)
                            .testTag("number_tile_$num")
                            .combinedClickable(
                                onClick = {
                                    autoPlay = false
                                    currentNumber = num
                                    if (num % 10 == 0) onMilestone()
                                    speakNumber(num)
                                },
                                onDoubleClick = {
                                    val other = if (language == "english") "marathi" else "english"
                                    speakNumber(num, other)
                                }
                            )
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = num.toString(),
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                            if (showSpelling) {
                                Text(
                                    text = getSpelling(num),
                                    fontSize = 11.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    color = if (isSelected) Color.White.copy(alpha = 0.9f) else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        // Load More + Number Facts
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                OutlinedButton(onClick = { maxLoadedNumber += 30 }) {
                    Text("Load More Numbers (+30)")
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("💡 Did you know?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(AlphabetAndNumbersData.getNumberFact(currentNumber, language), style = MaterialTheme.typography.bodyMedium)
                    Text("Tip: Tap to hear number, double-tap to hear in the other language.", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }

    if (showNumberTracing) {
        NumberTracingDialog(
            initialNumber = currentNumber.coerceIn(0, 20),
            onDismiss = { showNumberTracing = false },
            onSpeakNumber = { onSpeak(it, "en") },
            onPlaySuccess = {
                onPlaySuccess()
                onMilestone()
            }
        )
    }
}
