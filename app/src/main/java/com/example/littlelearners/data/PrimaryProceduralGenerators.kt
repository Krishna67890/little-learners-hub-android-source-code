package com.example.littlelearners.data

import kotlin.random.Random

data class GeneratedChallenge(
    val id: String,
    val prompt: String,
    val emojiHint: String,
    val options: List<String>,
    val correctIndex: Int,
    val hint: String,
    val explanation: String,
    val langCode: String = "en"
)

data class WordScrambledChallenge(
    val id: String,
    val targetWord: String,
    val clue: String,
    val letterTiles: List<Char>,
    val hint: String,
    val langCode: String = "en"
)

object PrimaryProceduralGenerators {

    fun subjectsForClass(classLevel: Int): List<PrimarySubjectSpec> = when (classLevel) {
        1 -> Class1CurriculumData.subjects
        2 -> Class2CurriculumData.subjects
        else -> Class3CurriculumData.subjects
    }

    fun gamesForClass(classLevel: Int): List<PrimaryGameSpec> = when (classLevel) {
        1 -> listOf(
            PrimaryGameSpec("c1_word_builder", "Word & Spelling Builder", "English", "🔤", "Build 3–4 letter CVC & sight words", 0xFF2E7D32),
            PrimaryGameSpec("c1_grammar_detective", "Articles & Action Detective", "English", "🕵️", "Spot a/an/the, verbs & opposites", 0xFF3949AB),
            PrimaryGameSpec("c1_hi_shabd", "हिन्दी मात्रा व शब्द खेल", "Hindi & Marathi", "🪷", "मात्राएँ पहचानें व शब्द जोड़ें", 0xFFE65100),
            PrimaryGameSpec("c1_mr_shabd", "मराठी बाराखडी व शब्द", "Hindi & Marathi", "🚩", "मराठी शब्द व विरुद्धार्थी ओळखा", 0xFF00897B),
            PrimaryGameSpec("c1_add_sub", "Addition & Subtraction Adventure", "Math", "➕", "2-digit sums, missing numbers & borrow", 0xFFE53935),
            PrimaryGameSpec("c1_tables_race", "Tables Race (2, 3, 4, 5, 10)", "Math", "⚡", "Fast mental multiplication challenge", 0xFFF4511E),
            PrimaryGameSpec("c1_time_money", "Clock & Coin Shop", "Math", "🪙", "Hour/half-hour & Indian coins/notes", 0xFF43A047),
            PrimaryGameSpec("c1_evs_explorer", "5 Senses & Helpers Explorer", "Science & EVS", "🌱", "Living things, helpers & road safety", 0xFF7B1FA2)
        )
        2 -> Class2CurriculumData.games
        else -> Class3CurriculumData.games
    }

    fun generateMathChallenge(
        gameId: String,
        classLevel: Int,
        difficulty: Int,
        seed: Int = Random.nextInt(1, 100_000)
    ): GeneratedChallenge {
        val rng = Random(seed + classLevel * 31 + difficulty * 17)
        return when {
            gameId.contains("fraction") -> fractionChallenge(classLevel, difficulty, rng)
            gameId.contains("money") || gameId.contains("time_money") -> moneyAndTimeChallenge(classLevel, difficulty, rng)
            gameId.contains("geometry") -> geometryChallenge(classLevel, difficulty, rng)
            gameId.contains("division") -> divisionChallenge(classLevel, difficulty, rng)
            gameId.contains("mult") || gameId.contains("tables") -> multiplicationChallenge(classLevel, difficulty, rng)
            gameId.contains("olympiad") -> olympiadChallenge(classLevel, difficulty, rng)
            else -> addSubChallenge(classLevel, difficulty, rng)
        }
    }

    private fun uniqueOptions(correct: Int, candidates: List<Int>, rng: Random): Pair<List<String>, Int> {
        val pool = linkedSetOf(correct)
        candidates.filter { it >= 0 }.forEach { pool.add(it) }
        var step = 1
        while (pool.size < 4) {
            val delta = (step * 3) + rng.nextInt(1, 5)
            pool.add(correct + delta)
            if (pool.size < 4 && correct - delta >= 0) pool.add(correct - delta)
            step++
        }
        val list = pool.take(4).shuffled(rng)
        return list.map { it.toString() } to list.indexOf(correct)
    }

