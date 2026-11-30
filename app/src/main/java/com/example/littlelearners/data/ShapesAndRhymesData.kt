package com.example.littlelearners.data

import androidx.compose.ui.graphics.Color

data class VoicePersonality(
    val rate: Float,
    val pitch: Float,
    val label: String
)

data class ShapeItem(
    val name: String,
    val sides: String,
    val emoji: String,
    val key: String,
    val fact: String,
    val color: Color,
    val voice: VoicePersonality
)

data class ColorItem(
    val name: String,
    val hex: String,
    val color: Color,
    val emoji: String,
    val fact: String,
    val voice: VoicePersonality
)

data class ShapesQuizQuestion(
    val question: String,
    val options: List<String>,
    val answer: String,
    val type: String,
    val speakText: String
)

data class RhymeItem(
    val id: String,
    val title: String,
    val language: String, // "en", "hi", "mr"
    val category: String, // "Animals", "Numbers", "Nature", "Habits", "Bedtime", "Phonics", "Fruits"
    val lyrics: List<String>,
    val color: Color,
    val emoji: String,
    val durationSec: Int,
    val isFavorite: Boolean = false
)

object ShapesAndRhymesData {
    val shapes = listOf(
        ShapeItem("Circle", "Infinite", "⭕", "circle", "A circle has no corners!", Color(0xFF3498DB), VoicePersonality(0.9f, 1.1f, "gentle")),
        ShapeItem("Triangle", "3", "🔺", "triangle", "Triangles are the strongest shape!", Color(0xFFE74C3C), VoicePersonality(1.0f, 1.0f, "confident")),
        ShapeItem("Square", "4", "⬛", "square", "All sides are equal in a square!", Color(0xFF2ECC71), VoicePersonality(0.8f, 0.9f, "steady")),
        ShapeItem("Rectangle", "4", "🟦", "rectangle", "Opposite sides are equal!", Color(0xFF2980B9), VoicePersonality(1.1f, 1.0f, "energetic")),
        ShapeItem("Pentagon", "5", "⬟", "pentagon", "The Pentagon building has this shape!", Color(0xFF9B59B6), VoicePersonality(0.9f, 1.2f, "proud")),
        ShapeItem("Hexagon", "6", "⬢", "hexagon", "Honeycombs are made of hexagons!", Color(0xFFF39C12), VoicePersonality(1.0f, 0.8f, "wise")),
        ShapeItem("Star", "10", "⭐", "star", "Stars twinkle in the night sky!", Color(0xFFF1C40F), VoicePersonality(1.2f, 1.3f, "magical")),
        ShapeItem("Heart", "Curved", "❤️", "heart", "Hearts symbolize love!", Color(0xFFE91E63), VoicePersonality(0.7f, 1.4f, "loving")),
        ShapeItem("Diamond", "4", "♦️", "diamond", "Diamonds are precious gems!", Color(0xFF00BCD4), VoicePersonality(1.1f, 1.1f, "sparkling")),
        ShapeItem("Oval", "Curved", "🥚", "oval", "Eggs have an oval shape!", Color(0xFFFF9800), VoicePersonality(0.8f, 1.0f, "smooth")),
        ShapeItem("Crescent", "Curved", "🌙", "crescent", "The moon appears as a crescent sometimes!", Color(0xFF5C6BC0), VoicePersonality(0.7f, 0.9f, "mysterious")),
        ShapeItem("Cross", "12", "➕", "cross", "A cross has intersecting lines!", Color(0xFF26A69A), VoicePersonality(1.0f, 1.0f, "balanced")),
        ShapeItem("Arrow", "7", "➡️", "arrow", "Arrows point in a direction!", Color(0xFFEF5350), VoicePersonality(1.3f, 1.0f, "direct")),
        ShapeItem("Spiral", "Curved", "🌀", "spiral", "Spirals are common in nature like seashells!", Color(0xFF7E57C2), VoicePersonality(0.7f, 1.1f, "twirly")),
        ShapeItem("Cloud", "Curved", "☁️", "cloud", "Clouds are fluffy and white!", Color(0xFF42A5F5), VoicePersonality(0.6f, 0.8f, "soft"))
    )

