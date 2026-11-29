package com.example.littlelearners.data

data class LanguageWordItem(
    val glyph: String,
    val word: String,
    val transliteration: String,
    val meaning: String,
    val emoji: String,
    val pronunciationHint: String,
    val phoneticSpeech: String
)

data class MatraVowelSpec(
    val vowel: String,
    val sign: String,
    val label: String,
    val phoneticSuffix: String
)

data class WordBuilderItem(
    val parts: List<String>,
    val word: String,
    val transliteration: String,
    val meaning: String,
    val emoji: String,
    val phoneticSpeech: String
)

data class LanguageSentenceItem(
    val category: String,
    val nativeText: String,
    val transliteration: String,
    val meaning: String,
    val emoji: String,
    val phoneticSpeech: String
)

data class RegionalRhymeOrStory(
    val title: String,
    val subtitle: String,
    val emoji: String,
    val lines: List<String>,
    val phoneticSpeech: String
)

data class LanguageExercise(
    val prompt: String,
    val speakText: String,
    val phoneticSpeech: String,
    val options: List<String>,
    val correctOption: String
)

object LanguageAcademyData {
    // ENGLISH
    val englishCategories = mapOf(
        "Phonics" to listOf(
            LanguageWordItem("A", "/æ/ Apple", "a", "Short A sound", "🍎", "A for Apple", "A for Apple"),
            LanguageWordItem("B", "/b/ Ball", "b", "Bouncing B sound", "⚽", "B for Ball", "B for Ball"),
            LanguageWordItem("C", "/k/ Cat", "k", "Hard C sound", "🐱", "C for Cat", "C for Cat"),
            LanguageWordItem("S", "/s/ Sun", "s", "Sizzling S sound", "☀️", "S for Sun", "S for Sun"),
            LanguageWordItem("T", "/t/ Tree", "t", "Crisp T sound", "🌳", "T for Tree", "T for Tree")
        ),
        "Fruits & Veggies" to listOf(
            LanguageWordItem("🍎", "Apple", "ap-ple", "Crunchy sweet fruit", "🍎", "Apple", "Apple"),
            LanguageWordItem("🍌", "Banana", "ba-na-na", "Yellow curved fruit", "🍌", "Banana", "Banana"),
            LanguageWordItem("🥭", "Mango", "man-go", "King of fruits", "🥭", "Mango", "Mango"),
            LanguageWordItem("🥕", "Carrot", "car-rot", "Orange crunchy vegetable", "🥕", "Carrot", "Carrot"),
            LanguageWordItem("🍅", "Tomato", "to-ma-to", "Juicy red vegetable", "🍅", "Tomato", "Tomato")
        ),
        "Body Parts" to listOf(
            LanguageWordItem("👀", "Eyes", "eyes", "We see with our eyes", "👀", "Eyes", "Eyes"),
            LanguageWordItem("👂", "Ears", "ears", "We hear sounds with ears", "👂", "Ears", "Ears"),
            LanguageWordItem("👃", "Nose", "nose", "We smell flowers with nose", "👃", "Nose", "Nose"),
            LanguageWordItem("✋", "Hand", "hand", "We wave and draw with hands", "✋", "Hand", "Hand"),
            LanguageWordItem("🦶", "Foot", "foot", "We walk and jump with feet", "🦶", "Foot", "Foot")
        ),
        "Objects & Sentences" to listOf(
            LanguageWordItem("📖", "I read a book.", "", "Simple sentence", "📖", "I read a book", "I read a book"),
            LanguageWordItem("☀️", "The sun is bright.", "", "Simple sentence", "☀️", "The sun is bright", "The sun is bright"),
            LanguageWordItem("🐶", "My dog is happy.", "", "Simple sentence", "🐶", "My dog is happy", "My dog is happy"),
            LanguageWordItem("💧", "Please drink water.", "", "Polite habit", "💧", "Please drink water", "Please drink water"),
            LanguageWordItem("🙏", "Thank you, friend!", "", "Good manners", "🙏", "Thank you friend", "Thank you friend")
        )
    )

