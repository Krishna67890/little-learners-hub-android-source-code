package com.example.littlelearners.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import kotlinx.coroutines.delay
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.AlphabetAndNumbersData
import com.example.littlelearners.data.AnimalSafariAndWorldsData
import com.example.littlelearners.data.ShapesAndRhymesData
import com.example.littlelearners.ui.components.ShapeCanvas
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.ErrorRed
import com.example.littlelearners.ui.theme.SuccessGreen
import kotlin.math.roundToInt
import kotlin.random.Random

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KindergartenChoiceGameBoard(
    gameId: String,
    level: Int,
    onScoreDelta: (Int) -> Unit,
    onNextLevel: () -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onSpeak: (String) -> Unit
) {
    var seed by remember(gameId, level) { mutableIntStateOf(0) }
    var solvedCount by remember(gameId, level) { mutableIntStateOf(0) }
    var feedback by remember(gameId, seed) { mutableStateOf<String?>(null) }

    fun handlePick(correct: Boolean, rightMsg: String, wrongMsg: String? = null) {
        if (correct) {
            onPlaySuccess()
            onSpeak(rightMsg)
            onScoreDelta(25 * level)
            solvedCount++
            feedback = "✅ $rightMsg"
            if (solvedCount >= 3) {
                solvedCount = 0
                onNextLevel()
            } else {
                seed++
            }
        } else {
            onPlayError()
            onScoreDelta(-5)
            val msg = wrongMsg ?: "Try another option!"
            onSpeak(msg)
            feedback = msg
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        when (gameId) {
            "alpha_match" -> {
                val target = remember(seed) { AlphabetAndNumbersData.englishAlphabet.random() }
                val opts = remember(seed) {
                    (listOf(target) + AlphabetAndNumbersData.englishAlphabet.filter { it.letter != target.letter }.shuffled().take(3)).shuffled()
                }
                LaunchedEffect(seed) {
                    onSpeak("Match letter ${target.letter} to its picture!")
                }
                Text("Match the letter '${target.letter}' to its picture!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(target.letter, fontSize = 62.sp, fontWeight = FontWeight.Bold, color = BrandIndigo)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    opts.forEach { opt ->
                        Button(
                            onClick = {
                                handlePick(
                                    correct = opt.letter == target.letter,
                                    rightMsg = "Great! ${target.letter} is for ${target.word}!",
                                    wrongMsg = "That's ${opt.word}! Try again for letter ${target.letter}!"
                                )
                            }
                        ) {
                            Text("${opt.emoji} ${opt.word}")
                        }
                    }
                }
            }
            "num_match" -> {
                val target = remember(seed, level) { Random.nextInt(1, (level * 3 + 4).coerceAtMost(12)) }
                val opts = remember(seed, level) {
                    setOf(target, target + 1, (target - 1).coerceAtLeast(1), target + 2).toList().shuffled()
                }
                LaunchedEffect(seed) {
                    onSpeak("Count the stars and tap number $target!")
                }
                Text("Count the stars and tap the matching number!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("⭐".repeat(target), fontSize = 26.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    opts.forEach { n ->
                        Button(
                            onClick = {
                                handlePick(
                                    correct = n == target,
                                    rightMsg = "Yes! $target stars!",
                                    wrongMsg = "That's $n! Try again to count $target stars!"
                                )
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("$n", fontSize = 20.sp)
                        }
                    }
                }
            }
            "odd_one" -> {
                val sets = listOf(
                    Triple(listOf("🍎 Apple", "🍌 Banana", "🍇 Grapes", "🚗 Car"), "🚗 Car", "Car is a vehicle, not a fruit!"),
                    Triple(listOf("🦁 Lion", "🐘 Elephant", "🐶 Dog", "✏️ Pencil"), "✏️ Pencil", "Pencil is for writing, not an animal!"),
                    Triple(listOf("🔴 Circle", "🟩 Square", "🔺 Triangle", "🍕 Pizza"), "🍕 Pizza", "Pizza is food, not a geometry shape!"),
                    Triple(listOf("🚌 Bus", "🚂 Train", "✈️ Airplane", "🍓 Strawberry"), "🍓 Strawberry", "Strawberry is a fruit!"),
                    Triple(listOf("👕 Shirt", "👖 Pants", "🥿 Shoes", "🏀 Basketball"), "🏀 Basketball", "Basketball is a toy, not clothing!"),
                    Triple(listOf("🥦 Broccoli", "🥕 Carrot", "🌽 Corn", "🍦 Ice Cream"), "🍦 Ice Cream", "Ice Cream is a dessert, not a vegetable!"),
                    Triple(listOf("🎸 Guitar", "🥁 Drum", "🎺 Trumpet", "🐱 Cat"), "🐱 Cat", "Cat is a pet animal, not a music instrument!"),
                    Triple(listOf("🚀 Rocket", "🛸 UFO", "🛰️ Satellite", "🍉 Watermelon"), "🍉 Watermelon", "Watermelon is a fruit, not a space object!")
                )
                val round = sets[(level * 7 + seed) % sets.size]
                val shuffled = remember(seed, level) { round.first.shuffled(Random(level * 19 + seed)) }
                LaunchedEffect(seed, level) {
                    onSpeak("Which one does NOT belong with the others?")
                }
                Text("Which one does NOT belong with the others?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                shuffled.forEach { opt ->
                    Button(
                        onClick = {
                            handlePick(
                                correct = opt == round.second,
                                rightMsg = "Correct! ${round.third}",
                                wrongMsg = "Try again! Find the item that does not belong!"
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(opt, fontSize = 18.sp) }
                }
            }
            "shape_sort" -> {
                val target = remember(seed) {
                    ShapesAndRhymesData.shapes.filter { it.sides in listOf("Infinite", "3", "4", "5", "6") }.random()
                }
                val opts = remember(seed) {
                    (listOf(target) + ShapesAndRhymesData.shapes.filter { it.name != target.name }.shuffled().take(2)).shuffled()
                }
                val prompt = if (target.sides == "Infinite") {
                    "Sort Shape: Pick the round shape with no corners!"
                } else {
                    "Sort Shape: Pick the shape with ${target.sides} sides!"
                }
                LaunchedEffect(seed) {
                    onSpeak(prompt)
                }
                Text(prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    opts.forEach { sh ->
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.size(96.dp).clickable {
                                handlePick(
                                    correct = sh.name == target.name,
                                    rightMsg = "${sh.name} has ${sh.sides} sides!",
                                    wrongMsg = "That's ${sh.name}! Try again for ${target.name}!"
                                )
                            }
                        ) {
                            Column(
                                modifier = Modifier.padding(8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                ShapeCanvas(sh.key, sh.color, Modifier.size(48.dp))
                                Text(sh.name, style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }
            "animal_sound" -> {
                val target = remember(seed) { AnimalSafariAndWorldsData.animals.random() }
                val opts = remember(seed) {
                    (listOf(target) + AnimalSafariAndWorldsData.animals.filter { it.id != target.id }.shuffled().take(2)).shuffled()
                }
                LaunchedEffect(seed) {
                    onSpeak("Which animal says ${target.sound}?")
                }
                Text("Who says \"${target.sound}\"?", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                OutlinedButton(onClick = { onSpeak("Which animal says ${target.sound}?") }) { Text("🔊 Hear Clue") }
                opts.forEach { animal ->
                    Button(
                        onClick = {
                            handlePick(
                                correct = animal.id == target.id,
                                rightMsg = "Great job! ${animal.name} says ${animal.sound}!",
                                wrongMsg = "That's ${animal.name}! Try again to find who says ${target.sound}!"
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("${animal.emoji} ${animal.name}", fontSize = 18.sp) }
                }
            }
            "fruit_id" -> {
                val fruits = listOf(
                    Triple("🍎", "Apple", "Red crunchy fruit"),
                    Triple("🍌", "Banana", "Yellow curved fruit"),
                    Triple("🍉", "Watermelon", "Juicy green & red fruit"),
                    Triple("🥭", "Mango", "Sweet golden fruit"),
                    Triple("🍓", "Strawberry", "Sweet red berry"),
                    Triple("🍇", "Grapes", "Small purple bunch"),
                    Triple("🍊", "Orange", "Juicy citrus fruit"),
                    Triple("🍍", "Pineapple", "Tropical spiky fruit")
                )
                val target = fruits[(level * 5 + seed) % fruits.size]
                val opts = remember(seed, level) {
                    (listOf(target) + fruits.filter { it.second != target.second }.shuffled(Random(seed + level * 11)).take(2)).shuffled()
                }
                LaunchedEffect(seed, level) {
                    onSpeak("Identify this fruit: ${target.second}. ${target.third}")
                }
                Text(target.first, fontSize = 68.sp)
                Text("Identify this fruit (${target.third}):", style = MaterialTheme.typography.titleMedium)
                opts.forEach { opt ->
                    Button(
                        onClick = {
                            handlePick(
                                correct = opt.second == target.second,
                                rightMsg = "Yum! That's a ${target.second}!",
                                wrongMsg = "That's ${opt.second}! Try again to find ${target.second}!"
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(opt.second, fontSize = 18.sp) }
                }
            }
            "counting" -> {
                val count = remember(seed, level) { Random.nextInt(2, (level * 2 + 5).coerceAtMost(15)) }
                val emoji = remember(seed) { listOf("🍎", "🦋", "🎈", "🌟", "🐢").random() }
                val opts = remember(seed, level) {
                    setOf(count, count + 1, (count - 1).coerceAtLeast(1), count + 2).toList().shuffled()
                }
                LaunchedEffect(seed) {
                    onSpeak("How many items do you see? Count them!")
                }
                Text("Counting Challenge: How many items?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(emoji.repeat(count), fontSize = 26.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    opts.forEach { n ->
                        Button(
                            onClick = {
                                handlePick(
                                    correct = n == count,
                                    rightMsg = "You counted $count!",
                                    wrongMsg = "That's $n! Try again to count the items!"
                                )
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("$n", fontSize = 18.sp)
                        }
                    }
                }
            }
            "pattern" -> {
                val patterns = listOf(
                    Triple("🔴 🔵 🔴 🔵 🔴 ?", listOf("🔴", "🔵", "🟢"), "🔵"),
                    Triple("⭐ 🌙 ⭐ 🌙 ⭐ ?", listOf("🌙", "☀️", "⭐"), "🌙"),
                    Triple("🍎 🍌 🍎 🍌 🍎 ?", listOf("🍇", "🍌", "🍎"), "🍌"),
                    Triple("🔺 🟥 🔺 🟥 🔺 ?", listOf("⭕", "🔺", "🟥"), "🟥"),
                    Triple("🐱 🐶 🐱 🐶 🐱 ?", listOf("🐭", "🐶", "🐱"), "🐶"),
                    Triple("1️⃣ 2️⃣ 1️⃣ 2️⃣ 1️⃣ ?", listOf("3️⃣", "2️⃣", "1️⃣"), "2️⃣")
                )
                val p = patterns[(level * 3 + seed) % patterns.size]
                LaunchedEffect(seed, level) {
                    onSpeak("What comes next in the pattern?")
                }
                Text("Pattern Recognition: What comes next?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(p.first, fontSize = 28.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    p.second.forEach { opt ->
                        Button(
                            onClick = {
                                handlePick(
                                    correct = opt == p.third,
                                    rightMsg = "Pattern completed!",
                                    wrongMsg = "Try again to complete the pattern!"
                                )
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(opt, fontSize = 24.sp)
                        }
                    }
                }
            }
            "bubble_pop" -> {
                FallingBubblesBoard(
                    level = level,
                    onScoreDelta = onScoreDelta,
                    onNextLevel = onNextLevel,
                    onPlaySuccess = onPlaySuccess,
                    onPlayError = onPlayError,
                    onSpeak = onSpeak
                )
            }
            "big_small" -> {
                val pairs = listOf(
                    Triple("Who is BIGGER?", "🐘 Elephant" to 48, "🐭 Mouse" to 26) to "🐘 Elephant",
                    Triple("Who is SMALLER?", "🐝 Bee" to 26, "🐻 Bear" to 46) to "🐝 Bee",
                    Triple("Which is BIGGER?", "🍉 Watermelon" to 46, "🍒 Cherry" to 26) to "🍉 Watermelon",
                    Triple("Which is SMALLER?", "🐜 Ant" to 24, "🦒 Giraffe" to 48) to "🐜 Ant",
                    Triple("Which is BIGGER?", "🚌 Bus" to 46, "🚲 Bicycle" to 26) to "🚌 Bus",
                    Triple("Which is SMALLER?", "🐥 Chick" to 24, "🦛 Hippo" to 48) to "🐥 Chick",
                    Triple("Which is BIGGER?", "🪐 Planet Jupiter" to 48, "🌙 Moon" to 26) to "🪐 Planet Jupiter",
                    Triple("Which is SMALLER?", "💧 Waterdrop" to 24, "🌊 Ocean Wave" to 48) to "💧 Waterdrop"
                )
                val round = pairs[(level * 5 + seed) % pairs.size]
                LaunchedEffect(seed, level) {
                    onSpeak(round.first.first)
                }
                Text(round.first.first, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    listOf(round.first.second, round.first.third).shuffled(Random(seed + level * 13)).forEach { (label, iconSize) ->
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    handlePick(
                                        correct = label == round.second,
                                        rightMsg = "Right! $label!",
                                        wrongMsg = "Try again! ${round.first.first}"
                                    )
                                }
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(label.substringBefore(" "), fontSize = iconSize.sp)
                                Spacer(Modifier.height(6.dp))
                                Text(label.substringAfter(" "), fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
            "shadow_match" -> {
                val items = listOf(
                    Triple("🦁", "Lion", "King of the jungle with a loud roar"),
                    Triple("🧸", "Teddy Bear", "Soft cuddly toy with round ears"),
                    Triple("🚀", "Rocket", "Flies high up into space"),
                    Triple("🐶", "Dog", "Friendly pet animal that says woof woof"),
                    Triple("🚗", "Toy Car", "Fun toy with four wheels that rolls fast"),
                    Triple("🦋", "Butterfly", "Pretty insect with colorful wings"),
                    Triple("🤖", "Robot", "Cool toy that talks and lights up"),
                    Triple("🚂", "Train", "Toy engine that goes chugga chugga on tracks"),
                    Triple("🐘", "Elephant", "Big animal with a long trunk"),
                    Triple("🐢", "Turtle", "Gentle animal carrying its shell home"),
                    Triple("🦆", "Duck", "Yellow bird that quacks in the pond"),
                    Triple("🪀", "Yo-Yo", "Spinning toy on a string")
                )
                val target = items[(level * 11 + seed) % items.size]
                val opts = remember(seed, level) { (listOf(target) + items.filter { it.second != target.second }.shuffled(Random(seed + level * 7)).take(2)).shuffled() }
                LaunchedEffect(seed, level) {
                    onSpeak("Shadow Clue: ${target.third}")
                }
                Text("Match the riddle & shadow!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Surface(shape = RoundedCornerShape(20.dp), color = Color(0xFF263238), modifier = Modifier.padding(4.dp)) {
                    Text(target.first, fontSize = 54.sp, modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp))
                }
                Text("Clue: ${target.third}", style = MaterialTheme.typography.bodyMedium)
                OutlinedButton(onClick = { onSpeak("Clue: ${target.third}") }) { Text("🔊 Hear Clue") }
                opts.forEach { opt ->
                    Button(
                        onClick = {
                            handlePick(
                                correct = opt.second == target.second,
                                rightMsg = "Great job! Matched ${target.second}!",
                                wrongMsg = "That's ${opt.second}! Try again to match ${target.second}!"
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("${opt.first} ${opt.second}", fontSize = 18.sp) }
                }
            }
            "body_parts" -> {
                val parts = listOf(
                    Triple("👀 Eyes", "We see rainbows and books with our...", "Eyes"),
                    Triple("👂 Ears", "We listen to music and Buddy with our...", "Ears"),
                    Triple("👃 Nose", "We smell yummy flowers with our...", "Nose"),
                    Triple("🖐️ Hands", "We clap, wave, and draw with our...", "Hands"),
                    Triple("🦶 Feet", "We jump, walk, and dance with our...", "Feet")
                )
                val target = parts[(level * 2 + seed) % parts.size]
                val opts = remember(seed, level) { (listOf(target) + parts.filter { it.third != target.third }.shuffled(Random(seed + level * 3)).take(2)).shuffled() }
                LaunchedEffect(seed, level) {
                    onSpeak(target.second)
                }
                Text(target.second, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                opts.forEach { opt ->
                    Button(
                        onClick = {
                            handlePick(
                                correct = opt.third == target.third,
                                rightMsg = "Yes! Our ${target.third}!",
                                wrongMsg = "That's ${opt.third}! Try again!"
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(opt.first, fontSize = 18.sp) }
                }
            }
            "good_habits" -> {
                val habits = listOf(
                    Triple("Before eating food, what should we do?", listOf("🧼 Wash hands with soap", "😴 Go straight to sleep"), "🧼 Wash hands with soap"),
                    Triple("Every morning and night, we keep teeth clean by...", listOf("🪥 Brushing teeth", "🍬 Eating only candy"), "🪥 Brushing teeth"),
                    Triple("When someone helps or shares a toy, we say...", listOf("🙏 Thank you & Please!", "😠 Walk away quietly"), "🙏 Thank you & Please!"),
                    Triple("Where should empty wrappers go?", listOf("🗑️ Into the dustbin", "🌳 On the garden floor"), "🗑️ Into the dustbin"),
                    Triple("How do we show love to our friends?", listOf("🤝 Sharing & helping", "🗣️ Yelling loudly"), "🤝 Sharing & helping"),
                    Triple("What should we do before crossing the road?", listOf("👀 Look left & right", "🏃 Run fast without looking"), "👀 Look left & right")
                )
                val q = habits[(level * 4 + seed) % habits.size]
                LaunchedEffect(seed, level) {
                    onSpeak(q.first)
                }
                Text("🌟 Good Habits Choice:", style = MaterialTheme.typography.labelLarge, color = BrandIndigo)
                Text(q.first, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                q.second.forEach { opt ->
                    Button(
                        onClick = {
                            handlePick(
                                correct = opt == q.third,
                                rightMsg = "Super habit! $opt",
                                wrongMsg = "Try again for a healthy habit!"
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(opt, fontSize = 16.sp) }
                }
            }
            "tall_short" -> {
                val rounds = listOf(
                    Triple("Which animal is TALLER?", listOf("🦒 Giraffe", "🐇 Rabbit"), "🦒 Giraffe"),
                    Triple("Which vehicle goes FASTER?", listOf("✈️ Airplane", "🚲 Bicycle"), "✈️ Airplane"),
                    Triple("Which feels COLD?", listOf("🍦 Ice Cream", "☀️ Sun"), "🍦 Ice Cream"),
                    Triple("Which shines at NIGHT?", listOf("🌙 Moon", "🌈 Daytime Rainbow"), "🌙 Moon"),
                    Triple("Which is HEAVIER?", listOf("🪨 Heavy Rock", "🪶 Light Feather"), "🪨 Heavy Rock"),
                    Triple("Which animal is FASTER?", listOf("🐆 Cheetah", "🐢 Turtle"), "🐆 Cheetah")
                )
                val r = rounds[(level * 3 + seed) % rounds.size]
                LaunchedEffect(seed, level) {
                    onSpeak(r.first)
                }
                Text(r.first, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                r.second.forEach { opt ->
                    Button(
                        onClick = {
                            handlePick(
                                correct = opt == r.third,
                                rightMsg = "Correct! $opt!",
                                wrongMsg = "Try again! ${r.first}"
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(opt, fontSize = 18.sp) }
                }
            }
            else -> {
                // "listen_select"
                val pool = AlphabetAndNumbersData.englishAlphabet.take(12)
                val target = remember(seed) { pool.random() }
                val opts = remember(seed) { (listOf(target) + pool.filter { it.letter != target.letter }.shuffled().take(3)).shuffled() }
                LaunchedEffect(seed) {
                    onSpeak("Find ${target.word}")
                }
                Text("Listen and Select!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Button(onClick = { onSpeak("Find ${target.word}") }) { Text("🔊 Repeat Word") }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    opts.forEach { opt ->
                        Button(onClick = { handlePick(opt.letter == target.letter, "You found ${target.word}!") }) {
                            Text("${opt.emoji} ${opt.word}")
                        }
                    }
                }
            }
        }
        feedback?.let { Text(it, fontWeight = FontWeight.SemiBold, color = BrandIndigo) }
    }
}

@Composable
fun PicturePuzzleBoard(
    level: Int,
    onScoreDelta: (Int) -> Unit,
    onNextLevel: () -> Unit,
    onPlaySuccess: () -> Unit,
    onSpeak: (String) -> Unit
) {
    val goal = listOf("🌟", "🍎", "🐶", "🦋", "🚀", "🎈")
    var tiles by remember(level) { mutableStateOf(goal.shuffled()) }
    var selectedIdx by remember(level) { mutableStateOf<Int?>(null) }

    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Picture Puzzle: Tap two tiles to swap and match the order!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text("Goal: ${goal.joinToString(" ")}", fontSize = 22.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tiles.forEachIndexed { idx, emoji ->
                val isSel = selectedIdx == idx
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isSel) BrandIndigo else if (emoji == goal[idx]) SuccessGreen.copy(alpha = 0.25f) else MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.size(50.dp).clickable {
                        val first = selectedIdx
                        if (first == null) {
                            selectedIdx = idx
                        } else {
                            val mutable = tiles.toMutableList()
                            val tmp = mutable[first]
                            mutable[first] = mutable[idx]
                            mutable[idx] = tmp
                            tiles = mutable
                            selectedIdx = null
                            if (tiles == goal) {
                                onPlaySuccess()
                                onSpeak("Picture puzzle solved!")
                                onScoreDelta(100)
                                onNextLevel()
                            }
                        }
                    }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(emoji, fontSize = 24.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun DragDropSortBoard(
    level: Int,
    onScoreDelta: (Int) -> Unit,
    onNextLevel: () -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onSpeak: (String) -> Unit
) {
    val items = listOf(
        Triple("🍎 Apple", "Fruit", "Fruits 🧺"),
        Triple("🦁 Lion", "Animal", "Animals 🐾"),
        Triple("🍌 Banana", "Fruit", "Fruits 🧺"),
        Triple("🐘 Elephant", "Animal", "Animals 🐾"),
        Triple("🍇 Grapes", "Fruit", "Fruits 🧺")
    )
    var idx by remember(level) { mutableIntStateOf(0) }
    var dragX by remember(idx) { mutableFloatStateOf(0f) }
    val current = items[idx % items.size]

    LaunchedEffect(idx) {
        onSpeak("Sort ${current.first.substringAfter(" ")}! Is it a Fruit or an Animal?")
    }

    fun sortTo(bucket: String) {
        if (bucket == current.second) {
            onPlaySuccess()
            onSpeak("Correct! ${current.first.substringAfter(" ")} goes to $bucket!")
            onScoreDelta(30)
            if (idx + 1 >= items.size) onNextLevel() else idx++
        } else {
            onPlayError()
            onSpeak("Try again! ${current.first.substringAfter(" ")} is not a $bucket.")
            onScoreDelta(-5)
        }
        dragX = 0f
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Drag left (Fruits) or right (Animals), or tap a basket!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
            modifier = Modifier
                .offset { IntOffset(dragX.roundToInt(), 0) }
                .pointerInput(idx) {
                    detectDragGestures(
                        onDrag = { change, dragAmount ->
                            change.consume()
                            dragX += dragAmount.x
                        },
                        onDragEnd = {
                            when {
                                dragX < -100f -> sortTo("Fruit")
                                dragX > 100f -> sortTo("Animal")
                                else -> dragX = 0f
                            }
                        }
                    )
                }
        ) {
            Text(current.first, fontSize = 28.sp, modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp))
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { sortTo("Fruit") }, modifier = Modifier.weight(1f)) { Text("← Fruits 🧺") }
            Button(onClick = { sortTo("Animal") }, modifier = Modifier.weight(1f)) { Text("Animals 🐾 →") }
        }
    }
}

@Composable
fun TreasureHuntBoard(
    level: Int,
    onScoreDelta: (Int) -> Unit,
    onNextLevel: () -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onSpeak: (String) -> Unit
) {
    var roundSeed by remember(level) { mutableIntStateOf(0) }
    var step by remember(level, roundSeed) { mutableIntStateOf(0) }

    val currentClues = remember(level, roundSeed) {
        val pool = when {
            level <= 2 -> listOf(
                Triple("Which animal has a long trunk?", listOf("🐘 Elephant", "🐱 Cat", "🐶 Dog"), "🐘 Elephant"),
                Triple("What is 2 + 3?", listOf("4", "5", "6"), "5"),
                Triple("Pick the shining key color (Yellow)!", listOf("🟡 Yellow", "🔵 Blue", "🔴 Red"), "🟡 Yellow"),
                Triple("Which animal hops on two legs?", listOf("🦘 Kangaroo", "🐢 Turtle", "🐻 Bear"), "🦘 Kangaroo"),
                Triple("What shape has no corners?", listOf("⭕ Circle", "🟩 Square", "🔺 Triangle"), "⭕ Circle"),
                Triple("Which key unlocks the treasure box?", listOf("🔑 Golden Key", "✏️ Pencil", "🍌 Banana"), "🔑 Golden Key")
            )
            level <= 5 -> listOf(
                Triple("Which animal is called King of the Jungle?", listOf("🦁 Lion", "🐰 Rabbit", "🦆 Duck"), "🦁 Lion"),
                Triple("What is 9 - 4?", listOf("3", "5", "6"), "5"),
                Triple("Which key is green like a leaf?", listOf("🟢 Green Key", "🔴 Red Key", "🔵 Blue Key"), "🟢 Green Key"),
                Triple("What do caterpillars turn into?", listOf("🦋 Butterfly", "🐝 Bee", "🐟 Fish"), "🦋 Butterfly"),
                Triple("What is 3 + 4?", listOf("6", "7", "8"), "7"),
                Triple("Pick the star key to open the chest!", listOf("⭐ Star Key", "⚽ Ball", "🍎 Apple"), "⭐ Star Key")
            )
            else -> listOf(
                Triple("Which planet is known as the Red Planet?", listOf("Mars", "Earth", "Venus"), "Mars"),
                Triple("What is 6 x 2?", listOf("10", "12", "14"), "12"),
                Triple("Choose the diamond key to open the treasure!", listOf("💎 Diamond Key", "🪙 Silver Coin", "📦 Wooden Box"), "💎 Diamond Key"),
                Triple("Which animal is the tallest in the world?", listOf("Giraffe", "Elephant", "Hippo"), "Giraffe"),
                Triple("What is 15 - 7?", listOf("7", "8", "9"), "8"),
                Triple("Pick the magical glowing key!", listOf("✨ Magic Key", "🗿 Stone", "🍂 Leaf"), "✨ Magic Key")
            )
        }
        pool.shuffled(Random(level * 31 + roundSeed)).take(3).mapIndexed { idx, item ->
            Triple("Step ${idx + 1}: ${item.first}", item.second, item.third)
        }
    }

    val clue = currentClues[step % currentClues.size]

    LaunchedEffect(step, roundSeed, level) {
        onSpeak(clue.first)
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("🗺️ Treasure Hunt — Level $level • Step ${step + 1} of ${currentClues.size}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            for (i in currentClues.indices) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(if (i <= step) Color(0xFFFFD54F) else MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(if (i < step) "✅" else if (i == currentClues.lastIndex) "💎" else "👣")
                }
            }
        }
        Text(clue.first, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        clue.second.forEach { opt ->
            Button(
                onClick = {
                    if (opt == clue.third) {
                        onPlaySuccess()
                        onScoreDelta(40)
                        if (step == currentClues.lastIndex) {
                            onSpeak("Treasure chest unlocked!")
                            roundSeed++
                            step = 0
                            onNextLevel()
                        } else {
                            step++
                        }
                    } else {
                        onPlayError()
                        onScoreDelta(-5)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text(opt, fontSize = 18.sp) }
        }
    }
}

data class FallingBubble(
    val id: Int,
    val text: String,
    val xRatio: Float,
    val yRatio: Float,
    val speed: Float,
    val color: Color
)

@Composable
fun FallingBubblesBoard(
    level: Int,
    onScoreDelta: (Int) -> Unit,
    onNextLevel: () -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onSpeak: (String) -> Unit
) {
    var seed by remember(level) { mutableIntStateOf(0) }
    var solvedCount by remember(seed) { mutableIntStateOf(0) }

    val pool = remember {
        listOf("A", "B", "C", "D", "E", "1", "2", "3", "4", "5", "क", "ख", "ग", "अ", "आ")
    }
    val target = remember(seed) { pool.random() }

    val bubbleColors = remember {
        listOf(
            Color(0xFFE91E63), Color(0xFF9C27B0), Color(0xFF3F51B5),
            Color(0xFF00BCD4), Color(0xFF4CAF50), Color(0xFFFF9800)
        )
    }

    var bubbles by remember(seed) {
        val list = mutableListOf<FallingBubble>()
        val count = (4 + level).coerceAtMost(7)
        var idCounter = 0
        val chars = (listOf(target, target) + (1..(count - 2)).map {
            pool.filter { p -> p != target }.random()
        }).shuffled()

        chars.forEachIndexed { i, char ->
            val x = 0.08f + (i % 4) * 0.22f
            val y = -0.15f - (i * 0.18f)
            list.add(
                FallingBubble(
                    id = idCounter++,
                    text = char,
                    xRatio = x,
                    yRatio = y,
                    speed = 0.005f + Random.nextFloat() * 0.004f,
                    color = bubbleColors[i % bubbleColors.size]
                )
            )
        }
        mutableStateOf<List<FallingBubble>>(list)
    }

    LaunchedEffect(seed) {
        onSpeak("Pop the bubble with $target")
    }

    LaunchedEffect(seed) {
        while (true) {
            delay(30L)
            val updated = bubbles.map { b ->
                val newY = b.yRatio + b.speed
                if (newY > 1.08f) {
                    val newChar = if (Random.nextFloat() < 0.4f) target else pool.random()
                    b.copy(
                        yRatio = -0.12f,
                        xRatio = 0.08f + Random.nextFloat() * 0.72f,
                        text = newChar
                    )
                } else {
                    b.copy(yRatio = newY)
                }
            }
            bubbles = updated
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Surface(
            shape = RoundedCornerShape(50),
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    "🫧 Target: Pop bubble for ",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    target,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = BrandIndigo
                )
                OutlinedButton(
                    onClick = { onSpeak("Pop the bubble with $target") },
                    modifier = Modifier.height(36.dp)
                ) { Text("🔊") }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(
                    androidx.compose.ui.graphics.Brush.verticalGradient(
                        colors = listOf(Color(0xFFE0F7FA), Color(0xFF80DEEA), Color(0xFF0097A7))
                    )
                )
        ) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val boardW = maxWidth
                val boardH = maxHeight

                bubbles.forEach { b ->
                    val xPx = boardW * b.xRatio
                    val yPx = boardH * b.yRatio

                    Surface(
                        shape = CircleShape,
                        color = b.color.copy(alpha = 0.88f),
                        shadowElevation = 6.dp,
                        modifier = Modifier
                            .offset(x = xPx, y = yPx)
                            .size(68.dp)
                            .clickable {
                                if (b.text == target) {
                                    onPlaySuccess()
                                    onSpeak("Pop! You found $target!")
                                    onScoreDelta(25 * level)
                                    solvedCount++
                                    if (solvedCount >= 3) {
                                        solvedCount = 0
                                        onNextLevel()
                                    } else {
                                        seed++
                                    }
                                } else {
                                    onPlayError()
                                    onSpeak("That's ${b.text}! Pop bubble $target!")
                                    onScoreDelta(-5)
                                    bubbles = bubbles.map { curr ->
                                        if (curr.id == b.id) curr.copy(yRatio = -0.15f) else curr
                                    }
                                }
                            }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = b.text,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
        Text(
            "👇 Tap the falling bubbles before they reach the bottom!",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold
        )
    }
}
