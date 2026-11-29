package com.example.littlelearners.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.R
import com.example.littlelearners.ui.theme.AccentSkyBlue
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.ColorNumbers
import com.example.littlelearners.ui.theme.PastelLavender
import com.example.littlelearners.ui.theme.PastelSkyBlue
import com.example.littlelearners.ui.theme.PastelSunshine

enum class BuddyMood(val badge: String) {
    HAPPY("😊"),
    CHEERING("🎉"),
    THINKING("🤔"),
    ENCOURAGING("🌟")
}

object BuddyMessages {
    fun greeting(childName: String, ageGroup: String, lang: String): String = when (lang) {
        "hi" -> "नमस्ते $childName! मैं बडी हूँ। चलो $ageGroup के मजेदार पाठ शुरू करें!"
        "mr" -> "नमस्कार $childName! मी बडी आहे. चला $ageGroup चा मजेदार अभ्यास करूया!"
        else -> "Hi $childName! I'm Buddy, your learning friend! Let's explore $ageGroup together!"
    }

    val safeTips = listOf(
        "Tap any letter or number to hear its sound out loud!",
        "Try tracing a letter with your finger in Alphabet Adventure!",
        "Can you spot a triangle or circle around your room today?",
        "Great job trying! Every little step earns shiny stars!",
        "Listen to a cozy story in Story Time when you want to relax!"
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BuddyCompanionCard(
    childName: String,
    ageGroup: String,
    preferredLanguage: String,
    reducedMotion: Boolean,
    mood: BuddyMood = BuddyMood.HAPPY,
    customMessage: String? = null,
    onSelectLanguage: (String) -> Unit,
    onSpeak: (text: String, lang: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var tipIndex by remember { mutableIntStateOf(0) }
    val greeting = customMessage ?: BuddyMessages.greeting(childName, ageGroup, preferredLanguage)

    val infiniteTransition = rememberInfiniteTransition(label = "buddy_bob")
    val bobOffset by infiniteTransition.animateFloat(
        initialValue = if (reducedMotion) 0f else -4f,
        targetValue = if (reducedMotion) 0f else 4f,
        animationSpec = infiniteRepeatable(tween(1500), RepeatMode.Reverse),
        label = "bob"
    )

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = PastelSkyBlue),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(contentAlignment = Alignment.BottomEnd) {
                    Image(
                        painter = painterResource(id = R.drawable.img_buddy_mascot),
                        contentDescription = "Buddy the learning mascot",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(76.dp)
                            .graphicsLayer { translationY = bobOffset }
                            .clip(CircleShape)
                    )
                    Surface(
                        shape = CircleShape,
                        color = PastelSunshine,
                        shadowElevation = 2.dp
                    ) {
                        Text(
                            text = mood.badge,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(4.dp)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = BrandIndigo,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "Buddy says",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF1A2442),
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = greeting,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF253252)
                    )
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf("en" to "English", "hi" to "हिन्दी", "mr" to "मराठी").forEach { (code, label) ->
                    FilterChip(
                        selected = preferredLanguage == code,
                        onClick = {
                            onSelectLanguage(code)
                            onSpeak(BuddyMessages.greeting(childName, ageGroup, code), code)
                        },
                        label = { Text(label) },
                        modifier = Modifier.testTag("buddy_lang_$code")
                    )
                }
                FilledTonalButton(
                    onClick = { onSpeak(greeting, preferredLanguage) },
                    modifier = Modifier.testTag("buddy_speak_btn")
                ) {
                    Text("🔊 Hear Buddy")
                }
                OutlinedButton(
                    onClick = {
                        tipIndex = (tipIndex + 1) % BuddyMessages.safeTips.size
                        onSpeak(BuddyMessages.safeTips[tipIndex], "en")
                    },
                    modifier = Modifier.testTag("buddy_tip_btn")
                ) {
                    Text("💡 Tip")
                }
            }
        }
    }
}