    // COMPLETE HINDI SWAR (13)
    val hindiSwar = listOf(
        LanguageWordItem("अ", "अनार", "Anaar", "Pomegranate", "🍎", "अ से अनार", "Uh say anaar"),
        LanguageWordItem("आ", "आम", "Aam", "Mango", "🥭", "आ से आम", "Aa say aam"),
        LanguageWordItem("इ", "इमली", "Imli", "Tamarind", "🌿", "इ से इमली", "Ee say imli"),
        LanguageWordItem("ई", "ईख", "Eekh", "Sugarcane", "🎋", "ई से ईख", "Eee say eekh"),
        LanguageWordItem("उ", "उल्लू", "Ulloo", "Owl", "🦉", "उ से उल्लू", "Oo say ulloo"),
        LanguageWordItem("ऊ", "ऊन", "Oon", "Wool", "🧶", "ऊ से ऊन", "Oooo say oon"),
        LanguageWordItem("ऋ", "ऋषि", "Rishi", "Sage", "🧘", "ऋ से ऋषि", "Ri say rishi"),
        LanguageWordItem("ए", "एड़ी", "Edi", "Heel", "🦶", "ए से एड़ी", "Ay say edi"),
        LanguageWordItem("ऐ", "ऐनक", "Ainak", "Spectacles", "👓", "ऐ से ऐनक", "Ai say ainak"),
        LanguageWordItem("ओ", "ओखली", "Okhli", "Mortar", "🥣", "ओ से ओखली", "Oh say okhli"),
        LanguageWordItem("औ", "औरत", "Aurat", "Woman", "👩", "औ से औरत", "Au say aurat"),
        LanguageWordItem("अं", "अंगूर", "Angoor", "Grapes", "🍇", "अं से अंगूर", "Am say angoor"),
        LanguageWordItem("अः", "प्रातः", "Praatah", "Morning / Visarga", "🌅", "अः खाली", "Aha")
    )

