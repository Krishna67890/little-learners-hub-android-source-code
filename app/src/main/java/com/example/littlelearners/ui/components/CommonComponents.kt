package com.example.littlelearners.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.ui.theme.BrandBlue
import com.example.littlelearners.ui.theme.BrandIndigo
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LittleLearnersTopBar(
    title: String,
    canNavigateBack: Boolean,
    onNavigateBack: () -> Unit,
    soundEnabled: Boolean,
    onToggleSound: () -> Unit,
    overallProgress: Int,
    starsCount: Int = 0,
    onSelectGrade: (Int) -> Unit,
    onNavigateClassSelection: () -> Unit = {},
    onNavigateRewards: () -> Unit = {},
    onNavigateAbout: () -> Unit
) {
    var showMoreMenu by remember { mutableStateOf(false) }

    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false)
                )
                Spacer(Modifier.width(6.dp))
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.22f)
                ) {
                    Text(
                        text = "⭐ $starsCount",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White
                    )
                }
                Spacer(Modifier.width(4.dp))
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.18f)
                ) {
                    Text(
                        text = "$overallProgress%",
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White
                    )
                }
            }
        },
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(
                    onClick = onNavigateBack,
                    modifier = Modifier.testTag("top_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Navigate back",
                        tint = Color.White
                    )
                }
            }
        },
        actions = {
            Box {
                IconButton(
                    onClick = { showMoreMenu = true },
                    modifier = Modifier.testTag("grade_levels_menu_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.School,
                        contentDescription = "Learning menu",
                        tint = Color.White
                    )
                }
                DropdownMenu(
                    expanded = showMoreMenu,
                    onDismissRequest = { showMoreMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("🏫 Class Selection (Nursery–3)") },
                        onClick = {
                            showMoreMenu = false
                            onNavigateClassSelection()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("🏆 Rewards & Badges") },
                        onClick = {
                            showMoreMenu = false
                            onNavigateRewards()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("1️⃣ Class 1 – Foundation") },
                        onClick = {
                            showMoreMenu = false
                            onSelectGrade(1)
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("2️⃣ Class 2 – Core Building") },
                        onClick = {
                            showMoreMenu = false
                            onSelectGrade(2)
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("3️⃣ Class 3 – Advanced Primary") },
                        onClick = {
                            showMoreMenu = false
                            onSelectGrade(3)
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("👥 About Us") },
                        leadingIcon = { Icon(Icons.Default.MenuBook, contentDescription = null) },
                        onClick = {
                            showMoreMenu = false
                            onNavigateAbout()
                        }
                    )
                }
            }
            IconButton(
                onClick = onToggleSound,
                modifier = Modifier.testTag("sound_toggle_button")
            ) {
                Icon(
                    imageVector = if (soundEnabled) Icons.AutoMirrored.Filled.VolumeUp else Icons.AutoMirrored.Filled.VolumeOff,
                    contentDescription = if (soundEnabled) "Turn sound off" else "Turn sound on",
                    tint = Color.White
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = BrandIndigo,
            titleContentColor = Color.White
        )
    )
}

