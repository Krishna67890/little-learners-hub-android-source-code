package com.example.littlelearners.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.audio.TtsLanguageStatus
import com.example.littlelearners.data.BarakhadiEngine
import com.example.littlelearners.data.BarakhadiProgressState
import com.example.littlelearners.data.HindiBarakhadiData
import com.example.littlelearners.ui.components.BarakhadiConsonantGroupsSelector
import com.example.littlelearners.ui.components.BarakhadiExercisesAndGamesPanel
import com.example.littlelearners.ui.components.BarakhadiHeaderCard
import com.example.littlelearners.ui.components.BarakhadiLanguageConfig
import com.example.littlelearners.ui.components.BarakhadiLessonAndTracingPanel
import com.example.littlelearners.ui.components.BarakhadiRevisionPanel
import com.example.littlelearners.ui.components.BarakhadiRowGridCard

private enum class HindiBarakhadiTab(val label: String) {
    GRID("तालिका (Grid)"),
    LEARN("बोलो व लिखो"),
    GAMES("खेल व क्विज़"),
    REVISION("दोहराव")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HindiBarakhadiScreen(
    progressState: BarakhadiProgressState,
    ttsStatus: TtsLanguageStatus,
    reducedMotion: Boolean,
    onOpenTtsInstaller: () -> Unit,
    onSelectConsonant: (String) -> Unit,
    onPracticeCompleted: (cellId: String, consonant: String, stars: Int) -> Unit,
    onGameWin: (gameName: String, stars: Int) -> Unit,
    onSpeak: (text: String, lang: String, phoneticFallback: String?) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit
) {
    val config = remember {
        BarakhadiLanguageConfig(
            isMarathi = false,
            langCode = "hi",
            sttLocale = "hi-IN",
            pageTitle = "हिंदी बाराखड़ी (Hindi Barakhadi)",
            pageSubtitle = "क से ज्ञ + श्र • स्वर मात्राएँ, उच्चारण, लेखन व खेल",
            accentColor = Color(0xFFE65100),
            containerColor = Color(0xFFFFF3E0),
            practiceThisSoundLabel = "इस ध्वनि का अभ्यास करें",
            sanyuktSectionTitle = "संयुक्ताक्षर (क्ष, त्र, ज्ञ, श्र)",
            repeatPromptPrefix = "बडी के बाद बोलें:",
            traceHintLabel = "नीचे उंगली से अक्षर लिखें और Done दबाएँ!",
            testTagPrefix = "hi_bk"
        )
    }

    val allRows = remember { HindiBarakhadiData.allGeneratedRows() }
    val allConsonants = remember { HindiBarakhadiData.allConsonants }
    var activeTab by remember { mutableStateOf(HindiBarakhadiTab.GRID) }
    var selectedConsonant by remember(progressState.lastConsonant) {
        mutableStateOf(
            progressState.lastConsonant.takeIf { it in allRows } ?: "क"
        )
    }
    var selectedVowelIndex by remember(selectedConsonant) { mutableIntStateOf(0) }

    val rowCells = allRows[selectedConsonant] ?: allRows.values.first()
    val activeCell = rowCells[selectedVowelIndex.coerceIn(0, rowCells.lastIndex)]
    val unlockedConsonants = remember(progressState.unlockedLevel) {
        HindiBarakhadiData.consonantGroups
            .filter { it.level <= progressState.unlockedLevel }
            .flatMap { it.consonants }
    }

    BackHandler(enabled = activeTab != HindiBarakhadiTab.GRID) {
        activeTab = HindiBarakhadiTab.GRID
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            BarakhadiHeaderCard(
                config = config,
                progressState = progressState,
                totalConsonants = allConsonants.size,
                nativeVoiceReady = ttsStatus.hindiNativeReady,
                onOpenTtsInstaller = onOpenTtsInstaller
            )
        }

        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                HindiBarakhadiTab.entries.forEach { tab ->
                    FilterChip(
                        selected = activeTab == tab,
                        onClick = { activeTab = tab },
                        label = { Text(tab.label, fontWeight = FontWeight.SemiBold) },
                        modifier = Modifier.testTag("hi_bk_tab_${tab.name.lowercase()}")
                    )
                }
            }
        }

        if (activeTab == HindiBarakhadiTab.GRID || activeTab == HindiBarakhadiTab.LEARN) {
            item {
                BarakhadiConsonantGroupsSelector(
                    groups = HindiBarakhadiData.consonantGroups,
                    unlockedLevel = progressState.unlockedLevel,
                    selectedConsonant = selectedConsonant,
                    completedConsonants = progressState.completedConsonants,
                    accentColor = config.accentColor,
                    tagPrefix = config.testTagPrefix,
                    onSelectGroup = { grp ->
                        val first = grp.consonants.firstOrNull() ?: "क"
                        selectedConsonant = first
                        selectedVowelIndex = 0
                        onSelectConsonant(first)
                        onSpeak(first, "hi", BarakhadiEngine.consonantPhoneticStems[first]?.first)
                    },
                    onSelectConsonant = { c ->
                        selectedConsonant = c
                        selectedVowelIndex = 0
                        onSelectConsonant(c)
                        onSpeak(c, "hi", BarakhadiEngine.consonantPhoneticStems[c]?.first)
                    }
                )
            }

            item {
                BarakhadiRowGridCard(
                    consonant = selectedConsonant,
                    rowCells = rowCells,
                    selectedCellId = activeCell.id,
                    completedCellIds = progressState.completedCombinations,
                    config = config,
                    onSelectCell = { clicked ->
                        selectedVowelIndex = rowCells.indexOfFirst { it.id == clicked.id }.coerceAtLeast(0)
                        onSpeak(clicked.combined, "hi", clicked.phoneticHint)
                        onPracticeCompleted(clicked.id, clicked.consonant, 1)
                    },
                    onHearAllRow = {
                        val allText = rowCells.joinToString(", ") { it.combined }
                        val allPhon = rowCells.joinToString(", ") { it.phoneticHint }
                        onSpeak(allText, "hi", allPhon)
                    }
                )
            }
        }

        when (activeTab) {
            HindiBarakhadiTab.GRID -> {
                item {
                    BarakhadiLessonAndTracingPanel(
                        cell = activeCell,
                        rowCells = rowCells,
                        config = config,
                        reducedMotion = reducedMotion,
                        onSpeak = onSpeak,
                        onPlaySuccess = onPlaySuccess,
                        onPlayError = onPlayError,
                        onPracticeCompleted = { c -> onPracticeCompleted(c.id, c.consonant, 1) },
                        onAdvanceNextCell = {
                            selectedVowelIndex = (selectedVowelIndex + 1) % rowCells.size
                        }
                    )
                }

                item {
                    Text(
                        "संपूर्ण हिंदी बाराखड़ी तालिका (Complete Grid: क से ज्ञ + श्र)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(HindiBarakhadiData.consonantGroups, key = { "full_${it.level}" }) { grp ->
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                if (grp.isSanyuktakshar) "${config.sanyuktSectionTitle} (Lv.${grp.level})"
                                else "${grp.title} • ${grp.subtitle} (Lv.${grp.level})",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = config.accentColor
                            )
                            grp.consonants.forEach { cons ->
                                val cells = allRows[cons].orEmpty()
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    cells.forEach { cell ->
                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            color = if (cell.consonant == selectedConsonant) config.containerColor else MaterialTheme.colorScheme.surfaceVariant,
                                            modifier = Modifier
                                                .width(48.dp)
                                                .clickable {
                                                    selectedConsonant = cons
                                                    selectedVowelIndex = cells.indexOf(cell).coerceAtLeast(0)
                                                    onSpeak(cell.combined, "hi", cell.phoneticHint)
                                                }
                                        ) {
                                            Text(
                                                text = cell.combined,
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.Bold,
                                                textAlign = TextAlign.Center,
                                                modifier = Modifier.padding(vertical = 8.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            HindiBarakhadiTab.LEARN -> {
                item {
                    BarakhadiLessonAndTracingPanel(
                        cell = activeCell,
                        rowCells = rowCells,
                        config = config,
                        reducedMotion = reducedMotion,
                        onSpeak = onSpeak,
                        onPlaySuccess = onPlaySuccess,
                        onPlayError = onPlayError,
                        onPracticeCompleted = { c -> onPracticeCompleted(c.id, c.consonant, 1) },
                        onAdvanceNextCell = {
                            selectedVowelIndex = (selectedVowelIndex + 1) % rowCells.size
                        }
                    )
                }
            }

            HindiBarakhadiTab.GAMES -> {
                item {
                    BarakhadiExercisesAndGamesPanel(
                        allRowsByConsonant = allRows,
                        unlockedConsonants = unlockedConsonants,
                        config = config,
                        onSpeak = onSpeak,
                        onPlaySuccess = onPlaySuccess,
                        onPlayError = onPlayError,
                        onCellCompleted = { c -> onPracticeCompleted(c.id, c.consonant, 1) },
                        onGameWin = onGameWin
                    )
                }
            }

            HindiBarakhadiTab.REVISION -> {
                item {
                    BarakhadiRevisionPanel(
                        allRowsByConsonant = allRows,
                        progressState = progressState,
                        config = config,
                        onSpeak = onSpeak,
                        onPlaySuccess = onPlaySuccess,
                        onPlayError = onPlayError
                    )
                }
            }
        }
    }
}