    // COMPLETE HINDI VYANJAN (36)
    val hindiVyanjan = listOf(
        LanguageWordItem("क", "कमल", "Kamal", "Lotus", "🪷", "क से कमल", "Ka say kamal"),
        LanguageWordItem("ख", "खरगोश", "Khargosh", "Rabbit", "🐰", "ख से खरगोश", "Kha say khargosh"),
        LanguageWordItem("ग", "गमला", "Gamla", "Flower pot", "🪴", "ग से गमला", "Ga say gamla"),
        LanguageWordItem("घ", "घर", "Ghar", "House", "🏠", "घ से घर", "Gha say ghar"),
        LanguageWordItem("ङ", "अंग", "Ang", "Nasal sound", "🔊", "ङ खाली", "Nga"),
        LanguageWordItem("च", "चम्मच", "Chammach", "Spoon", "🥄", "च से चम्मच", "Cha say chammach"),
        LanguageWordItem("छ", "छतरी", "Chhatri", "Umbrella", "☔", "छ से छतरी", "Chha say chhatri"),
        LanguageWordItem("ज", "जहाज", "Jahaaz", "Ship", "🚢", "ज से जहाज", "Ja say jahaaz"),
        LanguageWordItem("झ", "झंडा", "Jhanda", "Flag", "🚩", "झ से झंडा", "Jha say jhanda"),
        LanguageWordItem("ञ", "ञ", "Nya", "Palatal nasal", "🔊", "ञ खाली", "Nya"),
        LanguageWordItem("ट", "टमाटर", "Tamaatar", "Tomato", "🍅", "ट से टमाटर", "Ta say tamaatar"),
        LanguageWordItem("ठ", "ठठेरा", "Thathera", "Tinker", "🔨", "ठ से ठठेरा", "Tha say thathera"),
        LanguageWordItem("ड", "डमरू", "Damroo", "Small drum", "🥁", "ड से डमरू", "Da say damroo"),
        LanguageWordItem("ढ", "ढोलक", "Dholak", "Drum", "🎶", "ढ से ढोलक", "Dha say dholak"),
        LanguageWordItem("ण", "बाण", "Baan", "Arrow", "🏹", "ण से बाण", "Na"),
        LanguageWordItem("त", "तितली", "Titli", "Butterfly", "🦋", "त से तितली", "Ta say titli"),
        LanguageWordItem("थ", "थर्मस", "Tharmas", "Thermos", "🧴", "थ से थर्मस", "Tha say tharmas"),
        LanguageWordItem("द", "दवात", "Davaat", "Inkpot", "🖋️", "द से दवात", "Da say davaat"),
        LanguageWordItem("ध", "धनुष", "Dhanush", "Bow", "🏹", "ध से धनुष", "Dha say dhanush"),
        LanguageWordItem("न", "नल", "Nal", "Water tap", "🚰", "न से नल", "Na say nal"),
        LanguageWordItem("प", "पतंग", "Patang", "Kite", "🪁", "प से पतंग", "Pa say patang"),
        LanguageWordItem("फ", "फल", "Phal", "Fruits", "🍓", "फ से फल", "Pha say phal"),
        LanguageWordItem("ब", "बत्तख", "Battakh", "Duck", "🦆", "ब से बत्तख", "Ba say battakh"),
        LanguageWordItem("भ", "भालू", "Bhaaloo", "Bear", "🐻", "भ से भालू", "Bha say bhaaloo"),
        LanguageWordItem("म", "मछली", "Machhli", "Fish", "🐟", "म से मछली", "Ma say machhli"),
        LanguageWordItem("य", "यज्ञ", "Yagya", "Sacred fire", "🔥", "य से यज्ञ", "Ya say yagya"),
        LanguageWordItem("र", "रथ", "Rath", "Chariot", "🛞", "र से रथ", "Ra say rath"),
        LanguageWordItem("ल", "लट्टू", "Lattoo", "Spinning top", "🪀", "ल से लट्टू", "La say lattoo"),
        LanguageWordItem("व", "वन", "Van", "Forest", "🌲", "व से वन", "Va say van"),
        LanguageWordItem("श", "शलगम", "Shalgam", "Turnip", "🥬", "श से शलगम", "Sha say shalgam"),
        LanguageWordItem("ष", "षट्कोण", "Shatkon", "Hexagon", "⬢", "ष से षट्कोण", "Sha say shatkon"),
        LanguageWordItem("स", "सूरज", "Sooraj", "Sun", "☀️", "स से सूरज", "Sa say sooraj"),
        LanguageWordItem("ह", "हाथी", "Haathi", "Elephant", "🐘", "ह से हाथी", "Ha say haathi"),
        LanguageWordItem("क्ष", "क्षत्रिय", "Kshatriya", "Warrior", "🛡️", "क्ष से क्षत्रिय", "Ksha say kshatriya"),
        LanguageWordItem("त्र", "त्रिशूल", "Trishool", "Trident", "🔱", "त्र से त्रिशूल", "Tra say trishool"),
        LanguageWordItem("ज्ञ", "ज्ञानी", "Gyaani", "Scholar", "📚", "ज्ञ से ज्ञानी", "Gya say gyaani")
    )