    val colors = listOf(
        ColorItem("Red", "#FF0000", Color(0xFFFF0000), "🔴", "Red is the color of apples!", VoicePersonality(1.0f, 1.0f, "bold")),
        ColorItem("Orange", "#FFA500", Color(0xFFFFA500), "🟠", "Oranges are orange in color!", VoicePersonality(1.1f, 1.1f, "energetic")),
        ColorItem("Yellow", "#FFD600", Color(0xFFFFD600), "🟡", "The sun looks yellow!", VoicePersonality(1.2f, 1.2f, "bright")),
        ColorItem("Green", "#008000", Color(0xFF008000), "🟢", "Leaves are usually green!", VoicePersonality(0.9f, 1.0f, "fresh")),
        ColorItem("Blue", "#0000FF", Color(0xFF0055FF), "🔵", "The ocean appears blue!", VoicePersonality(0.8f, 0.9f, "calm")),
        ColorItem("Purple", "#800080", Color(0xFF800080), "🟣", "Grapes can be purple!", VoicePersonality(0.7f, 1.3f, "royal")),
        ColorItem("Pink", "#FF80AB", Color(0xFFFF80AB), "🌸", "Pink is a pretty color!", VoicePersonality(1.3f, 1.4f, "sweet")),
        ColorItem("Brown", "#8D4E2A", Color(0xFF8D4E2A), "🟤", "Chocolate is brown!", VoicePersonality(0.7f, 0.8f, "rich")),
        ColorItem("Black", "#1E1E1E", Color(0xFF1E1E1E), "⚫", "Night sky is black!", VoicePersonality(0.6f, 0.7f, "deep")),
        ColorItem("White", "#FFFFFF", Color(0xFFFFFFFF), "⚪", "Snow is white!", VoicePersonality(1.0f, 1.1f, "pure")),
        ColorItem("Gray", "#808080", Color(0xFF808080), "🐘", "Elephants are often gray!", VoicePersonality(0.8f, 0.8f, "balanced")),
        ColorItem("Gold", "#FFD700", Color(0xFFFFD700), "🥇", "Gold medals are awarded for first place!", VoicePersonality(1.2f, 1.2f, "premium")),
        ColorItem("Silver", "#C0C0C0", Color(0xFFC0C0C0), "🥈", "Silver medals are awarded for second place!", VoicePersonality(1.1f, 1.0f, "sleek")),
        ColorItem("Cyan", "#00BCD4", Color(0xFF00BCD4), "💧", "Cyan is a blue-green color!", VoicePersonality(0.9f, 1.1f, "refreshing")),
        ColorItem("Magenta", "#E91E63", Color(0xFFE91E63), "🌺", "Magenta is a purplish-red color!", VoicePersonality(1.0f, 1.3f, "vibrant"))
    )

    val shapesQuizQuestions = listOf(
        ShapesQuizQuestion("Which shape has exactly 3 sides?", listOf("Circle", "Triangle", "Square", "Pentagon"), "Triangle", "shapes", "Which shape has exactly three sides? Circle, Triangle, Square, or Pentagon?"),
        ShapesQuizQuestion("What color is the sun usually?", listOf("Blue", "Green", "Yellow", "Red"), "Yellow", "colors", "What color is the sun usually? Blue, Green, Yellow, or Red?"),
        ShapesQuizQuestion("How many sides does a hexagon have?", listOf("Four", "Five", "Six", "Seven"), "Six", "shapes", "How many sides does a hexagon have? Four, Five, Six, or Seven?"),
        ShapesQuizQuestion("Which color is represented by #FF0000?", listOf("Blue", "Green", "Red", "Yellow"), "Red", "colors", "Which color is represented by F F zero zero zero zero? Blue, Green, Red, or Yellow?"),
        ShapesQuizQuestion("Which shape is similar to an egg?", listOf("Circle", "Square", "Oval", "Triangle"), "Oval", "shapes", "Which shape is similar to an egg? Circle, Square, Oval, or Triangle?"),
        ShapesQuizQuestion("What color are most tree leaves?", listOf("Blue", "Green", "Red", "Yellow"), "Green", "colors", "What color are most tree leaves? Blue, Green, Red, or Yellow?"),
        ShapesQuizQuestion("Which shape has no corners?", listOf("Triangle", "Circle", "Square", "Star"), "Circle", "shapes", "Which shape has no corners? Triangle, Circle, Square, or Star?"),
        ShapesQuizQuestion("What color is chocolate?", listOf("Brown", "Green", "Blue", "Pink"), "Brown", "colors", "What color is chocolate? Brown, Green, Blue, or Pink?"),
        ShapesQuizQuestion("Which shape has 5 sides?", listOf("Square", "Pentagon", "Hexagon", "Star"), "Pentagon", "shapes", "Which shape has five sides? Square, Pentagon, Hexagon, or Star?"),
        ShapesQuizQuestion("What color is the night sky?", listOf("White", "Blue", "Black", "Purple"), "Black", "colors", "What color is the night sky? White, Blue, Black, or Purple?")
    )

