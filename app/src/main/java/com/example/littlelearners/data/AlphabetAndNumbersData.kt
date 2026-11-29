package com.example.littlelearners.data

data class AlphabetItem(
    val letter: String,
    val word: String,
    val emoji: String,
    val pronunciation: String
)

data class RoutineItem(
    val time: String,
    val activity: String,
    val marathi: String,
    val hindi: String = ""
)

object AlphabetAndNumbersData {
    val englishAlphabet = listOf(
        AlphabetItem("A", "Apple", "🍎", "ay"),
        AlphabetItem("B", "Ball", "⚽", "bee"),
        AlphabetItem("C", "Cat", "🐱", "see"),
        AlphabetItem("D", "Dog", "🐶", "dee"),
        AlphabetItem("E", "Elephant", "🐘", "ee"),
        AlphabetItem("F", "Fish", "🐟", "ef"),
        AlphabetItem("G", "Giraffe", "🦒", "jee"),
        AlphabetItem("H", "House", "🏠", "aych"),
        AlphabetItem("I", "Ice Cream", "🍦", "eye"),
        AlphabetItem("J", "Jellyfish", "🎐", "jay"),
        AlphabetItem("K", "Kite", "🪁", "kay"),
        AlphabetItem("L", "Lion", "🦁", "el"),
        AlphabetItem("M", "Monkey", "🐒", "em"),
        AlphabetItem("N", "Nest", "🪺", "en"),
        AlphabetItem("O", "Orange", "🍊", "oh"),
        AlphabetItem("P", "Pizza", "🍕", "pee"),
        AlphabetItem("Q", "Queen", "👑", "kyoo"),
        AlphabetItem("R", "Rainbow", "🌈", "ar"),
        AlphabetItem("S", "Sun", "☀️", "ess"),
        AlphabetItem("T", "Tree", "🌳", "tee"),
        AlphabetItem("U", "Umbrella", "☔", "yoo"),
        AlphabetItem("V", "Violin", "🎻", "vee"),
        AlphabetItem("W", "Watermelon", "🍉", "double-yoo"),
        AlphabetItem("X", "Xylophone", "🎼", "eks"),
        AlphabetItem("Y", "Yacht", "🛥️", "wye"),
        AlphabetItem("Z", "Zebra", "🦓", "zed")
    )

    val marathiAlphabet = listOf(
        AlphabetItem("अ", "अननस", "🍍", "a"),
        AlphabetItem("आ", "आंबा", "🥭", "aa"),
        AlphabetItem("इ", "इमारत", "🏢", "i"),
        AlphabetItem("ई", "ईडलिंबू", "🍋", "ee"),
        AlphabetItem("उ", "उंट", "🐫", "u"),
        AlphabetItem("ऊ", "ऊस", "🎋", "oo"),
        AlphabetItem("ऋ", "ऋषी", "🧘", "ru"),
        AlphabetItem("ए", "एक", "1️⃣", "e"),
        AlphabetItem("ऐ", "ऐरण", "⚒️", "ai"),
        AlphabetItem("ओ", "ओठ", "👄", "o"),
        AlphabetItem("औ", "औषध", "💊", "au"),
        AlphabetItem("अं", "अंगठी", "💍", "am"),
        AlphabetItem("अः", "स्वः", "🔊", "aha"),
        AlphabetItem("क", "कमळ", "🪷", "ka"),
        AlphabetItem("ख", "खडा", "🪨", "kha"),
        AlphabetItem("ग", "गाय", "🐄", "ga"),
        AlphabetItem("घ", "घर", "🏠", "gha"),
        AlphabetItem("च", "चमचा", "🥄", "cha"),
        AlphabetItem("छ", "छत्री", "☔", "chha"),
        AlphabetItem("ज", "जहाज", "🚢", "ja"),
        AlphabetItem("झ", "झाड", "🌳", "jha"),
        AlphabetItem("ट", "टरबूज", "🍉", "ta"),
        AlphabetItem("ठ", "ठसा", "🔖", "tha"),
        AlphabetItem("ड", "डोंगर", "⛰️", "da"),
        AlphabetItem("ढ", "ढोल", "🥁", "dha"),
        AlphabetItem("ण", "बाण", "🏹", "na"),
        AlphabetItem("त", "तारा", "⭐", "ta"),
        AlphabetItem("थ", "थवा", "🕊️", "tha"),
        AlphabetItem("द", "दरवाजा", "🚪", "da"),
        AlphabetItem("ध", "धनुष्य", "🏹", "dha"),
        AlphabetItem("न", "नाक", "👃", "na"),
        AlphabetItem("प", "पाऊस", "🌧️", "pa"),
        AlphabetItem("फ", "फूल", "🌼", "pha"),
        AlphabetItem("ब", "बस", "🚌", "ba"),
        AlphabetItem("भ", "भात", "🍚", "bha"),
        AlphabetItem("म", "मांजर", "🐱", "ma"),
        AlphabetItem("य", "यज्ञ", "🔥", "ya"),
        AlphabetItem("र", "रस्ता", "🛣️", "ra"),
        AlphabetItem("ल", "लिंबू", "🍋", "la"),
        AlphabetItem("व", "वाघ", "🐯", "va"),
        AlphabetItem("श", "शाळा", "🏫", "sha"),
        AlphabetItem("ष", "षट्कोन", "⬢", "sha"),
        AlphabetItem("स", "सूर्य", "☀️", "sa"),
        AlphabetItem("ह", "हत्ती", "🐘", "ha"),
        AlphabetItem("ळ", "बाळ", "👶", "la"),
        AlphabetItem("क्ष", "क्षत्रिय", "🛡️", "ksha"),
        AlphabetItem("त्र", "त्रिकोण", "🔺", "tra"),
        AlphabetItem("ज्ञ", "ज्ञानेश्वर", "📚", "dnya"),
        AlphabetItem("श्र", "श्रवण", "👂", "shra")
    )