    // COMPLETE MARATHI SWAR (14)
    val marathiSwar = listOf(
        LanguageWordItem("अ", "अननस", "Ananas", "Pineapple", "🍍", "अ पासून अननस", "Uh paasoon ananas"),
        LanguageWordItem("आ", "आंबा", "Aambaa", "Mango", "🥭", "आ पासून आंबा", "Aa paasoon aambaa"),
        LanguageWordItem("इ", "इमारत", "Imaarat", "Building", "🏢", "इ पासून इमारत", "Ee paasoon imaarat"),
        LanguageWordItem("ई", "ईडलिंबू", "Eedlimboo", "Citron / Lemon", "🍋", "ई पासून ईडलिंबू", "Eee paasoon eedlimboo"),
        LanguageWordItem("उ", "उंदीर", "Undir", "Mouse", "🐭", "उ पासून उंदीर", "Oo paasoon undir"),
        LanguageWordItem("ऊ", "ऊस", "Oos", "Sugarcane", "🎋", "ऊ पासून ऊस", "Oooo paasoon oos"),
        LanguageWordItem("ऋ", "ऋषी", "Rishi", "Sage", "🧘", "ऋ पासून ऋषी", "Ri paasoon rishi"),
        LanguageWordItem("ए", "एक", "Ek", "One", "1️⃣", "ए पासून एक", "Ay paasoon ek"),
        LanguageWordItem("ऐ", "ऐरण", "Airan", "Anvil", "⚒️", "ऐ पासून ऐरण", "Ai paasoon airan"),
        LanguageWordItem("ओ", "ओझे", "Ojhe", "Bag / Load", "🎒", "ओ पासून ओझे", "Oh paasoon ojhe"),
        LanguageWordItem("औ", "औषध", "Aushadh", "Medicine", "💊", "औ पासून औषध", "Au paasoon aushadh"),
        LanguageWordItem("अं", "अंगठी", "Angathi", "Ring", "💍", "अं पासून अंगठी", "Am paasoon angathi"),
        LanguageWordItem("अः", "स्वतः", "Swatah", "Self", "✨", "अः", "Aha"),
        LanguageWordItem("ॲ/ऑ", "बॅट / बॉल", "Bat / Ball", "Modern Marathi vowels", "🏏", "बॅट आणि बॉल", "Bat aani ball")
    )

