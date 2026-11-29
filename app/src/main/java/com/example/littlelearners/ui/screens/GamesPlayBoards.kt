package com.example.littlelearners.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.input.pointer.pointerInput
import kotlin.math.abs
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.GamesData
import com.example.littlelearners.ui.components.ShapeCanvas
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.SuccessGreen
import kotlinx.coroutines.delay
import kotlin.random.Random

data class MemoryCard(
    val id: Int,
    val emoji: String,
    val flipped: Boolean = false,
    val matched: Boolean = false
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MemoryGameBoard(
    level: Int,
    onScoreDelta: (Int) -> Unit,
    onNextLevel: () -> Unit,
    onPlaySuccess: () -> Unit
) {
    var cards by remember(level) {
        val emojis = when {
            level <= 3 -> listOf("🐶", "🐱", "🐭", "🐹", "🐰", "🦊", "🐻", "🐼")
            level <= 6 -> listOf("🍎", "🍌", "🍇", "🍓", "🍊", "🍉", "🍒", "🥝", "🍑", "🍍")
            else -> listOf("🚗", "🚂", "🚲", "🚀", "🚁", "🚢", "⛵", "🚜", "🏎️", "🛸")
        }
        val pairs = (level + 2).coerceAtMost(emojis.size)
        val picked = emojis.take(pairs)
        mutableStateOf((picked + picked).shuffled().mapIndexed { idx, e -> MemoryCard(idx, e) })
    }
    var flippedIds by remember(level) { mutableStateOf<List<Int>>(emptyList()) }
    var locked by remember(level) { mutableStateOf(false) }

    LaunchedEffect(flippedIds) {
        if (flippedIds.size == 2) {
            locked = true
            val first = cards[flippedIds[0]]
            val second = cards[flippedIds[1]]
            if (first.emoji == second.emoji) {
                cards = cards.mapIndexed { i, c ->
                    if (i == flippedIds[0] || i == flippedIds[1]) c.copy(matched = true) else c
                }
                onPlaySuccess()
                onScoreDelta(50 * level)
                flippedIds = emptyList()
                locked = false
                if (cards.all { it.matched }) {
                    delay(700)
                    onNextLevel()
                }
            } else {
                delay(850)
                cards = cards.mapIndexed { i, c ->
                    if (i == flippedIds[0] || i == flippedIds[1]) c.copy(flipped = false) else c
                }
                flippedIds = emptyList()
                locked = false
            }
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Level $level - Find all matching pairs!", style = MaterialTheme.typography.titleMedium)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            cards.forEachIndexed { idx, card ->
                val revealed = card.flipped || card.matched
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = when {
                        card.matched -> SuccessGreen.copy(alpha = 0.25f)
                        revealed -> MaterialTheme.colorScheme.primaryContainer
                        else -> BrandIndigo
                    },
                    modifier = Modifier
                        .size(70.dp)
                        .clickable(enabled = !locked && !revealed) {
                            cards = cards.mapIndexed { i, c -> if (i == idx) c.copy(flipped = true) else c }
                            flippedIds = flippedIds + idx
                        }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = if (revealed) card.emoji else "?",
                            fontSize = 28.sp,
                            color = if (revealed) MaterialTheme.colorScheme.onSurface else Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MathGameBoard(
    level: Int,
    score: Int,
    onScoreDelta: (Int) -> Unit,
    onNextLevel: () -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit
) {
    var seed by remember(level) { mutableIntStateOf(0) }
    val problem = remember(level, seed) {
        val a = Random.nextInt(1, if (level <= 2) 6 else 12)
        val b = Random.nextInt(1, if (level <= 2) 6 else 10)
        val op = when {
            level <= 2 -> "+"
            level > 8 -> listOf("+", "-", "*").random()
            else -> listOf("+", "-").random()
        }
        val ans = when (op) {
            "+" -> a + b
            "-" -> a - b
            else -> a * b
        }
        val opts = mutableSetOf(ans)
        while (opts.size < 4) {
            opts.add(ans + Random.nextInt(-4, 5))
        }
        Triple("$a $op $b", ans, opts.shuffled())
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Level $level - Solve the problem!", style = MaterialTheme.typography.titleMedium)
        Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
            Text(
                "${problem.first} = ?",
                style = MaterialTheme.typography.displayMedium,
                modifier = Modifier.padding(horizontal = 28.dp, vertical = 18.dp)
            )
        }
        problem.third.forEach { opt ->
            Button(
                onClick = {
                    if (opt == problem.second) {
                        onPlaySuccess()
                        val pts = 20 * level
                        onScoreDelta(pts)
                        if (score + pts >= 100 * level) onNextLevel() else seed++
                    } else {
                        onPlayError()
                        onScoreDelta(-5)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(opt.toString(), fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun WordBuilderBoard(
    level: Int,
    score: Int,
    onScoreDelta: (Int) -> Unit,
    onNextLevel: () -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit
) {
    var seed by remember(level) { mutableIntStateOf(0) }
    val word = remember(level, seed) {
        val list = GamesData.wordsByLevel[level.coerceIn(1, 10)] ?: listOf("cat")
        list.random()
    }
    val scrambled = remember(word) { word.toList().shuffled().joinToString("") }
    var guess by remember(word) { mutableStateOf("") }
    var hintCount by remember(word) { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Level $level - Unscramble the word!", style = MaterialTheme.typography.titleMedium)
        Text(
            scrambled.uppercase(),
            style = MaterialTheme.typography.displayMedium,
            letterSpacing = 6.sp,
            color = BrandIndigo
        )
        OutlinedTextField(
            value = guess,
            onValueChange = { guess = it },
            label = { Text("Type the word") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("word_builder_input")
        )
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(
                onClick = {
                    if (hintCount < 2) {
                        hintCount++
                        onScoreDelta(-10)
                    }
                }
            ) { Text("Hint (-10 pts)") }
            Button(
                onClick = {
                    if (guess.trim().equals(word, ignoreCase = true)) {
                        onPlaySuccess()
                        val pts = 30 * level
                        onScoreDelta(pts)
                        if (score + pts >= 150 * level) onNextLevel() else seed++
                    } else {
                        onPlayError()
                    }
                }
            ) { Text("Submit") }
        }
        if (hintCount > 0) {
            val hintText = if (hintCount == 1) "It has ${word.length} letters" else "It starts with '${word.first().uppercaseChar()}'"
            Text("💡 Hint: $hintText", color = MaterialTheme.colorScheme.primary)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ColorShapeMatchBoard(
    level: Int,
    score: Int,
    onScoreDelta: (Int) -> Unit,
    onNextLevel: () -> Unit,
    onPlaySuccess: () -> Unit
) {
    val palette = listOf(
        "red" to Color(0xFFE53935),
        "blue" to Color(0xFF1E88E5),
        "green" to Color(0xFF43A047),
        "yellow" to Color(0xFFFDD835),
        "purple" to Color(0xFF8E24AA),
        "orange" to Color(0xFFFB8C00)
    )
    val shapes = listOf("circle", "square", "triangle", "star", "heart", "diamond", "pentagon", "hexagon")
    var seed by remember(level) { mutableIntStateOf(0) }
    val round = remember(level, seed) {
        val targetColor = palette.random()
        val targetShape = shapes.random()
        val count = (4 + level / 2).coerceAtMost(9)
        val options = MutableList(count) { palette.random() to shapes.random() }
        if (options.none { it.first.first == targetColor.first && it.second == targetShape }) {
            options[0] = targetColor to targetShape
        }
        Triple(targetColor, targetShape, options.shuffled())
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Find the ${round.first.first} ${round.second}!", style = MaterialTheme.typography.titleLarge)
        ShapeCanvas(round.second, round.first.second, Modifier.size(72.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            round.third.forEach { (colPair, shp) ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    tonalElevation = 3.dp,
                    modifier = Modifier
                        .size(84.dp)
                        .clickable {
                            if (colPair.first == round.first.first && shp == round.second) {
                                onPlaySuccess()
                                val pts = 25 * level
                                onScoreDelta(pts)
                                if (score + pts >= 120 * level) onNextLevel() else seed++
                            }
                        }
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(10.dp)) {
                        ShapeCanvas(shp, colPair.second, Modifier.fillMaxSize())
                    }
                }
            }
        }
    }
}

@Composable
fun TriviaGameBoard(
    level: Int,
    score: Int,
    onScoreDelta: (Int) -> Unit,
    onNextLevel: () -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit
) {
    var seed by remember(level) { mutableIntStateOf(0) }
    val question = remember(level, seed) {
        val qList = GamesData.triviaByLevel[level.coerceIn(1, 10)] ?: GamesData.triviaByLevel[1]!!
        qList[seed % qList.size]
    }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Level $level - Trivia Challenge", style = MaterialTheme.typography.titleMedium)
        Text(question.question, style = MaterialTheme.typography.titleLarge)
        question.options.forEach { opt ->
            Button(
                onClick = {
                    if (opt == question.answer) {
                        onPlaySuccess()
                        val pts = 40 * level
                        onScoreDelta(pts)
                        if (score + pts >= 200 * level) onNextLevel() else seed++
                    } else {
                        onPlayError()
                        onScoreDelta(-10)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(opt)
            }
        }
    }
}

@Composable
fun SnakeGameBoard(
    level: Int,
    onScoreDelta: (Int) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onExitToMenu: () -> Unit
) {
    val gridSize = (10 + level).coerceAtMost(16)
    var snake by remember(level) { mutableStateOf(listOf(Pair(gridSize / 2, gridSize / 2), Pair(gridSize / 2, gridSize / 2 + 1))) }
    var direction by remember(level) { mutableStateOf("UP") }
    var food by remember(level) { mutableStateOf(Pair(2, 2)) }
    var gameOver by remember(level) { mutableStateOf(false) }

    LaunchedEffect(level, gameOver) {
        while (!gameOver) {
            delay((260L - level * 16L).coerceAtLeast(100L))
            val head = snake.first()
            val next = when (direction) {
                "UP" -> Pair(head.first, head.second - 1)
                "DOWN" -> Pair(head.first, head.second + 1)
                "LEFT" -> Pair(head.first - 1, head.second)
                else -> Pair(head.first + 1, head.second)
            }
            if (next.first !in 0 until gridSize || next.second !in 0 until gridSize || snake.drop(1).contains(next)) {
                gameOver = true
                onPlayError()
            } else {
                val ate = next == food
                val grown = if (ate) listOf(next) + snake else listOf(next) + snake.dropLast(1)
                snake = grown
                if (ate) {
                    onPlaySuccess()
                    onScoreDelta(10 * level)
                    var newFood = Pair(Random.nextInt(gridSize), Random.nextInt(gridSize))
                    while (grown.contains(newFood)) {
                        newFood = Pair(Random.nextInt(gridSize), Random.nextInt(gridSize))
                    }
                    food = newFood
                }
            }
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            "🍎 Level $level • Apples Eaten: ${snake.size - 2}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Box(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFF19251E))
                .pointerInput(level, gameOver) {
                    detectDragGestures(
                        onDrag = { change, dragAmount ->
                            change.consume()
                            if (!gameOver) {
                                val dx = dragAmount.x
                                val dy = dragAmount.y
                                if (abs(dx) > abs(dy)) {
                                    if (dx > 2f && direction != "LEFT") direction = "RIGHT"
                                    else if (dx < -2f && direction != "RIGHT") direction = "LEFT"
                                } else {
                                    if (dy > 2f && direction != "UP") direction = "DOWN"
                                    else if (dy < -2f && direction != "DOWN") direction = "UP"
                                }
                            }
                        }
                    )
                }
                .pointerInput(level, gameOver) {
                    detectTapGestures { tapOffset ->
                        if (!gameOver) {
                            val boardWidth = size.width
                            val boardHeight = size.height
                            val cellW = boardWidth / gridSize
                            val cellH = boardHeight / gridSize
                            val head = snake.first()
                            val headCenterX = (head.first + 0.5f) * cellW
                            val headCenterY = (head.second + 0.5f) * cellH
                            val diffX = tapOffset.x - headCenterX
                            val diffY = tapOffset.y - headCenterY

                            if (abs(diffX) > abs(diffY)) {
                                if (diffX > 0 && direction != "LEFT") direction = "RIGHT"
                                else if (diffX < 0 && direction != "RIGHT") direction = "LEFT"
                            } else {
                                if (diffY > 0 && direction != "UP") direction = "DOWN"
                                else if (diffY < 0 && direction != "DOWN") direction = "UP"
                            }
                        }
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize().padding(6.dp)) {
                val cellW = size.width / gridSize
                val cellH = size.height / gridSize

                for (r in 0 until gridSize) {
                    for (c in 0 until gridSize) {
                        val gridColor = if ((r + c) % 2 == 0) Color(0xFF1F3027) else Color(0xFF19271F)
                        drawRect(
                            color = gridColor,
                            topLeft = Offset(c * cellW, r * cellH),
                            size = Size(cellW, cellH)
                        )
                    }
                }

                val foodLeft = food.first * cellW
                val foodTop = food.second * cellH
                drawCircle(
                    color = Color(0xFFFF2A55),
                    center = Offset(foodLeft + cellW / 2f, foodTop + cellH / 2f),
                    radius = (cellW / 2f) - 3f
                )
                drawCircle(
                    color = Color(0xFF76FF03),
                    center = Offset(foodLeft + cellW * 0.65f, foodTop + cellH * 0.25f),
                    radius = cellW * 0.15f
                )

                snake.forEachIndexed { idx, seg ->
                    val segLeft = seg.first * cellW + 1.5f
                    val segTop = seg.second * cellH + 1.5f
                    val segWidth = cellW - 3f
                    val segHeight = cellH - 3f

                    if (idx == 0) {
                        drawRoundRect(
                            color = Color(0xFF00E676),
                            topLeft = Offset(segLeft, segTop),
                            size = Size(segWidth, segHeight),
                            cornerRadius = androidx.compose.ui.geometry.CornerRadius(12f, 12f)
                        )
                        val eyeRadius = cellW * 0.12f
                        val pupilRadius = cellW * 0.06f
                        val (eye1Offset, eye2Offset) = when (direction) {
                            "UP" -> Offset(segLeft + segWidth * 0.3f, segTop + segHeight * 0.3f) to Offset(segLeft + segWidth * 0.7f, segTop + segHeight * 0.3f)
                            "DOWN" -> Offset(segLeft + segWidth * 0.3f, segTop + segHeight * 0.7f) to Offset(segLeft + segWidth * 0.7f, segTop + segHeight * 0.7f)
                            "LEFT" -> Offset(segLeft + segWidth * 0.3f, segTop + segHeight * 0.3f) to Offset(segLeft + segWidth * 0.3f, segTop + segHeight * 0.7f)
                            else -> Offset(segLeft + segWidth * 0.7f, segTop + segHeight * 0.3f) to Offset(segLeft + segWidth * 0.7f, segTop + segHeight * 0.7f)
                        }
                        drawCircle(color = Color.White, center = eye1Offset, radius = eyeRadius)
                        drawCircle(color = Color.White, center = eye2Offset, radius = eyeRadius)
                        drawCircle(color = Color.Black, center = eye1Offset, radius = pupilRadius)
                        drawCircle(color = Color.Black, center = eye2Offset, radius = pupilRadius)
                    } else {
                        drawRoundRect(
                            color = Color(0xFF4CAF50),
                            topLeft = Offset(segLeft, segTop),
                            size = Size(segWidth, segHeight),
                            cornerRadius = androidx.compose.ui.geometry.CornerRadius(8f, 8f)
                        )
                    }
                }
            }

            if (gameOver) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 8.dp
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("🐍 Game Over!", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("You ate ${snake.size - 2} apples!", style = MaterialTheme.typography.bodyMedium)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = {
                                snake = listOf(Pair(gridSize / 2, gridSize / 2), Pair(gridSize / 2, gridSize / 2 + 1))
                                direction = "UP"
                                gameOver = false
                            }) { Text("Play Again") }
                            OutlinedButton(onClick = onExitToMenu) { Text("Menu") }
                        }
                    }
                }
            }
        }
        Text(
            "👆 Touch & swipe anywhere on board to steer!",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun ColorMixerBoard(
    onScoreDelta: (Int) -> Unit,
    onSpeak: (String) -> Unit
) {
    var firstColor by remember { mutableStateOf<String?>(null) }
    var secondColor by remember { mutableStateOf<String?>(null) }

    val mixedResult = remember(firstColor, secondColor) {
        val pair = setOf(firstColor, secondColor)
        when {
            pair == setOf("Red", "Blue") -> Triple("Purple", Color(0xFF9C27B0), "🟣")
            pair == setOf("Red", "Yellow") -> Triple("Orange", Color(0xFFFF9800), "🟠")
            pair == setOf("Blue", "Yellow") -> Triple("Green", Color(0xFF4CAF50), "🟢")
            firstColor != null && firstColor == secondColor -> Triple(firstColor!!, when (firstColor) {
                "Red" -> Color(0xFFE53935)
                "Blue" -> Color(0xFF1E88E5)
                else -> Color(0xFFFDD835)
            }, "🎨")
            else -> null
        }
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Tap two primary colors to mix them!", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            listOf("Red" to Color(0xFFE53935), "Blue" to Color(0xFF1E88E5), "Yellow" to Color(0xFFFDD835)).forEach { (name, col) ->
                Button(
                    onClick = {
                        if (firstColor == null || secondColor != null) {
                            firstColor = name
                            secondColor = null
                        } else {
                            secondColor = name
                            onScoreDelta(10)
                            onSpeak("Mixed $firstColor and $name!")
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = col, contentColor = if (name == "Yellow") Color.Black else Color.White)
                ) {
                    Text(name, fontWeight = FontWeight.Bold)
                }
            }
        }
        Card(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("${firstColor ?: "?"} + ${secondColor ?: "?"}", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .size(84.dp)
                        .clip(CircleShape)
                        .background(mixedResult?.second ?: MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Text(mixedResult?.third ?: "🧪", fontSize = 32.sp)
                }
                Spacer(Modifier.height(8.dp))
                Text(mixedResult?.first ?: "Pick two colors", style = MaterialTheme.typography.titleLarge)
            }
        }
    }
}