    private val englishNumbersMap = mapOf(
        0 to "zero", 1 to "one", 2 to "two", 3 to "three", 4 to "four", 5 to "five",
        6 to "six", 7 to "seven", 8 to "eight", 9 to "nine", 10 to "ten",
        11 to "eleven", 12 to "twelve", 13 to "thirteen", 14 to "fourteen", 15 to "fifteen",
        16 to "sixteen", 17 to "seventeen", 18 to "eighteen", 19 to "nineteen", 20 to "twenty",
        30 to "thirty", 40 to "forty", 50 to "fifty", 60 to "sixty", 70 to "seventy",
        80 to "eighty", 90 to "ninety", 100 to "hundred", 1000 to "thousand"
    )

    private val marathiNumbersMap = mapOf(
        0 to "शून्य", 1 to "एक", 2 to "दोन", 3 to "तीन", 4 to "चार", 5 to "पाच",
        6 to "सहा", 7 to "सात", 8 to "आठ", 9 to "नऊ", 10 to "दहा",
        11 to "अकरा", 12 to "बारा", 13 to "तेरा", 14 to "चौदा", 15 to "पंधरा",
        16 to "सोळा", 17 to "सतरा", 18 to "अठरा", 19 to "एकोणीस", 20 to "वीस",
        21 to "एकवीस", 22 to "बावीस", 23 to "तेवीस", 24 to "चोवीस", 25 to "पंचवीस",
        26 to "सव्वीस", 27 to "सत्तावीस", 28 to "अठ्ठावीस", 29 to "एकोणतीस", 30 to "तीस",
        40 to "चाळीस", 50 to "पन्नास", 60 to "साठ", 70 to "सत्तर", 80 to "ऐंशी",
        90 to "नव्वद", 100 to "शंभर", 1000 to "हजार"
    )

    fun getEnglishNumberSpelling(num: Int): String {
        if (num <= 20) return englishNumbersMap[num] ?: num.toString()
        if (num < 100) {
            val tens = (num / 10) * 10
            val units = num % 10
            return if (units == 0) englishNumbersMap[tens].orEmpty()
            else "${englishNumbersMap[tens]}-${englishNumbersMap[units]}"
        }
        if (num < 1000) {
            val hundreds = num / 100
            val remainder = num % 100
            return "${englishNumbersMap[hundreds]} hundred" +
                if (remainder > 0) " and ${getEnglishNumberSpelling(remainder)}" else ""
        }
        if (num < 100000) {
            val thousands = num / 1000
            val remainder = num % 1000
            return "${getEnglishNumberSpelling(thousands)} thousand" +
                if (remainder > 0) " ${getEnglishNumberSpelling(remainder)}" else ""
        }
        return num.toString()
    }