    // COMPLETE MARATHI VYANJAN (36 incl. ळ)
    val marathiVyanjan = listOf(
        LanguageWordItem("क", "कबूतर", "Kabootar", "Pigeon", "🐦", "क कमळाचा", "Ka kamalaachaa"),
        LanguageWordItem("ख", "खडू", "Khadoo", "Chalk", "🖍️", "ख खडूचा", "Kha khadoochyaa"),
        LanguageWordItem("ग", "गाय", "Gaay", "Cow", "🐄", "ग गायीचा", "Ga gaayeechaa"),
        LanguageWordItem("घ", "घर", "Ghar", "Home", "🏠", "घ घराचा", "Gha gharaachaa"),
        LanguageWordItem("च", "चमचा", "Chamchaa", "Spoon", "🥄", "च चमच्याचा", "Cha chamchyaachaa"),
        LanguageWordItem("छ", "छत्री", "Chhatri", "Umbrella", "☔", "छ छत्रीचा", "Chha chhatrichaa"),
        LanguageWordItem("ज", "जहाज", "Jahaaj", "Ship", "🚢", "ज जहाजाचा", "Ja jahaajaachaa"),
        LanguageWordItem("झ", "झाड", "Jhaad", "Tree", "🌳", "झ झाडाचा", "Jha jhaadaachaa"),
        LanguageWordItem("ट", "टरबूज", "Tarbooj", "Watermelon", "🍉", "ट टरबूजाचा", "Ta tarboojaachaa"),
        LanguageWordItem("ठ", "ठसा", "Thasaa", "Stamp", "🔖", "ठ ठशाचा", "Tha thashaachaa"),
        LanguageWordItem("ड", "डबा", "Dabaa", "Lunch box", "🍱", "ड डब्याचा", "Da dabyaachaa"),
        LanguageWordItem("ढ", "ढग", "Dhag", "Cloud", "☁️", "ढ ढगाचा", "Dha dhagaachaa"),
        LanguageWordItem("ण", "बाण", "Baan", "Arrow", "🏹", "ण बाणाचा", "Na baanaachaa"),
        LanguageWordItem("त", "तारा", "Taaraa", "Star", "⭐", "त ताऱ्याचा", "Ta taaryaachaa"),
        LanguageWordItem("थ", "थवा", "Thavaa", "Flock of birds", "🕊️", "थ थव्याचा", "Tha thavyaachaa"),
        LanguageWordItem("द", "दरवाजा", "Darvaajaa", "Door", "🚪", "द दरवाज्याचा", "Da darvaajyaachaa"),
        LanguageWordItem("ध", "धनुष्य", "Dhanushya", "Bow", "🏹", "ध धनुष्याचा", "Dha dhanushyaachaa"),
        LanguageWordItem("न", "नळ", "Nal", "Tap", "🚰", "न नळाचा", "Na nalaachaa"),
        LanguageWordItem("प", "पाऊस", "Paaoos", "Rain", "🌧️", "प पावसाचा", "Pa paavasaachaa"),
        LanguageWordItem("फ", "फूल", "Phool", "Flower", "🌼", "फ फुलाचा", "Pha phulaachaa"),
        LanguageWordItem("ब", "बदक", "Badak", "Duck", "🦆", "ब बदकाचा", "Ba badakaachaa"),
        LanguageWordItem("भ", "भटजी", "Bhatji", "Temple bell", "🔔", "भ भटजीचा", "Bha"),
        LanguageWordItem("म", "मांजर", "Maanjar", "Cat", "🐱", "म मांजराचा", "Ma maanjaraachaa"),
        LanguageWordItem("य", "यज्ञ", "Yadnya", "Sacred fire", "🔥", "य यज्ञाचा", "Ya"),
        LanguageWordItem("र", "रवि", "Ravi", "Sun", "☀️", "र रवीचा", "Ra raveechaa"),
        LanguageWordItem("ल", "लसूण", "Lasoon", "Garlic", "🧄", "ल लसणाचा", "La lasanaachaa"),
        LanguageWordItem("व", "वजन", "Vajan", "Weight", "⚖️", "व वजनाचा", "Va vajanaachaa"),
        LanguageWordItem("श", "शाळा", "Shaalaa", "School", "🏫", "श शाळेचा", "Sha shaalechaa"),
        LanguageWordItem("ष", "षटकोन", "Shatkon", "Hexagon", "⬢", "ष षटकोनाचा", "Sha shatkonaachaa"),
        LanguageWordItem("स", "ससा", "Sasaa", "Rabbit", "🐇", "स सशाचा", "Sa sashaachaa"),
        LanguageWordItem("ह", "हत्ती", "Hatti", "Elephant", "🐘", "ह हत्तीचा", "Ha hatteechaa"),
        LanguageWordItem("ळ", "बाळ", "Baal", "Baby", "👶", "ळ बाळाचा", "La baalaachaa"),
        LanguageWordItem("क्ष", "क्षत्रिय", "Kshatriya", "Brave", "🛡️", "क्ष क्षत्रियाचा", "Ksha"),
        LanguageWordItem("ज्ञ", "ज्ञान", "Dnyaan", "Knowledge", "📚", "ज्ञ ज्ञानाचा", "Dnya dnyaanaachaa")
    )

    // INTERACTIVE BARAKHADI & MATRA GENERATOR
    val barakhadiBaseConsonants = listOf(
        "क" to "k", "ख" to "kh", "ग" to "g", "घ" to "gh",
        "च" to "ch", "छ" to "chh", "ज" to "j", "ट" to "t",
        "त" to "t", "द" to "d", "न" to "n", "प" to "p",
        "ब" to "b", "म" to "m", "य" to "y", "र" to "r",
        "ल" to "l", "व" to "v", "श" to "sh", "स" to "s", "ह" to "h", "ळ" to "l"
    )

