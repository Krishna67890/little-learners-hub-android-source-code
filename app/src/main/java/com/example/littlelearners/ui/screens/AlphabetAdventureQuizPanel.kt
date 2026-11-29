package com.example.littlelearners.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.AlphabetAndNumbersData
import com.example.littlelearners.ui.theme.ColorAlphabet
import com.example.littlelearners.ui.theme.ErrorRed
import com.example.littlelearners.ui.theme.PastelSkyBlue
import com.example.littlelearners.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AlphabetActivitiesCard(
    onSpeak: (text: String, lang: String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onMilestone: () -> Unit
) {
    var mode by remember { mutableStateOf("find") } // "find", "missing", "listen"
    var roundSeed by remember { mutableIntStateOf(0) }
    var feedback by remember(mode, roundSeed) { mutableStateOf<Pair<Boolean, String>?>(null) }

    val letters = AlphabetAndNumbersData.englishAlphabet
    val targetItem = remember(mode, roundSeed) { letters.random() }
    val options = remember(mode, roundSeed) {
        (listOf(targetItem) + letters.filter { it.letter != targetItem.letter }.shuffled().take(3)).shuffled()
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = PastelSkyBlue)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("🎯 Alphabet Fun Quizzes", style = MaterialTheme.typography.titleLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = mode == "find",
                    onClick = { mode = "find"; roundSeed++ },
                    label = { Text("Find Letter") },
                    modifier = Modifier.testTag("alpha_quiz_find")
                )
                FilterChip(
                    selected = mode == "missing",
                    onClick = { mode = "missing"; roundSeed++ },
                    label = { Text("Missing Letter") },
                    modifier = Modifier.testTag("alpha_quiz_missing")
                )
                FilterChip(
                    selected = mode == "listen",
                    onClick = {
                        mode = "listen"
                        roundSeed++
                    },
                    label = { Text("Listen & Match") },
                    modifier = Modifier.testTag("alpha_quiz_listen")
                )
            }

            when (mode) {
                "find" -> {
                    Text(
                        "Find the letter for ${targetItem.emoji} ${targetItem.word}:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                "missing" -> {
                    val masked = if (targetItem.word.length > 1) "_${targetItem.word.drop(1)}" else "_"
                    Text(
                        "${targetItem.emoji} Fill the missing first letter:  $masked",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                else -> {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Tap Listen, then pick the matching picture!", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                        Spacer(Modifier.width(8.dp))
                        Button(
                            onClick = { onSpeak("${targetItem.letter} for ${targetItem.word}", "en") },
                            colors = ButtonDefaults.buttonColors(containerColor = ColorAlphabet)
                        ) {
                            Text("🔊 Listen")
                        }
                    }
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                options.forEach { opt ->
                    Button(
                        onClick = {
                            val correct = opt.letter == targetItem.letter
                            if (correct) {
                                onPlaySuccess()
                                onSpeak("Yay! ${targetItem.letter} is for ${targetItem.word}!", "en")
                                onMilestone()
                                feedback = true to "Great job! ${targetItem.letter} (${targetItem.letter.lowercase()}) is for ${targetItem.word} ${targetItem.emoji}"
                            } else {
                                onPlayError()
                                onSpeak("Try again! That one is ${opt.letter} for ${opt.word}.", "en")
                                feedback = false to "That's ${opt.letter} (${opt.word}). Try finding ${targetItem.word}!"
                            }
                        },
                        modifier = Modifier.testTag("alpha_quiz_opt_${opt.letter}")
                    ) {
                        val label = if (mode == "listen") "${opt.emoji} ${opt.word}" else "${opt.letter} / ${opt.letter.lowercase()}"
                        Text(label, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            feedback?.let { (ok, msg) ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (ok) SuccessGreen.copy(alpha = 0.16f) else ErrorRed.copy(alpha = 0.16f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(msg, modifier = Modifier.weight(1f), fontWeight = FontWeight.SemiBold)
                        OutlinedButton(onClick = { roundSeed++ }) { Text("Next →") }
                    }
                }
            }
        }
    }
}
