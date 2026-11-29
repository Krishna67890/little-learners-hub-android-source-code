package com.example.littlelearners.data

object Class1CurriculumData {
    val subjects: List<PrimarySubjectSpec> = listOf(
        PrimarySubjectSpec(
            id = "english",
            title = "English",
            icon = "📘",
            colorHex = 0xFF2E7D32,
            description = "Phonics, 3–4 letter words, Nouns, Verbs, Adjectives, Articles, Opposites & Reading",
            chapters = listOf(
                PrimaryChapter(
                    id = "c1_en_phonics",
                    subjectId = "english",
                    title = "1. A–Z Revision, Vowels & Phonics",
                    subtitle = "Vowels (a, e, i, o, u), consonants & 3–4 letter CVC words",
                    level = 1,
                    buddyIntro = "Let's revise all 26 letters! Five special vowels a, e, i, o, u help build words like CAT, PEN, SHIP, and STAR.",
                    points = listOf(
                        PrimaryLessonPoint("Vowels", "5 Vowels: A, E, I, O, U", "Every English word uses vowel sounds.", "cat, hen, pig, dog, sun", "The five vowels are A, E, I, O, U."),
                        PrimaryLessonPoint("Consonants", "21 Consonants (B–Z)", "Join consonants with vowels to blend words.", "b + a + t = bat, f + r + o + g = frog", "Join consonants and vowels to make words like bat and frog."),
                        PrimaryLessonPoint("3 & 4 Letter", "Word Formation & Rhyming", "Words ending in the same sound rhyme!", "cat, bat, mat • star, car, jar", "Cat, bat, and mat are rhyming words.")
                    ),
                    writingPrompt = "Build & write a 3-word sentence using a vowel word (e.g. A cat sat):",
                    writingSample = "A fat cat sat on a red mat.",
                    questions = listOf(
                        PrimaryQuestion("c1_en_q1", "Which of these letters is a VOWEL?", listOf("B", "E", "T", "M"), 1, "Remember A, E, I, O, U!", "E is one of the 5 English vowels (a, e, i, o, u)."),
                        PrimaryQuestion("c1_en_q2", "Which word rhymes with 'SUN'?", listOf("RUN", "DOG", "CAT", "PEN"), 0, "Look for the same '-un' ending sound.", "SUN and RUN both end with the '-un' sound."),
                        PrimaryQuestion("c1_en_q3", "How many letters are in the word 'FROG'?", listOf("3", "4", "5", "2"), 1, "Count F - R - O - G.", "F-R-O-G is a 4-letter word!")
                    )
                ),
                PrimaryChapter(
                    id = "c1_en_grammar",
                    subjectId = "english",
                    title = "2. Naming, Action, Describing Words & Articles",
                    subtitle = "Nouns, Verbs, Adjectives, Singular/Plural & a, an, the",
                    level = 1,
                    buddyIntro = "Naming words name people, places, animals, and things. Action words tell what they do, and describing words add color!",
                    points = listOf(
                        PrimaryLessonPoint("Nouns", "Naming Words & Singular/Plural", "Add -s or -es for more than one.", "one book → two books • one box → two boxes", "One book, two books. Naming words name things."),
                        PrimaryLessonPoint("Verbs", "Action Words", "Words that show movement or action.", "run, jump, read, sing, eat", "Run, jump, read, and sing are action words."),
                        PrimaryLessonPoint("Adjectives", "Describing Words & Opposites", "Tell size, color, or opposite meaning.", "big / small • hot / cold • happy / sad", "Big and small, hot and cold are opposite describing words."),
                        PrimaryLessonPoint("Articles", "Using a, an, the", "Use 'an' before vowel sounds (a,e,i,o,u); 'a' before consonants; 'the' for unique things.", "an apple, a ball, the sun", "Use an before apple, a before ball, and the before sun.")
                    ),
                    writingPrompt = "Write 2 short sentences using 'a' or 'an' and an action word:",
                    writingSample = "I eat an apple. The blue bird flies.",
                    questions = listOf(
                        PrimaryQuestion("c1_en_q4", "Choose the right article: I ate ___ orange.", listOf("a", "an", "two", "are"), 1, "'Orange' starts with vowel sound 'o'.", "We use 'an' before vowel sounds: an orange."),
                        PrimaryQuestion("c1_en_q5", "Which word is an ACTION word (verb)?", listOf("Table", "Green", "Jump", "Chair"), 2, "Ask yourself: which word can you DO?", "Jump is an action you can do!"),
                        PrimaryQuestion("c1_en_q6", "What is the plural of 'mango'?", listOf("mango", "mangoes", "mangos's", "manga"), 1, "Words ending in -o often take -es.", "One mango, two mangoes!"),
                        PrimaryQuestion("c1_en_q7", "What is the opposite of 'HAPPY'?", listOf("Glad", "Sad", "Tall", "Fast"), 1, "Think of the feeling when you smile vs frown.", "Sad is the opposite of happy.")
                    )
                ),
                PrimaryChapter(
                    id = "c1_en_reading",
                    subjectId = "english",
                    title = "3. Sentences, Punctuation & Picture Reading",
                    subtitle = "Capital letters, full stop (.), question mark (?), passages & paragraphs",
                    level = 2,
                    buddyIntro = "Every sentence starts with a capital letter and ends with a full stop or question mark. Let's read a cozy passage together!",
                    points = listOf(
                        PrimaryLessonPoint("Punctuation", "Capital Letter, Full Stop & Question Mark", "Statements end with '.'; questions end with '?'.", "The sky is blue. • What is your name?", "Statements end with a full stop. Questions end with a question mark."),
                        PrimaryLessonPoint("Passage", "Reading Passage: Ria's Garden", "Ria has a small green garden. Five yellow butterflies sit on red roses. Ria waters the plants every morning.", "Ask: How many butterflies are there? Five!", "Ria has a small green garden. Five yellow butterflies sit on red roses."),
                        PrimaryLessonPoint("Writing", "Simple Paragraph (3 Sentences)", "Topic + detail + ending.", "My pet dog is Bruno. He is brown and playful. I love Bruno.", "Write three clear sentences to make a short paragraph.")
                    ),
                    writingPrompt = "Write a 3-sentence paragraph about your school or favorite fruit:",
                    writingSample = "Mango is my favorite fruit. It is sweet and yellow. I eat mangoes in summer.",
                    questions = listOf(
                        PrimaryQuestion("c1_en_q8", "In Ria's garden, what color are the butterflies?", listOf("Red", "Blue", "Yellow", "Black"), 2, "Check the passage: 'Five ___ butterflies'.", "The passage says five yellow butterflies sit on red roses."),
                        PrimaryQuestion("c1_en_q9", "Which mark goes at the end of 'Where is my bag___'?", listOf(".", "?", ",", "!"), 1, "Is it telling something or asking a question?", "Because it asks 'Where...', it ends with a question mark (?).")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "hindi",
            title = "हिन्दी (Hindi)",
            icon = "🪷",
            colorHex = 0xFFE65100,
            description = "स्वर, व्यंजन, मात्राएँ, बाराखड़ी, शब्द निर्माण, विलोम, संज्ञा, वाक्य व पठन",
            chapters = listOf(
                PrimaryChapter(
                    id = "c1_hi_matra",
                    subjectId = "hindi",
                    title = "1. स्वर, व्यंजन, मात्राएँ और बाराखड़ी",
                    subtitle = "ा, ि, ी, ु, ू, ृ, े, ै, ो, ौ, ं, ः और दो-तीन-चार अक्षर शब्द",
                    level = 1,
                    buddyIntro = "नमस्ते! कक्षा १ में हम सभी स्वर, व्यंजन, मात्राएँ और सुंदर हिंदी शब्द पढ़ना व लिखना सीखेंगे।",
                    points = listOf(
                        PrimaryLessonPoint("मात्राएँ", "सभी 12 मात्रा चिह्न", "आ (ा) से अः (ः) तक मात्राएँ अक्षर का स्वर बदलती हैं।", "क + ा = का • क + ि = कि • क + े = के", "क, का, कि, की, कु, कू, कृ, के, कै, को, कौ, कं, कः", "hi"),
                        PrimaryLessonPoint("2 अक्षर", "दो अक्षर वाले शब्द", "बिना मात्रा और मात्रा वाले सरल शब्द।", "घर, नल, फल, आम, हाथ", "घर, नल, फल, आम, हाथ", "hi"),
                        PrimaryLessonPoint("3-4 अक्षर", "तीन व चार अक्षर के शब्द", "कमल, सड़क, मटर, अदरक, बरगद, टमाटर।", "कमल, सड़क, बरगद, टमाटर", "कमल, सड़क, बरगद, टमाटर", "hi")
                    ),
                    writingPrompt = "श्रुतलेख (Dictation): नीचे दिए तीन शब्द साफ-साफ लिखें (कमल, किताब, सूरज):",
                    writingSample = "कमल, किताब, सूरज",
                    questions = listOf(
                        PrimaryQuestion("c1_hi_q1", "'किताब' शब्द में 'क' पर कौन-सी मात्रा लगी है?", listOf("आ (ा)", "इ (ि)", "ई (ी)", "उ (ु)"), 1, "ध्यान से देखें: कि में बाईं ओर से मात्रा लगी है।", "किताब में 'क' पर छोटी इ (ि) की मात्रा है।", "hi"),
                        PrimaryQuestion("c1_hi_q2", "चार अक्षर वाला सही शब्द चुनें:", listOf("कमल", "जल", "अदरक", "आम"), 2, "अक्षरों को गिनें: १, २, ३, ४।", "अ-द-र-क में चार अक्षर हैं।", "hi"),
                        PrimaryQuestion("c1_hi_q3", "चित्र देखकर सही शब्द चुनें: 🪷", listOf("गुलाब", "कमल", "सूरज", "गेंद"), 1, "यह पानी में खिलने वाला फूल है।", "🪷 कमल का फूल है।", "hi")
                    )
                ),
                PrimaryChapter(
                    id = "c1_hi_vyakaran",
                    subjectId = "hindi",
                    title = "2. संज्ञा, विलोम, समानार्थी और सरल वाक्य",
                    subtitle = "नाम वाले शब्द, उल्टे अर्थ, समान अर्थ और छोटे वाक्य व कहानी",
                    level = 2,
                    buddyIntro = "किसी व्यक्ति, वस्तु, स्थान या प्राणी के नाम को संज्ञा कहते हैं। चलो विलोम शब्द और छोटी कहानी पढ़ें!",
                    points = listOf(
                        PrimaryLessonPoint("संज्ञा", "नाम वाले शब्द (संज्ञा)", "राम, दिल्ली, मेज़, मोर, किताब संज्ञा हैं।", "मोर नाच रहा है।", "मोर नाच रहा है। यहाँ मोर संज्ञा है।", "hi"),
                        PrimaryLessonPoint("विलोम", "उल्टे अर्थ (विलोम शब्द)", "दिन–रात, बड़ा–छोटा, ऊपर–नीचे, मीठा–कड़वा।", "दिन का विलोम रात है।", "दिन रात, बड़ा छोटा, ऊपर नीचे", "hi"),
                        PrimaryLessonPoint("समानार्थी", "समान अर्थ वाले शब्द", "सूरज = सूर्य, जल = पानी, फूल = पुष्प, घर = गृह।", "जल को पानी भी कहते हैं।", "सूरज सूर्य, जल पानी, फूल पुष्प", "hi"),
                        PrimaryLessonPoint("कहानी", "छोटी कहानी: चतुर चिड़िया", "एक प्यासी चिड़िया ने मटके में छोटे कंकड़ डाले। पानी ऊपर आ गया और उसने पानी पिया।", "मेहनत से हर काम बन जाता है!", "एक प्यासी चिड़िया ने मटके में कंकड़ डाले और पानी ऊपर आ गया।", "hi")
                    ),
                    writingPrompt = "दो सरल हिंदी वाक्य लिखें (जैसे: यह मेरा घर है। सूरज चमकता है।):",
                    writingSample = "यह मेरा घर है। सूरज पूरब में उगता है।",
                    questions = listOf(
                        PrimaryQuestion("c1_hi_q4", "'दिन' का विलोम शब्द क्या है?", listOf("सुबह", "रात", "दोपहर", "शाम"), 1, "जब चाँद और तारे दिखते हैं, उसे क्या कहते हैं?", "दिन का विलोम रात होता है।", "hi"),
                        PrimaryQuestion("c1_hi_q5", "'पानी' का समानार्थी शब्द चुनें:", listOf("आग", "हवा", "जल", "पेड़"), 2, "जो हम प्यास लगने पर पीते हैं।", "पानी और जल एक ही अर्थ वाले समानार्थी शब्द हैं।", "hi"),
                        PrimaryQuestion("c1_hi_q6", "'बगीचे में सुंदर फूल खिले हैं' — इसमें संज्ञा शब्द कौन-सा है?", listOf("सुंदर", "फूल", "में", "हैं"), 1, "किसी चीज़ का नाम पहचानें।", "'फूल' एक वस्तु का नाम है, इसलिए यह संज्ञा है।", "hi")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "marathi",
            title = "मराठी (Marathi)",
            icon = "🚩",
            colorHex = 0xFF00796B,
            description = "स्वर, व्यंजन, बाराखडी, शब्द तयार करणे, नाम, समानार्थी-विरुद्धार्थी, गोष्टी व वाचन",
            chapters = listOf(
                PrimaryChapter(
                    id = "c1_mr_barakhadi",
                    subjectId = "marathi",
                    title = "1. स्वर, व्यंजन, बाराखडी आणि शब्द तयार करणे",
                    subtitle = "मात्रा व अक्षर ओळख, दोन-तीन-चार अक्षरी शब्द आणि श्रुतलेखन",
                    level = 1,
                    buddyIntro = "नमस्कार! इयत्ता १ ली मध्ये आपण मराठी मुळाक्षरे, बाराखडी आणि २, ३ व ४ अक्षरी शब्द वाचायला व लिहायला शिकूया.",
                    points = listOf(
                        PrimaryLessonPoint("मात्रा ओळख", "संपूर्ण बाराखडी (अ ते अः)", "प्रत्येक व्यंजनाला स्वरचिन्ह जोडून अक्षर बनते.", "क, का, कि, की, कु, कू, कृ, के, कै, को, कौ, कं, कः", "क, का, कि, की, कु, कू, कृ, के, कै, को, कौ, कं, कः", "mr"),
                        PrimaryLessonPoint("२ अक्षरी", "दोन अक्षरी मराठी शब्द", "घर, कप, बस, बाळ, फळ, नळ.", "घर, बस, बाळ, फळ", "घर, बस, बाळ, फळ", "mr"),
                        PrimaryLessonPoint("३-४ अक्षरी", "तीन व चार अक्षरी शब्द", "कमळ, चमचा, पपई, टरबूज, इमारत, करवत.", "कमळ, टरबूज, इमारत", "कमळ, टरबूज, इमारत", "mr")
                    ),
                    writingPrompt = "श्रुतलेखन (Dictation): खालील शब्द पाहून सुंदर अक्षरात लिहा (कमळ, शाळा, बाळ):",
                    writingSample = "कमळ, शाळा, बाळ",
                    questions = listOf(
                        PrimaryQuestion("c1_mr_q1", "चित्र पाहून योग्य शब्द निवडा: 🍌", listOf("सफरचंद", "केळी", "आंबा", "पेरू"), 1, "हे पिवळे गोड फळ आहे.", "🍌 म्हणजे केळी!", "mr"),
                        PrimaryQuestion("c1_mr_q2", "चार अक्षरी अचूक शब्द कोणता?", listOf("घर", "कमळ", "इमारत", "बस"), 2, "अक्षरे मोजा: इ-मा-र-त.", "इमारत हा चार अक्षरी शब्द आहे.", "mr"),
                        PrimaryQuestion("c1_mr_q3", "'श' ला आ (ा) ची मात्रा आणि 'ळ' ला आ (ा) ची मात्रा जोडून कोणता शब्द तयार होतो?", listOf("शाळा", "मळा", "कळा", "फळा"), 0, "जिथे आपण शिकायला जातो.", "श + ा + ळ + ा = शाळा!", "mr")
                    )
                ),
                PrimaryChapter(
                    id = "c1_mr_vyakaran",
                    subjectId = "marathi",
                    title = "2. नाम, समानार्थी, विरुद्धार्थी आणि छोट्या गोष्टी",
                    subtitle = "सोपी वाक्यरचना, वाचन सराव व बोधकथा",
                    level = 2,
                    buddyIntro = "कोणत्याही व्यक्ती, वस्तू, प्राणी किंवा ठिकाणाच्या नावाला 'नाम' म्हणतात. चला मराठी वाक्ये व गोष्ट वाचूया!",
                    points = listOf(
                        PrimaryLessonPoint("नाम", "नाम (Naming Words)", "सीता, पुणे, पुस्तक, वाघ, कमळ ही नामे आहेत.", "मांजर दूध पिते.", "मांजर दूध पिते. यात मांजर आणि दूध नामे आहेत.", "mr"),
                        PrimaryLessonPoint("समानार्थी", "समानार्थी शब्द", "सूर्य = रवी, पाणी = जल, झाड = वृक्ष, घर = सदन.", "पाणी म्हणजे जल.", "सूर्य रवी, पाणी जल, झाड वृक्ष", "mr"),
                        PrimaryLessonPoint("विरुद्धार्थी", "विरुद्धार्थी शब्द", "दिवस × रात्र, मोठा × लहान, वर × खाली, गोड × कडू.", "दिवस विरुद्ध रात्र.", "दिवस रात्र, मोठा लहान, गोड कडू", "mr"),
                        PrimaryLessonPoint("छोटी गोष्ट", "ससा आणि कासव", "ससा वेगाने धावला पण झाडाखाली झोपला. कासव हळूहळू चालत राहिले आणि शर्यत जिंकले.", "सातत्य ठेवल्यास यश मिळते!", "ससा झोपला आणि कासव हळूहळू चालून शर्यत जिंकले.", "mr")
                    ),
                    writingPrompt = "दोन सोपी मराठी वाक्ये लिहा (उदा. मी शाळेत जातो. कमळ पाण्यात फुलते.):",
                    writingSample = "मी रोज शाळेत जातो. आकाशात सूर्य चमकतो.",
                    questions = listOf(
                        PrimaryQuestion("c1_mr_q4", "'मोठा' या शब्दाचा विरुद्धार्थी शब्द निवडा:", listOf("उंच", "लहान", "जाड", "गोड"), 1, "हत्ती मोठा तर उंदीर कसा असतो?", "मोठा या शब्दाचा विरुद्धार्थी शब्द लहान आहे.", "mr"),
                        PrimaryQuestion("c1_mr_q5", "'वृक्ष' या शब्दाचा समानार्थी शब्द कोणता?", listOf("फूल", "पाणी", "झाड", "आकाश"), 2, "ज्याला पाने, फांद्या आणि मुळे असतात.", "वृक्ष म्हणजे झाड.", "mr"),
                        PrimaryQuestion("c1_mr_q6", "'राजू पुस्तक वाचतो' — या वाक्यात कोणती गोष्ट 'नाम' आहे?", listOf("वाचतो", "पुस्तक", "आणि", "तो"), 1, "वस्तूचे नाव ओळखा.", "पुस्तक हे वस्तूचे नाव (नाम) आहे.", "mr")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "math",
            title = "Mathematics",
            icon = "🧮",
            colorHex = 0xFF1565C0,
            description = "Numbers 1–500, Place Value, Carry + / Borrow –, Tables 2,3,4,5,10, Sharing, Time & Money",
            chapters = listOf(
                PrimaryChapter(
                    id = "c1_math_numbers",
                    subjectId = "math",
                    title = "1. Numbers 1–500, Place Value & Ordering",
                    subtitle = "Number names, Hundreds-Tens-Ones, Before/After/Between, < > =",
                    level = 1,
                    buddyIntro = "In Class 1 Math, we explore numbers up to 500! Every 3-digit number has Hundreds, Tens, and Ones.",
                    points = listOf(
                        PrimaryLessonPoint("Place Value", "Hundreds (H), Tens (T), Ones (O)", "In 245: 2 Hundreds + 4 Tens + 5 Ones = 200 + 40 + 5.", "245 = Two hundred forty-five", "245 has 2 hundreds, 4 tens, and 5 ones."),
                        PrimaryLessonPoint("Compare", "Greater (>), Less (<), Equal (=)", "Compare Hundreds first, then Tens, then Ones.", "312 > 298 • 140 < 145 • 88 = 88", "312 is greater than 298."),
                        PrimaryLessonPoint("Order", "Before, After, Between & Ascending/Descending", "Ascending goes small to big; Descending goes big to small.", "118, 119, 120 • 45 < 102 < 350", "Ascending means smallest to largest.")
                    ),
                    writingPrompt = "Write the expanded form and number name of 348:",
                    writingSample = "300 + 40 + 8 = Three hundred forty-eight",
                    questions = listOf(
                        PrimaryQuestion("c1_ma_q1", "In the number 364, what digit is in the TENS place?", listOf("3", "6", "4", "36"), 1, "H = 3, T = ?, O = 4.", "6 is in the tens place (worth 60)."),
                        PrimaryQuestion("c1_ma_q2", "Which number comes just BEFORE 400?", listOf("401", "399", "390", "398"), 1, "Subtract 1 from 400.", "399 comes just before 400."),
                        PrimaryQuestion("c1_ma_q3", "Choose the correct sign: 275 ___ 257", listOf("<", "=", ">", "+"), 2, "Both have 2 hundreds; compare tens: 7 vs 5.", "275 is greater than 257, so 275 > 257.")
                    )
                ),
                PrimaryChapter(
                    id = "c1_math_ops",
                    subjectId = "math",
                    title = "2. Carry Addition, Borrow Subtraction, Tables & Division",
                    subtitle = "Addition/Subtraction, Multiplication intro (2,3,4,5,10) & Equal Sharing",
                    level = 2,
                    buddyIntro = "When Ones add up to 10 or more, carry 1 ten! And multiplication is quick repeated addition.",
                    points = listOf(
                        PrimaryLessonPoint("Carry +", "Addition with Carrying", "28 + 15: 8 + 5 = 13 (write 3, carry 1 ten) → 1 + 2 + 1 = 4 → 43.", "28 + 15 = 43", "28 plus 15 equals 43."),
                        PrimaryLessonPoint("Borrow –", "Subtraction with Borrowing", "42 - 17: Borrow 1 ten from 4 → 12 - 7 = 5, 3 - 1 = 2 → 25.", "42 - 17 = 25", "42 minus 17 equals 25."),
                        PrimaryLessonPoint("Tables", "Tables 2, 3, 4, 5 & 10 + Sharing", "3 × 4 = 12. Sharing 12 sweets equally among 3 friends = 4 each (12 ÷ 3 = 4).", "4 × 5 = 20 • 10 ÷ 2 = 5", "Four times five is twenty. Ten divided by two is five.")
                    ),
                    writingPrompt = "Solve step-by-step: 47 + 26 and 5 × 4:",
                    writingSample = "47 + 26 = 73 and 5 × 4 = 20",
                    questions = listOf(
                        PrimaryQuestion("c1_ma_q4", "What is 38 + 27?", listOf("55", "65", "63", "51"), 1, "8 + 7 = 15 (write 5, carry 1). Now add 1 + 3 + 2.", "38 + 27 = 65!"),
                        PrimaryQuestion("c1_ma_q5", "What is 52 - 18?", listOf("34", "44", "36", "46"), 0, "Borrow 1 ten from 5: 12 - 8 = 4, and 4 - 1 = 3.", "52 - 18 = 34."),
                        PrimaryQuestion("c1_ma_q6", "If 15 chocolates are shared equally among 3 kids, how many does each get?", listOf("3", "4", "5", "6"), 2, "Count in 3s until 15: 3, 6, 9, 12, 15.", "15 ÷ 3 = 5 chocolates each!"),
                        PrimaryQuestion("c1_ma_q7", "What is 4 × 5?", listOf("9", "15", "20", "25"), 2, "Count by 5s four times: 5, 10, 15, 20.", "4 × 5 = 20.")
                    )
                ),
                PrimaryChapter(
                    id = "c1_math_life",
                    subjectId = "math",
                    title = "3. Shapes, Patterns, Time, Calendar, Money & Measurement",
                    subtitle = "Hour & half-hour clock, days/months, coins & notes, length/weight",
                    level = 3,
                    buddyIntro = "Math is everywhere! On the clock, in our calendar, when shopping with coins and notes, and measuring objects.",
                    points = listOf(
                        PrimaryLessonPoint("Time", "Hours & Half-Hours + Calendar", "60 minutes = 1 hour. Half-past 3 is 3:30. 7 days = 1 week, 12 months = 1 year.", "3:30 = half-past 3 • Monday follows Sunday", "There are 7 days in a week and 12 months in a year."),
                        PrimaryLessonPoint("Money", "Coins & Notes", "₹10 + ₹5 + ₹2 = ₹17. Count rupees to pay and check change!", "₹20 note + ₹10 note = ₹30", "Twenty rupees plus ten rupees makes thirty rupees."),
                        PrimaryLessonPoint("Measure", "Shapes, Patterns & Measurement", "Measure length with handspans/ruler (cm), weight (heavy/light), capacity (more/less).", "2, 4, 6, 8, ___ (10!)", "Two, four, six, eight, ten is a skip-counting pattern by twos.")
                    ),
                    writingPrompt = "Word Problem: Maya has ₹20. She buys a pencil for ₹8. How much money is left?",
                    writingSample = "₹20 - ₹8 = ₹12 left",
                    questions = listOf(
                        PrimaryQuestion("c1_ma_q8", "When the minute hand is on 6 and the hour hand is past 4, what time is it?", listOf("4:00", "4:30", "6:00", "6:30"), 1, "Minute hand on 6 means 30 minutes (half-past).", "It is half-past 4, or 4:30!"),
                        PrimaryQuestion("c1_ma_q9", "Rohan has one ₹10 coin and two ₹5 coins. How much money does he have?", listOf("₹15", "₹20", "₹25", "₹30"), 1, "Add 10 + 5 + 5.", "10 + 5 + 5 = ₹20!"),
                        PrimaryQuestion("c1_ma_q10", "Which day comes just after Wednesday?", listOf("Tuesday", "Thursday", "Friday", "Monday"), 1, "Say the days: Mon, Tue, Wed, ___.", "Thursday comes right after Wednesday.")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "evs",
            title = "Environmental Studies",
            icon = "🌱",
            colorHex = 0xFFEF6C00,
            description = "Family, School, 5 Senses, Food, Plants, Animals, Water, Seasons, Helpers, Transport & Safety",
            chapters = listOf(
                PrimaryChapter(
                    id = "c1_evs_me",
                    subjectId = "evs",
                    title = "1. My Body, 5 Senses, Family, Home & School",
                    subtitle = "Eyes, ears, nose, tongue, skin & loving family/school community",
                    level = 1,
                    buddyIntro = "Our five sense organs help us see, hear, smell, taste, and feel the wonderful world around us!",
                    points = listOf(
                        PrimaryLessonPoint("5 Senses", "Eyes, Ears, Nose, Tongue, Skin", "See (eyes), hear (ears), smell (nose), taste (tongue), touch/feel (skin).", "We hear bells with our ears.", "We have five senses: sight, hearing, smell, taste, and touch."),
                        PrimaryLessonPoint("Family & Home", "Our Home & Family", "Parents, grandparents, siblings live together in rooms like kitchen, bedroom, living room.", "Helping at home shows care.", "Families love and care for one another."),
                        PrimaryLessonPoint("My School", "Learning & Cleanliness Habits", "Teachers help us learn; brush twice daily, wash hands before meals, keep surroundings clean.", "Wash hands with soap!", "Brush twice a day and wash hands before eating.")
                    ),
                    writingPrompt = "Name the 5 sense organs and write 1 thing each helps you sense:",
                    writingSample = "Eyes see colors, Ears hear songs, Nose smells flowers, Tongue tastes mango, Skin feels ice.",
                    questions = listOf(
                        PrimaryQuestion("c1_ev_q1", "Which sense organ helps us taste sweet mango?", listOf("Nose", "Ear", "Tongue", "Skin"), 2, "Think about what is inside your mouth.", "Our tongue helps us taste sweet, sour, salty, and bitter foods."),
                        PrimaryQuestion("c1_ev_q2", "Why should we wash our hands before eating?", listOf("To remove germs", "To make noise", "To waste water", "To sleep faster"), 0, "Tiny invisible dirt can make us sick.", "Washing hands with soap removes germs and keeps us healthy!")
                    )
                ),
                PrimaryChapter(
                    id = "c1_evs_nature",
                    subjectId = "evs",
                    title = "2. Food, Plants, Animals, Birds, Water & Seasons",
                    subtitle = "Fruits & vegetables, trees, air, water & sunny/rainy/winter seasons",
                    level = 2,
                    buddyIntro = "Plants give us fresh air, fruits, and vegetables. Water and air keep all living things alive!",
                    points = listOf(
                        PrimaryLessonPoint("Nutrition", "Fruits, Vegetables & Healthy Food", "Eat colorful fruits, green vegetables, grains, and milk to grow strong.", "Carrot, spinach, apple, milk", "Healthy food gives us energy to play and study."),
                        PrimaryLessonPoint("Plants & Animals", "Trees, Animals & Birds", "Trees have roots, stem, leaves, flowers. Birds have feathers and wings.", "Sparrow, parrot, cow, lion", "Birds have wings and feathers."),
                        PrimaryLessonPoint("Weather", "Water, Air & 3 Main Seasons", "Summer (hot ☀️), Monsoon/Rainy (umbrella ☔), Winter (warm clothes 🧥).", "Drink clean water!", "We wear cotton clothes in summer and woollen clothes in winter.")
                    ),
                    writingPrompt = "List 3 uses of water and 2 fruits you like:",
                    writingSample = "Water is used for drinking, bathing, and watering plants. I like mango and banana.",
                    questions = listOf(
                        PrimaryQuestion("c1_ev_q3", "In which season do we use an umbrella and raincoat?", listOf("Summer", "Winter", "Rainy / Monsoon", "Spring"), 2, "Think about clouds and raindrops.", "We use umbrellas and raincoats during the Rainy season."),
                        PrimaryQuestion("c1_ev_q4", "Which of these is a root vegetable we eat?", listOf("Apple", "Carrot", "Mango", "Spinach"), 1, "It grows underground and is orange!", "Carrot is a healthy root vegetable.")
                    )
                ),
                PrimaryChapter(
                    id = "c1_evs_community",
                    subjectId = "evs",
                    title = "3. Community Helpers, Transport & Road Safety",
                    subtitle = "Doctors, teachers, vehicles & red-yellow-green traffic lights",
                    level = 3,
                    buddyIntro = "Community helpers keep our neighborhood safe and happy! Let's also learn traffic light safety rules.",
                    points = listOf(
                        PrimaryLessonPoint("Helpers", "Community Helpers", "Doctor heals us, Teacher teaches, Firefighter puts out fires, Farmer grows food.", "Thank community helpers!", "Doctors, teachers, farmers, and firefighters help our community."),
                        PrimaryLessonPoint("Transport", "Land, Water & Air Transport", "Land (bus, train), Water (ship, boat), Air (airplane, helicopter).", "Train runs on rails!", "Trains move on land tracks, ships on water, and airplanes in the air."),
                        PrimaryLessonPoint("Road Safety", "Traffic Signal & Zebra Crossing", "RED = Stop, YELLOW = Wait/Get ready, GREEN = Go. Cross only at the Zebra Crossing!", "Look right, left, then right!", "Red means stop, yellow means wait, and green means go.")
                    ),
                    writingPrompt = "Write what Red, Yellow, and Green traffic lights mean:",
                    writingSample = "Red means Stop. Yellow means Wait. Green means Go.",
                    questions = listOf(
                        PrimaryQuestion("c1_ev_q5", "What should vehicles do when the traffic light turns RED?", listOf("Go fast", "Stop", "Turn left only", "Honk loudly"), 1, "Red is for safety halt.", "Red traffic light means STOP!"),
                        PrimaryQuestion("c1_ev_q6", "Who grows wheat, rice, and vegetables for us?", listOf("Pilot", "Farmer", "Tailor", "Postman"), 1, "Works in fields and farms.", "Farmers grow crops and vegetables for everyone.")
                    )
                )
            )
        )
    )
}