    private fun addSubChallenge(classLevel: Int, difficulty: Int, rng: Random): GeneratedChallenge {
        val isAdd = rng.nextBoolean()
        val maxVal = when (classLevel) {
            1 -> if (difficulty == 1) 40 else if (difficulty == 2) 95 else 199
            2 -> if (difficulty == 1) 300 else if (difficulty == 2) 750 else 999
            else -> if (difficulty == 1) 1500 else if (difficulty == 2) 4500 else 9500
        }
        val a = rng.nextInt(12, maxVal)
        val b = rng.nextInt(7, a.coerceAtLeast(15))
        return if (isAdd) {
            val ans = a + b
            val (opts, idx) = uniqueOptions(ans, listOf(ans + 10, (ans - 10).coerceAtLeast(0), ans + 2), rng)
            GeneratedChallenge(
                id = "math_add_${a}_${b}",
                prompt = "Solve: $a + $b = ?",
                emojiHint = "➕",
                options = opts,
                correctIndex = idx,
                hint = "Add the Ones digits first, carry tens if needed!",
                explanation = "$a + $b = $ans."
            )
        } else {
            val big = maxOf(a, b) + 10
            val small = minOf(a, b)
            val ans = big - small
            val (opts, idx) = uniqueOptions(ans, listOf(ans + 10, (ans - 9).coerceAtLeast(0), ans + 4), rng)
            GeneratedChallenge(
                id = "math_sub_${big}_${small}",
                prompt = "Solve: $big − $small = ?",
                emojiHint = "➖",
                options = opts,
                correctIndex = idx,
                hint = "Subtract Ones first; borrow 1 Ten if the top digit is smaller.",
                explanation = "$big − $small = $ans."
            )
        }
    }

    private fun multiplicationChallenge(classLevel: Int, difficulty: Int, rng: Random): GeneratedChallenge {
        val tables = when (classLevel) {
            1 -> listOf(2, 3, 4, 5, 10)
            2 -> if (difficulty >= 2) (2..12).toList() else (2..8).toList()
            else -> if (difficulty >= 2) (6..20).toList() else (4..15).toList()
        }
        val t = tables[rng.nextInt(tables.size)]
        val m = rng.nextInt(2, if (classLevel == 3 && difficulty == 3) 15 else 10)
        val ans = t * m
        val (opts, idx) = uniqueOptions(ans, listOf(ans + t, (ans - t).coerceAtLeast(1), t + m), rng)
        return GeneratedChallenge(
            id = "math_mul_${t}_${m}",
            prompt = "Multiply: $t × $m = ?",
            emojiHint = "✖️",
            options = opts,
            correctIndex = idx,
            hint = "Count by $t's exactly $m times.",
            explanation = "$t × $m = $ans."
        )
    }

    private fun divisionChallenge(classLevel: Int, difficulty: Int, rng: Random): GeneratedChallenge {
        val divisor = rng.nextInt(2, if (classLevel == 3) 12 else 9)
        val quotient = rng.nextInt(2, if (classLevel >= 2 && difficulty >= 2) 12 else 8)
        val dividend = divisor * quotient
        val (opts, idx) = uniqueOptions(quotient, listOf(quotient + 1, (quotient - 1).coerceAtLeast(1), quotient + 2), rng)
        return GeneratedChallenge(
            id = "math_div_${dividend}_${divisor}",
            prompt = "Divide equally: $dividend ÷ $divisor = ?",
            emojiHint = "➗",
            options = opts,
            correctIndex = idx,
            hint = "Ask: $divisor times WHICH number gives $dividend?",
            explanation = "Because $divisor × $quotient = $dividend, $dividend ÷ $divisor = $quotient."
        )
    }