    fun getMarathiNumberSpelling(num: Int): String {
        if (num <= 30) return marathiNumbersMap[num] ?: num.toString()
        if (num < 100) {
            val tens = (num / 10) * 10
            val units = num % 10
            if (units == 0) return marathiNumbersMap[tens] ?: num.toString()
            return "${marathiNumbersMap[tens]}${marathiNumbersMap[units]}"
        }
        if (num < 1000) {
            val hundreds = num / 100
            val remainder = num % 100
            val hundredText = if (hundreds == 1) "शंभर" else "${marathiNumbersMap[hundreds]}शे"
            return if (remainder > 0) "$hundredText ${getMarathiNumberSpelling(remainder)}" else hundredText
        }
        if (num < 100000) {
            val thousands = num / 1000
            val remainder = num % 1000
        val thousandText = if (thousands == 1) "हजार" else "${getMarathiNumberSpelling(thousands)} हजार"
            return if (remainder > 0) "$thousandText ${getMarathiNumberSpelling(remainder)}" else thousandText
        }
        return num.toString()
    }

    val hindiAlphabet = listOf(
        AlphabetItem("अ", "अनार", "🍎", "a"),
        AlphabetItem("आ", "आम", "🥭", "aa"),
        AlphabetItem("इ", "इमली", "🌿", "i"),
        AlphabetItem("ई", "ईख", "🎋", "ee"),
        AlphabetItem("उ", "उल्लू", "🦉", "u"),
        AlphabetItem("ऊ", "ऊन", "🧶", "oo"),
        AlphabetItem("ऋ", "ऋषि", "🧘", "ri"),
        AlphabetItem("ए", "एड़ी", "🦶", "e"),
        AlphabetItem("ऐ", "ऐनक", "👓", "ai"),
        AlphabetItem("ओ", "ओखली", "🥣", "o"),
        AlphabetItem("औ", "औरत", "👩", "au"),
        AlphabetItem("अं", "अंगूर", "🍇", "am"),
        AlphabetItem("अः", "प्रातः", "🌅", "aha"),
        AlphabetItem("क", "कमल", "🪷", "ka"),
        AlphabetItem("ख", "खरगोश", "🐰", "kha"),
        AlphabetItem("ग", "गमला", "🪴", "ga"),
        AlphabetItem("घ", "घर", "🏠", "gha"),
        AlphabetItem("च", "चम्मच", "🥄", "cha"),
        AlphabetItem("छ", "छतरी", "☔", "chha"),
        AlphabetItem("ज", "जहाज", "🚢", "ja"),
        AlphabetItem("झ", "झंडा", "🚩", "jha"),
        AlphabetItem("ट", "टमाटर", "🍅", "ta"),
        AlphabetItem("ठ", "ठठेरा", "🔨", "tha"),
        AlphabetItem("ड", "डमरू", "🥁", "da"),
        AlphabetItem("ढ", "ढोलक", "🎶", "dha"),
        AlphabetItem("त", "तितली", "🦋", "ta"),
        AlphabetItem("थ", "थर्मस", "🧴", "tha"),
        AlphabetItem("द", "दवात", "🖋️", "da"),
        AlphabetItem("ध", "धनुष", "🏹", "dha"),
        AlphabetItem("न", "नल", "🚰", "na"),
        AlphabetItem("प", "पतंग", "🪁", "pa"),
        AlphabetItem("फ", "फल", "🍓", "pha"),
        AlphabetItem("ब", "बत्तख", "🦆", "ba"),
        AlphabetItem("भ", "भालू", "🐻", "bha"),
        AlphabetItem("म", "मछली", "🐟", "ma"),
        AlphabetItem("य", "यज्ञ", "🔥", "ya"),
        AlphabetItem("र", "रथ", "🛞", "ra"),
        AlphabetItem("ल", "लट्टू", "🪀", "la"),
        AlphabetItem("व", "वन", "🌲", "va"),
        AlphabetItem("श", "शलगम", "🥬", "sha"),
        AlphabetItem("ष", "षट्कोण", "⬢", "sha"),
        AlphabetItem("स", "सूरज", "☀️", "sa"),
        AlphabetItem("ह", "हाथी", "🐘", "ha"),
        AlphabetItem("क्ष", "क्षत्रिय", "🛡️", "ksha"),
        AlphabetItem("त्र", "त्रिशूल", "🔱", "tra"),
        AlphabetItem("ज्ञ", "ज्ञानी", "📚", "gya")
    )