    val matraSpecs = listOf(
        MatraVowelSpec("अ", "", "No sign", "a"),
        MatraVowelSpec("आ", "ा", "ा (आ)", "aa"),
        MatraVowelSpec("इ", "ि", "ि (इ)", "i"),
        MatraVowelSpec("ई", "ी", "ी (ई)", "ee"),
        MatraVowelSpec("उ", "ु", "ु (उ)", "u"),
        MatraVowelSpec("ऊ", "ू", "ू (ऊ)", "oo"),
        MatraVowelSpec("ए", "े", "े (ए)", "e"),
        MatraVowelSpec("ऐ", "ै", "ै (ऐ)", "ai"),
        MatraVowelSpec("ओ", "ो", "ो (ओ)", "o"),
        MatraVowelSpec("औ", "ौ", "ौ (औ)", "au"),
        MatraVowelSpec("अं", "ं", "ं (अं)", "am"),
        MatraVowelSpec("अः", "ः", "ः (अः)", "aha")
    )

    val conjunctLetters = listOf(
        LanguageWordItem("क्ष", "क् + ष = क्ष", "ksha", "अक्षर / कक्षा (Letter/Class)", "🔤", "क् अधिक ष बरोबर क्ष", "Ksha"),
        LanguageWordItem("ज्ञ", "ज् + ञ = ज्ञ", "gya / dnya", "ज्ञान / विज्ञान (Knowledge/Science)", "📚", "ज् अधिक ञ बरोबर ज्ञ", "Dnya"),
        LanguageWordItem("त्र", "त् + र = त्र", "tra", "मित्र / पत्र (Friend/Letter)", "✉️", "त् अधिक र बरोबर त्र", "Tra"),
        LanguageWordItem("श्र", "श् + र = श्र", "shra", "श्रम / श्री (Effort)", "✨", "श् अधिक र बरोबर श्र", "Shra"),
        LanguageWordItem("प्र", "प् + र = प्र", "pra", "प्रेम / प्रार्थना (Love/Prayer)", "🙏", "प् अधिक र बरोबर प्र", "Pra"),
        LanguageWordItem("स्त", "स् + त = स्त", "sta", "नमस्ते / रस्ता (Hello/Road)", "🛣️", "स् अधिक त बरोबर स्त", "Sta")
    )

    // WORD BUILDING (शब्द रचना)
    val hindiWordBuilders = listOf(
        WordBuilderItem(listOf("घ", "र"), "घर", "Ghar", "Home", "🏠", "Gha ra ghar"),
        WordBuilderItem(listOf("क", "म", "ल"), "कमल", "Kamal", "Lotus", "🪷", "Ka ma la kamal"),
        WordBuilderItem(listOf("न", "म", "क"), "नमक", "Namak", "Salt", "🧂", "Na ma ka namak"),
        WordBuilderItem(listOf("कि", "ता", "ब"), "किताब", "Kitaab", "Book", "📖", "Ki taa ba kitaab"),
        WordBuilderItem(listOf("सु", "ब", "ह"), "सुबह", "Subah", "Morning", "🌅", "Su ba ha subah"),
        WordBuilderItem(listOf("म", "छ", "ली"), "मछली", "Machhli", "Fish", "🐟", "Ma chha lee machhli")
    )

    val marathiWordBuilders = listOf(
        WordBuilderItem(listOf("घ", "र"), "घर", "Ghar", "Home", "🏠", "Gha ra ghar"),
        WordBuilderItem(listOf("क", "म", "ळ"), "कमळ", "Kamal", "Lotus", "🪷", "Ka ma la kamal"),
        WordBuilderItem(listOf("शा", "ळा"), "शाळा", "Shaalaa", "School", "🏫", "Shaa laa shaalaa"),
        WordBuilderItem(listOf("पा", "ऊ", "स"), "पाऊस", "Paaoos", "Rain", "🌧️", "Paa oo sa paaoos"),
        WordBuilderItem(listOf("आ", "ई"), "आई", "Aaee", "Mother", "👩", "Aa ee"),
        WordBuilderItem(listOf("फु", "ल", "पा", "ख", "रू"), "फुलपाखरू", "Phulpaakharoo", "Butterfly", "🦋", "Phul paa kha roo")
    )