    private fun fractionChallenge(classLevel: Int, difficulty: Int, rng: Random): GeneratedChallenge {
        val pool = if (classLevel <= 2) {
            listOf(
                Triple("A pizza has 4 equal slices. You eat 1 slice. What fraction did you eat?", "¼", listOf("½", "¾", "⅓")),
                Triple("A chocolate bar has 2 equal halves. Maya eats 1 half. What fraction is left?", "½", listOf("¼", "¾", "2/2")),
                Triple("A pie is cut into 4 equal pieces and 3 pieces are shaded. Which fraction is shaded?", "¾", listOf("¼", "½", "⅓"))
            )
        } else {
            listOf(
                Triple("What is 2/7 + 3/7?", "5/7", listOf("5/14", "1/7", "6/7")),
                Triple("Which fraction is equivalent to ½?", "4/8", listOf("3/8", "2/5", "3/4")),
                Triple("What is 5/9 − 2/9?", "3/9", listOf("3/18", "7/9", "2/9")),
                Triple("Which fraction is larger: 3/5 or 1/5?", "3/5", listOf("1/5", "Both equal", "0/5"))
            )
        }
        val pick = pool[rng.nextInt(pool.size)]
        val all = (listOf(pick.second) + pick.third).shuffled(rng)
        return GeneratedChallenge(
            id = "math_frac_${pick.second}_${seedSafe(pick.first)}",
            prompt = pick.first,
            emojiHint = "🍕",
            options = all,
            correctIndex = all.indexOf(pick.second),
            hint = "Count equal parts or keep the same denominator when adding/subtracting.",
            explanation = "The correct fraction is ${pick.second}."
        )
    }

    private fun moneyAndTimeChallenge(classLevel: Int, difficulty: Int, rng: Random): GeneratedChallenge {
        return if (rng.nextBoolean()) {
            val bill = if (classLevel == 1) 50 else if (classLevel == 2) 100 else 500
            val cost = rng.nextInt(12, bill - 8)
            val change = bill - cost
            val (opts, idx) = uniqueOptions(change, listOf(change + 10, (change - 5).coerceAtLeast(1), bill + cost), rng)
            GeneratedChallenge(
                id = "math_money_${bill}_${cost}",
                prompt = "You buy an item for ₹$cost and pay with a ₹$bill note. How much change do you get?",
                emojiHint = "🪙",
                options = opts.map { "₹$it" },
                correctIndex = idx,
                hint = "Subtract ₹$cost from ₹$bill.",
                explanation = "₹$bill − ₹$cost = ₹$change."
            )
        } else {
            val hour = rng.nextInt(1, 12)
            val mins = if (classLevel == 1) listOf(0, 30)[rng.nextInt(2)] else listOf(15, 30, 45)[rng.nextInt(3)]
            val label = when (mins) {
                0 -> "$hour o'clock"
                15 -> "quarter-past $hour"
                30 -> "half-past $hour"
                else -> "quarter-to ${if (hour == 12) 1 else hour + 1}"
            }
            val ans = "%d:%02d".format(hour, mins)
            val wrong1 = "%d:%02d".format(hour, (mins + 15) % 60)
            val wrong2 = "%d:%02d".format(if (hour == 12) 1 else hour + 1, mins)
            val wrong3 = "%d:%02d".format(hour, (mins + 30) % 60)
            val opts = listOf(ans, wrong1, wrong2, wrong3).distinct().let {
                if (it.size == 4) it else listOf(ans, "6:00", "9:15", "11:45").distinct().take(4)
            }.shuffled(rng)
            GeneratedChallenge(
                id = "math_time_${hour}_${mins}",
                prompt = "What digital time means '$label'?",
                emojiHint = "🕒",
                options = opts,
                correctIndex = opts.indexOf(ans),
                hint = "60 minutes = 1 hour. Half = 30 min, Quarter-past = 15 min.",
                explanation = "'$label' is written as $ans."
            )
        }
    }

    private fun geometryChallenge(classLevel: Int, difficulty: Int, rng: Random): GeneratedChallenge {
        val sideA = rng.nextInt(3, 12)
        val sideB = rng.nextInt(3, 10)
        return if (rng.nextBoolean()) {
            val peri = sideA * 4
            val (opts, idx) = uniqueOptions(peri, listOf(sideA * 2, sideA + 4, sideA * sideA), rng)
            GeneratedChallenge(
                id = "math_geo_sq_$sideA",
                prompt = "A square garden has each side equal to $sideA meters. What is its perimeter?",
                emojiHint = "📐",
                options = opts.map { "$it m" },
                correctIndex = idx,
                hint = "A square has 4 equal sides: add all 4 sides!",
                explanation = "Perimeter of square = 4 × $sideA = $peri m."
            )
        } else {
            val peri = 2 * (sideA + sideB)
            val (opts, idx) = uniqueOptions(peri, listOf(sideA + sideB, sideA * sideB, peri + 4), rng)
            GeneratedChallenge(
                id = "math_geo_rect_${sideA}_${sideB}",
                prompt = "A rectangle is $sideA cm long and $sideB cm wide. Find its perimeter:",
                emojiHint = "📏",
                options = opts.map { "$it cm" },
                correctIndex = idx,
                hint = "Add all 4 sides: $sideA + $sideB + $sideA + $sideB.",
                explanation = "Perimeter = 2 × ($sideA + $sideB) = $peri cm."
            )
        }
    }

