package com.example.littlelearners.data

object Class3CurriculumData {
    val subjects: List<PrimarySubjectSpec> = listOf(
        PrimarySubjectSpec(
            id = "english",
            title = "English",
            icon = "📘",
            colorHex = 0xFF1565C0,
            description = "Subject/Predicate, Tenses, Conjunctions, Homophones, Prefixes/Suffixes, Letter & Story Writing",
            chapters = listOf(
                PrimaryChapter(
                    id = "c3_en_grammar",
                    subjectId = "english",
                    title = "1. Sentences, Subject & Predicate, Tenses & Conjunctions",
                    subtitle = "Types of sentences, subject/predicate, present/past/future & because/although",
                    level = 1,
                    buddyIntro = "Welcome to Class 3! Every complete sentence has a Subject (who/what) and a Predicate (what it does). Let's master tenses too!",
                    points = listOf(
                        PrimaryLessonPoint("Sentence", "Subject & Predicate", "Subject = who the sentence is about; Predicate = tells what the subject does.", "[The clever fox] | [jumped over the log.]", "The clever fox is the subject. Jumped over the log is the predicate."),
                        PrimaryLessonPoint("Tenses", "Simple Present, Past & Future", "Irregular past verbs: go→went, eat→ate, write→wrote, see→saw.", "She wrote a neat letter yesterday.", "Go becomes went, eat becomes ate, write becomes wrote."),
                        PrimaryLessonPoint("Connectors", "Because, So, And, But, Or", "Use 'because' to give a reason.", "I wore a sweater because the morning was chilly.", "Use because when explaining a reason.")
                    ),
                    writingPrompt = "Write 2 sentences using 'because' and an irregular past tense verb (went, ate, or wrote):",
                    writingSample = "I stayed inside because it rained heavily. Then I wrote a short story.",
                    questions = listOf(
                        PrimaryQuestion("c3_en_q1", "In 'The brown puppy chased the red ball', what is the SUBJECT?", listOf("chased the red ball", "The brown puppy", "red ball", "chased"), 1, "Ask: WHO chased the red ball?", "'The brown puppy' is who performed the action, so it is the subject."),
                        PrimaryQuestion("c3_en_q2", "Choose the correct past tense: 'Last Sunday, Aarohi ___ a nice poem.'", listOf("write", "writes", "wrote", "writing"), 2, "'Write' is an irregular verb—it doesn't take -ed!", "The past tense of write is 'wrote'."),
                        PrimaryQuestion("c3_en_q3", "Pick the best conjunction: 'Meera smiled ___ she won the drawing prize.'", listOf("or", "because", "under", "but"), 1, "Which word gives the reason why she smiled?", "'Because' explains why Meera smiled.")
                    )
                ),
                PrimaryChapter(
                    id = "c3_en_wordpower",
                    subjectId = "english",
                    title = "2. Homophones, Prefixes/Suffixes & Letter/Story Writing",
                    subtitle = "pair/pear, write/right, un-/re-/-ful/-less, informal letters & story writing",
                    level = 2,
                    buddyIntro = "Words like SUN and SON sound identical but have different spellings and meanings—those are Homophones! Plus unlock un- and -ful!",
                    points = listOf(
                        PrimaryLessonPoint("Homophones", "Same Sound, Different Meaning", "sun/son, sea/see, two/too/to, right/write, flour/flower.", "I can see the blue sea.", "See means look with eyes; sea is the ocean."),
                        PrimaryLessonPoint("Word Parts", "Prefixes (un-, re-) & Suffixes (-ful, -less)", "un + happy = unhappy (not happy) • care + ful = careful (full of care).", "rewrite = write again • fearless = without fear", "Adding un- means not; adding re- means again."),
                        PrimaryLessonPoint("Letter Format", "Friendly Letter Parts", "1. Date  2. Greeting (Dear Grandma,)  3. Body  4. Closing (With love, Your name).", "Keep paragraphs polite and clear!", "A friendly letter includes date, greeting, body, and closing.")
                    ),
                    writingPrompt = "Write a 3–4 line friendly note inviting a friend to your birthday or picnic:",
                    writingSample = "Dear Kabir, Please come to my picnic on Saturday at 4 PM in Rose Park. We will play games and share snacks! Your friend, Maya.",
                    questions = listOf(
                        PrimaryQuestion("c3_en_q4", "Choose the right homophone: 'Please buy a fresh ___ of shoes.'", listOf("pear", "pair", "pare", "peer"), 1, "One is a fruit, the other means two matching things!", "A 'pair' means a set of two matching shoes."),
                        PrimaryQuestion("c3_en_q5", "What does the word 'REBUILD' mean?", listOf("Break apart", "Build again", "Never build", "Build slowly"), 1, "Prefix 're-' means 'again'.", "'Re-' means again, so rebuild means to build again."),
                        PrimaryQuestion("c3_en_q6", "Which word means 'full of joy'?", listOf("joyless", "unjoy", "joyful", "rejoy"), 2, "Suffix '-ful' means full of.", "Joy + ful = joyful (full of joy).")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "hindi",
            title = "हिन्दी (Hindi)",
            icon = "🪷",
            colorHex = 0xFFD84315,
            description = "संयुक्त व्यंजन, काल, पर्यायवाची, अनेक शब्दों के लिए एक शब्द, मुहावरे, वाक्य शुद्धि, पत्र व कहानी",
            chapters = listOf(
                PrimaryChapter(
                    id = "c3_hi_grammar",
                    subjectId = "hindi",
                    title = "1. काल, पर्यायवाची, एक शब्द और वाक्य शुद्धि",
                    subtitle = "भूतकाल–वर्तमान–भविष्य, शुद्ध वाक्य बनाना व वाक्यांश के लिए एक शब्द",
                    level = 1,
                    buddyIntro = "कक्षा ३ हिन्दी में हम समय के तीन काल (वर्तमान, भूत, भविष्य) और सुंदर पर्यायवाची शब्द सीखेंगे!",
                    points = listOf(
                        PrimaryLessonPoint("काल (Tenses)", "वर्तमान, भूतकाल और भविष्यकाल", "पढ़ता है (वर्तमान) • पढ़ा था (भूत) • पढ़ेगा (भविष्य)।", "कल हम विज्ञान संग्रहालय जाएँगे।", "वर्तमान, भूतकाल और भविष्यकाल समय बताते हैं।", "hi"),
                        PrimaryLessonPoint("एक शब्द", "अनेक शब्दों के लिए एक शब्द", "जो चित्र बनाए = चित्रकार • जहाँ पुस्तकें रखी हों = पुस्तकालय • रोज़ होने वाला = दैनिक।", "हम पुस्तकालय में किताबें पढ़ते हैं।", "जहाँ पुस्तकें रखी जाती हैं उसे पुस्तकालय कहते हैं।", "hi"),
                        PrimaryLessonPoint("वाक्य शुद्धि", "गलती सुधारकर सही वाक्य लिखना", "'मेरे को स्कूल जाना है' (अशुद्ध) → 'मुझे स्कूल जाना है' (शुद्ध)।", "बच्चे मैदान में खेल रहे हैं।", "शुद्ध वाक्य: मुझे स्कूल जाना है।", "hi")
                    ),
                    writingPrompt = "'जल बचाओ' विषय पर 4 शुद्ध वाक्य लिखें:",
                    writingSample = "जल ही जीवन है। हमें नल खुला नहीं छोड़ना चाहिए। बारिश का पानी सहेजना अच्छा होता है। पानी की हर बूँद कीमती है।",
                    questions = listOf(
                        PrimaryQuestion("c3_hi_q1", "'जहाँ पढ़ने के लिए पुस्तकें रखी जाती हैं' — इसके लिए एक शब्द चुनें:", listOf("विद्यालय", "पुस्तकालय", "चिकित्सालय", "बाज़ार"), 1, "पुस्तक + आलय को जोड़कर देखें।", "पुस्तकों का घर 'पुस्तकालय' कहलाता है।", "hi"),
                        PrimaryQuestion("c3_hi_q2", "'कल हमारी कक्षा चित्रकला प्रदर्शनी देखने जाएगी' — यह कौन-सा काल है?", listOf("भूतकाल", "वर्तमान काल", "भविष्यकाल", "कोई नहीं"), 2, "आने वाले कल की बात हो रही है।", "'कल जाएगी' आने वाले समय को बताता है, इसलिए भविष्यकाल है।", "hi"),
                        PrimaryQuestion("c3_hi_q3", "शुद्ध वाक्य चुनें:", listOf("मैं कल गाँव जाऊँगी।", "मेरे को कल गाँव जाना।", "हम सब कल गाँव गया।", "मैं कल गाँव जाते हैं।"), 0, "कर्ता और क्रिया का सही मेल देखें।", "'मैं कल गाँव जाऊँगी।' व्याकरण की दृष्टि से बिल्कुल शुद्ध है।", "hi")
                    )
                ),
                PrimaryChapter(
                    id = "c3_hi_writing",
                    subjectId = "hindi",
                    title = "2. मुहावरे, पत्र लेखन और अपठित गद्यांश",
                    subtitle = "कहानी पूरी करना, मित्र को पत्र और समझकर उत्तर देना",
                    level = 2,
                    buddyIntro = "मुहावरे भाषा को रोचक बनाते हैं! आओ मुहावरे, अनौपचारिक पत्र और अपठित गद्यांश का अभ्यास करें।",
                    points = listOf(
                        PrimaryLessonPoint("मुहावरे", "नौ दो ग्यारह होना / कमर कसना", "नौ दो ग्यारह होना = भाग जाना • कमर कसना = तैयार हो जाना।", "परीक्षा के लिए छात्रों ने कमर कस ली।", "कमर कसना मतलब किसी काम के लिए पूरी तरह तैयार होना।", "hi"),
                        PrimaryLessonPoint("पत्र लेखन", "मित्र या दादी को पत्र", "पता, दिनांक, 'प्रिय मित्र,', मुख्य बात और 'तुम्हारा मित्र'।", "पत्र की भाषा विनम्र और स्पष्ट होनी चाहिए।", "पत्र में दिनांक, संबोधन, मुख्य संदेश और समापन होता है।", "hi"),
                        PrimaryLessonPoint("गद्यांश", "सौर ऊर्जा और हरियाली", "पेड़ हमें ऑक्सीजन, छाया और फल देते हैं। सूरज की धूप से पौधे बढ़ते हैं और सौर पैनल से बिजली बनती है।", "हर बच्चे को एक पौधा अवश्य लगाना चाहिए।", "पेड़ हमें ऑक्सीजन, छाया और फल देते हैं।", "hi")
                    ),
                    writingPrompt = "मित्र को जन्मदिन पर बुलाने के लिए ३–४ पंक्तियों का छोटा पत्र लिखें:",
                    writingSample = "प्रिय सखा अनिकेत, इस शनिवार शाम ५ बजे मेरे जन्मदिन की दावत है। तुम ज़रूर आना, हम खूब खेलेंगे। तुम्हारा मित्र, रोहन।",
                    questions = listOf(
                        PrimaryQuestion("c3_hi_q4", "'कमर कसना' मुहावरे का सही अर्थ क्या है?", listOf("सो जाना", "पूरी तरह तैयार होना", "दौड़ हारना", "कपड़े धोना"), 1, "प्रतियोगिता शुरू होने से पहले हम क्या करते हैं?", "कमर कसना का अर्थ किसी काम के लिए दृढ़ निश्चय से तैयार होना है।", "hi"),
                        PrimaryQuestion("c3_hi_q5", "पौधे बढ़ने में मुख्य रूप से किसकी धूप मदद करती है?", listOf("चाँद की", "सूरज की", "बर्फ की", "पत्थर की"), 1, "दिन में आसमान में कौन चमकता है?", "सूरज की धूप से पौधे अपना भोजन बनाते हैं और बढ़ते हैं।", "hi")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "marathi",
            title = "मराठी (Marathi)",
            icon = "🚩",
            colorHex = 0xFF00695C,
            description = "काळ (वर्तमान-भूत-भविष्य), म्हणी व वाक्प्रचार, वाक्य शुद्धीकरण, पत्रलेखन व उतारा आकलन",
            chapters = listOf(
                PrimaryChapter(
                    id = "c3_mr_grammar",
                    subjectId = "marathi",
                    title = "1. काळ, वाक्प्रचार व वाक्य शुद्धीकरण",
                    subtitle = "तीन काळ ओळखणे, शुद्धलेखन नियम आणि अर्थपूर्ण म्हणी",
                    level = 1,
                    buddyIntro = "इयत्ता तिसरीच्या मराठीत आपण काळ, वाक्प्रचार आणि शुद्ध वाक्यरचना यांचा सखोल अभ्यास करूया!",
                    points = listOf(
                        PrimaryLessonPoint("काळ", "वर्तमानकाळ, भूतकाळ, भविष्यकाळ", "वाचतो (वर्तमान) • वाचले (भूतकाळ) • वाचेल (भविष्यकाळ).", "मी उद्या निबंध लिहीन (भविष्यकाळ).", "वर्तमानकाळ, भूतकाळ आणि भविष्यकाळ.", "mr"),
                        PrimaryLessonPoint("म्हणी व वाक्प्रचार", "मराठी भाषेची श्रीमंती", "कष्ट केल्याशिवाय फळ नाही • 'आनंद गगनात न मावणे' = खूप आनंद होणे.", "बक्षीस मिळाल्यामुळे तिला गगनात न मावेनासा आनंद झाला.", "आनंद गगनात न मावणे म्हणजे खूप आनंद होणे.", "mr")
                    ),
                    writingPrompt = "'माझा आवडता सण' किंवा 'पाणी वाचवा' यावर ४ शुद्ध वाक्ये लिहा:",
                    writingSample = "पाणी हेच जीवन आहे. आपण नळ उघडा ठेवू नये. पावसाचे पाणी साठवून वापरले पाहिजे. स्वच्छ पाणी आपल्याला निरोगी ठेवते.",
                    questions = listOf(
                        PrimaryQuestion("c3_mr_q1", "'काल मी ग्रंथालयातून एक छान पुस्तक आणले' — या वाक्याचा काळ ओळखा:", listOf("वर्तमानकाळ", "भूतकाळ", "भविष्यकाळ", "आज्ञार्थी"), 1, "'काल' आणि 'आणले' हे शब्द पहा.", "क्रिया घडून गेली आहे, म्हणून हा भूतकाळ आहे.", "mr"),
                        PrimaryQuestion("c3_mr_q2", "'आनंद गगनात न मावणे' या वाक्प्रचाराचा अर्थ काय?", listOf("रागावणे", "खूप आनंद होणे", "भीती वाटणे", "झोप येणे"), 1, "जेव्हा मोठे बक्षीस मिळते तेव्हा कसे वाटते?", "याचा अर्थ खूप किंवा अतीव आनंद होणे असा होतो.", "mr"),
                        PrimaryQuestion("c3_mr_q3", "शुद्ध वाक्य निवडा:", listOf("मुले मैदानावर खेळत आहेत.", "मुलांनी मैदानावर खेळत आहे.", "मुले मैदान खेळ आहे.", "मुलगा मैदानावर खेळतात."), 0, "कर्ता आणि क्रियापद यांचा योग्य मेळ पहा.", "'मुले मैदानावर खेळत आहेत.' हे शुद्ध मराठी वाक्य आहे.", "mr")
                    )
                ),
                PrimaryChapter(
                    id = "c3_mr_passage",
                    subjectId = "marathi",
                    title = "2. पत्रलेखन, संवाद व उतारा आकलन",
                    subtitle = "मित्राला पत्र, गोष्ट व आकलन प्रश्न",
                    level = 2,
                    buddyIntro = "छान उतारा वाचून त्यावरील प्रश्नांची अचूक उत्तरे शोधूया आणि मित्राला छोटे पत्र लिहूया!",
                    points = listOf(
                        PrimaryLessonPoint("पत्रलेखन", "औपचारिक व अनौपचारिक पत्र", "दिनांक, मायना (प्रिय मित्रा,), मुख्य मजकूर व शेवट (तुझा मित्र).", "अक्षरे वळणदार आणि विचार स्पष्ट लिहा.", "पत्रात दिनांक, मायना आणि मुख्य संदेश असतो.", "mr"),
                        PrimaryLessonPoint("उतारा", "निसर्गाचे मित्र", "झाडे पक्ष्यांना निवारा देतात, हवा शुद्ध ठेवतात आणि आपल्याला सावली व फळे देतात. म्हणून आपण झाडांची काळजी घेतली पाहिजे.", "प्रत्येक वाढदिवसाला एक रोपटे लावा!", "झाडे हवा शुद्ध ठेवतात आणि आपल्याला फळे व सावली देतात.", "mr")
                    ),
                    writingPrompt = "मित्रास दिवाळीच्या सुट्टीत गावी येण्यासाठी ३ ओळींचे आमंत्रण पत्र लिहा:",
                    writingSample = "प्रिय मित्र यश, सुट्टीत माझ्या गावी ये. आपण शेतात फिरू आणि पतंग उडवू. तुझा मित्र, प्रणव.",
                    questions = listOf(
                        PrimaryQuestion("c3_mr_q4", "उताऱ्यानुसार झाडे पक्ष्यांना काय देतात?", listOf("निवारा", "खेळणी", "पुस्तके", "चप्पल"), 0, "पहिल्या ओळीत उत्तर लपले आहे!", "झाडे पक्ष्यांना राहाण्यासाठी निवारा (घरटे बांधायला जागा) देतात.", "mr"),
                        PrimaryQuestion("c3_mr_q5", "'कष्ट' या शब्दाचा योग्य समानार्थी शब्द कोणता?", listOf("आळस", "मेहनत", "झोप", "राग"), 1, "परिश्रम या अर्थाचा शब्द शोधा.", "कष्ट आणि मेहनत समानार्थी शब्द आहेत.", "mr")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "math",
            title = "Mathematics",
            icon = "📐",
            colorHex = 0xFFC62828,
            description = "Numbers to 1,00,000, tables 2–20, 2-digit × 2-digit, long division, equivalent fractions, perimeter & data",
            chapters = listOf(
                PrimaryChapter(
                    id = "c3_ma_large",
                    subjectId = "math",
                    title = "1. Numbers 1–1,00,000 & Multi-Digit Operations",
                    subtitle = "5-digit place value, expanded notation, tables to 20, × & long division with remainders",
                    level = 1,
                    buddyIntro = "Welcome to 5-digit numbers up to 1,00,000! We will multiply 2-digit numbers and solve division with remainders!",
                    points = listOf(
                        PrimaryLessonPoint("5-Digit", "Ten-Thousands to Ones", "In 64,518 → 6 Ten-Thousands + 4 Thousands + 5 Hundreds + 1 Ten + 8 Ones.", "64,518 = 60,000 + 4,000 + 500 + 10 + 8", "Sixty four thousand five hundred eighteen."),
                        PrimaryLessonPoint("Multiply", "2-Digit Multiplication & Tables 2–20", "16 × 7 = 112 • 24 × 12 = 288.", "Split 24 × 12 = (24 × 10) + (24 × 2) = 240 + 48 = 288!", "Twenty four times twelve equals two hundred eighty eight."),
                        PrimaryLessonPoint("Division", "Quotient & Remainder", "47 ÷ 5 = Quotient 9, Remainder 2 (because 5 × 9 + 2 = 47).", "Always check: Divisor × Quotient + Remainder = Dividend!", "47 divided by 5 gives quotient 9 and remainder 2.")
                    ),
                    writingPrompt = "Solve and check: 53 ÷ 6 (write quotient and remainder) and compute 35 × 14:",
                    writingSample = "53 ÷ 6 = Quotient 8, Remainder 5 (6×8+5=53). 35 × 14 = 490.",
                    questions = listOf(
                        PrimaryQuestion("c3_ma_q1", "Write 50,000 + 3,000 + 400 + 9 as a standard number:", listOf("53,490", "53,409", "50,349", "5,349"), 1, "Watch the Tens place—there are 0 Tens!", "50,000 + 3,000 + 400 + 0 + 9 = 53,409."),
                        PrimaryQuestion("c3_ma_q2", "What is 18 × 12?", listOf("196", "206", "216", "226"), 2, "18 × 10 = 180 and 18 × 2 = 36. Add 180 + 36!", "180 + 36 = 216."),
                        PrimaryQuestion("c3_ma_q3", "When 62 is divided by 7, what is the REMAINDER?", listOf("4", "5", "6", "7"), 2, "7 × 8 = 56. How much is 62 - 56?", "7 × 8 = 56, and 62 - 56 = 6 remainder."),
                        PrimaryQuestion("c3_ma_q4", "Which is larger: 48,920 or 48,902?", listOf("48,920", "48,902", "Both are equal", "Cannot compare"), 0, "Compare the Tens digit: 2 Tens vs 0 Tens.", "48,920 is greater because 20 > 02.")
                    )
                ),
                PrimaryChapter(
                    id = "c3_ma_fractions_geo",
                    subjectId = "math",
                    title = "2. Equivalent Fractions, Conversions, Perimeter & Pictographs",
                    subtitle = "Compare & add same-denominator fractions, unit conversions, angles & bar charts",
                    level = 2,
                    buddyIntro = "Let's measure the perimeter around shapes, convert meters to centimeters, and add like fractions!",
                    points = listOf(
                        PrimaryLessonPoint("Fractions", "Equivalent & Like Fractions", "½ = 2/4 = 3/6. To add same-denominator fractions, add numerators: 2/7 + 3/7 = 5/7.", "Denominator stays the same!", "Two sevenths plus three sevenths equals five sevenths."),
                        PrimaryLessonPoint("Conversions", "km/m, kg/g & Hours/Minutes", "1 km = 1,000 m • 1 hour = 60 min • 2 hr 15 min = 135 min.", "3 kg 250 g = 3,250 g", "One kilometer equals 1000 meters. One hour equals 60 minutes."),
                        PrimaryLessonPoint("Geometry", "Right Angle & Perimeter", "A square corner is a right angle (90°). Perimeter = sum of all outer sides!", "Rectangle 8 cm by 5 cm → Perimeter = 8+5+8+5 = 26 cm.", "Perimeter is the total length around all sides of a shape.")
                    ),
                    writingPrompt = "Find the perimeter of a square park with side 12 m and convert 4 kg 300 g into grams:",
                    writingSample = "Square perimeter = 12 × 4 = 48 m. 4 kg 300 g = 4,300 g.",
                    questions = listOf(
                        PrimaryQuestion("c3_ma_q5", "Solve: 3/8 + 2/8 = ?", listOf("5/16", "5/8", "1/8", "6/8"), 1, "Keep denominator 8 and add 3 + 2.", "3/8 + 2/8 = 5/8."),
                        PrimaryQuestion("c3_ma_q6", "Which fraction is equivalent (equal) to ½?", listOf("2/3", "3/6", "1/4", "4/5"), 1, "3 is exactly half of 6!", "½ = 3/6 because 1×3 = 3 and 2×3 = 6."),
                        PrimaryQuestion("c3_ma_q7", "What is the perimeter of a triangle with sides 6 cm, 8 cm, and 10 cm?", listOf("14 cm", "24 cm", "48 cm", "18 cm"), 1, "Add all 3 side lengths together.", "6 + 8 + 10 = 24 cm!"),
                        PrimaryQuestion("c3_ma_q8", "Convert 2 hours 20 minutes into total minutes:", listOf("120 min", "140 min", "80 min", "220 min"), 1, "1 hour = 60 minutes, so 2 hours = 120 minutes + 20.", "120 + 20 = 140 minutes.")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "evs",
            title = "EVS & Science",
            icon = "🔬",
            colorHex = 0xFF6A1B9A,
            description = "Food chains, body systems, water cycle, matter states, light/shadows, forces, simple machines & Earth",
            chapters = listOf(
                PrimaryChapter(
                    id = "c3_ev_life",
                    subjectId = "evs",
                    title = "1. Food Chains, Body Systems & Water Cycle",
                    subtitle = "Producers/consumers, digestive & respiratory basics, evaporation/condensation",
                    level = 1,
                    buddyIntro = "Every food chain starts with green plants! Let's also trace how water rises as vapor and returns as rain.",
                    points = listOf(
                        PrimaryLessonPoint("Food Chain", "Plants → Herbivores → Carnivores", "Plants make food from sunlight; deer eat plants; lions eat deer.", "Energy flows along the food chain.", "Green plants start every food chain on land."),
                        PrimaryLessonPoint("Water Cycle", "Evaporation → Condensation → Precipitation", "Sun heats water → vapor rises → cools into clouds → falls as rain.", "It's nature's giant water recycling loop!", "Evaporation, condensation, and rain form the water cycle."),
                        PrimaryLessonPoint("Body Systems", "Respiratory & Digestive", "Nose, windpipe & lungs help breathe oxygen; mouth, stomach & intestines digest food.", "Chew food well to help digestion!", "Lungs bring oxygen in; stomach digests food.")
                    ),
                    writingPrompt = "Write the 3 steps of the Water Cycle in your own words:",
                    writingSample = "1. Sun heats river water into vapor (Evaporation). 2. Vapor cools into clouds (Condensation). 3. Clouds drop rain (Precipitation).",
                    questions = listOf(
                        PrimaryQuestion("c3_ev_q1", "In the Water Cycle, what turns liquid river water into invisible water vapor?", listOf("Freezing wind", "Heat from the Sun", "Moonlight", "Gravity"), 1, "Think of wet clothes drying on a sunny day!", "Heat from the Sun causes water to evaporate into vapor."),
                        PrimaryQuestion("c3_ev_q2", "In the food chain Grass → Grasshopper → Frog → Snake, which is the PRODUCER?", listOf("Frog", "Snake", "Grass", "Grasshopper"), 2, "Producers make their own food using sunlight.", "Grass is a green plant, so it is the producer!")
                    )
                ),
                PrimaryChapter(
                    id = "c3_ev_physics",
                    subjectId = "evs",
                    title = "2. States of Matter, Light, Forces, Machines & Space",
                    subtitle = "Solid/Liquid/Gas, opaque shadows, push/pull/friction, lever/pulley & day-night rotation",
                    level = 2,
                    buddyIntro = "Ice is solid, water is liquid, steam is gas! Let's explore how Earth's spin makes Day & Night and how pulleys lift loads!",
                    points = listOf(
                        PrimaryLessonPoint("Matter", "Solid, Liquid & Gas", "Solids keep shape (ice); Liquids flow and take container shape (water); Gases spread freely (air/steam).", "Heating ice melts it into water.", "Solid keeps shape, liquid flows, gas fills space."),
                        PrimaryLessonPoint("Light & Forces", "Shadows & Push/Pull/Friction", "Opaque objects block light to cast dark shadows. Friction slows sliding objects down.", "Rough roads create more friction than smooth ice.", "Opaque objects block light and make shadows."),
                        PrimaryLessonPoint("Machines & Space", "Simple Machines & Earth's Rotation", "Ramp, lever (seesaw), pulley (well bucket), wheel & axle make work easier. Earth's 24-hr spin makes day & night.", "Earth takes 1 year (365 days) to orbit the Sun.", "Earth spins once every 24 hours to create day and night.")
                    ),
                    writingPrompt = "Give 1 example each of a Solid, Liquid, Gas, and 1 Simple Machine in your home:",
                    writingSample = "Solid: Spoon, Liquid: Milk, Gas: Air inside a balloon. Simple Machine: Scissors (lever) or Door knob (wheel & axle).",
                    questions = listOf(
                        PrimaryQuestion("c3_ev_q3", "Which state of matter takes the shape of whatever cup or bottle holds it?", listOf("Solid", "Liquid", "Rock", "Wood"), 1, "Pour milk from a jug into a glass!", "Liquids flow and take the shape of their container."),
                        PrimaryQuestion("c3_ev_q4", "What causes Day and Night on Earth?", listOf("The Moon glowing", "Earth spinning on its axis every 24 hours", "Clouds blocking the sky", "Ocean waves"), 1, "One side of Earth faces the Sun while the other faces away.", "Earth's rotation on its axis every 24 hours gives us day and night."),
                        PrimaryQuestion("c3_ev_q5", "Which simple machine helps draw a heavy water bucket up from a well?", listOf("Pulley", "Magnet", "Thermometer", "Compass"), 0, "A rope running over a grooved wheel!", "A pulley uses a rope and grooved wheel to lift heavy loads easily.")
                    )
                )
            )
        )
    )

    val games: List<PrimaryGameSpec> = listOf(
        PrimaryGameSpec("c3_word_builder", "Vocabulary & Prefix Builder", "English", "🔤", "Build un-/re-/-ful/-less & 7-letter words", 0xFF1565C0),
        PrimaryGameSpec("c3_grammar_detective", "Sentence & Tense Detective", "English", "🕵️", "Subject/Predicate, irregular past & homophones", 0xFF283593),
        PrimaryGameSpec("c3_comprehension", "Comprehension Quest", "English", "📖", "Multi-clue passage mastery", 0xFF00897B),
        PrimaryGameSpec("c3_hi_vyakaran", "हिन्दी काल, मुहावरे व शुद्धि", "Hindi & Marathi", "🪷", "काल, वाक्यांश, मुहावरे व शुद्ध वाक्य", 0xFFD84315),
        PrimaryGameSpec("c3_mr_vyakaran", "मराठी काळ, म्हणी व शुद्धलेखन", "Hindi & Marathi", "🚩", "काळ ओळखा, वाक्प्रचार व समानार्थी", 0xFF00695C),
        PrimaryGameSpec("c3_division_quest", "Division & Remainder Quest", "Math", "➗", "Long division, quotients & remainders", 0xFFC62828),
        PrimaryGameSpec("c3_fraction_pizza", "Equivalent Fraction Lab", "Math", "🍕", "Equivalent fractions & fraction addition", 0xFFE65100),
        PrimaryGameSpec("c3_geometry_builder", "Geometry & Perimeter Lab", "Math", "📐", "Angles, sides & shape perimeter", 0xFFAD1457),
        PrimaryGameSpec("c3_math_olympiad", "Math Olympiad Junior", "Math", "🏆", "Multi-step logic, patterns & mental speed", 0xFFEF6C00),
        PrimaryGameSpec("c3_water_cycle", "Water Cycle & Matter Lab", "Science & EVS", "💧", "Evaporation, states of matter & forces", 0xFF0277BD),
        PrimaryGameSpec("c3_space_explorer", "Space & Day/Night Explorer", "Science & EVS", "🚀", "Solar system, rotation & simple machines", 0xFF512DA8)
    )
}