    private val hindiNumbersMap = mapOf(
        0 to "शून्य", 1 to "एक", 2 to "दो", 3 to "तीन", 4 to "चार", 5 to "पाँच",
        6 to "छह", 7 to "सात", 8 to "आठ", 9 to "नौ", 10 to "दस",
        11 to "ग्यारह", 12 to "बारह", 13 to "तेरह", 14 to "चौदह", 15 to "पंद्रह",
        16 to "सोलह", 17 to "सत्रह", 18 to "अठारह", 19 to "उन्नीस", 20 to "बीस",
        30 to "तीस", 40 to "चालीस", 50 to "पचास", 60 to "साठ", 70 to "सत्तर",
        80 to "अस्सी", 90 to "नब्बे", 100 to "सौ", 1000 to "हज़ार"
    )

    fun getHindiNumberSpelling(num: Int): String {
        if (num <= 20) return hindiNumbersMap[num] ?: num.toString()
        if (num < 100) {
            val tens = (num / 10) * 10
            val units = num % 10
            return if (units == 0) hindiNumbersMap[tens] ?: num.toString()
            else "${hindiNumbersMap[tens]} ${hindiNumbersMap[units]}"
        }
        if (num < 1000) {
            val hundreds = num / 100
            val remainder = num % 100
            val hundredText = if (hundreds == 1) "एक सौ" else "${getHindiNumberSpelling(hundreds)} सौ"
            return if (remainder > 0) "$hundredText ${getHindiNumberSpelling(remainder)}" else hundredText
        }
        if (num < 100000) {
            val thousands = num / 1000
            val remainder = num % 1000
            val thousandText = if (thousands == 1) "एक हज़ार" else "${getHindiNumberSpelling(thousands)} हज़ार"
            return if (remainder > 0) "$thousandText ${getHindiNumberSpelling(remainder)}" else thousandText
        }
        return num.toString()
    }

    fun getNumberFact(num: Int, language: String): String = when (num) {
        0 -> "Zero is the only number that can't be represented in Roman numerals."
        1 -> "1 is the first and smallest natural number."
        7 -> "7 is considered a lucky number in many cultures around the world."
        13 -> "13 is often considered a special number in stories and puzzles."
        100 -> "100 is the square of 10 (10 x 10 = 100)."
        200 -> "200 is the sum of the first 20 even numbers."
        500 -> "500 is half of one thousand!"
        1000 -> "1000 is 10 cubed (10 x 10 x 10 = 1000)."
        else -> {
            val word = when (language) {
                "marathi" -> getMarathiNumberSpelling(num)
                "hindi" -> getHindiNumberSpelling(num)
                else -> getEnglishNumberSpelling(num)
            }
            "You're exploring numbers! $num is \"$word\"."
        }
    }

    val dailyRoutine = listOf(
        RoutineItem("06:00", "Wake up", "सकाळी उठणे", "सुबह उठना"),
        RoutineItem("06:30", "Exercise", "व्यायाम", "व्यायाम"),
        RoutineItem("07:30", "Breakfast", "नाश्ता", "नाश्ता"),
        RoutineItem("09:00", "Study Time", "अभ्यास", "पढ़ाई"),
        RoutineItem("13:00", "Lunch", "दुपारचे जेवण", "दोपहर का खाना"),
        RoutineItem("15:00", "Rest", "विश्रांती", "आराम"),
        RoutineItem("17:00", "Play Time", "खेळण्याची वेळ", "खेलने का समय"),
        RoutineItem("20:00", "Dinner", "रात्रीचे जेवण", "रात का खाना"),
        RoutineItem("22:00", "Sleep", "झोपणे", "सोना")
    )
}
