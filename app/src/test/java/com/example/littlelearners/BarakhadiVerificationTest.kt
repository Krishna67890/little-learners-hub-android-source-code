package com.example.littlelearners

import com.example.littlelearners.audio.SpeechAndSoundManager
import com.example.littlelearners.data.AlphabetAndNumbersData
import com.example.littlelearners.data.BarakhadiEngine
import com.example.littlelearners.data.BarakhadiProgressState
import com.example.littlelearners.data.CurriculumAndRewardsData
import com.example.littlelearners.data.GamesData
import com.example.littlelearners.data.HindiBarakhadiData
import com.example.littlelearners.data.MarathiBarakhadiData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BarakhadiVerificationTest {

    @Test
    fun hindiAndMarathiConsonantSetsAreCompleteAndDistinct() {
        val hiCons = HindiBarakhadiData.allConsonants
        val mrCons = MarathiBarakhadiData.allConsonants

        assertEquals(37, hiCons.size)
        assertEquals(hiCons.size, hiCons.toSet().size)
        assertFalse("Hindi consonants should not contain Marathi ळ", "ळ" in hiCons)
        assertTrue(listOf("क", "ख", "ग", "ह", "क्ष", "त्र", "ज्ञ", "श्र").all { it in hiCons })

        assertEquals(38, mrCons.size)
        assertEquals(mrCons.size, mrCons.toSet().size)
        assertTrue("Marathi consonants must include ळ", "ळ" in mrCons)
        assertTrue(listOf("क", "ख", "ग", "ह", "ळ", "क्ष", "त्र", "ज्ञ", "श्र").all { it in mrCons })
    }

    @Test
    fun allGeneratedBarakhadiCombinationsAreValidNfcDevanagari() {
        val hiRows = HindiBarakhadiData.allGeneratedRows()
        val mrRows = MarathiBarakhadiData.allGeneratedRows()

        assertEquals(37, hiRows.size)
        assertEquals(38, mrRows.size)

        val expectedKa = listOf("क", "का", "कि", "की", "कु", "कू", "कृ", "के", "कै", "को", "कौ", "कं", "कः")
        assertEquals(expectedKa, hiRows.getValue("क").map { it.combined })
        assertEquals(expectedKa, mrRows.getValue("क").map { it.combined })

        val expectedLaMarathi = listOf("ळ", "ळा", "ळि", "ळी", "ळु", "ळू", "ळृ", "ळे", "ळै", "ळो", "ळौ", "ळं", "ळः")
        assertEquals(expectedLaMarathi, mrRows.getValue("ळ").map { it.combined })

        hiRows.values.flatten().forEach { cell ->
            assertTrue("Invalid Hindi NFC cell: ${cell.combined}", BarakhadiEngine.isValidDevanagariCombination(cell.combined))
        }
        mrRows.values.flatten().forEach { cell ->
            assertTrue("Invalid Marathi NFC cell: ${cell.combined}", BarakhadiEngine.isValidDevanagariCombination(cell.combined))
        }
    }

    @Test
    fun hindiAndMarathiWordExamplesStaySeparatedAndAuthentic() {
        val hiRows = HindiBarakhadiData.allGeneratedRows()
        val mrRows = MarathiBarakhadiData.allGeneratedRows()

        assertEquals("कमल", hiRows.getValue("क").first { it.combined == "क" }.wordExample?.word)
        assertEquals("किताब", hiRows.getValue("क").first { it.combined == "कि" }.wordExample?.word)
        assertEquals("कमळ", mrRows.getValue("क").first { it.combined == "क" }.wordExample?.word)
        assertEquals("केळी", mrRows.getValue("क").first { it.combined == "के" }.wordExample?.word)
        assertEquals("बाळ", mrRows.getValue("ळ").first { it.combined == "ळ" }.wordExample?.word)

        val marathiAlphaWords = AlphabetAndNumbersData.marathiAlphabet.map { it.word }
        assertTrue("इमारत" in marathiAlphaWords)
        assertTrue("बाळ" in marathiAlphaWords)
        assertFalse("इमली" in marathiAlphaWords)
        assertFalse("चांद" in marathiAlphaWords)
        assertFalse("टमाटर" in marathiAlphaWords)
    }

    @Test
    fun phoneticTransliterationHandlesSchwaConjunctsAndMarathiDifferences() {
        assertEquals("kamal", SpeechAndSoundManager.devanagariToPhonetic("कमल", "hi"))
        assertEquals("kamal", SpeechAndSoundManager.devanagariToPhonetic("कमळ", "mr"))
        assertEquals("gyaan", SpeechAndSoundManager.devanagariToPhonetic("ज्ञान", "hi"))
        assertTrue(SpeechAndSoundManager.devanagariToPhonetic("ज्ञानेश्वर", "mr").startsWith("dny"))
        assertEquals("kri", SpeechAndSoundManager.devanagariToPhonetic("कृ", "hi"))
        assertEquals("kru", SpeechAndSoundManager.devanagariToPhonetic("कृ", "mr"))
    }

    @Test
    fun sttDevanagariNormalizationMatchesValidAndRejectsMismatch() {
        assertTrue(BarakhadiEngine.isRecognizedMatch("का", listOf("का।"), "kaa"))
        assertTrue(BarakhadiEngine.isRecognizedMatch("कः", listOf("क"), "kaha"))
        assertFalse(BarakhadiEngine.isRecognizedMatch("कि", listOf("गा"), "ki"))
    }

    @Test
    fun defaultBarakhadiLevelOneUnlockedAndIndependentStates() {
        val hiState = BarakhadiProgressState()
        val mrState = BarakhadiProgressState(
            unlockedLevel = 2,
            completedConsonants = setOf("क", "ख"),
            completedCombinations = setOf("क_a", "क_aa"),
            starsEarned = 5
        )
        assertEquals(1, hiState.unlockedLevel)
        assertEquals(0, hiState.progressPercentage(HindiBarakhadiData.allConsonants.size))
        assertEquals(2, mrState.unlockedLevel)
        assertTrue(mrState.starsEarned > hiState.starsEarned)
    }

    @Test
    fun levelsAndLittleChildrenGamesConfigured() {
        assertEquals(
            listOf("Nursery", "LKG", "UKG", "Class 1", "Class 2", "Class 3"),
            CurriculumAndRewardsData.kindergartenLevels
        )
        val gameIds = GamesData.games.map { it.id }.toSet()
        assertTrue(listOf("bubble_pop", "big_small", "shadow_match", "body_parts", "good_habits", "tall_short").all { it in gameIds })
    }
}
