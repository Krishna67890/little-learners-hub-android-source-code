package com.example.littlelearners.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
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
import com.example.littlelearners.audio.TtsLanguageStatus
import com.example.littlelearners.data.LanguageAcademyData
import com.example.littlelearners.data.LanguageWordItem
import com.example.littlelearners.ui.components.BuddyTipBanner
import com.example.littlelearners.ui.theme.ColorLanguages
import com.example.littlelearners.ui.theme.ErrorRed
import com.example.littlelearners.ui.theme.PastelMint
import com.example.littlelearners.ui.theme.PastelSunshine
import com.example.littlelearners.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LanguageAcademyScreen(
    initialLang: String = "en",
    ttsStatus: TtsLanguageStatus = TtsLanguageStatus(),
    onOpenTtsInstaller: () -> Unit = {},
    onSpeak: (text: String, lang: String, phoneticFallback: String?) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onMilestone: () -> Unit
) {
    var activeLang by remember { mutableStateOf(initialLang) }
    var englishSubTab by remember { mutableStateOf("Phonics") }
    var hindiSubTab by remember { mutableStateOf("स्वर") }
    var marathiSubTab by remember { mutableStateOf("स्वर") }
    var selectedConsonantIdx by remember(activeLang) { mutableIntStateOf(0) }
    val customWordParts = remember(activeLang) { mutableStateListOf<Pair<String, String>>() }

    var quizIndex by remember(activeLang) { mutableIntStateOf(0) }
    var quizFeedback by remember(activeLang, quizIndex) { mutableStateOf<Pair<Boolean, String>?>(null) }

    val hindiTabs = listOf("स्वर (13)", "व्यंजन (36)", "मात्राएँ & बारहखड़ी", "शब्द रचना", "वाक्य & शब्दकोश", "कविता")
    val marathiTabs = listOf("स्वर (14)", "व्यंजन (34)", "बाराखडी & जोडाक्षरे", "शब्द रचना", "वाक्ये व शब्दसंग्रह", "कविता व गोष्टी")

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = ColorLanguages)) {
                Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("🗣️ Language Academy", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                    Text(
                        "Advanced English, हिन्दी (Hindi) & मराठी (Marathi): Complete Varnamala, Barakhadi builder, Word formation, Sentences, Rhymes & Quizzes!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                }
            }
        }

        // Voice readiness notice + phonetic assurance
        if (activeLang != "en") {
            val nativeReady = if (activeLang == "hi") ttsStatus.hindiNativeReady else (ttsStatus.marathiNativeReady || ttsStatus.hindiNativeReady)
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (nativeReady) PastelMint else PastelSunshine,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (nativeReady) {
                                    "🔊 Native Devanagari Voice Active"
                                } else {
                                    "🔊 Clear Phonetic Audio Active"
                                },
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1E2B22)
                            )
                            Text(
                                text = if (nativeReady) {
                                    "Tap any letter, barakhadi, or sentence to hear native pronunciation."
                                } else {
                                    "Audio works automatically via phonetic speech. Install Android Hindi/Marathi voice pack for native accent."
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF2B3A2F)
                            )
                        }
                        if (!nativeReady) {
                            OutlinedButton(onClick = onOpenTtsInstaller) {
                                Text("Voice Pack")
                            }
                        }
                    }
                }
            }
        }

        item {
            BuddyTipBanner(
                message = when (activeLang) {
                    "hi" -> "किसी भी हिन्दी स्वर, व्यंजन, मात्रा या शब्द पर टैप करें और तुरंत उच्चारण सुनें!"
                    "mr" -> "मराठी स्वर, व्यंजन, बाराखडी किंवा शब्द रचनेवर टॅप करा आणि लगेच ऐका!"
                    else -> "Tap any card to hear English phonics, vocabulary, and everyday sentences!"
                },
                onSpeak = {
                    when (activeLang) {
                        "hi" -> onSpeak("नमस्ते! हिन्दी सीखने के लिए अक्षर दबाएं।", "hi", "Namaste! Tap any Hindi letter to listen.")
                        "mr" -> onSpeak("नमस्कार! मराठी शिकण्यासाठी अक्षर दाबा.", "mr", "Namaskaar! Tap any Marathi letter to listen.")
                        else -> onSpeak("Hello! Tap any card to practice English!", "en", null)
                    }
                }
            )
        }

        // Language Switcher
        item {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                listOf("en" to "English", "hi" to "हिन्दी", "mr" to "मराठी").forEachIndexed { idx, (code, label) ->
                    SegmentedButton(
                        selected = activeLang == code,
                        onClick = { activeLang = code },
                        shape = SegmentedButtonDefaults.itemShape(idx, 3),
                        modifier = Modifier.testTag("lang_acad_$code")
                    ) { Text(label) }
                }
            }
        }

        when (activeLang) {
            "en" -> {
                item {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        LanguageAcademyData.englishCategories.keys.forEach { cat ->
                            FilterChip(
                                selected = englishSubTab == cat,
                                onClick = { englishSubTab = cat },
                                label = { Text(cat) }
                            )
                        }
                    }
                }
                item {
                    val items = LanguageAcademyData.englishCategories[englishSubTab].orEmpty()
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items.forEach { item ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.surface,
                                tonalElevation = 2.dp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onSpeak(item.pronunciationHint, "en", item.phoneticSpeech) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(item.emoji, fontSize = 32.sp)
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("${item.glyph} — ${item.word}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                        Text(item.meaning, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Text("🔊", fontSize = 20.sp)
                                }
                            }
                        }
                    }
                }
            }
            "hi" -> {
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(hindiTabs) { tab ->
                            val key = tab.substringBefore(" ")
                            val selected = hindiSubTab.startsWith(key)
                            FilterChip(
                                selected = selected,
                                onClick = { hindiSubTab = tab },
                                label = { Text(tab) },
                                modifier = Modifier.testTag("hi_tab_$key")
                            )
                        }
                    }
                }
                when {
                    hindiSubTab.startsWith("स्वर") -> item {
                        DevanagariLetterGrid(
                            items = LanguageAcademyData.hindiSwar,
                            lang = "hi",
                            onSpeak = onSpeak
                        )
                    }
                    hindiSubTab.startsWith("व्यंजन") -> item {
                        DevanagariLetterGrid(
                            items = LanguageAcademyData.hindiVyanjan,
                            lang = "hi",
                            onSpeak = onSpeak
                        )
                    }
                    hindiSubTab.startsWith("मात्राएँ") -> item {
                        InteractiveBarakhadiSection(
                            isMarathi = false,
                            selectedConsonantIdx = selectedConsonantIdx,
                            onSelectConsonant = { selectedConsonantIdx = it },
                            onSpeak = onSpeak
                        )
                    }
                    hindiSubTab.startsWith("शब्द") -> item {
                        WordBuilderSection(
                            lang = "hi",
                            presets = LanguageAcademyData.hindiWordBuilders,
                            customParts = customWordParts,
                            onAddPart = { g, p -> if (customWordParts.size < 4) customWordParts.add(g to p) },
                            onClearCustom = { customWordParts.clear() },
                            onSpeak = onSpeak,
                            onPlaySuccess = onPlaySuccess
                        )
                    }
                    hindiSubTab.startsWith("वाक्य") -> item {
                        VocabularySentencesSection(
                            lang = "hi",
                            items = LanguageAcademyData.hindiSentencesAndVocab,
                            onSpeak = onSpeak
                        )
                    }
                    else -> item {
                        RhymesStoriesSection(
                            lang = "hi",
                            items = LanguageAcademyData.hindiRhymes,
                            onSpeak = onSpeak
                        )
                    }
                }
            }
            else -> {
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(marathiTabs) { tab ->
                            val key = tab.substringBefore(" ")
                            val selected = marathiSubTab.startsWith(key)
                            FilterChip(
                                selected = selected,
                                onClick = { marathiSubTab = tab },
                                label = { Text(tab) },
                                modifier = Modifier.testTag("mr_tab_$key")
                            )
                        }
                    }
                }
                when {
                    marathiSubTab.startsWith("स्वर") -> item {
                        DevanagariLetterGrid(
                            items = LanguageAcademyData.marathiSwar,
                            lang = "mr",
                            onSpeak = onSpeak
                        )
                    }
                    marathiSubTab.startsWith("व्यंजन") -> item {
                        DevanagariLetterGrid(
                            items = LanguageAcademyData.marathiVyanjan,
                            lang = "mr",
                            onSpeak = onSpeak
                        )
                    }
                    marathiSubTab.startsWith("बाराखडी") -> item {
                        InteractiveBarakhadiSection(
                            isMarathi = true,
                            selectedConsonantIdx = selectedConsonantIdx,
                            onSelectConsonant = { selectedConsonantIdx = it },
                            onSpeak = onSpeak
                        )
                    }
                    marathiSubTab.startsWith("शब्द") -> item {
                        WordBuilderSection(
                            lang = "mr",
                            presets = LanguageAcademyData.marathiWordBuilders,
                            customParts = customWordParts,
                            onAddPart = { g, p -> if (customWordParts.size < 4) customWordParts.add(g to p) },
                            onClearCustom = { customWordParts.clear() },
                            onSpeak = onSpeak,
                            onPlaySuccess = onPlaySuccess
                        )
                    }
                    marathiSubTab.startsWith("वाक्ये") -> item {
                        VocabularySentencesSection(
                            lang = "mr",
                            items = LanguageAcademyData.marathiSentencesAndVocab,
                            onSpeak = onSpeak
                        )
                    }
                    else -> item {
                        RhymesStoriesSection(
                            lang = "mr",
                            items = LanguageAcademyData.marathiRhymes,
                            onSpeak = onSpeak
                        )
                    }
                }
            }
        }

        // Interactive Word Recognition Exercise
        item {
            val exercises = LanguageAcademyData.languageExercises[activeLang].orEmpty()
            val ex = exercises.getOrNull(quizIndex % exercises.size.coerceAtLeast(1))
            if (ex != null) {
                Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            when (activeLang) {
                                "hi" -> "🎯 हिन्दी अभ्यास प्रश्न"
                                "mr" -> "🎯 मराठी सराव प्रश्न"
                                else -> "🎯 Language Recognition Exercise"
                            },
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(ex.prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        OutlinedButton(onClick = { onSpeak(ex.speakText, activeLang, ex.phoneticSpeech) }) {
                            Text("🔊 Listen Answer Sound")
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            ex.options.forEach { opt ->
                                Button(
                                    onClick = {
                                        val ok = opt == ex.correctOption
                                        if (ok) {
                                            onPlaySuccess()
                                            onSpeak(ex.speakText, activeLang, ex.phoneticSpeech)
                                            onMilestone()
                                            quizFeedback = true to "Wonderful! $opt is correct!"
                                        } else {
                                            onPlayError()
                                            quizFeedback = false to "Nice try! Pick ${ex.correctOption}."
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = ColorLanguages),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(opt, maxLines = 1)
                                }
                            }
                        }
                        quizFeedback?.let { (ok, msg) ->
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
                                    Text(msg, modifier = Modifier.weight(1f))
                                    OutlinedButton(onClick = { quizIndex++ }) { Text("Next →") }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DevanagariLetterGrid(
    items: List<LanguageWordItem>,
    lang: String,
    onSpeak: (text: String, lang: String, phoneticFallback: String?) -> Unit
) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items.forEach { item ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp,
                modifier = Modifier
                    .width(164.dp)
                    .clickable { onSpeak(item.pronunciationHint, lang, item.phoneticSpeech) }
            ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(item.glyph, fontSize = 30.sp, fontWeight = FontWeight.Bold, color = ColorLanguages)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("${item.emoji} ${item.word}", fontWeight = FontWeight.Bold, maxLines = 1)
                        Text("${item.transliteration} • ${item.meaning}", style = MaterialTheme.typography.labelSmall, maxLines = 2)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun InteractiveBarakhadiSection(
    isMarathi: Boolean,
    selectedConsonantIdx: Int,
    onSelectConsonant: (Int) -> Unit,
    onSpeak: (text: String, lang: String, phoneticFallback: String?) -> Unit
) {
    val consonants = LanguageAcademyData.barakhadiBaseConsonants
    val (baseGlyph, basePhonetic) = consonants[selectedConsonantIdx % consonants.size]
    val lang = if (isMarathi) "mr" else "hi"

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            if (isMarathi) "मुळाक्षर निवडा (Pick Consonant for Barakhadi):" else "व्यंजन चुनें (Pick Consonant for Barakhadi):",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(consonants.size) { idx ->
                val (glyph, _) = consonants[idx]
                FilterChip(
                    selected = selectedConsonantIdx % consonants.size == idx,
                    onClick = { onSelectConsonant(idx) },
                    label = { Text(glyph, fontSize = 18.sp, fontWeight = FontWeight.Bold) }
                )
            }
        }

        Card(shape = RoundedCornerShape(18.dp)) {
            Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        if (isMarathi) "$baseGlyph ची संपूर्ण बाराखडी" else "$baseGlyph की पूरी बारहखड़ी / मात्राएँ",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    OutlinedButton(onClick = {
                        val allForms = LanguageAcademyData.matraSpecs.joinToString(", ") { "$baseGlyph${it.sign}" }
                        val allPhonetic = LanguageAcademyData.matraSpecs.joinToString(", ") { "$basePhonetic${it.phoneticSuffix}" }
                        onSpeak(allForms, lang, allPhonetic)
                    }) {
                        Text("🔊 Hear All")
                    }
                }

                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    LanguageAcademyData.matraSpecs.forEach { spec ->
                        val combined = "$baseGlyph${spec.sign}"
                        val phonetic = "$basePhonetic${spec.phoneticSuffix}"
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = PastelMint,
                            modifier = Modifier.clickable { onSpeak(combined, lang, phonetic) }
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(combined, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF173B2D))
                                Text(phonetic, style = MaterialTheme.typography.labelSmall, color = Color(0xFF285543))
                            }
                        }
                    }
                }
            }
        }

        if (isMarathi) {
            Card(shape = RoundedCornerShape(18.dp)) {
                Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("जोडाक्षरे (Conjunct Letters)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    LanguageAcademyData.conjunctLetters.forEach { conj ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth().clickable {
                                onSpeak(conj.pronunciationHint, "mr", conj.phoneticSpeech)
                            }
                        ) {
                            Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text(conj.glyph, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = ColorLanguages)
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("${conj.word} (${conj.transliteration})", fontWeight = FontWeight.Bold)
                                    Text(conj.meaning, style = MaterialTheme.typography.labelSmall)
                                }
                                Text("🔊")
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordBuilderSection(
    lang: String,
    presets: List<com.example.littlelearners.data.WordBuilderItem>,
    customParts: List<Pair<String, String>>,
    onAddPart: (String, String) -> Unit,
    onClearCustom: () -> Unit,
    onSpeak: (text: String, lang: String, phoneticFallback: String?) -> Unit,
    onPlaySuccess: () -> Unit
) {
    val aksharaTiles = listOf(
        "क" to "ka", "म" to "ma", "ल" to "la", "घ" to "gha",
        "र" to "ra", "न" to "na", "पा" to "paa", "शा" to "shaa",
        "ळा" to "laa", "आ" to "aa", "ई" to "ee", "स" to "sa"
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            if (lang == "mr") "शब्द रचना (Tap words to hear syllable breakdown):" else "शब्द रचना (Tap words to hear syllable breakdown):",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        presets.forEach { item ->
            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().clickable {
                    onPlaySuccess()
                    onSpeak(item.word, lang, item.phoneticSpeech)
                }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(item.emoji, fontSize = 30.sp)
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "${item.parts.joinToString(" + ")} = ${item.word}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = ColorLanguages
                        )
                        Text("${item.transliteration} • ${item.meaning}", style = MaterialTheme.typography.bodySmall)
                    }
                    Text("🔊", fontSize = 20.sp)
                }
            }
        }

        Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
            Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("🧩 Combine Aksharas Yourself!", fontWeight = FontWeight.Bold)
                val builtWord = customParts.joinToString("") { it.first }
                val builtPhonetic = customParts.joinToString(" ") { it.second }
                Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surface, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = if (builtWord.isEmpty()) "Tap tiles below to build a word..." else "${customParts.joinToString(" + ") { it.first }} = $builtWord",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(12.dp)
                    )
                }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    aksharaTiles.forEach { (g, p) ->
                        OutlinedButton(onClick = { onAddPart(g, p) }) {
                            Text(g, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onClearCustom, modifier = Modifier.weight(1f)) { Text("Clear") }
                    Button(
                        onClick = {
                            if (builtWord.isNotEmpty()) {
                                onSpeak(builtWord, lang, builtPhonetic)
                            }
                        },
                        enabled = builtWord.isNotEmpty(),
                        modifier = Modifier.weight(1f)
                    ) { Text("🔊 Hear Word") }
                }
            }
        }
    }
}

