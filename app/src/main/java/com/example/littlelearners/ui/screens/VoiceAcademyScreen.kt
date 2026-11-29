package com.example.littlelearners.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.littlelearners.ui.components.BuddyTipBanner
import com.example.littlelearners.ui.theme.ColorVoice
import com.example.littlelearners.ui.theme.PastelLavender
import com.example.littlelearners.ui.theme.SuccessGreen

private data class VoicePromptItem(
    val display: String,
    val speakPhrase: String,
    val emoji: String,
    val languageCode: String
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VoiceAcademyScreen(
    onSpeak: (text: String, lang: String) -> Unit,
    onPlaySuccess: () -> Unit,
    onMilestone: () -> Unit
) {
    val context = LocalContext.current
    var selectedLang by remember { mutableStateOf("en") }
    var promptIndex by remember(selectedLang) { mutableIntStateOf(0) }
    var isListening by remember { mutableStateOf(false) }
    var statusMessage by remember { mutableStateOf("Tap Listen first, then tap Speak or Practice!") }
    var recognizedText by remember { mutableStateOf("") }

    val prompts = remember(selectedLang) {
        when (selectedLang) {
            "hi" -> listOf(
                VoicePromptItem("अ — अनार", "अनार", "🍎", "hi"),
                VoicePromptItem("आ — आम", "आम", "🥭", "hi"),
                VoicePromptItem("एक (1)", "एक", "1️⃣", "hi"),
                VoicePromptItem("नमस्ते", "नमस्ते", "🙏", "hi")
            )
            "mr" -> listOf(
                VoicePromptItem("आ — आंबा", "आंबा", "🥭", "mr"),
                VoicePromptItem("म — मांजर", "मांजर", "🐱", "mr"),
                VoicePromptItem("एक (1)", "एक", "1️⃣", "mr"),
                VoicePromptItem("नमस्कार", "नमस्कार", "🙏", "mr")
            )
            else -> listOf(
                VoicePromptItem("A for Apple", "Apple", "🍎", "en"),
                VoicePromptItem("B for Ball", "Ball", "⚽", "en"),
                VoicePromptItem("Number Five", "Five", "5️⃣", "en"),
                VoicePromptItem("Hello Buddy", "Hello Buddy", "👋", "en"),
                VoicePromptItem("Thank You", "Thank you", "🌟", "en")
            )
        }
    }
    val currentPrompt = prompts[promptIndex % prompts.size]
    val recognitionAvailable = remember { SpeechRecognizer.isRecognitionAvailable(context) }

    val speechRecognizer = remember {
        if (recognitionAvailable) SpeechRecognizer.createSpeechRecognizer(context) else null
    }

    DisposableEffect(speechRecognizer) {
        speechRecognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                statusMessage = "Listening... say \"${currentPrompt.speakPhrase}\"!"
            }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() { isListening = false }
            override fun onError(error: Int) {
                isListening = false
                statusMessage = "Nice try! You can tap Listen or use 'I Practiced Aloud!' anytime."
            }
            override fun onResults(results: Bundle?) {
                isListening = false
                val heard = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull().orEmpty()
                recognizedText = heard
                onPlaySuccess()
                onMilestone()
                statusMessage = if (heard.isNotBlank()) {
                    "Great speaking! Buddy heard: \"$heard\" 🌟"
                } else {
                    "Wonderful effort! Keep practicing with Buddy! 🌟"
                }
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        onDispose {
            speechRecognizer?.destroy()
        }
    }

    fun startSingleSpeechCheck() {
        if (!recognitionAvailable || speechRecognizer == null) {
            statusMessage = "Voice recognition isn't available on this device—use 'I Practiced Aloud!' below."
            return
        }
        val localeTag = when (selectedLang) {
            "hi" -> "hi-IN"
            "mr" -> "mr-IN"
            else -> "en-US"
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, localeTag)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
        }
        isListening = true
        runCatching { speechRecognizer.startListening(intent) }.onFailure {
            isListening = false
            statusMessage = "Voice service busy—tap 'I Practiced Aloud!' to continue!"
        }
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            startSingleSpeechCheck()
        } else {
            statusMessage = "Microphone permission wasn't granted—no worries, tap 'I Practiced Aloud!' below!"
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = ColorVoice)) {
                Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("🎤 Voice Learning Academy", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                    Text(
                        "Listen, repeat words in English, Hindi, or Marathi — safe, gentle, and child-friendly!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                }
            }
        }

        item {
            BuddyTipBanner(
                message = "Buddy never records in the background. You can always use the button without the mic too!",
                onSpeak = { onSpeak("Tap Listen to hear the word, then repeat it aloud!", "en") }
            )
        }

        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("en" to "English", "hi" to "हिन्दी", "mr" to "मराठी").forEach { (code, label) ->
                    FilterChip(
                        selected = selectedLang == code,
                        onClick = {
                            selectedLang = code
                            recognizedText = ""
                        },
                        label = { Text(label) }
                    )
                }
            }
        }

        item {
            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = PastelLavender)) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(currentPrompt.emoji, fontSize = 62.sp)
                    Text(
                        currentPrompt.display,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1D1B38)
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(
                            onClick = { onSpeak(currentPrompt.speakPhrase, currentPrompt.languageCode) },
                            modifier = Modifier.testTag("voice_listen_btn")
                        ) {
                            Text("🔊 Listen")
                        }
                        Button(
                            onClick = {
                                if (isListening) {
                                    speechRecognizer?.stopListening()
                                    isListening = false
                                } else {
                                    val hasPerm = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.RECORD_AUDIO
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (hasPerm) {
                                        startSingleSpeechCheck()
                                    } else {
                                        micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                    }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = ColorVoice),
                            modifier = Modifier.testTag("voice_mic_btn")
                        ) {
                            Icon(if (isListening) Icons.Default.Stop else Icons.Default.Mic, contentDescription = "Voice practice")
                            Spacer(Modifier.width(6.dp))
                            Text(if (isListening) "Stop" else "Say It (Mic)")
                        }
                    }

                    // Non-voice child-safe alternative
                    Button(
                        onClick = {
                            onPlaySuccess()
                            onMilestone()
                            onSpeak("Awesome job practicing ${currentPrompt.speakPhrase}!", "en")
                            statusMessage = "Yay! You practiced \"${currentPrompt.speakPhrase}\" +1 Star ⭐"
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                        modifier = Modifier.fillMaxWidth().testTag("voice_nonvoice_practice_btn")
                    ) {
                        Text("🌟 I Practiced Aloud! (No-Mic Option)")
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(statusMessage, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                            if (recognizedText.isNotBlank()) {
                                Text("Heard: $recognizedText", style = MaterialTheme.typography.labelMedium, color = ColorVoice)
                            }
                        }
                    }

                    OutlinedButton(onClick = {
                        promptIndex++
                        recognizedText = ""
                        statusMessage = "Tap Listen first, then tap Speak or Practice!"
                    }) {
                        Text("Next Word →")
                    }
                }
            }
        }
    }
}