    // VOCABULARY & SENTENCES
    val hindiSentencesAndVocab = listOf(
        LanguageSentenceItem("Greetings", "नमस्ते! आप कैसे हैं?", "Namaste! Aap kaise hain?", "Hello! How are you?", "🙏", "Namaste aap kaise hain"),
        LanguageSentenceItem("Greetings", "मेरा नाम बडी है।", "Mera naam Buddy hai.", "My name is Buddy.", "🤖", "Mera naam Buddy hai"),
        LanguageSentenceItem("Manners", "कृपया और धन्यवाद।", "Kripaya aur Dhanyavaad.", "Please and Thank you.", "💐", "Kripaya aur dhanyavaad"),
        LanguageSentenceItem("Family", "माँ, पिताजी, दादा और दादी", "Maa, Pitaaji, Daadaa aur Daadi", "Mom, Dad, Grandpa & Grandma", "👨‍👩‍👧‍👦", "Maa pitaaji daadaa aur daadi"),
        LanguageSentenceItem("Colors", "लाल, नीला, पीला, हरा", "Laal, Neela, Peela, Hara", "Red, Blue, Yellow, Green", "🎨", "Laal neela peela hara"),
        LanguageSentenceItem("Numbers", "एक, दो, तीन, चार, पाँच", "Ek, Do, Teen, Chaar, Paanch", "One, Two, Three, Four, Five", "🔢", "Ek do teen chaar paanch"),
        LanguageSentenceItem("Daily", "मैं रोज़ स्कूल जाता हूँ।", "Main roz school jaata hoon.", "I go to school every day.", "🏫", "Main roz school jaata hoon")
    )

    val marathiSentencesAndVocab = listOf(
        LanguageSentenceItem("Greetings", "नमस्कार! तुम्ही कसे आहात?", "Namaskaar! Tumhi kase aahaat?", "Hello! How are you?", "🙏", "Namaskaar tumhi kase aahaat"),
        LanguageSentenceItem("Greetings", "माझे नाव बडी आहे.", "Maajhe naav Buddy aahe.", "My name is Buddy.", "🤖", "Maajhe naav Buddy aahe"),
        LanguageSentenceItem("Manners", "कृपया आणि आभार / धन्यवाद.", "Kripaya aani Dhanyavaad.", "Please and Thank you.", "💐", "Kripaya aani dhanyavaad"),
        LanguageSentenceItem("Family", "आई, बाबा, आजोबा आणि आजी", "Aaee, Baabaa, Aajobaa aani Aajee", "Mom, Dad, Grandpa & Grandma", "👨‍👩‍👧‍👦", "Aaee baabaa aajobaa aani aajee"),
        LanguageSentenceItem("Colors", "लाल, निळा, पिवळा, हिरवा", "Laal, Nilaa, Pivalaa, Hirvaa", "Red, Blue, Yellow, Green", "🎨", "Laal nilaa pivalaa hirvaa"),
        LanguageSentenceItem("Numbers", "एक, दोन, तीन, चार, पाच", "Ek, Don, Teen, Chaar, Paach", "One, Two, Three, Four, Five", "🔢", "Ek don teen chaar paach"),
        LanguageSentenceItem("Daily", "मला मराठी शिकायला आवडते!", "Malaa Marathi shikaaylaa aavadate!", "I love learning Marathi!", "📚", "Malaa Marathi shikaaylaa aavadate")
    )

    // RHYMES & MINI-STORIES
    val hindiRhymes = listOf(
        RegionalRhymeOrStory(
            title = "मछली जल की रानी है",
            subtitle = "Classic Hindi Rhyme • Fish Queen",
            emoji = "🐟",
            lines = listOf(
                "मछली जल की रानी है,",
                "जीवन उसका पानी है।",
                "हाथ लगाओ तो डर जाएगी,",
                "बाहर निकालो तो मर जाएगी।"
            ),
            phoneticSpeech = "Machhli jal ki rani hai, jeevan uska paani hai, haath lagaao to dar jaayegi, baahar nikaalo to mar jaayegi."
        ),
        RegionalRhymeOrStory(
            title = "चंदा मामा दूर के",
            subtitle = "Moon Rhyme • Chanda Mama",
            emoji = "🌙",
            lines = listOf(
                "चंदा मामा दूर के,",
                "पुए पकाएं बूर के।",
                "आप खाएं थाली में,",
                "मुन्ने को दें प्याली में।"
            ),
            phoneticSpeech = "Chanda mama door ke, puye pakaayen boor ke, aap khaayen thaali mein, munne ko dein pyaali mein."
        )
    )