    private fun olympiadChallenge(classLevel: Int, difficulty: Int, rng: Random): GeneratedChallenge {
        val start = rng.nextInt(3, 15)
        val step = rng.nextInt(3, 9)
        val seq = List(4) { start + it * step }
        val next = start + 4 * step
        val (opts, idx) = uniqueOptions(next, listOf(next + step, next - 2, next + 3), rng)
        return GeneratedChallenge(
            id = "math_oly_${start}_${step}",
            prompt = "Number Pattern: ${seq.joinToString(", ")}, ___ — what comes next?",
            emojiHint = "🏆",
            options = opts,
            correctIndex = idx,
            hint = "Look at how much is added each step (+$step).",
            explanation = "Each number increases by $step, so ${seq.last()} + $step = $next."
        )
    }

    fun generateWordBuilder(classLevel: Int, index: Int): WordScrambledChallenge {
        val bank = when (classLevel) {
            1 -> listOf(
                Triple("CAT", "Purring pet animal", "Starts with C"),
                Triple("FROG", "Green hopping pond animal", "Starts with F"),
                Triple("STAR", "Shines in the night sky", "Starts with S"),
                Triple("TREE", "Gives shade and fruits", "Starts with T"),
                Triple("BOOK", "We read stories from it", "Starts with B")
            )
            2 -> listOf(
                Triple("RAINBOW", "7 colors in the sky after rain", "rain + bow"),
                Triple("GARDEN", "Place with flowers and green plants", "Starts with G"),
                Triple("SCHOOL", "Where children learn and play", "Starts with S"),
                Triple("ORANGE", "Juicy citrus fruit and a color", "Starts with O"),
                Triple("FRIEND", "Someone you love playing with", "Starts with F")
            )
            else -> listOf(
                Triple("TEACHER", "Guides students in class", "Starts with T"),
                Triple("SUNLIGHT", "Helps green plants make food", "sun + light"),
                Triple("REWRITE", "Write a neat copy again", "Prefix re- + write"),
                Triple("LIBRARY", "Room full of books for reading", "Starts with L"),
                Triple("CAREFUL", "Doing work with great care", "care + ful")
            )
        }
        val (word, clue, hint) = bank[index % bank.size]
        val rng = Random(word.hashCode() + index)
        val tiles = word.toList().shuffled(rng)
        return WordScrambledChallenge(
            id = "wb_${classLevel}_${word}",
            targetWord = word,
            clue = clue,
            letterTiles = if (tiles.joinToString("") == word) tiles.reversed() else tiles,
            hint = hint
        )
    }

    fun generateLanguageOrEvsChallenges(gameId: String, classLevel: Int): List<GeneratedChallenge> {
        val subjects = subjectsForClass(classLevel)
        val matchingQuestions = when {
            gameId.contains("hi") -> subjects.firstOrNull { it.id == "hindi" }?.chapters?.flatMap { it.questions }.orEmpty()
            gameId.contains("mr") -> subjects.firstOrNull { it.id == "marathi" }?.chapters?.flatMap { it.questions }.orEmpty()
            gameId.contains("plant") || gameId.contains("recycle") || gameId.contains("water") || gameId.contains("space") || gameId.contains("evs") ->
                subjects.firstOrNull { it.id == "evs" }?.chapters?.flatMap { it.questions }.orEmpty()
            else -> subjects.firstOrNull { it.id == "english" }?.chapters?.flatMap { it.questions }.orEmpty()
        }
        return matchingQuestions.map { q ->
            GeneratedChallenge(
                id = q.id,
                prompt = q.question,
                emojiHint = when (q.langCode) {
                    "hi" -> "🪷"
                    "mr" -> "🚩"
                    else -> "✨"
                },
                options = q.options,
                correctIndex = q.correctIndex,
                hint = q.hint,
                explanation = q.explanation,
                langCode = q.langCode
            )
        }
    }

    private fun seedSafe(text: String): Int = text.hashCode() and 0x7fffffff
}