@Composable
private fun VocabularySentencesSection(
    lang: String,
    items: List<com.example.littlelearners.data.LanguageSentenceItem>,
    onSpeak: (text: String, lang: String, phoneticFallback: String?) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items.forEach { entry ->
            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().clickable {
                    onSpeak(entry.nativeText, lang, entry.phoneticSpeech)
                }
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(entry.emoji, fontSize = 28.sp)
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(entry.category, style = MaterialTheme.typography.labelSmall, color = ColorLanguages, fontWeight = FontWeight.Bold)
                        Text(entry.nativeText, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("${entry.transliteration} — ${entry.meaning}", style = MaterialTheme.typography.bodySmall)
                    }
                    Text("🔊", fontSize = 20.sp)
                }
            }
        }
    }
}

@Composable
private fun RhymesStoriesSection(
    lang: String,
    items: List<com.example.littlelearners.data.RegionalRhymeOrStory>,
    onSpeak: (text: String, lang: String, phoneticFallback: String?) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items.forEach { item ->
            Card(shape = RoundedCornerShape(18.dp)) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(item.emoji, fontSize = 32.sp)
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(item.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(item.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    item.lines.forEach { line ->
                        Text(line, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                    }
                    Button(
                        onClick = { onSpeak(item.lines.joinToString(" "), lang, item.phoneticSpeech) },
                        colors = ButtonDefaults.buttonColors(containerColor = ColorLanguages)
                    ) {
                        Text("🔊 Listen")
                    }
                }
            }
        }
    }
}