    val marathiRhymes = listOf(
        RegionalRhymeOrStory(
            title = "ये रे ये रे पावसा",
            subtitle = "Classic Marathi Rain Song",
            emoji = "🌧️",
            lines = listOf(
                "ये रे ये रे पावसा,",
                "तुला देतो पैसा।",
                "पैसा झाला खोटा,",
                "पाऊस आला मोठा!"
            ),
            phoneticSpeech = "Ye re ye re paavasaa, tulaa deto paisaa, paisaa jhaalaa khotaa, paaoos aalaa mothaa."
        ),
        RegionalRhymeOrStory(
            title = "ससा आणि कासव (छोटी गोष्ट)",
            subtitle = "Moral Story • Slow & Steady Wins",
            emoji = "🐢",
            lines = listOf(
                "ससा खूप वेगाने धावायचा पण झोपला.",
                "कासव हळूहळू पण न थांबता चालले.",
                "शेवटी कासव शर्यत जिंकले!",
                "शिकवण: सातत्य आणि मेहनत नेहमी जिंकतात."
            ),
            phoneticSpeech = "Sasaa khoop vegane dhaavaayachaa pan jhoplaa. Kaasav haloo haloo chaalale. Shevati kaasav sharyat jinkale."
        )
    )

    val languageExercises = mapOf(
        "en" to listOf(
            LanguageExercise("Which fruit starts with 'A'?", "Apple", "Apple", listOf("Apple 🍎", "Banana 🍌", "Mango 🥭"), "Apple 🍎"),
            LanguageExercise("Which body part helps us hear?", "Ears", "Ears", listOf("Eyes 👀", "Ears 👂", "Nose 👃"), "Ears 👂"),
            LanguageExercise("Complete: 'The ___ is bright.'", "The sun is bright", "The sun is bright", listOf("sun ☀️", "shoe 👟", "spoon 🥄"), "sun ☀️")
        ),
        "hi" to listOf(
            LanguageExercise("'अ' से कौन सा फल होता है?", "अनार", "Anaar", listOf("अनार 🍎", "कमल 🪷", "घर 🏠"), "अनार 🍎"),
            LanguageExercise("'क + म + ल' से कौन सा शब्द बनता है?", "कमल", "Kamal", listOf("कलम", "कमल 🪷", "नमक"), "कमल 🪷"),
            LanguageExercise("'क' पर 'आ' की मात्रा (ा) लगाने पर क्या बनेगा?", "का", "Kaa", listOf("कि", "का", "कु"), "का"),
            LanguageExercise("☔ किस शब्द का चित्र है?", "छतरी", "Chhatri", listOf("छतरी", "जहाज", "पतंग"), "छतरी")
        ),
        "mr" to listOf(
            LanguageExercise("'आ' पासून कोणते फळ सुरू होते?", "आंबा", "Aambaa", listOf("आंबा 🥭", "गाय 🐄", "घर 🏠"), "आंबा 🥭"),
            LanguageExercise("'शा + ळा' यापासून कोणता शब्द तयार होतो?", "शाळा", "Shaalaa", listOf("शाळा 🏫", "झाड 🌳", "फूल 🌼"), "शाळा 🏫"),
            LanguageExercise("'म' ची 'ई' (ी) वेलांटी कोणती?", "मी", "Mee", listOf("मा", "मि", "मी"), "मी"),
            LanguageExercise("🌧️ या चित्रासाठी मराठी शब्द कोणता?", "पाऊस", "Paaoos", listOf("पाऊस", "तारा", "हत्ती"), "पाऊस")
        )
    )
}
