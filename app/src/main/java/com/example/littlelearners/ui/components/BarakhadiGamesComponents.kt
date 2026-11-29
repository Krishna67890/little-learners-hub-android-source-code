package com.example.littlelearners.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.BarakhadiCell
import com.example.littlelearners.data.BarakhadiProgressState
import com.example.littlelearners.ui.theme.ErrorRed
import com.example.littlelearners.ui.theme.PastelMint
import com.example.littlelearners.ui.theme.SuccessGreen

enum class BarakhadiGameMode(val label: String) {
    MISSING("Missing Letter"),
    SOUND("Match Sound"),
    SEQUENCE("Sequence Puzzle"),
    QUIZ("Letter Quiz")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BarakhadiExercisesAndGamesPanel(
    allRowsByConsonant: Map<String, List<BarakhadiCell>>,
    unlockedConsonants: List<String>,
    config: BarakhadiLanguageConfig,
    onSpeak: (text: String, lang: String, phonetic: String?) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onCellCompleted: (BarakhadiCell) -> Unit,
    onGameWin: (gameName: String, stars: Int) -> Unit
) {
    var mode by remember { mutableStateOf(BarakhadiGameMode.MISSING) }
    var roundSeed by remember { mutableIntStateOf(0) }
    var feedback by remember(mode, roundSeed) { mutableStateOf<Pair<Boolean, String>?>(null) }

    val poolConsonants = remember(unlockedConsonants) {
        unlockedConsonants.ifEmpty { allRowsByConsonant.keys.take(5) }
    }
    val activeConsonant = poolConsonants[roundSeed % poolConsonants.size]
    val activeRow = allRowsByConsonant[activeConsonant] ?: allRowsByConsonant.values.first()

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            BarakhadiGameMode.entries.forEach { m ->
                FilterChip(
                    selected = mode == m,
                    onClick = {
                        mode = m
                        roundSeed++
                    },
                    label = { Text(m.label) },
                    modifier = Modifier.testTag("${config.testTagPrefix}_gamemode_${m.name.lowercase()}")
                )
            }
        }

