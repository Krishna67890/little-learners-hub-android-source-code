package com.example.littlelearners.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.AlphabetAndNumbersData
import com.example.littlelearners.data.AlphabetItem
import com.example.littlelearners.ui.components.BuddyTipBanner
import com.example.littlelearners.ui.components.LetterTracingDialog
import com.example.littlelearners.ui.theme.ColorAlphabet
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AlphabetScreen(
    isSpeaking: Boolean,
    reducedMotion: Boolean = false,
    onSpeak: (text: String, lang: String) -> Unit,
    onStopSpeak: () -> Unit,
    onPlaySuccess: () -> Unit = {},
    onPlayError: () -> Unit = {},
    onMilestone: () -> Unit
) {
    var language by remember { mutableStateOf("english") }
    var showLowercase by remember { mutableStateOf(true) }
    val alphabet = remember(language) {
        when (language) {
            "hindi" -> AlphabetAndNumbersData.hindiAlphabet
            "marathi" -> AlphabetAndNumbersData.marathiAlphabet
            else -> AlphabetAndNumbersData.englishAlphabet
        }
    }
    var selectedIndex by remember(language) { mutableIntStateOf(0) }
    val currentLetter = alphabet.getOrElse(selectedIndex) { alphabet.first() }
    var autoPlay by remember { mutableStateOf(false) }
    var showWord by remember { mutableStateOf(true) }
    var exploredCount by remember { mutableIntStateOf(1) }
    var showTracing by remember { mutableStateOf(false) }

    val letterScale by animateFloatAsState(
        targetValue = if (isSpeaking && !reducedMotion) 1.12f else 1.0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "letter_bounce"
    )

    fun langCode(): String = when (language) {
        "hindi" -> "hi"
        "marathi" -> "mr"
        else -> "en"
    }

    fun speakLetter(item: AlphabetItem) {
        val text = when (language) {
            "hindi" -> "${item.letter} से ${item.word}"
            "marathi" -> "${item.letter} म्हणजे ${item.word}"
            else -> "${item.letter} for ${item.word}"
        }
        onSpeak(text, langCode())
    }

    fun speakPhonics(item: AlphabetItem) {
        val text = when (language) {
            "english" -> "${item.letter} sounds like ${item.pronunciation}, as in ${item.word}"
            else -> "${item.letter}, ${item.word}"
        }
        onSpeak(text, langCode())
    }

    LaunchedEffect(autoPlay, selectedIndex, language) {
        if (autoPlay) {
            speakLetter(currentLetter)
            delay(2200)
            if (autoPlay) {
                selectedIndex = (selectedIndex + 1) % alphabet.size
                exploredCount++
            }
        }
    }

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
                Text(
                    text = when (language) {
                        "hindi" -> "🎯 Alphabet - हिन्दी"
                        "marathi" -> "🎯 Alphabet - मराठी"
                        else -> "🎯 Alphabet Adventure"
                    },
                    style = MaterialTheme.typography.headlineMedium
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = ColorAlphabet.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = "Explored: $exploredCount",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelLarge,
                        color = ColorAlphabet
                    )
                }
            }
        }

        item {
            BuddyTipBanner(
                message = when (language) {
                    "hindi" -> "किसी भी हिन्दी अक्षर पर टैप करें और तुरंत उच्चारण सुनें!"
                    "marathi" -> "कोणतेही मराठी अक्षर दाबा आणि लगेच ऐका!"
                    else -> "Tap '${currentLetter.letter}' to hear it, or try Phonics & the quizzes below!"
                },
                onSpeak = { speakLetter(currentLetter) }
            )
        }

        // Language Toggle (English / Hindi / Marathi)
        item {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = language == "english",
                    onClick = {
                        autoPlay = false
                        onStopSpeak()
                        language = "english"
                    },
                    shape = SegmentedButtonDefaults.itemShape(0, 3),
                    modifier = Modifier.testTag("lang_english_btn")
                ) {
                    Text("A–Z", maxLines = 1)
                }
                SegmentedButton(
                    selected = language == "hindi",
                    onClick = {
                        autoPlay = false
                        onStopSpeak()
                        language = "hindi"
                    },
                    shape = SegmentedButtonDefaults.itemShape(1, 3),
                    modifier = Modifier.testTag("lang_hindi_btn")
                ) {
                    Text("हिन्दी", maxLines = 1)
                }
                SegmentedButton(
                    selected = language == "marathi",
                    onClick = {
                        autoPlay = false
                        onStopSpeak()
                        language = "marathi"
                    },
                    shape = SegmentedButtonDefaults.itemShape(2, 3),
                    modifier = Modifier.testTag("lang_marathi_btn")
                ) {
                    Text("मराठी", maxLines = 1)
                }
            }
        }

        // Main Letter Showcase Card (Uppercase + Lowercase)
        item {
            val displayLetter = if (language == "english" && showLowercase) {
                "${currentLetter.letter} ${currentLetter.letter.lowercase()}"
            } else {
                currentLetter.letter
            }
            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(width = 176.dp, height = 128.dp)
                            .scale(letterScale)
                            .clip(RoundedCornerShape(28.dp))
                            .background(ColorAlphabet.copy(alpha = 0.14f))
                            .clickable { speakLetter(currentLetter) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = displayLetter,
                            fontSize = if (displayLetter.length > 2) 56.sp else 68.sp,
                            fontWeight = FontWeight.Bold,
                            color = ColorAlphabet
                        )
                    }

                    if (showWord) {
                        Spacer(Modifier.height(14.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(currentLetter.emoji, fontSize = 36.sp)
                            Column {
                                Text(
                                    text = currentLetter.word,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Phonics: /${currentLetter.pronunciation}/",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = if (language == "english") "Tap any letter below to hear instantly"
                        else "कोणतेही अक्षर दाबा, लगेच ऐका",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Action Controls
        item {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { speakLetter(currentLetter) },
                    colors = ButtonDefaults.buttonColors(containerColor = ColorAlphabet),
                    modifier = Modifier.testTag("alphabet_hear_button")
                ) {
                    Text(if (isSpeaking) "🔊 Speaking..." else "🔊 Hear Now")
                }
                FilledTonalButton(
                    onClick = { speakPhonics(currentLetter) },
                    modifier = Modifier.testTag("alphabet_phonics_button")
                ) {
                    Text("🗣️ Phonics")
                }
                FilledTonalButton(
                    onClick = { autoPlay = !autoPlay },
                    modifier = Modifier.testTag("alphabet_autoplay_button")
                ) {
                    Text(if (autoPlay) "⏸ Stop Auto" else "▶ Start Auto")
                }
                if (language == "english") {
                    OutlinedButton(
                        onClick = { showLowercase = !showLowercase },
                        modifier = Modifier.testTag("alphabet_case_toggle")
                    ) {
                        Text(if (showLowercase) "Aa Both Cases" else "A Uppercase")
                    }
                }
                OutlinedButton(
                    onClick = { showWord = !showWord },
                    modifier = Modifier.testTag("alphabet_toggle_word_button")
                ) {
                    Text(if (showWord) "🙈 Hide Word" else "👁️ Show Word")
                }
                FilledTonalButton(
                    onClick = { showTracing = true },
                    modifier = Modifier.testTag("alphabet_trace_button")
                ) {
                    Text("✏️ Trace")
                }
            }
        }

        if (autoPlay) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    LinearProgressIndicator(
                        progress = { (selectedIndex + 1).toFloat() / alphabet.size.toFloat() },
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50))
                    )
                    Text(
                        "Auto-playing ${selectedIndex + 1} of ${alphabet.size}",
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }

        // Letter Grid
        item {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                alphabet.forEachIndexed { index, item ->
                    val isSelected = index == selectedIndex
                    val tileText = if (language == "english" && showLowercase) "${item.letter}${item.letter.lowercase()}" else item.letter
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) ColorAlphabet else MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp,
                        shadowElevation = if (isSelected) 4.dp else 1.dp,
                        modifier = Modifier
                            .size(width = if (language == "english" && showLowercase) 64.dp else 56.dp, height = 56.dp)
                            .testTag("letter_tile_${item.letter}")
                            .clickable {
                                autoPlay = false
                                selectedIndex = index
                                exploredCount++
                                if (exploredCount % 5 == 0) onMilestone()
                                speakLetter(item)
                            }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = tileText,
                                fontSize = if (tileText.length > 1) 19.sp else 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // Interactive Alphabet Adventure Quizzes (Find, Missing, Listen & Match)
        if (language == "english") {
            item {
                AlphabetActivitiesCard(
                    onSpeak = onSpeak,
                    onPlaySuccess = onPlaySuccess,
                    onPlayError = onPlayError,
                    onMilestone = onMilestone
                )
            }
        }
    }

    if (showTracing) {
        LetterTracingDialog(
            initialLanguage = langCode(),
            onDismiss = { showTracing = false },
            onSpeakLetter = onSpeak,
            onPlaySuccess = onPlaySuccess,
            onTracedLetter = { onMilestone() }
        )
    }
}
