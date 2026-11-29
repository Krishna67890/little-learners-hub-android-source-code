package com.example.littlelearners.data

import java.text.Normalizer

data class BarakhadiVowel(
    val id: String,
    val swar: String,
    val matraSign: String,
    val title: String,
    val hiPhoneticSuffix: String,
    val mrPhoneticSuffix: String
)

data class BarakhadiWordExample(
    val word: String,
    val emoji: String,
    val meaning: String,
    val transliteration: String
)

data class BarakhadiCell(
    val id: String,
    val consonant: String,
    val vowelSwar: String,
    val matraSign: String,
    val combined: String,
    val phoneticHint: String,
    val wordExample: BarakhadiWordExample?
)

data class ConsonantGroup(
    val level: Int,
    val title: String,
    val subtitle: String,
    val consonants: List<String>,
    val isSanyuktakshar: Boolean = false
)

object BarakhadiEngine {
    val vowels: List<BarakhadiVowel> = listOf(
        BarakhadiVowel("a", "अ", "", "अ (No sign)", "a", "a"),
        BarakhadiVowel("aa", "आ", "\u093E", "आ (ा)", "aa", "aa"),
        BarakhadiVowel("i", "इ", "\u093F", "इ (ि)", "i", "i"),
        BarakhadiVowel("ee", "ई", "\u0940", "ई (ी)", "ee", "ee"),
        BarakhadiVowel("u", "उ", "\u0941", "उ (ु)", "u", "u"),
        BarakhadiVowel("oo", "ऊ", "\u0942", "ऊ (ू)", "oo", "oo"),
        BarakhadiVowel("ri", "ऋ", "\u0943", "ऋ (ृ)", "ri", "ru"),
        BarakhadiVowel("e", "ए", "\u0947", "ए (े)", "e", "e"),
        BarakhadiVowel("ai", "ऐ", "\u0948", "ऐ (ै)", "ai", "ai"),
        BarakhadiVowel("o", "ओ", "\u094B", "ओ (ो)", "o", "o"),
        BarakhadiVowel("au", "औ", "\u094C", "औ (ौ)", "au", "au"),
        BarakhadiVowel("am", "अं", "\u0902", "अं (ं)", "am", "am"),
        BarakhadiVowel("aha", "अः", "\u0903", "अः (ः)", "aha", "aha")
    )

    val consonantPhoneticStems: Map<String, Pair<String, String>> = mapOf(
        "क" to ("k" to "k"), "ख" to ("kh" to "kh"), "ग" to ("g" to "g"), "घ" to ("gh" to "gh"), "ङ" to ("ng" to "ng"),
        "च" to ("ch" to "ch"), "छ" to ("chh" to "chh"), "ज" to ("j" to "j"), "झ" to ("jh" to "jh"), "ञ" to ("ny" to "ny"),
        "ट" to ("t" to "t"), "ठ" to ("th" to "th"), "ड" to ("d" to "d"), "ढ" to ("dh" to "dh"), "ण" to ("n" to "n"),
        "त" to ("t" to "t"), "थ" to ("th" to "th"), "द" to ("d" to "d"), "ध" to ("dh" to "dh"), "न" to ("n" to "n"),
        "प" to ("p" to "p"), "फ" to ("ph" to "ph"), "ब" to ("b" to "b"), "भ" to ("bh" to "bh"), "म" to ("m" to "m"),
        "य" to ("y" to "y"), "र" to ("r" to "r"), "ल" to ("l" to "l"), "व" to ("v" to "v"),
        "श" to ("sh" to "sh"), "ष" to ("sh" to "sh"), "स" to ("s" to "s"), "ह" to ("h" to "h"),
        "ळ" to ("l" to "l"),
        "क्ष" to ("ksh" to "ksh"), "त्र" to ("tr" to "tr"), "ज्ञ" to ("gy" to "dny"), "श्र" to ("shr" to "shr")
    )

    fun generateCombination(consonant: String, vowel: BarakhadiVowel): String {
        val raw = consonant + vowel.matraSign
        return Normalizer.normalize(raw, Normalizer.Form.NFC)
    }

    fun isValidDevanagariCombination(text: String): Boolean {
        if (text.isBlank()) return false
        val normalized = Normalizer.normalize(text, Normalizer.Form.NFC)
        return normalized == text && normalized.all { ch ->
            ch in '\u0900'..'\u097F'
        }
    }

    fun generateRow(
        consonant: String,
        isMarathi: Boolean,
        wordMap: Map<String, BarakhadiWordExample>
    ): List<BarakhadiCell> {
        val stems = consonantPhoneticStems[consonant] ?: ("k" to "k")
        val stem = if (isMarathi) stems.second else stems.first
        return vowels.map { v ->
            val combined = generateCombination(consonant, v)
            val suffix = if (isMarathi) v.mrPhoneticSuffix else v.hiPhoneticSuffix
            BarakhadiCell(
                id = "${consonant}_${v.id}",
                consonant = consonant,
                vowelSwar = v.swar,
                matraSign = v.matraSign,
                combined = combined,
                phoneticHint = "$stem$suffix",
                wordExample = wordMap[combined]
            )
        }
    }

    fun normalizeDevanagariForMatch(input: String): String {
        val nfc = Normalizer.normalize(input.trim(), Normalizer.Form.NFC)
        return nfc
            .replace(Regex("[\\s.,!?।\\-_'\"]+"), "")
            .replace('\u094D'.toString(), "") // strip trailing/errant halant from STT
    }

    fun isRecognizedMatch(expected: String, spokenCandidates: List<String>, phoneticHint: String = ""): Boolean {
        val normExpected = normalizeDevanagariForMatch(expected)
        if (normExpected.isEmpty()) return false
        val expectedBase = normExpected.firstOrNull()?.toString().orEmpty()
        return spokenCandidates.any { candidate ->
            val normCand = normalizeDevanagariForMatch(candidate)
            if (normCand.isEmpty()) return@any false
            if (normCand == normExpected || normCand.contains(normExpected)) return@any true
            // Accept common STT variants for short isolated syllables ending in visarga/anusvara or vowel
            if (normExpected.endsWith("ः") && normCand == expectedBase) return@any true
            if (normExpected.endsWith("ं") && (normCand == "${expectedBase}म" || normCand == "${expectedBase}न")) return@any true
            if (phoneticHint.isNotBlank() && candidate.lowercase().contains(phoneticHint.lowercase())) return@any true
            false
        }
    }
}
