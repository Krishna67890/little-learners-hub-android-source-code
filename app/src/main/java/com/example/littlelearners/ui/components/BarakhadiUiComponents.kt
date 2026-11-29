package com.example.littlelearners.ui.components

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.littlelearners.data.BarakhadiCell
import com.example.littlelearners.data.BarakhadiEngine
import com.example.littlelearners.data.BarakhadiProgressState
import com.example.littlelearners.data.ConsonantGroup
import com.example.littlelearners.ui.theme.ErrorRed
import com.example.littlelearners.ui.theme.PastelMint
import com.example.littlelearners.ui.theme.PastelSunshine
import com.example.littlelearners.ui.theme.SuccessGreen
import kotlinx.coroutines.delay

data class BarakhadiLanguageConfig(
    val isMarathi: Boolean,
    val langCode: String,
    val sttLocale: String,
    val pageTitle: String,
    val pageSubtitle: String,
    val accentColor: Color,
    val containerColor: Color,
    val practiceThisSoundLabel: String,
    val sanyuktSectionTitle: String,
    val repeatPromptPrefix: String,
    val traceHintLabel: String,
    val testTagPrefix: String
)

@Composable
fun BarakhadiHeaderCard(
    config: BarakhadiLanguageConfig,
    progressState: BarakhadiProgressState,
    totalConsonants: Int,
    nativeVoiceReady: Boolean,
    onOpenTtsInstaller: () -> Unit
) {
    val pct = progressState.progressPercentage(totalConsonants)
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = config.accentColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(config.pageTitle, style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.Bold)
                        Text(config.pageSubtitle, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.92f))
                    }
                    Surface(shape = RoundedCornerShape(16.dp), color = Color.White.copy(alpha = 0.22f)) {
                        Text(
                            "⭐ ${progressState.starsEarned}",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
                LinearProgressIndicator(
                    progress = { pct / 100f },
                    color = Color.White,
                    trackColor = Color.White.copy(alpha = 0.28f),
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50))
                )
                Text(
                    "Progress: $pct% • Consonants: ${progressState.completedConsonants.size}/$totalConsonants • Unlocked Lv.${progressState.unlockedLevel}",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White
                )
            }
        }

        Surface(
            shape = RoundedCornerShape(14.dp),
            color = if (nativeVoiceReady) PastelMint else PastelSunshine,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        if (nativeVoiceReady) "🔊 Native ${if (config.isMarathi) "Marathi" else "Hindi"} Voice Active"
                        else "🔊 Clear Phonetic Audio Active",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E2B22)
                    )
                    Text(
                        if (nativeVoiceReady) "Tap any Barakhadi tile to hear native pronunciation."
                        else "Audio works automatically via phonetic speech. Tap Voice Pack to install offline voice.",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF2B3A2F)
                    )
                }
                if (!nativeVoiceReady) {
                    OutlinedButton(onClick = onOpenTtsInstaller) { Text("Voice Pack") }
                }
            }
        }
    }
}