        Card(shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                when (mode) {
                    BarakhadiGameMode.MISSING -> {
                        val windowStart = (roundSeed * 2) % (activeRow.size - 4)
                        val slice = activeRow.subList(windowStart, windowStart + 4)
                        val hiddenIdx = (roundSeed + 1) % 4
                        val target = slice[hiddenIdx]
                        val options = remember(roundSeed, activeConsonant) {
                            (listOf(target) + activeRow.filter { it.id != target.id }.shuffled().take(3)).shuffled()
                        }
                        Text("🧩 Missing-Letter Challenge", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(
                            if (config.isMarathi) "रिकामी जागा भरा:" else "खाली स्थान भरें:",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            slice.forEachIndexed { idx, cell ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (idx == hiddenIdx) config.accentColor.copy(alpha = 0.16f) else config.containerColor,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 12.dp)) {
                                        Text(
                                            text = if (idx == hiddenIdx) "?" else cell.combined,
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            options.forEach { opt ->
                                Button(
                                    onClick = {
                                        if (opt.id == target.id) {
                                            onPlaySuccess()
                                            onCellCompleted(target)
                                            onGameWin("${config.pageTitle}: Missing Letter", 2)
                                            onSpeak(target.combined, config.langCode, target.phoneticHint)
                                            feedback = true to "✅ Right! ${target.combined} completes the sequence!"
                                        } else {
                                            onPlayError()
                                            feedback = false to "Try again! Look at the matra before & after '?'."
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = config.accentColor),
                                    modifier = Modifier.weight(1f)
                                ) { Text(opt.combined, fontSize = 20.sp) }
                            }
                        }
                    }

                    BarakhadiGameMode.SOUND -> {
                        val target = remember(roundSeed, activeConsonant) { activeRow.random() }
                        val options = remember(roundSeed, activeConsonant) {
                            (listOf(target) + activeRow.filter { it.id != target.id }.shuffled().take(3)).shuffled()
                        }
                        LaunchedEffect(roundSeed, activeConsonant) {
                            onSpeak(target.combined, config.langCode, target.phoneticHint)
                        }
                        Text("🔊 Match-the-Sound Game", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Button(
                            onClick = { onSpeak(target.combined, config.langCode, target.phoneticHint) },
                            colors = ButtonDefaults.buttonColors(containerColor = config.accentColor)
                        ) { Text("🔊 Hear Sound Again (${target.phoneticHint})") }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            options.forEach { opt ->
                                Button(
                                    onClick = {
                                        if (opt.id == target.id) {
                                            onPlaySuccess()
                                            onCellCompleted(target)
                                            onGameWin("${config.pageTitle}: Match Sound", 2)
                                            feedback = true to "✅ Matched ${target.combined} (${target.phoneticHint})!"
                                        } else {
                                            onPlayError()
                                            feedback = false to "That was ${opt.combined} (${opt.phoneticHint}). Tap ${target.combined}!"
                                        }
                                    },
                                    modifier = Modifier.weight(1f)
                                ) { Text(opt.combined, fontSize = 20.sp) }
                            }
                        }
                    }

                    BarakhadiGameMode.SEQUENCE -> {
                        val goal = remember(roundSeed, activeConsonant) { activeRow.take(4) }
                        val shuffled = remember(roundSeed, activeConsonant) { goal.shuffled() }
                        val picked = remember(roundSeed, activeConsonant) { mutableStateListOf<BarakhadiCell>() }

                        Text("🔢 Barakhadi Sequence Puzzle", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Tap the 4 letters in exact Barakhadi order (${goal.joinToString(" → ") { it.vowelSwar }}):", style = MaterialTheme.typography.bodySmall)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            for (i in 0 until 4) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (i < picked.size) PastelMint else MaterialTheme.colorScheme.surfaceVariant,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 12.dp)) {
                                        Text(picked.getOrNull(i)?.combined ?: "${i + 1}", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            shuffled.forEach { opt ->
                                val alreadyPicked = opt in picked
                                OutlinedButton(
                                    enabled = !alreadyPicked && picked.size < 4,
                                    onClick = {
                                        val expected = goal[picked.size]
                                        if (opt.id == expected.id) {
                                            picked.add(opt)
                                            onSpeak(opt.combined, config.langCode, opt.phoneticHint)
                                            if (picked.size == 4) {
                                                onPlaySuccess()
                                                onCellCompleted(opt)
                                                onGameWin("${config.pageTitle}: Sequence Puzzle", 3)
                                                feedback = true to "✅ Perfect sequence: ${goal.joinToString(" ") { it.combined }}! +3⭐"
                                            }
                                        } else {
                                            onPlayError()
                                            feedback = false to "Expected ${expected.combined} next!"
                                        }
                                    },
                                    modifier = Modifier.weight(1f)
                                ) { Text(opt.combined, fontSize = 20.sp) }
                            }
                        }
                    }

                    BarakhadiGameMode.QUIZ -> {
                        val wordCells = remember(activeConsonant) { activeRow.filter { it.wordExample != null } }
                        val target = remember(roundSeed, activeConsonant) {
                            (if (wordCells.isNotEmpty()) wordCells else activeRow).random()
                        }
                        val options = remember(roundSeed, activeConsonant) {
                            (listOf(target) + activeRow.filter { it.id != target.id }.shuffled().take(3)).shuffled()
                        }
                        Text("🎯 Letter Recognition Quiz", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        val ex = target.wordExample
                        val question = if (ex != null) {
                            "${ex.emoji} Which Barakhadi letter starts \"${ex.word}\" (${ex.meaning})?"
                        } else {
                            "Which letter combines ${target.consonant} + ${target.vowelSwar}?"
                        }
                        Text(question, style = MaterialTheme.typography.titleMedium)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            options.forEach { opt ->
                                Button(
                                    onClick = {
                                        if (opt.id == target.id) {
                                            onPlaySuccess()
                                            onCellCompleted(target)
                                            onGameWin("${config.pageTitle}: Recognition Quiz", 2)
                                            onSpeak(ex?.word ?: target.combined, config.langCode, ex?.transliteration ?: target.phoneticHint)
                                            feedback = true to "✅ Yes! ${target.combined} (${target.consonant} + ${target.vowelSwar})"
                                        } else {
                                            onPlayError()
                                            feedback = false to "Not quite — look for ${target.consonant} + ${target.vowelSwar}!"
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = config.accentColor),
                                    modifier = Modifier.weight(1f)
                                ) { Text(opt.combined, fontSize = 20.sp) }
                            }
                        }
                    }
                }

                feedback?.let { (ok, msg) ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (ok) SuccessGreen.copy(alpha = 0.16f) else ErrorRed.copy(alpha = 0.14f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(msg, modifier = Modifier.weight(1f))
                            Spacer(Modifier.width(8.dp))
                            OutlinedButton(onClick = { roundSeed++ }) { Text("Next →") }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BarakhadiRevisionPanel(
    allRowsByConsonant: Map<String, List<BarakhadiCell>>,
    progressState: BarakhadiProgressState,
    config: BarakhadiLanguageConfig,
    onSpeak: (text: String, lang: String, phonetic: String?) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit
) {
    val practicedCells = remember(progressState.completedCombinations, allRowsByConsonant) {
        allRowsByConsonant.values.flatten().filter { it.id in progressState.completedCombinations }
    }
    var revSeed by remember { mutableIntStateOf(0) }
    var revFeedback by remember(revSeed) { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("🔁 ${if (config.isMarathi) "उजळणी (Revision Mode)" else "दोहराव अभ्यास (Revision Mode)"}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                if (practicedCells.isEmpty()) {
                    Text(
                        if (config.isMarathi) "सराव सुरू करा! तुम्ही शिकलेली अक्षरे येथे उजळणीसाठी दिसतील."
                        else "अभ्यास शुरू करें! आपके द्वारा सीखे गए अक्षर यहाँ दोहराव के लिए दिखेंगे।",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    Text("Practiced letters ready for revision (${practicedCells.size}):", fontWeight = FontWeight.SemiBold)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        practicedCells.take(26).forEach { cell ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = PastelMint,
                                modifier = Modifier.size(58.dp).clickable {
                                    onSpeak(cell.combined, config.langCode, cell.phoneticHint)
                                }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(cell.combined, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    val target = practicedCells[revSeed % practicedCells.size]
                    val distractors = allRowsByConsonant[target.consonant]?.filter { it.id != target.id }?.shuffled()?.take(2).orEmpty()
                    val choices = remember(revSeed, practicedCells.size) { (listOf(target) + distractors).shuffled() }

                    Text("Quick Revision Check: Tap \"${target.combined}\" (${target.phoneticHint})", fontWeight = FontWeight.Bold)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        choices.forEach { opt ->
                            Button(
                                onClick = {
                                    if (opt.id == target.id) {
                                        onPlaySuccess()
                                        onSpeak(target.combined, config.langCode, target.phoneticHint)
                                        revFeedback = "✅ Revised ${target.combined}!"
                                        revSeed++
                                    } else {
                                        onPlayError()
                                        revFeedback = "That's ${opt.combined}. Find ${target.combined}!"
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = config.accentColor),
                                modifier = Modifier.weight(1f)
                            ) { Text(opt.combined, fontSize = 20.sp) }
                        }
                    }
                    revFeedback?.let { Text(it, fontWeight = FontWeight.SemiBold, color = config.accentColor) }
                }
            }
        }
    }
}

@Composable
fun BarakhadiHomeSection(
    hindiProgress: BarakhadiProgressState,
    marathiProgress: BarakhadiProgressState,
    hindiTotalConsonants: Int,
    marathiTotalConsonants: Int,
    onOpenHindiBarakhadi: () -> Unit,
    onOpenMarathiBarakhadi: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "🪷 Barakhadi Learning",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            val hiPct = hindiProgress.progressPercentage(hindiTotalConsonants)
            val mrPct = marathiProgress.progressPercentage(marathiTotalConsonants)

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE65100)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("home_card_hindi_barakhadi")
                    .clickable(onClick = onOpenHindiBarakhadi)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("🪷", fontSize = 28.sp)
                    Text("Hindi Barakhadi", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("हिंदी बाराखड़ी", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.94f))
                    Text(
                        "$hiPct% • ${hindiProgress.completedConsonants.size}/$hindiTotalConsonants • ⭐ ${hindiProgress.starsEarned}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF00796B)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("home_card_marathi_barakhadi")
                    .clickable(onClick = onOpenMarathiBarakhadi)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("🚩", fontSize = 28.sp)
                    Text("Marathi Barakhadi", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("मराठी बाराखडी", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.94f))
                    Text(
                        "$mrPct% • ${marathiProgress.completedConsonants.size}/$marathiTotalConsonants • ⭐ ${marathiProgress.starsEarned}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }
        }
    }
}