    val rhymes = listOf(
        // --- English Rhymes ---
        RhymeItem(
            id = "twinkle",
            title = "Twinkle Twinkle Little Star",
            language = "en",
            category = "Bedtime",
            lyrics = listOf(
                "Twinkle, twinkle, little star,",
                "How I wonder what you are!",
                "Up above the world so high,",
                "Like a diamond in the sky.",
                "Twinkle, twinkle, little star,",
                "How I wonder what you are!"
            ),
            color = Color(0xFFF39C12),
            emoji = "🌟",
            durationSec = 30
        ),
        RhymeItem(
            id = "baabaa",
            title = "Baa Baa Black Sheep",
            language = "en",
            category = "Animals",
            lyrics = listOf(
                "Baa, baa, black sheep,",
                "Have you any wool?",
                "Yes sir, yes sir,",
                "Three bags full!",
                "One for the master,",
                "One for the dame,",
                "And one for the little boy",
                "Who lives down the lane."
            ),
            color = Color(0xFF9B59B6),
            emoji = "🐑",
            durationSec = 25
        ),
        RhymeItem(
            id = "humpty",
            title = "Humpty Dumpty",
            language = "en",
            category = "Habits",
            lyrics = listOf(
                "Humpty Dumpty sat on a wall,",
                "Humpty Dumpty had a great fall.",
                "All the king's horses",
                "And all the king's men",
                "Couldn't put Humpty together again."
            ),
            color = Color(0xFF3498DB),
            emoji = "🥚",
            durationSec = 20
        ),
        RhymeItem(
            id = "jackjill",
            title = "Jack and Jill",
            language = "en",
            category = "Nature",
            lyrics = listOf(
                "Jack and Jill went up the hill",
                "To fetch a pail of water.",
                "Jack fell down and broke his crown,",
                "And Jill came tumbling after."
            ),
            color = Color(0xFFE74C3C),
            emoji = "⛰️",
            durationSec = 18
        ),
        RhymeItem(
            id = "itsybitsy",
            title = "Itsy Bitsy Spider",
            language = "en",
            category = "Animals",
            lyrics = listOf(
                "The itsy bitsy spider climbed up the water spout.",
                "Down came the rain and washed the spider out.",
                "Out came the sun and dried up all the rain,",
                "And the itsy bitsy spider climbed up the spout again."
            ),
            color = Color(0xFFFF6B6B),
            emoji = "🕷️",
            durationSec = 22
        ),
        RhymeItem(
            id = "hickory",
            title = "Hickory Dickory Dock",
            language = "en",
            category = "Numbers",
            lyrics = listOf(
                "Hickory dickory dock,",
                "The mouse ran up the clock.",
                "The clock struck one,",
                "The mouse ran down,",
                "Hickory dickory dock."
            ),
            color = Color(0xFF8E44AD),
            emoji = "🕰️",
            durationSec = 18
        ),
        RhymeItem(
            id = "oldmacdonald",
            title = "Old MacDonald Had a Farm",
            language = "en",
            category = "Animals",
            lyrics = listOf(
                "Old MacDonald had a farm, E-I-E-I-O!",
                "And on his farm he had a cow, E-I-E-I-O!",
                "With a moo moo here, and a moo moo there,",
                "Here a moo, there a moo, everywhere a moo moo!",
                "Old MacDonald had a farm, E-I-E-I-O!"
            ),
            color = Color(0xFF4CAF50),
            emoji = "🐄",
            durationSec = 28
        ),
        RhymeItem(
            id = "wheelsbus",
            title = "The Wheels on the Bus",
            language = "en",
            category = "Phonics",
            lyrics = listOf(
                "The wheels on the bus go round and round,",
                "Round and round, round and round.",
                "The wheels on the bus go round and round,",
                "All through the town!"
            ),
            color = Color(0xFF00BCD4),
            emoji = "🚌",
            durationSec = 24
        ),
        RhymeItem(
            id = "fiveducks",
            title = "Five Little Ducks",
            language = "en",
            category = "Numbers",
            lyrics = listOf(
                "Five little ducks went out one day,",
                "Over the hill and far away.",
                "Mother duck said, 'Quack, quack, quack, quack,'",
                "But only four little ducks came back!"
            ),
            color = Color(0xFFFF9800),
            emoji = "🦆",
            durationSec = 26
        ),
        RhymeItem(
            id = "headshoulders",
            title = "Head, Shoulders, Knees and Toes",
            language = "en",
            category = "Habits",
            lyrics = listOf(
                "Head, shoulders, knees and toes, knees and toes!",
                "Head, shoulders, knees and toes, knees and toes!",
                "And eyes and ears and mouth and nose,",
                "Head, shoulders, knees and toes, knees and toes!"
            ),
            color = Color(0xFFE91E63),
            emoji = "🙋‍♂️",
            durationSec = 20
        ),

        // --- Hindi Rhymes (हिंदी बाल कविताएँ) ---
        RhymeItem(
            id = "machhli_jal",
            title = "मछली जल की रानी है",
            language = "hi",
            category = "Animals",
            lyrics = listOf(
                "मछली जल की रानी है,",
                "जीवन उसका पानी है।",
                "हाथ लगाओ तो डर जाएगी,",
                "बाहर निकालो तो मर जाएगी।",
                "पानी में डालो तैर जाएगी!"
            ),
            color = Color(0xFF0288D1),
            emoji = "🐟",
            durationSec = 22
        ),
        RhymeItem(
            id = "nani_morni",
            title = "नानी तेरी मोरनी को मोर ले गए",
            language = "hi",
            category = "Nature",
            lyrics = listOf(
                "नानी तेरी मोरनी को मोर ले गए,",
                "बाकी जो बचा था काले चोर ले गए!",
                "खाके पीके मोटे होके चोर बैठे रेल में,",
                "चोरों वाला डिब्बा पहुँचा सीधे जेल में!"
            ),
            color = Color(0xFF7B1FA2),
            emoji = "🦚",
            durationSec = 28
        ),
        RhymeItem(
            id = "chanda_mama",
            title = "चंदा मामा दूर के",
            language = "hi",
            category = "Bedtime",
            lyrics = listOf(
                "चंदा मामा दूर के,",
                "पुए पकाएँ बूर के।",
                "आप खाएँ थाली में,",
                "मुन्ने को दें प्याली में।",
                "प्याली गई टूट, मुन्ना गया रूठ!",
                "लाएँगे नई प्यालियाँ, बजाओ मीठी तालियाँ!"
            ),
            color = Color(0xFF5C6BC0),
            emoji = "🌙",
            durationSec = 30
        ),
        RhymeItem(
            id = "hathi_raja",
            title = "हाथी राजा कहाँ चले",
            language = "hi",
            category = "Animals",
            lyrics = listOf(
                "हाथी राजा कहाँ चले,",
                "सूँड हिलाकर कहाँ चले?",
                "मेरे घर भी आओ ना,",
                "हलवा पूरी खाओ ना!",
                "आओ बैठो कुर्सी पर,",
                "कुर्सी बोली चटपट चटपट!"
            ),
            color = Color(0xFF388E3C),
            emoji = "🐘",
            durationSec = 24
        ),
        RhymeItem(
            id = "titli_rani",
            title = "तितली रानी तितली रानी",
            language = "hi",
            category = "Nature",
            lyrics = listOf(
                "तितली रानी, तितली रानी,",
                "इतने सुंदर पंख कहाँ से लाई?",
                "क्या तुम कोई परी देश की राजकुमारी हो?",
                "फूलों पर मँडराती हो, सबको खुश कर जाती हो!"
            ),
            color = Color(0xFFEC407A),
            emoji = "🦋",
            durationSec = 22
        ),
        RhymeItem(
            id = "barish_aai",
            title = "बारिश आई छम छम छम",
            language = "hi",
            category = "Nature",
            lyrics = listOf(
                "बारिश आई छम छम छम,",
                "छाता लेकर निकले हम!",
                "पैर फिसल गया गिर गए हम,",
                "नीचे छाता ऊपर हम!"
            ),
            color = Color(0xFF00ACC1),
            emoji = "☔",
            durationSec = 18
        ),
        RhymeItem(
            id = "ek_do_teen_ginti",
            title = "एक दो तीन चार गिनती",
            language = "hi",
            category = "Numbers",
            lyrics = listOf(
                "एक दो तीन चार, आओ मिलकर करें प्यार।",
                "पाँच छह सात आठ, रोज़ पढ़ें अपना पाठ।",
                "नौ और दस, हो गई गिनती बस!"
            ),
            color = Color(0xFFFB8C00),
            emoji = "🔢",
            durationSec = 20
        ),
        RhymeItem(
            id = "aaha_tamatar",
            title = "आहा टमाटर बड़ा मजेदार",
            language = "hi",
            category = "Fruits",
            lyrics = listOf(
                "आहा टमाटर बड़ा मजेदार, वाह टमाटर बड़ा मजेदार!",
                "एक दिन इसको चूहे ने खाया, बिल्लियों को भी मार भगाया!",
                "आहा टमाटर बड़ा मजेदार!"
            ),
            color = Color(0xFFE53935),
            emoji = "🍅",
            durationSec = 20
        ),
        RhymeItem(
            id = "aalu_kachalu",
            title = "आलू कचालू बेटा कहाँ गए थे",
            language = "hi",
            category = "Fruits",
            lyrics = listOf(
                "आलू कचालू बेटा कहाँ गए थे?",
                "बैंगन की टोकरी में सो रहे थे।",
                "बैंगन ने लात मारी रो रहे थे,",
                "मम्मी ने प्यार किया हँस रहे थे!"
            ),
            color = Color(0xFF8D6E63),
            emoji = "🥔",
            durationSec = 22
        ),

        // --- Marathi Rhymes (मराठी बालगीते) ---
        RhymeItem(
            id = "ye_re_pavsa",
            title = "ये रे ये रे पावसा",
            language = "mr",
            category = "Nature",
            lyrics = listOf(
                "ये रे ये रे पावसा,",
                "तुला देतो पैसा।",
                "पैसा झाला खोटा,",
                "पाऊस आला मोठा!",
                "ये ग ये ग सरी,",
                "माझे मडके भरी!"
            ),
            color = Color(0xFF0288D1),
            emoji = "🌧️",
            durationSec = 20
        ),
        RhymeItem(
            id = "chandoba_bhaglas_ka",
            title = "चांदोबा चांदोबा भागलास का?",
            language = "mr",
            category = "Bedtime",
            lyrics = listOf(
                "चांदोबा चांदोबा भागलास का?",
                "निंबोणीच्या झाडामागे लपलास का?",
                "निंबोणीचे झाड गोड लिंबाचे,",
                "माझ्या बाळाला डोळे झोपेचे!"
            ),
            color = Color(0xFF3F51B5),
            emoji = "🌙",
            durationSec = 24
        ),
        RhymeItem(
            id = "atak_matak",
            title = "अटक मटक चवळी चटक",
            language = "mr",
            category = "Habits",
            lyrics = listOf(
                "अटक मटक चवळी चटक,",
                "चवळी लागली गोड गोड।",
                "बाळाला आवडते शेव आणि चिवडा,",
                "छान छान गाणी गाऊया!"
            ),
            color = Color(0xFF8E24AA),
            emoji = "🥣",
            durationSec = 18
        ),
        RhymeItem(
            id = "sasa_kasav",
            title = "ससा आणि कासव",
            language = "mr",
            category = "Animals",
            lyrics = listOf(
                "ससा पळाला वेगाने शर्यतीत,",
                "कासव चालले हळूहळू शिस्तीत।",
                "ससा झोपला वाटेत झाडाखाली,",
                "कासवाने जिंकली शर्यत छान!"
            ),
            color = Color(0xFF4CAF50),
            emoji = "🐇🐢",
            durationSec = 25
        ),
        RhymeItem(
            id = "nach_re_mora",
            title = "नाच रे मोरा आंब्याच्या वनात",
            language = "mr",
            category = "Nature",
            lyrics = listOf(
                "नाच रे मोरा, आंब्याच्या वनात नाच रे मोरा!",
                "ढग उपळले काळे काळे, सांडली पाणी हे पाणी।",
                "फुलवून पिसारा नाच रे मोरा!"
            ),
            color = Color(0xFF009688),
            emoji = "🦚",
            durationSec = 26
        ),
        RhymeItem(
            id = "mamachya_gavala",
            title = "मामाच्या गावाला जाऊया",
            language = "mr",
            category = "Nature",
            lyrics = listOf(
                "झुक झुक आगगाडी मामाच्या गावाला जाऊया!",
                "मामाचा गाव छान छान, खाऊया आंबे पिकलेले गोड।",
                "आनंदाने बागडूया मामाच्या गावी!"
            ),
            color = Color(0xFFFF9800),
            emoji = "🚂",
            durationSec = 24
        ),
        RhymeItem(
            id = "jhuk_jhuk_aagngadi",
            title = "झुक झुक आगीनगाडी",
            language = "mr",
            category = "Phonics",
            lyrics = listOf(
                "झुक झुक आगीनगाडी धुरांच्या रेषा काढत धावे।",
                "झाडे शेते मागे पळती, शिट्टी वाजवत गाडी धावे।",
                "छुक छुक छुक छुक झुक झुक!"
            ),
            color = Color(0xFFE91E63),
            emoji = "🚆",
            durationSec = 22
        ),
        RhymeItem(
            id = "lahan_majhi_bahuli",
            title = "लहान माझी बाहुली",
            language = "mr",
            category = "Habits",
            lyrics = listOf(
                "लहान माझी बाहुली मोठी तिची सावली।",
                "घालते छान पोलके, लावते छान टिकली।",
                "हसते खेळते आनंदात!"
            ),
            color = Color(0xFFFF4081),
            emoji = "🧸",
            durationSec = 20
        ),
        RhymeItem(
            id = "manjarala_ala_tap",
            title = "मांजराला आला ताप",
            language = "mr",
            category = "Animals",
            lyrics = listOf(
                "मांजराला आला ताप, डॉक्टर आले धावत।",
                "औषध दिले गोड गोड, मांजर पळाले म्याऊ म्याऊ!",
                "म्याऊ म्याऊ म्याऊ म्याऊ!"
            ),
            color = Color(0xFF795548),
            emoji = "🐱",
            durationSec = 22
        ),
        RhymeItem(
            id = "safarchand_lal_lal",
            title = "सफरचंद लाल लाल",
            language = "mr",
            category = "Fruits",
            lyrics = listOf(
                "सफरचंद लाल लाल गोड गोड रसाळ,",
                "रोज खाऊया एक सफरचंद ताजे ताजे।",
                "आरोग्य राहील छान छान!"
            ),
            color = Color(0xFFD32F2F),
            emoji = "🍎",
            durationSec = 18
        )
    )
}