@Composable
fun ActivityTileCard(
    title: String,
    subtitle: String,
    emoji: String,
    color: Color,
    tag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag(tag)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.25f)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = emoji, fontSize = 28.sp)
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun ShapeCanvas(
    shapeKey: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val minDim = minOf(w, h)
        val cx = w / 2f
        val cy = h / 2f
        val r = minDim * 0.42f

        when (shapeKey.lowercase()) {
            "circle" -> drawCircle(color = color, radius = r, center = Offset(cx, cy))
            "square" -> drawRoundRect(
                color = color,
                topLeft = Offset(cx - r, cy - r),
                size = Size(r * 2, r * 2),
                cornerRadius = CornerRadius(12f, 12f)
            )
            "rectangle" -> drawRoundRect(
                color = color,
                topLeft = Offset(cx - r * 1.15f, cy - r * 0.7f),
                size = Size(r * 2.3f, r * 1.4f),
                cornerRadius = CornerRadius(12f, 12f)
            )
            "oval" -> drawOval(
                color = color,
                topLeft = Offset(cx - r * 1.15f, cy - r * 0.72f),
                size = Size(r * 2.3f, r * 1.44f)
            )
            "triangle" -> {
                val path = Path().apply {
                    moveTo(cx, cy - r)
                    lineTo(cx + r, cy + r * 0.85f)
                    lineTo(cx - r, cy + r * 0.85f)
                    close()
                }
                drawPath(path, color = color)
            }
            "diamond" -> {
                val path = Path().apply {
                    moveTo(cx, cy - r)
                    lineTo(cx + r * 0.8f, cy)
                    lineTo(cx, cy + r)
                    lineTo(cx - r * 0.8f, cy)
                    close()
                }
                drawPath(path, color = color)
            }
            "pentagon" -> drawPolygon(5, cx, cy, r, color)
            "hexagon" -> drawPolygon(6, cx, cy, r, color)
            "octagon" -> drawPolygon(8, cx, cy, r, color)
            "star" -> {
                val path = Path()
                val innerR = r * 0.45f
                for (i in 0 until 10) {
                    val angle = (i * 36.0 - 90.0) * PI / 180.0
                    val radius = if (i % 2 == 0) r else innerR
                    val x = cx + (radius * cos(angle)).toFloat()
                    val y = cy + (radius * sin(angle)).toFloat()
                    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                path.close()
                drawPath(path, color = color)
            }
            "heart" -> {
                val path = Path().apply {
                    moveTo(cx, cy + r * 0.85f)
                    cubicTo(cx - r * 1.4f, cy + r * 0.1f, cx - r * 0.9f, cy - r * 0.95f, cx, cy - r * 0.35f)
                    cubicTo(cx + r * 0.9f, cy - r * 0.95f, cx + r * 1.4f, cy + r * 0.1f, cx, cy + r * 0.85f)
                    close()
                }
                drawPath(path, color = color)
            }
            "crescent" -> {
                drawCircle(color = color, radius = r, center = Offset(cx - r * 0.1f, cy))
                drawCircle(color = Color.White, radius = r * 0.8f, center = Offset(cx + r * 0.3f, cy - r * 0.1f))
            }
            "cross" -> {
                val arm = r * 0.36f
                drawRoundRect(color, Offset(cx - arm, cy - r), Size(arm * 2, r * 2), CornerRadius(8f, 8f))
                drawRoundRect(color, Offset(cx - r, cy - arm), Size(r * 2, arm * 2), CornerRadius(8f, 8f))
            }
            "arrow" -> {
                val path = Path().apply {
                    moveTo(cx - r, cy - r * 0.3f)
                    lineTo(cx + r * 0.15f, cy - r * 0.3f)
                    lineTo(cx + r * 0.15f, cy - r * 0.75f)
                    lineTo(cx + r, cy)
                    lineTo(cx + r * 0.15f, cy + r * 0.75f)
                    lineTo(cx + r * 0.15f, cy + r * 0.3f)
                    lineTo(cx - r, cy + r * 0.3f)
                    close()
                }
                drawPath(path, color = color)
            }
            "spiral" -> {
                val path = Path()
                var first = true
                for (deg in 0..720 step 12) {
                    val rad = deg * PI / 180.0
                    val sr = r * (deg / 720f)
                    val x = cx + (sr * cos(rad)).toFloat()
                    val y = cy + (sr * sin(rad)).toFloat()
                    if (first) {
                        path.moveTo(x, y)
                        first = false
                    } else {
                        path.lineTo(x, y)
                    }
                }
                drawPath(path, color = color, style = Stroke(width = minDim * 0.08f, cap = StrokeCap.Round))
            }
            "cloud" -> {
                drawCircle(color, r * 0.48f, Offset(cx - r * 0.45f, cy + r * 0.12f))
                drawCircle(color, r * 0.6f, Offset(cx, cy - r * 0.15f))
                drawCircle(color, r * 0.45f, Offset(cx + r * 0.48f, cy + r * 0.14f))
                drawRoundRect(color, Offset(cx - r * 0.65f, cy + r * 0.05f), Size(r * 1.3f, r * 0.55f), CornerRadius(24f, 24f))
            }
            else -> drawCircle(color = color, radius = r, center = Offset(cx, cy))
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawPolygon(
    sides: Int,
    cx: Float,
    cy: Float,
    r: Float,
    color: Color
) {
    val path = Path()
    for (i in 0 until sides) {
        val angle = (i * (360.0 / sides) - 90.0) * PI / 180.0
        val x = cx + (r * cos(angle)).toFloat()
        val y = cy + (r * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(path, color = color)
}

@Composable
fun ConfettiCelebrationOverlay(
    visible: Boolean,
    reducedMotion: Boolean = false,
    modifier: Modifier = Modifier
) {
    if (!visible || reducedMotion) return
    val particles = remember {
        List(36) {
            Triple(
                Random.nextFloat(),
                Random.nextFloat() * 0.6f + 0.4f,
                listOf(
                    Color(0xFFFFC107),
                    Color(0xFFE91E63),
                    Color(0xFF4CAF50),
                    Color(0xFF2196F3),
                    Color(0xFF9C27B0)
                ).random()
            )
        }
    }
    val infinite = rememberInfiniteTransition(label = "confetti")
    val progress by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti_fall"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        particles.forEachIndexed { idx, (xFrac, speed, color) ->
            val x = xFrac * size.width
            val y = ((progress * speed + idx * 0.07f) % 1f) * size.height
            drawCircle(color = color, radius = 9f, center = Offset(x, y))
        }
    }
}

@Composable
fun LetterTracingDialog(
    initialLanguage: String = "en",
    onDismiss: () -> Unit,
    onSpeakLetter: (text: String, lang: String) -> Unit,
    onPlaySuccess: () -> Unit = {},
    onTracedLetter: (String) -> Unit = {}
) {
    val devanagariLetters = listOf(
        "अ", "आ", "इ", "ई", "उ", "ऊ", "ए", "ऐ", "ओ", "औ",
        "क", "ख", "ग", "घ", "च", "छ", "ज", "झ", "ट", "ठ",
        "ड", "ढ", "त", "थ", "द", "ध", "न", "प", "फ", "ब",
        "भ", "म", "य", "र", "ल", "व", "श", "ष", "स", "ह", "क्ष", "त्र", "ज्ञ"
    )
    var tracingLang by remember { mutableStateOf(initialLanguage.takeIf { it in listOf("en", "hi", "mr") } ?: "en") }
    val letters = remember(tracingLang) {
        if (tracingLang == "en") ('A'..'Z').map { it.toString() } else devanagariLetters
    }
    var currentIndex by remember(tracingLang) { mutableIntStateOf(0) }
    val strokes = remember { mutableStateListOf<List<Offset>>() }
    val currentStroke = remember { mutableStateListOf<Offset>() }
    var isMerged by remember { mutableStateOf(false) }
    var tracedCount by remember { mutableIntStateOf(0) }
    var helperHint by remember { mutableStateOf("Trace the letter below with your finger, then tap Done!") }

    val letterAlpha by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (isMerged) 1.0f else 0.22f,
        animationSpec = tween(420),
        label = "merge_letter_alpha"
    )
    val strokeFadeAlpha by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (isMerged) 0.18f else 1.0f,
        animationSpec = tween(420),
        label = "merge_stroke_alpha"
    )

    val activeLetter = letters[currentIndex % letters.size]

    LaunchedEffect(currentIndex, tracingLang) {
        val prompt = when (tracingLang) {
            "hi" -> "अक्षर $activeLetter लिखने का अभ्यास करें"
            "mr" -> "अक्षर $activeLetter गिरवा"
            else -> "Trace the letter $activeLetter"
        }
        onSpeakLetter(prompt, tracingLang)
    }

    LaunchedEffect(isMerged) {
        if (isMerged) {
            kotlinx.coroutines.delay(950)
            strokes.clear()
            currentStroke.clear()
            isMerged = false
            currentIndex = (currentIndex + 1) % letters.size
            helperHint = "Trace the next letter with your finger, then tap Done!"
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("✏️ Letter Tracing", style = MaterialTheme.typography.titleLarge)
                    Text(
                        "$activeLetter (${currentIndex + 1}/${letters.size}) • ⭐ $tracedCount",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("en" to "A–Z", "hi" to "हिन्दी", "mr" to "मराठी").forEach { (code, lbl) ->
                        androidx.compose.material3.FilterChip(
                            selected = tracingLang == code,
                            onClick = {
                                tracingLang = code
                                strokes.clear()
                                currentStroke.clear()
                                isMerged = false
                            },
                            label = { Text(lbl) }
                        )
                    }
                }
            }
        },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = if (isMerged) "✨ Merged! Great job tracing $activeLetter!" else helperHint,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (isMerged) FontWeight.Bold else FontWeight.Normal,
                    color = if (isMerged) Color(0xFF2E7D32) else MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            if (isMerged) Color(0xFFE8F5E9) else MaterialTheme.colorScheme.surfaceVariant
                        )
                        .pointerInput(currentIndex, tracingLang, isMerged) {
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
                        text = activeLetter,
                        fontSize = 148.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isMerged) {
                            BrandIndigo.copy(alpha = letterAlpha)
                        } else {
                            MaterialTheme.colorScheme.primary.copy(alpha = letterAlpha)
                        }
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
                                    color = (if (isMerged) Color(0xFF2E7D32) else BrandBlue).copy(alpha = strokeFadeAlpha),
                                    style = Stroke(width = if (isMerged) 22f else 16f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                                )
                            } else if (pts.size == 1) {
                                drawCircle(
                                    color = BrandBlue.copy(alpha = strokeFadeAlpha),
                                    radius = 9f,
                                    center = pts.first()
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
                            helperHint = "Trace the letter below with your finger, then tap Done!"
                        },
                        enabled = !isMerged,
                        modifier = Modifier.weight(1f).testTag("tracing_clear_button")
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Clear")
                    }
                    FilledTonalButton(
                        onClick = { onSpeakLetter(activeLetter, tracingLang) },
                        modifier = Modifier.weight(1f).testTag("tracing_speak_button")
                    ) {
                        Text("🔊 Hear")
                    }
                    Button(
                        onClick = {
                            if (strokes.isEmpty() && currentStroke.isEmpty()) {
                                helperHint = "Draw on '$activeLetter' first, or tap Skip →"
                            } else if (!isMerged) {
                                isMerged = true
                                tracedCount++
                                onPlaySuccess()
                                onTracedLetter(activeLetter)
                                val praise = when (tracingLang) {
                                    "hi" -> "बहुत बढ़िया! $activeLetter पूरा हुआ"
                                    "mr" -> "खूप छान! $activeLetter पूर्ण झाले"
                                    else -> "Great job tracing $activeLetter!"
                                }
                                onSpeakLetter(praise, tracingLang)
                            }
                        },
                        enabled = !isMerged,
                        modifier = Modifier.weight(1.2f).testTag("tracing_done_next_button")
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
                    currentIndex = (currentIndex + 1) % letters.size
                },
                enabled = !isMerged,
                modifier = Modifier.testTag("tracing_next_button")
            ) { Text("Skip →") }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Close") }
        }
    )
}

