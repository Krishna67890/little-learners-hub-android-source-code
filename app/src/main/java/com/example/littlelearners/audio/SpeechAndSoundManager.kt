package com.example.littlelearners.audio

import android.content.Context
import android.content.Intent
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

data class TtsLanguageStatus(
    val hindiNativeReady: Boolean = false,
    val marathiNativeReady: Boolean = false
)

class SpeechAndSoundManager(context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false
    private var toneGenerator: ToneGenerator? = null
    private val mainHandler = Handler(Looper.getMainLooper())

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _ttsLanguageStatus = MutableStateFlow(TtsLanguageStatus())
    val ttsLanguageStatus: StateFlow<TtsLanguageStatus> = _ttsLanguageStatus.asStateFlow()

    var soundEnabled: Boolean = true

    init {
        try {
            toneGenerator = ToneGenerator(AudioManager.STREAM_MUSIC, 65)
        } catch (_: Exception) {
            toneGenerator = null
        }

        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                isReady = true
                refreshLanguageStatus()
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        mainHandler.post { _isSpeaking.value = true }
                    }

                    override fun onDone(utteranceId: String?) {
                        mainHandler.post { _isSpeaking.value = false }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        mainHandler.post { _isSpeaking.value = false }
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        mainHandler.post { _isSpeaking.value = false }
                    }
                })
            }
        }
    }

    fun refreshLanguageStatus() {
        if (!isReady) return
        val hiLocale = Locale.Builder().setLanguage("hi").setRegion("IN").build()
        val mrLocale = Locale.Builder().setLanguage("mr").setRegion("IN").build()
        val hiReady = (tts?.isLanguageAvailable(hiLocale) ?: TextToSpeech.LANG_NOT_SUPPORTED) >= TextToSpeech.LANG_AVAILABLE ||
            hasVoiceForLanguage("hi")
        val mrReady = (tts?.isLanguageAvailable(mrLocale) ?: TextToSpeech.LANG_NOT_SUPPORTED) >= TextToSpeech.LANG_AVAILABLE ||
            hasVoiceForLanguage("mr")
        _ttsLanguageStatus.value = TtsLanguageStatus(hindiNativeReady = hiReady, marathiNativeReady = mrReady)
    }

    private fun hasVoiceForLanguage(langCode: String): Boolean {
        return try {
            tts?.voices?.any { it.locale?.language == langCode && !it.isNetworkConnectionRequired } == true ||
                tts?.voices?.any { it.locale?.language == langCode } == true
        } catch (_: Exception) {
            false
        }
    }

    fun openInstallTtsData(context: Context): Boolean {
        return try {
            val intent = Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            false
        }
    }

    fun speak(
        text: String,
        languageCode: String = "en",
        rate: Float = 0.9f,
        pitch: Float = 1.0f,
        phoneticFallback: String? = null,
        onComplete: (() -> Unit)? = null
    ) {
        if (!soundEnabled || text.isBlank()) {
            onComplete?.invoke()
            return
        }
        if (!isReady) {
            onComplete?.invoke()
            return
        }

        val hiLocale = Locale.Builder().setLanguage("hi").setRegion("IN").build()
        val mrLocale = Locale.Builder().setLanguage("mr").setRegion("IN").build()

        val hiOk = (tts?.isLanguageAvailable(hiLocale) ?: TextToSpeech.LANG_NOT_SUPPORTED) >= TextToSpeech.LANG_AVAILABLE ||
            hasVoiceForLanguage("hi")
        val mrOk = (tts?.isLanguageAvailable(mrLocale) ?: TextToSpeech.LANG_NOT_SUPPORTED) >= TextToSpeech.LANG_AVAILABLE ||
            hasVoiceForLanguage("mr")

        val (targetLocale, targetVoice, textToSpeak) = when (languageCode) {
            "hi" -> {
                if (hiOk) Triple(hiLocale, findBestVoice("hi"), text)
                else Triple(Locale.US, findBestVoice("en"), phoneticFallback ?: devanagariToPhonetic(text, "hi"))
            }
            "mr" -> {
                when {
                    mrOk -> Triple(mrLocale, findBestVoice("mr"), text)
                    hiOk -> Triple(hiLocale, findBestVoice("hi"), text)
                    else -> Triple(Locale.US, findBestVoice("en"), phoneticFallback ?: devanagariToPhonetic(text, "mr"))
                }
            }
            else -> Triple(Locale.US, findBestVoice("en"), text)
        }

        tts?.language = targetLocale
        if (targetVoice != null) {
            try {
                tts?.voice = targetVoice
            } catch (_: Exception) {
            }
        }
        tts?.setSpeechRate(rate.coerceIn(0.4f, 2.0f))
        tts?.setPitch(pitch.coerceIn(0.5f, 2.0f))

        val utteranceId = UUID.randomUUID().toString()
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(id: String?) {
                mainHandler.post { _isSpeaking.value = true }
            }

            override fun onDone(id: String?) {
                mainHandler.post {
                    _isSpeaking.value = false
                    if (id == utteranceId) onComplete?.invoke()
                }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(id: String?) {
                mainHandler.post {
                    _isSpeaking.value = false
                    if (id == utteranceId) onComplete?.invoke()
                }
            }

            override fun onError(id: String?, errorCode: Int) {
                mainHandler.post {
                    _isSpeaking.value = false
                    if (id == utteranceId) onComplete?.invoke()
                }
            }
        })

        _isSpeaking.value = true
        tts?.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    private fun findBestVoice(langCode: String): android.speech.tts.Voice? {
        return try {
            val voices = tts?.voices ?: return null
            voices.firstOrNull { it.locale?.language == langCode && it.locale?.country == "IN" && !it.isNetworkConnectionRequired }
                ?: voices.firstOrNull { it.locale?.language == langCode && !it.isNetworkConnectionRequired }
                ?: voices.firstOrNull { it.locale?.language == langCode }
        } catch (_: Exception) {
            null
        }
    }

    fun stopSpeaking() {
        tts?.stop()
        _isSpeaking.value = false
    }

    fun playSuccessTone() {
        if (!soundEnabled) return
        try {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_ACK, 180)
        } catch (_: Exception) {
        }
    }

    fun playErrorTone() {
        if (!soundEnabled) return
        try {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_NACK, 200)
        } catch (_: Exception) {
        }
    }

    fun playTapTone() {
        if (!soundEnabled) return
        try {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_BEEP, 70)
        } catch (_: Exception) {
        }
    }

    fun release() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        toneGenerator?.release()
        toneGenerator = null
    }

    companion object {
        private val consonants = mapOf(
            'क' to "k", 'ख' to "kh", 'ग' to "g", 'घ' to "gh", 'ङ' to "ng",
            'च' to "ch", 'छ' to "chh", 'ज' to "j", 'झ' to "jh", 'ञ' to "ny",
            'ट' to "t", 'ठ' to "th", 'ड' to "d", 'ढ' to "dh", 'ण' to "n",
            'त' to "t", 'थ' to "th", 'द' to "d", 'ध' to "dh", 'न' to "n",
            'प' to "p", 'फ' to "ph", 'ब' to "b", 'भ' to "bh", 'म' to "m",
            'य' to "y", 'र' to "r", 'ल' to "l", 'व' to "v", 'श' to "sh",
            'ष' to "sh", 'स' to "s", 'ह' to "h", 'ळ' to "l",
            'क़' to "q", 'ख़' to "kh", 'ग़' to "gh", 'ज़' to "z", 'ड़' to "d", 'ढ़' to "dh", 'फ़' to "f"
        )
        private val standaloneVowels = mapOf(
            'अ' to "a", 'आ' to "aa", 'इ' to "i", 'ई' to "ee",
            'उ' to "u", 'ऊ' to "oo", 'ए' to "e",
            'ऐ' to "ai", 'ओ' to "o", 'औ' to "au", 'ऑ' to "aw", 'ॲ' to "ae"
        )
        private val matras = mapOf(
            'ा' to "aa", 'ि' to "i", 'ी' to "ee", 'ु' to "u", 'ू' to "oo",
            'े' to "e", 'ै' to "ai", 'ो' to "o", 'ौ' to "au",
            'ॉ' to "aw", 'ॅ' to "ae", '्' to ""
        )
        private val modifiers = mapOf(
            'ं' to "m", 'ँ' to "n", 'ः' to "ha"
        )
        private val digits = mapOf(
            '०' to "0", '१' to "1", '२' to "2", '३' to "3", '४' to "4",
            '५' to "5", '६' to "6", '७' to "7", '८' to "8", '९' to "9"
        )

        fun devanagariToPhonetic(input: String, languageCode: String = "hi"): String {
            if (input.none { it in '\u0900'..'\u097F' }) return input
            val sb = StringBuilder()
            var i = 0
            var wordSyllables = 0
            while (i < input.length) {
                val ch = input[i]
                // Match 3-char conjuncts first: क्ष, त्र, ज्ञ, श्र
                val tri = if (i + 2 < input.length) input.substring(i, i + 3) else ""
                val conjunctStem = when (tri) {
                    "क्ष" -> "ksh"
                    "त्र" -> "tr"
                    "ज्ञ" -> if (languageCode == "mr") "dny" else "gy"
                    "श्र" -> "shr"
                    else -> null
                }
                if (conjunctStem != null) {
                    val afterIdx = i + 3
                    val next = input.getOrNull(afterIdx)
                    val matraStr = when (next) {
                        'ृ' -> if (languageCode == "mr") "ru" else "ri"
                        in matras -> matras[next]
                        else -> null
                    }
                    if (matraStr != null) {
                        sb.append(conjunctStem).append(matraStr)
                        i += 4
                    } else {
                        val isEndOfWord = next == null || next.isWhitespace() || next in ",.!?;:।-–—"
                        val hasModifierNext = next != null && next in modifiers
                        sb.append(conjunctStem).append(
                            if (isEndOfWord && wordSyllables > 0 && !hasModifierNext) "" else "a"
                        )
                        i += 3
                    }
                    wordSyllables++
                    continue
                }

                when {
                    ch in digits -> sb.append(digits[ch])
                    ch == 'ऋ' -> {
                        sb.append(if (languageCode == "mr") "ru" else "ri")
                        wordSyllables++
                    }
                    ch in standaloneVowels -> {
                        sb.append(standaloneVowels[ch])
                        wordSyllables++
                    }
                    ch in consonants -> {
                        val base = consonants[ch].orEmpty()
                        val next = input.getOrNull(i + 1)
                        val matraStr = when (next) {
                            'ृ' -> if (languageCode == "mr") "ru" else "ri"
                            in matras -> matras[next]
                            else -> null
                        }
                        if (matraStr != null) {
                            sb.append(base).append(matraStr)
                            i++
                        } else {
                            val isEndOfWord = next == null || next.isWhitespace() || next in ",.!?;:।-–—"
                            val hasModifierNext = next != null && next in modifiers
                            sb.append(base).append(
                                if (isEndOfWord && wordSyllables > 0 && !hasModifierNext) "" else "a"
                            )
                        }
                        wordSyllables++
                    }
                    ch == 'ृ' -> sb.append(if (languageCode == "mr") "ru" else "ri")
                    ch in matras -> sb.append(matras[ch])
                    ch in modifiers -> sb.append(modifiers[ch])
                    ch == '।' -> {
                        sb.append(". ")
                        wordSyllables = 0
                    }
                    else -> {
                        sb.append(ch)
                        if (ch.isWhitespace() || ch in ",.!?;:-–—") {
                            wordSyllables = 0
                        }
                    }
                }
                i++
            }
            return sb.toString()
        }
    }
}
