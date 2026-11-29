package com.example.littlelearners.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.littlelearners.data.GameHistoryEntry
import com.example.littlelearners.data.GamesData
import com.example.littlelearners.data.MiniGameInfo
import com.example.littlelearners.ui.components.ActivityTileCard
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GamesScreen(
    gameHistory: List<GameHistoryEntry>,
    onSaveHistory: (gameName: String, score: Int, level: Int) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onSpeak: (String) -> Unit
) {
    var activeGame by remember { mutableStateOf<MiniGameInfo?>(null) }
    var selectedFilter by remember { mutableStateOf("All") }
    var score by remember { mutableIntStateOf(0) }
    var level by remember { mutableIntStateOf(1) }
    var timeLeft by remember { mutableIntStateOf(60) }
    var restartSeed by remember { mutableIntStateOf(0) }

    val filteredGames = remember(selectedFilter) {
        when (selectedFilter) {
            "Little Kids" -> GamesData.games.filter { "Nursery" in it.difficulty }
            "All" -> GamesData.games
            else -> GamesData.games.filter { selectedFilter in it.difficulty }
        }
    }

    fun exitGame() {
        activeGame?.let { g ->
            if (score > 0) onSaveHistory(g.name, score, level.coerceAtMost(10))
        }
        activeGame = null
    }

    BackHandler(enabled = activeGame != null) {
        exitGame()
    }

    LaunchedEffect(activeGame, timeLeft) {
        if (activeGame != null && timeLeft > 0) {
            delay(1000)
            timeLeft--
        } else if (activeGame != null && timeLeft == 0) {
            exitGame()
        }
    }

    val current = activeGame
    if (current == null) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text("🎮 Educational Games (${filteredGames.size})", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Interactive learning games for Nursery, LKG, UKG & 1st Grade",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("All" to "All Games", "Little Kids" to "🐣 Little Kids", "LKG" to "LKG", "UKG" to "UKG", "1st Grade" to "1st Grade").forEach { (key, label) ->
                        androidx.compose.material3.FilterChip(
                            selected = selectedFilter == key,
                            onClick = { selectedFilter = key },
                            label = { Text(label) },
                            modifier = Modifier.testTag("games_filter_$key")
                        )
                    }
                }
            }

            items(filteredGames.chunked(2)) { pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    pair.forEach { game ->
                        ActivityTileCard(
                            title = game.name,
                            subtitle = game.description,
                            emoji = game.icon,
                            color = game.color,
                            tag = "game_card_${game.id}",
                            onClick = {
                                activeGame = game
                                score = 0
                                level = 1
                                timeLeft = 60
                                restartSeed++
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                }
            }

            if (gameHistory.isNotEmpty()) {
                item {
                    Card(shape = RoundedCornerShape(20.dp)) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Your Recent Games", style = MaterialTheme.typography.titleLarge)
                            gameHistory.take(5).forEach { entry ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(entry.gameName, fontWeight = FontWeight.Bold)
                                        Text("Score: ${entry.score} • Lv.${entry.level}")
                                        Text(entry.date, style = MaterialTheme.typography.labelSmall)
                                    }
                                }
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedButton(
                            onClick = { exitGame() },
                            modifier = Modifier.testTag("games_back_btn")
                        ) {
                            Text("← Back")
                        }
                        OutlinedButton(
                            onClick = {
                                score = 0
                                level = 1
                                timeLeft = 60
                                restartSeed++
                            },
                            modifier = Modifier.testTag("games_restart_btn")
                        ) {
                            Text("↻ Restart")
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.primaryContainer) {
                            Text("Score: $score", modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), style = MaterialTheme.typography.labelLarge)
                        }
                        Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.secondaryContainer) {
                            Text("⏱ ${timeLeft}s", modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), style = MaterialTheme.typography.labelLarge)
                        }
                        Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.tertiaryContainer) {
                            Text("Lv.$level/10", modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }

            item {
                Card(shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        val advanceLevel = {
                            if (level < 10) {
                                level++
                                timeLeft = 60
                            } else {
                                exitGame()
                            }
                        }
                        when (current.id) {
                            "memory" -> MemoryGameBoard(
                                level = level + (restartSeed * 0),
                                onScoreDelta = { score = (score + it).coerceAtLeast(0) },
                                onNextLevel = advanceLevel,
                                onPlaySuccess = onPlaySuccess
                            )
                            "math" -> MathGameBoard(
                                level = level,
                                score = score,
                                onScoreDelta = { score = (score + it).coerceAtLeast(0) },
                                onNextLevel = advanceLevel,
                                onPlaySuccess = onPlaySuccess,
                                onPlayError = onPlayError
                            )
                            "word" -> WordBuilderBoard(
                                level = level,
                                score = score,
                                onScoreDelta = { score = (score + it).coerceAtLeast(0) },
                                onNextLevel = advanceLevel,
                                onPlaySuccess = onPlaySuccess,
                                onPlayError = onPlayError
                            )
                            "color" -> ColorShapeMatchBoard(
                                level = level,
                                score = score,
                                onScoreDelta = { score = (score + it).coerceAtLeast(0) },
                                onNextLevel = advanceLevel,
                                onPlaySuccess = onPlaySuccess
                            )
                            "quiz" -> TriviaGameBoard(
                                level = level,
                                score = score,
                                onScoreDelta = { score = (score + it).coerceAtLeast(0) },
                                onNextLevel = advanceLevel,
                                onPlaySuccess = onPlaySuccess,
                                onPlayError = onPlayError
                            )
                            "snake" -> SnakeGameBoard(
                                level = level,
                                onScoreDelta = { score = (score + it).coerceAtLeast(0) },
                                onPlaySuccess = onPlaySuccess,
                                onPlayError = onPlayError,
                                onExitToMenu = { exitGame() }
                            )
                            "mixer" -> ColorMixerBoard(
                                onScoreDelta = { score += it },
                                onSpeak = onSpeak
                            )
                            "pic_puzzle" -> PicturePuzzleBoard(
                                level = level,
                                onScoreDelta = { score = (score + it).coerceAtLeast(0) },
                                onNextLevel = advanceLevel,
                                onPlaySuccess = onPlaySuccess,
                                onSpeak = onSpeak
                            )
                            "drag_drop" -> DragDropSortBoard(
                                level = level,
                                onScoreDelta = { score = (score + it).coerceAtLeast(0) },
                                onNextLevel = advanceLevel,
                                onPlaySuccess = onPlaySuccess,
                                onPlayError = onPlayError,
                                onSpeak = onSpeak
                            )
                            "treasure_hunt" -> TreasureHuntBoard(
                                level = level,
                                onScoreDelta = { score = (score + it).coerceAtLeast(0) },
                                onNextLevel = advanceLevel,
                                onPlaySuccess = onPlaySuccess,
                                onPlayError = onPlayError,
                                onSpeak = onSpeak
                            )
                            else -> KindergartenChoiceGameBoard(
                                gameId = current.id,
                                level = level,
                                onScoreDelta = { score = (score + it).coerceAtLeast(0) },
                                onNextLevel = advanceLevel,
                                onPlaySuccess = onPlaySuccess,
                                onPlayError = onPlayError,
                                onSpeak = onSpeak
                            )
                        }
                    }
                }
            }
        }
    }
}
