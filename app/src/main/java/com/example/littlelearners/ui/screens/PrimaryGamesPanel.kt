package com.example.littlelearners.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.GeneratedChallenge
import com.example.littlelearners.data.PrimaryGameSpec
import com.example.littlelearners.data.PrimaryProceduralGenerators
import com.example.littlelearners.ui.theme.BrandAmber
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PrimaryGamesPanel(
    classLevel: Int,
    difficultyMode: Int,
    onSpeak: (String, String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onGameWin: (gameTitle: String, stars: Int) -> Unit
) {
    val allGames = remember(classLevel) { PrimaryProceduralGenerators.gamesForClass(classLevel) }
    val categories = listOf("All", "English", "Hindi & Marathi", "Math", "Science & EVS")
    var selectedCategory by remember { mutableStateOf("All") }
    var activeGame by remember { mutableStateOf<PrimaryGameSpec?>(null) }

    if (activeGame != null) {
        BackHandler { activeGame = null }
        PrimaryGameArena(
            game = activeGame!!,
            classLevel = classLevel,
            difficultyMode = difficultyMode,
            onBack = { activeGame = null },
            onSpeak = onSpeak,
            onPlaySuccess = onPlaySuccess,
            onPlayError = onPlayError,
            onGameWin = { stars -> onGameWin(activeGame!!.title, stars) }
        )
        return
    }

    val filteredGames = remember(allGames, selectedCategory) {
        if (selectedCategory == "All") allGames else allGames.filter { it.category == selectedCategory }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            "🎮 Class $classLevel Interactive Learning Games",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Every game adapts to your selected difficulty (${when (difficultyMode) { 1 -> "Easy"; 2 -> "Standard"; else -> "Challenge" }}) and awards stars!",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            categories.forEach { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(cat, fontWeight = FontWeight.SemiBold) }
                )
            }
        }

        filteredGames.forEach { game ->
            val cardColor = Color(game.colorHex)
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = cardColor.copy(alpha = 0.13f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { activeGame = game }
                    .testTag("primary_game_${game.id}")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(game.icon, fontSize = 32.sp)
                        Column {
                            Text(game.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("${game.category} • ${game.description}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                    Button(
                        onClick = { activeGame = game },
                        colors = ButtonDefaults.buttonColors(containerColor = cardColor)
                    ) {
                        Text("Play", color = Color.White)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PrimaryGameArena(
    game: PrimaryGameSpec,
    classLevel: Int,
    difficultyMode: Int,
    onBack: () -> Unit,
    onSpeak: (String, String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onGameWin: (stars: Int) -> Unit
) {
    if (game.id.contains("word_builder")) {
        WordBuilderArena(
            game = game,
            classLevel = classLevel,
            onBack = onBack,
            onSpeak = onSpeak,
            onPlaySuccess = onPlaySuccess,
            onPlayError = onPlayError,
            onWin = { onGameWin(3) }
        )
        return
    }

    var roundIndex by remember(game.id) { mutableIntStateOf(0) }
    var score by remember(game.id) { mutableIntStateOf(0) }
    var feedback by remember(game.id, roundIndex) { mutableStateOf<String?>(null) }
    var isSolved by remember(game.id, roundIndex) { mutableStateOf(false) }
    var showHint by remember(game.id, roundIndex) { mutableStateOf(false) }
    var completed by remember(game.id) { mutableStateOf(false) }

    val staticPool = remember(game.id, classLevel) {
        if (game.category == "Math") emptyList()
        else PrimaryProceduralGenerators.generateLanguageOrEvsChallenges(game.id, classLevel)
    }

    val totalRounds = if (game.category == "Math") 5 else staticPool.size.coerceIn(1, 5)
    val currentChallenge: GeneratedChallenge = remember(game.id, roundIndex, difficultyMode) {
        if (game.category == "Math") {
            PrimaryProceduralGenerators.generateMathChallenge(game.id, classLevel, difficultyMode, seed = roundIndex * 97 + 13)
        } else {
            staticPool[roundIndex % staticPool.size]
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(onClick = onBack, modifier = Modifier.testTag("game_arena_back")) { Text("← Games") }
            Text("Round ${roundIndex + 1}/$totalRounds • ⭐ $score", fontWeight = FontWeight.Bold)
        }

        if (completed) {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("🏆 Amazing Work!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = SuccessGreen)
                    Text("You scored $score / $totalRounds in ${game.title}!", textAlign = TextAlign.Center)
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(onClick = {
                            roundIndex = 0
                            score = 0
                            completed = false
                            isSolved = false
                            feedback = null
                        }) { Text("Play Again") }
                        OutlinedButton(onClick = onBack) { Text("More Games") }
                    }
                }
            }
            return
        }

        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("${currentChallenge.emojiHint} ${game.title}", fontWeight = FontWeight.Bold, color = BrandIndigo)
                    OutlinedButton(onClick = { onSpeak(currentChallenge.prompt, currentChallenge.langCode) }) {
                        Text("🔊 Read")
                    }
                }
                Text(currentChallenge.prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)

                if (showHint) {
                    Surface(shape = RoundedCornerShape(12.dp), color = BrandAmber.copy(alpha = 0.2f), modifier = Modifier.fillMaxWidth()) {
                        Text("💡 Buddy Hint: ${currentChallenge.hint}", modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodySmall)
                    }
                }

                currentChallenge.options.forEachIndexed { idx, opt ->
                    Button(
                        onClick = {
                            if (isSolved) return@Button
                            if (idx == currentChallenge.correctIndex) {
                                isSolved = true
                                score++
                                feedback = "🎉 Correct! ${currentChallenge.explanation}"
                                onPlaySuccess()
                                onSpeak("Great job!", currentChallenge.langCode)
                            } else {
                                showHint = true
                                feedback = "Try again! Hint: ${currentChallenge.hint}"
                                onPlayError()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSolved && idx == currentChallenge.correctIndex) SuccessGreen else MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = if (isSolved && idx == currentChallenge.correctIndex) Color.White else MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(opt, fontWeight = FontWeight.SemiBold)
                    }
                }

                feedback?.let { msg ->
                    Text(
                        text = msg,
                        color = if (isSolved) SuccessGreen else Color(0xFFD84315),
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    OutlinedButton(onClick = { showHint = true }) { Text("💡 Hint") }
                    if (isSolved) {
                        Button(onClick = {
                            if (roundIndex + 1 >= totalRounds) {
                                completed = true
                                onGameWin((score.coerceAtLeast(1)))
                            } else {
                                roundIndex++
                                isSolved = false
                                feedback = null
                                showHint = false
                            }
                        }) {
                            Text(if (roundIndex + 1 >= totalRounds) "Finish 🎉" else "Next →")
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordBuilderArena(
    game: PrimaryGameSpec,
    classLevel: Int,
    onBack: () -> Unit,
    onSpeak: (String, String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onWin: () -> Unit
) {
    var wordIndex by remember { mutableIntStateOf(0) }
    val challenge = remember(classLevel, wordIndex) { PrimaryProceduralGenerators.generateWordBuilder(classLevel, wordIndex) }
    val usedIndices = remember(challenge.id) { mutableStateListOf<Int>() }
    var solved by remember(challenge.id) { mutableStateOf(false) }
    var statusText by remember(challenge.id) { mutableStateOf<String?>(null) }

    val builtWord = usedIndices.map { challenge.letterTiles[it] }.joinToString("")

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            OutlinedButton(onClick = onBack) { Text("← Games") }
            Text("Word ${wordIndex + 1}/5", fontWeight = FontWeight.Bold)
        }
        Card(shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("🔤 ${game.title}", fontWeight = FontWeight.Bold, color = BrandIndigo)
                Text("Clue: ${challenge.clue} (${challenge.hint})", style = MaterialTheme.typography.bodyMedium)
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = builtWord.ifEmpty { "_ ".repeat(challenge.targetWord.length).trim() },
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 3.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(14.dp)
                    )
                }

                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    challenge.letterTiles.forEachIndexed { idx, ch ->
                        val isUsed = idx in usedIndices
                        FilterChip(
                            selected = isUsed,
                            enabled = !isUsed && !solved,
                            onClick = {
                                usedIndices.add(idx)
                                val attempt = usedIndices.map { challenge.letterTiles[it] }.joinToString("")
                                if (attempt.length == challenge.targetWord.length) {
                                    if (attempt == challenge.targetWord) {
                                        solved = true
                                        statusText = "🎉 Awesome! You spelled ${challenge.targetWord}!"
                                        onPlaySuccess()
                                        onSpeak(challenge.targetWord, "en")
                                    } else {
                                        statusText = "Close! Try rearranging the letters."
                                        onPlayError()
                                    }
                                }
                            },
                            label = { Text(ch.toString(), fontSize = 18.sp, fontWeight = FontWeight.Bold) }
                        )
                    }
                }

                statusText?.let {
                    Text(it, color = if (solved) SuccessGreen else Color(0xFFD84315), fontWeight = FontWeight.Bold)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        enabled = !solved && usedIndices.isNotEmpty(),
                        onClick = {
                            usedIndices.clear()
                            statusText = null
                        }
                    ) { Text("Clear") }
                    if (solved) {
                        Button(onClick = {
                            onWin()
                            wordIndex = (wordIndex + 1) % 5
                        }) { Text("Next Word →") }
                    }
                }
            }
        }
    }
}