@Composable
fun BarakhadiConsonantGroupsSelector(
    groups: List<ConsonantGroup>,
    unlockedLevel: Int,
    selectedConsonant: String,
    completedConsonants: Set<String>,
    accentColor: Color,
    tagPrefix: String,
    onSelectGroup: (ConsonantGroup) -> Unit,
    onSelectConsonant: (String) -> Unit
) {
    var activeGroup by remember(selectedConsonant) {
        mutableStateOf(groups.firstOrNull { selectedConsonant in it.consonants } ?: groups.first())
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Step 1: Choose Consonant Group (Level 1..${groups.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(groups, key = { it.level }) { group ->
                val isUnlocked = group.level <= unlockedLevel
                val isSelected = activeGroup.level == group.level
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = when {
                        isSelected -> accentColor
                        isUnlocked -> accentColor.copy(alpha = 0.12f)
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    },
                    modifier = Modifier
                        .testTag("${tagPrefix}_group_${group.level}")
                        .clickable {
                            if (isUnlocked) {
                                activeGroup = group
                                onSelectGroup(group)
                            }
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (!isUnlocked) {
                            Icon(Icons.Default.Lock, contentDescription = "Locked", modifier = Modifier.size(16.dp))
                        }
                        Column {
                            Text(
                                "Lv.${group.level}: ${group.title}",
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                group.subtitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) Color.White.copy(alpha = 0.9f) else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(activeGroup.consonants, key = { it }) { consonant ->
                val isSelected = consonant == selectedConsonant
                val isDone = consonant in completedConsonants
                FilterChip(
                    selected = isSelected,
                    onClick = { onSelectConsonant(consonant) },
                    label = {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(consonant, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            if (isDone) {
                                Icon(Icons.Default.CheckCircle, contentDescription = "Completed", modifier = Modifier.size(14.dp), tint = SuccessGreen)
                            }
                        }
                    },
                    modifier = Modifier.testTag("${tagPrefix}_cons_$consonant")
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BarakhadiRowGridCard(
    consonant: String,
    rowCells: List<BarakhadiCell>,
    selectedCellId: String,
    completedCellIds: Set<String>,
    config: BarakhadiLanguageConfig,
    onSelectCell: (BarakhadiCell) -> Unit,
    onHearAllRow: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    if (config.isMarathi) "$consonant ची संपूर्ण बाराखडी (13 स्वर)" else "$consonant की पूरी बाराखड़ी (13 स्वर)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                OutlinedButton(onClick = onHearAllRow) { Text("🔊 Hear Row") }
            }

            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                rowCells.forEach { cell ->
                    val isSelected = cell.id == selectedCellId
                    val isDone = cell.id in completedCellIds
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = when {
                            isSelected -> config.accentColor
                            isDone -> PastelMint
                            else -> config.containerColor
                        },
                        border = if (isSelected) BorderStroke(2.dp, Color.White) else null,
                        modifier = Modifier
                            .size(width = 74.dp, height = 74.dp)
                            .testTag("${config.testTagPrefix}_cell_${cell.id}")
                            .clickable { onSelectCell(cell) }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = cell.combined,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else Color(0xFF1A2234)
                            )
                            Text(
                                text = "${cell.vowelSwar} • ${cell.phoneticHint}",
                                fontSize = 10.sp,
                                color = if (isSelected) Color.White.copy(alpha = 0.9f) else Color(0xFF45506A),
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BarakhadiLessonAndTracingPanel(
    cell: BarakhadiCell,
    rowCells: List<BarakhadiCell>,
    config: BarakhadiLanguageConfig,
    reducedMotion: Boolean,
    onSpeak: (text: String, lang: String, phonetic: String?) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onPracticeCompleted: (BarakhadiCell) -> Unit,
    onAdvanceNextCell: () -> Unit
) {
    val context = LocalContext.current
    val recognitionAvailable = remember { SpeechRecognizer.isRecognitionAvailable(context) }
    val speechRecognizer = remember {
        if (recognitionAvailable) SpeechRecognizer.createSpeechRecognizer(context) else null
    }

    var isListening by remember { mutableStateOf(false) }
    var speechResultMessage by remember(cell.id) { mutableStateOf("${config.repeatPromptPrefix} \"${cell.combined}\"") }
    var speechSuccess by remember(cell.id) { mutableStateOf<Boolean?>(null) }

    // Touch-based alternative options if STT is unavailable or denied
    val touchOptions = remember(cell.id) {
        (listOf(cell) + rowCells.filter { it.id != cell.id }.shuffled().take(2)).shuffled()
    }

    // Animated guide pulse + finger tracing canvas state
    val infinite = rememberInfiniteTransition(label = "guide_pulse")
    val pulseScale by infinite.animateFloat(
        initialValue = if (reducedMotion) 1f else 0.96f,
        targetValue = if (reducedMotion) 1f else 1.04f,
        animationSpec = infiniteRepeatable(tween(1100), RepeatMode.Reverse),
        label = "pulse"
    )
    val strokes = remember(cell.id) { mutableStateListOf<List<Offset>>() }
    val currentStroke = remember(cell.id) { mutableStateListOf<Offset>() }
    var isMerged by remember(cell.id) { mutableStateOf(false) }
    var traceMessage by remember(cell.id) { mutableStateOf(config.traceHintLabel) }

    val letterAlpha by animateFloatAsState(
        targetValue = if (isMerged) 1f else 0.24f,
        animationSpec = tween(400),
        label = "trace_alpha"
    )
    val strokeAlpha by animateFloatAsState(
        targetValue = if (isMerged) 0.18f else 1f,
        animationSpec = tween(400),
        label = "stroke_alpha"
    )

    LaunchedEffect(isMerged) {
        if (isMerged) {
            delay(900)
            strokes.clear()
            currentStroke.clear()
            isMerged = false
            onAdvanceNextCell()
        }
    }

    DisposableEffect(speechRecognizer, cell.id) {
        speechRecognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                speechResultMessage = "🎙️ Listening (${config.sttLocale})... say \"${cell.combined}\"!"
            }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() { isListening = false }
            override fun onError(error: Int) {
                isListening = false
                speechSuccess = false
                onPlayError()
                speechResultMessage = "Didn't catch that clearly (code $error). Try again or use Touch Check below."
            }
            override fun onResults(results: Bundle?) {
                isListening = false
                val candidates = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION).orEmpty()
                if (candidates.isEmpty()) {
                    speechSuccess = false
                    onPlayError()
                    speechResultMessage = "No speech detected. Tap Speak again or try Touch Check!"
                    return
                }
                val matched = BarakhadiEngine.isRecognizedMatch(cell.combined, candidates, cell.phoneticHint)
                val heardPreview = candidates.firstOrNull().orEmpty()
                if (matched) {
                    speechSuccess = true
                    onPlaySuccess()
                    onPracticeCompleted(cell)
                    speechResultMessage = "✅ Great! Buddy heard \"$heardPreview\" — matched \"${cell.combined}\"! +1⭐"
                } else {
                    speechSuccess = false
                    onPlayError()
                    speechResultMessage = "Buddy heard \"$heardPreview\" instead of \"${cell.combined}\". Listen and try once more!"
                }
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        onDispose { speechRecognizer?.stopListening() }
    }

    DisposableEffect(Unit) {
        onDispose { speechRecognizer?.destroy() }
    }

    fun startSingleSpeechCheck() {
        if (!recognitionAvailable || speechRecognizer == null) {
            speechSuccess = false
            speechResultMessage = "Speech recognition is unavailable on this device — use the Touch Check below!"
            return
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, config.sttLocale)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5)
        }
        isListening = true
        runCatching { speechRecognizer.startListening(intent) }.onFailure {
            isListening = false
            speechSuccess = false
            speechResultMessage = "Could not start microphone — use Touch Check below!"
        }
    }

    val micLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) startSingleSpeechCheck()
        else {
            speechSuccess = false
            speechResultMessage = "Microphone permission declined — please use the Touch Check below!"
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Big Letter + Word Example Card
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = config.containerColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color.White,
                        modifier = Modifier.size(88.dp).clickable { onSpeak(cell.combined, config.langCode, cell.phoneticHint) }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = cell.combined,
                                fontSize = 46.sp,
                                fontWeight = FontWeight.Bold,
                                color = config.accentColor,
                                modifier = Modifier.graphicsLayer { scaleX = pulseScale; scaleY = pulseScale }
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            "${cell.consonant} + ${cell.vowelSwar} = ${cell.combined}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A2234)
                        )
                        Text("Sound: \"${cell.phoneticHint}\"", style = MaterialTheme.typography.bodyMedium, color = Color(0xFF3E4A66))
                        Button(
                            onClick = { onSpeak(cell.combined, config.langCode, cell.phoneticHint) },
                            colors = ButtonDefaults.buttonColors(containerColor = config.accentColor),
                            modifier = Modifier.testTag("${config.testTagPrefix}_hear_letter_btn")
                        ) {
                            Text("🔊 Buddy: Hear \"${cell.combined}\"")
                        }
                    }
                }

                // Authentic Word Example OR clean fallback
                Surface(shape = RoundedCornerShape(14.dp), color = Color.White, modifier = Modifier.fillMaxWidth()) {
                    val ex = cell.wordExample
                    if (ex != null) {
                        Row(
                            modifier = Modifier.fillMaxWidth().clickable {
                                onSpeak("${cell.combined} — ${ex.word}", config.langCode, "${cell.phoneticHint}, ${ex.transliteration}")
                            }.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(ex.emoji, fontSize = 32.sp)
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${cell.combined} – ${ex.word}", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                Text("${ex.transliteration} • ${ex.meaning}", style = MaterialTheme.typography.bodySmall, color = Color(0xFF4F5A75))
                            }
                            Text("🔊", fontSize = 20.sp)
                        }
                    } else {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("✨ ${config.practiceThisSoundLabel} (${cell.combined})", style = MaterialTheme.typography.bodyMedium, color = Color(0xFF4F5A75))
                        }
                    }
                }
            }
        }

        // Repeat-After-Buddy Speaking Activity + Touch Alternative
        Card(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("🎤 Repeat after Buddy", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = { onSpeak(cell.combined, config.langCode, cell.phoneticHint) },
                        modifier = Modifier.weight(1f)
                    ) { Text("1. Listen") }
                    Button(
                        onClick = {
                            if (isListening) {
                                speechRecognizer?.stopListening()
                                isListening = false
                            } else {
                                val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
                                if (granted) startSingleSpeechCheck()
                                else micLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = config.accentColor),
                        modifier = Modifier.weight(1.2f).testTag("${config.testTagPrefix}_speak_btn")
                    ) {
                        Icon(if (isListening) Icons.Default.Stop else Icons.Default.Mic, contentDescription = "Repeat after Buddy")
                        Spacer(Modifier.width(4.dp))
                        Text(if (isListening) "Stop" else "2. Speak \"${cell.combined}\"")
                    }
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = when (speechSuccess) {
                        true -> SuccessGreen.copy(alpha = 0.14f)
                        false -> ErrorRed.copy(alpha = 0.12f)
                        null -> MaterialTheme.colorScheme.surfaceVariant
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(speechResultMessage, modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodyMedium)
                }

                Text("👆 Touch Alternative: Tap the letter you just heard!", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    touchOptions.forEach { opt ->
                        FilledTonalButton(
                            onClick = {
                                if (opt.id == cell.id) {
                                    speechSuccess = true
                                    onPlaySuccess()
                                    onPracticeCompleted(cell)
                                    onSpeak(cell.combined, config.langCode, cell.phoneticHint)
                                    speechResultMessage = "✅ Matched \"${cell.combined}\"! +1⭐"
                                } else {
                                    speechSuccess = false
                                    onPlayError()
                                    speechResultMessage = "That was \"${opt.combined}\" (${opt.phoneticHint}). Tap \"${cell.combined}\"!"
                                }
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(opt.combined, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Animated Tracing & Writing Practice (Merge on Done -> Next)
        Card(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("✏️ Tracing & Writing Practice: ${cell.combined}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    if (isMerged) "✨ Merged! Great writing \"${cell.combined}\"!" else traceMessage,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isMerged) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = if (isMerged) FontWeight.Bold else FontWeight.Normal
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(if (isMerged) Color(0xFFE8F5E9) else MaterialTheme.colorScheme.surfaceVariant)
                        .pointerInput(cell.id, isMerged) {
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
                        text = cell.combined,
                        fontSize = 128.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = config.accentColor.copy(alpha = letterAlpha),
                        modifier = Modifier.graphicsLayer {
                            scaleX = if (!isMerged && strokes.isEmpty()) pulseScale else 1f
                            scaleY = if (!isMerged && strokes.isEmpty()) pulseScale else 1f
                        }
                    )
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val drawPathFn: (List<Offset>) -> Unit = { pts ->
                            if (pts.size > 1) {
                                val path = Path().apply {
                                    moveTo(pts.first().x, pts.first().y)
                                    pts.drop(1).forEach { lineTo(it.x, it.y) }
                                }
                                drawPath(
                                    path = path,
                                    color = (if (isMerged) SuccessGreen else config.accentColor).copy(alpha = strokeAlpha),
                                    style = Stroke(width = if (isMerged) 20f else 15f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                                )
                            } else if (pts.size == 1) {
                                drawCircle(config.accentColor.copy(alpha = strokeAlpha), 8f, pts.first())
                            }
                        }
                        strokes.forEach(drawPathFn)
                        drawPathFn(currentStroke)
                    }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = {
                            strokes.clear()
                            currentStroke.clear()
                            isMerged = false
                            traceMessage = config.traceHintLabel
                        },
                        enabled = !isMerged,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Clear")
                    }
                    Button(
                        onClick = {
                            if (strokes.isEmpty() && currentStroke.isEmpty()) {
                                traceMessage = "Draw on '${cell.combined}' with your finger first!"
                            } else if (!isMerged) {
                                isMerged = true
                                onPlaySuccess()
                                onPracticeCompleted(cell)
                                onSpeak(cell.combined, config.langCode, cell.phoneticHint)
                            }
                        },
                        enabled = !isMerged,
                        colors = ButtonDefaults.buttonColors(containerColor = config.accentColor),
                        modifier = Modifier.weight(1.3f).testTag("${config.testTagPrefix}_trace_done_btn")
                    ) { Text("✓ Done & Next") }
                }
            }
        }
    }
}
