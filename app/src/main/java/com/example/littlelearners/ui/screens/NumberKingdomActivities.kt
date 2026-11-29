package com.example.littlelearners.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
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
import com.example.littlelearners.ui.theme.ErrorRed
import com.example.littlelearners.ui.theme.PastelPeach
import com.example.littlelearners.ui.theme.SuccessGreen
import kotlin.random.Random

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NumberKingdomLabCard(
    currentNumber: Int,
    onSpeak: (String, String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onMilestone: () -> Unit
) {
    var activeLab by remember { mutableStateOf("before_after") } // "before_after", "compare", "visual_math", "order"
    var seed by remember { mutableIntStateOf(0) }
    var feedback by remember(activeLab, seed) { mutableStateOf<Pair<Boolean, String>?>(null) }

    val beforeAfterNum = remember(seed, currentNumber) { currentNumber.coerceIn(2, 99) }
    val cmpLeft = remember(seed) { Random.nextInt(1, 50) }
    val cmpRight = remember(seed) { Random.nextInt(1, 50) }
    val mathA = remember(seed) { Random.nextInt(1, 9) }
    val mathB = remember(seed) { Random.nextInt(1, 7) }
    val isAdd = remember(seed) { Random.nextBoolean() }
    val orderNums = remember(seed) { List(4) { Random.nextInt(1, 40) }.distinct().let { if (it.size < 4) listOf(5, 14, 22, 31) else it } }
    val ascending = remember(seed) { Random.nextBoolean() }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = PastelPeach)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("🧮 Number Kingdom Lab", style = MaterialTheme.typography.titleLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = activeLab == "before_after", onClick = { activeLab = "before_after"; seed++ }, label = { Text("Before & After") })
                FilterChip(selected = activeLab == "compare", onClick = { activeLab = "compare"; seed++ }, label = { Text(">  <  =") })
                FilterChip(selected = activeLab == "visual_math", onClick = { activeLab = "visual_math"; seed++ }, label = { Text("Visual + / -") })
                FilterChip(selected = activeLab == "order", onClick = { activeLab = "order"; seed++ }, label = { Text("Asc / Desc") })
            }

            when (activeLab) {
                "before_after" -> {
                    Text(
                        "What comes RIGHT AFTER $beforeAfterNum?",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    val correct = beforeAfterNum + 1
                    val opts = listOf(beforeAfterNum - 1, correct, beforeAfterNum + 2, beforeAfterNum + 3).shuffled()
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        opts.forEach { opt ->
                            Button(
                                onClick = {
                                    val ok = opt == correct
                                    if (ok) {
                                        onPlaySuccess()
                                        onSpeak("Awesome! $correct comes after $beforeAfterNum", "en")
                                        onMilestone()
                                        feedback = true to "Yes! ${beforeAfterNum - 1} ← $beforeAfterNum → $correct"
                                    } else {
                                        onPlayError()
                                        feedback = false to "Count up one from $beforeAfterNum!"
                                    }
                                },
                                modifier = Modifier.weight(1f).testTag("num_lab_opt_$opt")
                            ) { Text("$opt") }
                        }
                    }
                }
                "compare" -> {
                    Text(
                        "Compare:   $cmpLeft   [ ? ]   $cmpRight",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    val expected = when {
                        cmpLeft > cmpRight -> ">"
                        cmpLeft < cmpRight -> "<"
                        else -> "="
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        listOf("<" to "Less (<)", "=" to "Equal (=)", ">" to "Greater (>)").forEach { (sym, label) ->
                            Button(
                                onClick = {
                                    val ok = sym == expected
                                    if (ok) {
                                        onPlaySuccess()
                                        onSpeak("Correct! $cmpLeft is $label than $cmpRight", "en")
                                        onMilestone()
                                        feedback = true to "Right! $cmpLeft $expected $cmpRight"
                                    } else {
                                        onPlayError()
                                        feedback = false to "Try comparing $cmpLeft and $cmpRight again!"
                                    }
                                },
                                modifier = Modifier.weight(1f)
                            ) { Text(label, fontSize = 13.sp) }
                        }
                    }
                }
                "visual_math" -> {
                    val big = maxOf(mathA, mathB)
                    val small = minOf(mathA, mathB)
                    val ans = if (isAdd) big + small else big - small
                    val symbol = if (isAdd) "+" else "−"
                    Text("Visual Math:  $big $symbol $small = ?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "${"🍎".repeat(big)}  $symbol  ${"🍏".repeat(small)}",
                        fontSize = 20.sp
                    )
                    val opts = setOf(ans, (ans + 1), (ans - 1).coerceAtLeast(0), ans + 2).toList().shuffled()
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        opts.forEach { opt ->
                            Button(
                                onClick = {
                                    val ok = opt == ans
                                    if (ok) {
                                        onPlaySuccess()
                                        onSpeak("$big $symbol $small equals $ans!", "en")
                                        onMilestone()
                                        feedback = true to "Great counting! $big $symbol $small = $ans"
                                    } else {
                                        onPlayError()
                                        feedback = false to "Count the apples carefully and try again!"
                                    }
                                },
                                modifier = Modifier.weight(1f)
                            ) { Text("$opt") }
                        }
                    }
                }
                else -> {
                    val sorted = if (ascending) orderNums.sorted() else orderNums.sortedDescending()
                    Text(
                        if (ascending) "Pick the SMALLEST number (Ascending start):"
                        else "Pick the LARGEST number (Descending start):",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        orderNums.forEach { num ->
                            Button(
                                onClick = {
                                    val ok = num == sorted.first()
                                    if (ok) {
                                        onPlaySuccess()
                                        onSpeak("Nice! Full order: ${sorted.joinToString(", ")}", "en")
                                        onMilestone()
                                        feedback = true to "Order: ${sorted.joinToString(" → ")}"
                                    } else {
                                        onPlayError()
                                        feedback = false to "Look closely at all four numbers!"
                                    }
                                },
                                modifier = Modifier.weight(1f)
                            ) { Text("$num") }
                        }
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
                        modifier = Modifier.padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(msg, modifier = Modifier.weight(1f), fontWeight = FontWeight.SemiBold)
                        OutlinedButton(onClick = { seed++ }) { Text("New →") }
                    }
                }
            }
        }
    }
}