@Composable
fun BuddyTipBanner(
    message: String,
    onSpeak: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = PastelLavender,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_buddy_mascot),
                contentDescription = "Buddy helper",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(42.dp).clip(CircleShape)
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF231D45),
                modifier = Modifier.weight(1f)
            )
            TextButton(onClick = onSpeak) {
                Text("🔊", fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun NumberTracingDialog(
    initialNumber: Int = 1,
    onDismiss: () -> Unit,
    onSpeakNumber: (String) -> Unit,
    onPlaySuccess: () -> Unit = {}
) {
    var currentNum by remember { mutableIntStateOf(initialNumber.coerceIn(0, 20)) }
    val strokes = remember { mutableStateListOf<List<Offset>>() }
    val currentStroke = remember { mutableStateListOf<Offset>() }
    var isMerged by remember { mutableStateOf(false) }
    var helperHint by remember { mutableStateOf("Trace number $currentNum with your finger, then tap Done!") }

    val numberAlpha by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (isMerged) 1.0f else 0.22f,
        animationSpec = tween(420),
        label = "num_merge_alpha"
    )
    val strokeFadeAlpha by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (isMerged) 0.18f else 1.0f,
        animationSpec = tween(420),
        label = "num_stroke_fade"
    )

    LaunchedEffect(currentNum) {
        helperHint = "Trace number $currentNum with your finger, then tap Done!"
        onSpeakNumber("Trace the number $currentNum")
    }

    LaunchedEffect(isMerged) {
        if (isMerged) {
            kotlinx.coroutines.delay(950)
            strokes.clear()
            currentStroke.clear()
            isMerged = false
            currentNum = (currentNum + 1) % 21
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("✏️ Number Tracing", style = MaterialTheme.typography.titleLarge)
                Text(
                    "$currentNum / 20",
                    style = MaterialTheme.typography.titleMedium,
                    color = ColorNumbers
                )
            }
        },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = if (isMerged) "✨ Merged! Great job tracing $currentNum!" else helperHint,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (isMerged) FontWeight.Bold else FontWeight.Normal,
                    color = if (isMerged) Color(0xFF2E7D32) else MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isMerged) Color(0xFFE8F5E9) else MaterialTheme.colorScheme.surfaceVariant)
                        .pointerInput(currentNum, isMerged) {
                            if (isMerged) return@pointerInput
                            detectDragGestures(
                                onDragStart = { offset ->
                                    currentStroke.clear()
                                    currentStroke.add(offset)
                                },
                                onDrag = { change, _ ->
                                    change.consume()
                                    currentStroke.add(change.position)
                                },
                                onDragEnd = {
                                    if (currentStroke.isNotEmpty()) {
                                        strokes.add(currentStroke.toList())
                                        currentStroke.clear()
                                    }
                                }
                            )
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = currentNum.toString(),
                        fontSize = 136.sp,
                        fontWeight = FontWeight.Bold,
                        color = ColorNumbers.copy(alpha = numberAlpha)
                    )
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val drawStrokePath: (List<Offset>) -> Unit = { pts ->
                            if (pts.size > 1) {
                                val p = Path().apply {
                                    moveTo(pts.first().x, pts.first().y)
                                    pts.drop(1).forEach { lineTo(it.x, it.y) }
                                }
                                drawPath(
                                    path = p,
                                    color = (if (isMerged) Color(0xFF2E7D32) else AccentSkyBlue).copy(alpha = strokeFadeAlpha),
                                    style = Stroke(width = if (isMerged) 22f else 16f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                                )
                            }
                        }
                        strokes.forEach(drawStrokePath)
                        drawStrokePath(currentStroke)
                    }
                    if (isMerged) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = Color(0xFF2E7D32),
                            modifier = Modifier.align(Alignment.TopEnd).padding(10.dp)
                        ) {
                            Text(
                                "✓ Merged!",
                                color = Color.White,
                                style = MaterialTheme.typography.labelMedium,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            strokes.clear()
                            currentStroke.clear()
                            isMerged = false
                        },
                        enabled = !isMerged,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Clear")
                    }
                    FilledTonalButton(
                        onClick = { onSpeakNumber(currentNum.toString()) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("🔊 Hear")
                    }
                    Button(
                        onClick = {
                            if (strokes.isEmpty() && currentStroke.isEmpty()) {
                                helperHint = "Draw on '$currentNum' first, or tap Skip →"
                            } else if (!isMerged) {
                                isMerged = true
                                onPlaySuccess()
                                onSpeakNumber("Awesome! You traced $currentNum!")
                            }
                        },
                        enabled = !isMerged,
                        modifier = Modifier.weight(1.2f)
                    ) {
                        Text("✓ Done")
                    }
                }
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    strokes.clear()
                    currentStroke.clear()
                    isMerged = false
                    currentNum = (currentNum + 1) % 21
                },
                enabled = !isMerged
            ) { Text("Skip →") }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Close") }
        }
    )
}

