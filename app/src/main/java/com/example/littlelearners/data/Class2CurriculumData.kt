package com.example.littlelearners.data

object Class2CurriculumData {
    val subjects: List<PrimarySubjectSpec> = listOf(
        PrimarySubjectSpec(
            id = "english",
            title = "English",
            icon = "📘",
            colorHex = 0xFF1E88E5,
            description = "Parts of speech, tenses intro, compound words, punctuation, comprehension & paragraph writing",
            chapters = listOf(
                PrimaryChapter(
                    id = "c2_en_grammar",
                    subjectId = "english",
                    title = "1. Nouns, Pronouns, Verbs & Adjectives",
                    subtitle = "Common vs Proper nouns, pronouns (he/she/they), tenses intro & adverbs intro",
                    level = 1,
                    buddyIntro = "Welcome to Class 2 English! Let's sort Common & Proper Nouns, replace repeating names with Pronouns, and spot Adverbs!",
                    points = listOf(
                        PrimaryLessonPoint("Nouns", "Common & Proper Nouns", "Proper nouns name specific people or places and always start with a capital letter.", "boy → Aarav • city → Pune • river → Ganga", "Proper nouns like Pune and Ganga always begin with a capital letter."),
                        PrimaryLessonPoint("Pronouns", "He, She, It, We, They", "Pronouns take the place of nouns so sentences sound smooth.", "Maya sings. She sings sweetly.", "She and they are pronouns that replace nouns."),
                        PrimaryLessonPoint("Verbs & Tenses", "Present, Past (-ed) & Future (will)", "Verbs show action time: play (now), played (yesterday), will play (tomorrow).", "I walked to school yesterday.", "Walk is present, walked is past, and will walk is future."),
                        PrimaryLessonPoint("Adverbs", "Words Ending in -ly", "Adverbs tell how an action happens.", "slowly, quickly, softly, neatly", "Adverbs like slowly and neatly describe how an action is done.")
                    ),
                    writingPrompt = "Write 2 sentences: one in past tense (-ed) and one using a pronoun + adverb:",
                    writingSample = "Yesterday I helped my mother. She smiled warmly.",
                    questions = listOf(
                        PrimaryQuestion("c2_en_q1", "Which word is a PROPER noun?", listOf("river", "school", "Mumbai", "apple"), 2, "Proper nouns name one special place and start with a capital letter.", "Mumbai is the specific name of a city, so it is a proper noun."),
                        PrimaryQuestion("c2_en_q2", "Choose the right pronoun: 'Riya and Tara are friends. ___ play together.'", listOf("He", "She", "They", "It"), 2, "There are two people (plural).", "We use 'They' when talking about two or more people."),
                        PrimaryQuestion("c2_en_q3", "Pick the past tense verb: 'Yesterday, Kabir ___ his room.'", listOf("cleans", "cleaned", "cleaning", "clean"), 1, "Yesterday means it already happened.", "Adding -ed makes 'cleaned', which shows past action."),
                        PrimaryQuestion("c2_en_q4", "Which word is an ADVERB telling HOW?", listOf("Happily", "Yellow", "Basket", "Under"), 0, "Many adverbs end in -ly.", "'Happily' tells how someone did something!")
                    )
                ),
                PrimaryChapter(
                    id = "c2_en_vocab",
                    subjectId = "english",
                    title = "2. Synonyms, Antonyms, Compound Words & Prepositions",
                    subtitle = "Silent letters, prepositions (in/on/under/behind), conjunctions (and/but/or)",
                    level = 1,
                    buddyIntro = "Join two small words to build compound words like SUNFLOWER, and learn position words like UNDER and BEHIND!",
                    points = listOf(
                        PrimaryLessonPoint("Compound", "Compound Words", "Two words joined together form a brand-new word.", "sun + flower = sunflower • rain + bow = rainbow", "Sun plus flower makes sunflower."),
                        PrimaryLessonPoint("Prepositions", "Position Words", "Show where something is: in, on, under, near, behind.", "The cat is hiding behind the sofa.", "Prepositions like under and behind tell where things are."),
                        PrimaryLessonPoint("Silent Letters", "Hidden Silent Letters", "Some letters are written but not spoken aloud.", "knife (silent k), comb (silent b), write (silent w)", "In knife, the letter k is silent."),
                        PrimaryLessonPoint("Conjunctions", "Joining Words: and, but, or", "Connect ideas neatly in one sentence.", "I like mangoes and bananas, but not sour lemons.", "And, but, and or join words and sentences.")
                    ),
                    writingPrompt = "Combine two words to make 3 compound words and use one in a sentence:",
                    writingSample = "butterfly, football, bedroom. A colorful butterfly sat on a flower.",
                    questions = listOf(
                        PrimaryQuestion("c2_en_q5", "Which two words join to form 'BOOKSHELF'?", listOf("book + sell", "book + shelf", "back + shelf", "boot + elf"), 1, "Look at the two full words inside 'bookshelf'.", "Book + shelf creates the compound word bookshelf."),
                        PrimaryQuestion("c2_en_q6", "Choose the silent letter in 'KNEE':", listOf("K", "N", "E", "None"), 0, "Say 'knee' slowly—which first letter makes no sound?", "The letter K is silent in knee."),
                        PrimaryQuestion("c2_en_q7", "Fill in the blank: 'I wanted to play outside, ___ it started raining.'", listOf("and", "or", "but", "in"), 2, "Use a joining word that shows contrast.", "'But' connects two opposite or contrasting ideas."),
                        PrimaryQuestion("c2_en_q8", "What is a synonym (same meaning) for 'QUICK'?", listOf("Slow", "Fast", "Heavy", "Tiny"), 1, "Think of another word meaning speedy.", "Fast and quick have the same meaning!")
                    )
                ),
                PrimaryChapter(
                    id = "c2_en_reading",
                    subjectId = "english",
                    title = "3. Reading Comprehension & Picture Paragraph",
                    subtitle = "Unseen passage questions, punctuation (! , . ?) & 4–5 sentence paragraph",
                    level = 2,
                    buddyIntro = "Read carefully like a story detective! Find exact clues inside the passage before answering.",
                    points = listOf(
                        PrimaryLessonPoint("Passage", "Reading Passage: The Helpful Ant", "One hot afternoon, a tiny black ant slipped into a pond. A kind dove sitting on a banyan tree dropped a dry leaf near the ant. The ant climbed onto the leaf and floated safely to the bank.", "Moral: Kindness always comes back to help us!", "Read the story carefully to spot where the dove was sitting and how it helped."),
                        PrimaryLessonPoint("Punctuation", "Comma (,) & Exclamation (!)", "Use commas in lists and '!' for strong excitement.", "Hurrah! We packed apples, pears, and grapes.", "Use exclamation marks for excitement and commas between list items.")
                    ),
                    writingPrompt = "Write a 4-sentence paragraph about 'A Rainy Day' or 'My Best Friend':",
                    writingSample = "Dark clouds fill the sky on a rainy day. Cool raindrops fall softly on green leaves. Children float paper boats in puddles. Everything looks fresh and clean.",
                    questions = listOf(
                        PrimaryQuestion("c2_en_q9", "In the story, what did the dove drop to save the ant?", listOf("A pebble", "A dry leaf", "A stick", "A flower"), 1, "Check the second sentence of the passage.", "The kind dove dropped a dry leaf near the ant."),
                        PrimaryQuestion("c2_en_q10", "Which sentence uses commas correctly?", listOf("I bought pens pencils erasers.", "I bought pens, pencils, and erasers.", "I, bought pens pencils.", "I bought, pens pencils!"), 1, "Separate items in a list with commas.", "Commas separate items in a list: pens, pencils, and erasers.")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "hindi",
            title = "हिन्दी (Hindi)",
            icon = "🪷",
            colorHex = 0xFFE65100,
            description = "मात्राएँ, संयुक्ताक्षर, लिंग, वचन, सर्वनाम, विशेषण, क्रिया, मुहावरे व अपठित गद्यांश",
            chapters = listOf(
                PrimaryChapter(
                    id = "c2_hi_sanyukt",
                    subjectId = "hindi",
                    title = "1. मात्राएँ, संयुक्ताक्षर और द्वित्व व्यंजन",
                    subtitle = "क्ष, त्र, ज्ञ, श्र और आधे अक्षर वाले शब्द (पत्ता, बिल्ली, मक्खी)",
                    level = 1,
                    buddyIntro = "कक्षा २ हिन्दी में हम संयुक्ताक्षर और आधे अक्षर वाले शब्दों की शुद्ध वर्तनी सीखेंगे!",
                    points = listOf(
                        PrimaryLessonPoint("संयुक्ताक्षर", "क्ष, त्र, ज्ञ, श्र", "दो व्यंजनों के मेल से बनने वाले अक्षर।", "कक्षा, पत्र, ज्ञान, परिश्रम", "कक्षा, पत्र, ज्ञान, परिश्रम", "hi"),
                        PrimaryLessonPoint("द्वित्व", "एक समान आधे-पूरे व्यंजन", "जैसे क् + क = क्क, त् + त = त्त, ल् + ल = ल्ल।", "पत्ता, बिल्ली, चक्की, गुब्बारा", "पत्ता, बिल्ली, चक्की, गुब्बारा", "hi")
                    ),
                    writingPrompt = "श्रुतलेख: चार संयुक्त/द्वित्व शब्द लिखें (कक्षा, मित्र, बिल्ली, स्वच्छ):",
                    writingSample = "कक्षा, मित्र, बिल्ली, स्वच्छ",
                    questions = listOf(
                        PrimaryQuestion("c2_hi_q1", "इनमें से किस शब्द में द्वित्व व्यंजन (आधा + पूरा वही अक्षर) है?", listOf("किताब", "पत्ता", "सूरज", "कमल"), 1, "आधे 'त' के साथ पूरा 'त' कहाँ है?", "'पत्ता' में त् + त का द्वित्व व्यंजन है।", "hi"),
                        PrimaryQuestion("c2_hi_q2", "शुद्ध वर्तनी (सही लिखा शब्द) चुनें:", listOf("परिस्रम", "परिश्रम", "पारीश्रम", "परीश्राम"), 1, "श्र का सही प्रयोग देखें।", "'परिश्रम' शुद्ध वर्तनी है।", "hi")
                    )
                ),
                PrimaryChapter(
                    id = "c2_hi_vyakaran",
                    subjectId = "hindi",
                    title = "2. लिंग, वचन, सर्वनाम, विशेषण और क्रिया",
                    subtitle = "बदलते रूप, उल्टे व समान अर्थ, मुहावरे और अनुच्छेद लेखन",
                    level = 2,
                    buddyIntro = "लड़का से लड़की (लिंग), एक तारा से अनेक तारे (वचन) और सर्वनाम सीखने का समय आ गया है!",
                    points = listOf(
                        PrimaryLessonPoint("लिंग व वचन", "पुल्लिंग–स्त्रीलिंग व एकवचन–बहुवचन", "मोर–मोरनी, राजा–रानी • किताब–किताबें, लड़का–लड़के।", "एक लड़का खेलता है, दो लड़के खेलते हैं।", "मोर का मोरनी, किताब का किताबें", "hi"),
                        PrimaryLessonPoint("सर्वनाम व विशेषण", "नाम के स्थान पर व गुण बताने वाले शब्द", "सर्वनाम: मैं, तुम, वह, हम • विशेषण: मीठा, नीला, चार।", "वह मीठा आम खा रहा है।", "वह सर्वनाम है और मीठा विशेषण है।", "hi"),
                        PrimaryLessonPoint("मुहावरा", "आँखों का तारा होना", "अर्थ: बहुत प्यारा होना।", "अमन अपने माता-पिता की आँखों का तारा है।", "आँखों का तारा होना मतलब बहुत प्यारा होना।", "hi"),
                        PrimaryLessonPoint("गद्यांश", "अपठित गद्यांश: मीठे फल", "बाग़ में आम और अमरूद के पेड़ हैं। सुबह ठंडी हवा चलती है और चिड़िया मीठे गीत गाती हैं।", "छोटे प्रश्नों के उत्तर ध्यान से खोजें।", "बाग में आम और अमरूद के पेड़ हैं।", "hi")
                    ),
                    writingPrompt = "'मेरा विद्यालय' पर तीन सुंदर वाक्य लिखें:",
                    writingSample = "मेरा विद्यालय बहुत सुंदर है। वहाँ बड़ा खेल का मैदान है। मैं मन लगाकर पढ़ता हूँ।",
                    questions = listOf(
                        PrimaryQuestion("c2_hi_q3", "'किताब' शब्द का सही बहुवचन क्या है?", listOf("किताबे", "किताबें", "किताबों", "किताबी"), 1, "अंत में 'एं' जोड़ें।", "एक किताब, अनेक किताबें।", "hi"),
                        PrimaryQuestion("c2_hi_q4", "'ठंडा पानी' में विशेषण शब्द कौन-सा है?", listOf("पानी", "ठंडा", "दोनों", "कोई नहीं"), 1, "जो शब्द पानी का गुण बता रहा है।", "'ठंडा' शब्द पानी की विशेषता बताता है, इसलिए विशेषण है।", "hi"),
                        PrimaryQuestion("c2_hi_q5", "'आँखों का तारा होना' मुहावरे का सही अर्थ क्या है?", listOf("नींद आना", "बहुत प्यारा होना", "गुस्सा होना", "तेज़ दौड़ना"), 1, "जैसे बच्चा माता-पिता को बहुत प्यारा होता है।", "आँखों का तारा होने का अर्थ बहुत प्यारा होना है।", "hi")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "marathi",
            title = "मराठी (Marathi)",
            icon = "🚩",
            colorHex = 0xFF00897B,
            description = "जोडाक्षरे, लिंग, वचन, सर्वनाम, विशेषण, क्रियापद, विरुद्धार्थी-समानार्थी व परिच्छेद वाचन",
            chapters = listOf(
                PrimaryChapter(
                    id = "c2_mr_jodakshar",
                    subjectId = "marathi",
                    title = "1. जोडाक्षरे, वचन व लिंग विचार",
                    subtitle = "स्पष्ट जोडाक्षर वाचन, एकवचन–अनेकवचन आणि पुल्लिंग–स्त्रीलिंग",
                    level = 1,
                    buddyIntro = "इयत्ता दुसरीच्या मराठीत आपण जोडाक्षरे आणि वचन-लिंग बदलाचे मजेशीर नियम शिकणार आहोत!",
                    points = listOf(
                        PrimaryLessonPoint("जोडाक्षरे", "जोडून तयार होणारे शब्द", "दोन व्यंजने एकत्र येऊन जोडाक्षर बनते.", "छत्री, पुस्तक, शाळा, कुत्रा, पिल्लू", "छत्री, पुस्तक, कुत्रा, पिल्लू", "mr"),
                        PrimaryLessonPoint("वचन", "एकवचन आणि अनेकवचन", "एक आंबा → अनेक आंबे • एक फूल → अनेक फुले.", "आंबा–आंबे, पुस्तक–पुस्तके", "एक आंबा अनेक आंबे, एक पुस्तक अनेक पुस्तके", "mr"),
                        PrimaryLessonPoint("लिंग", "पुल्लिंग, स्त्रीलिंग व नपुंसकलिंग", "मुलगा (तो), मुलगी (ती), फूल (ते).", "तो वाघ, ती गाय, ते घर", "तो वाघ, ती गाय, ते घर", "mr")
                    ),
                    writingPrompt = "दोन जोडाक्षर शब्द आणि त्यांचे वाक्य लिहा (पुस्तक, छत्री):",
                    writingSample = "हे माझे नवीन पुस्तक आहे. पावसाळ्यात छत्री वापरतात.",
                    questions = listOf(
                        PrimaryQuestion("c2_mr_q1", "'पुस्तक' या शब्दाचे अनेकवचन कोणते?", listOf("पुस्तका", "पुस्तके", "पुस्तकी", "पुस्तकं"), 1, "ते पुस्तक → ती ___.", "'पुस्तक' चे अनेकवचन 'पुस्तके' होते.", "mr"),
                        PrimaryQuestion("c2_mr_q2", "पुढीलपैकी जोडाक्षर असलेला शब्द ओळखा:", listOf("कमळ", "छत्री", "झाड", "फळ"), 1, "दोन व्यंजने एकत्र कोठे आहेत ते पहा.", "'छत्री' मध्ये त् + र हे जोडाक्षर आहे.", "mr"),
                        PrimaryQuestion("c2_mr_q3", "'ती नदी' यातील लिंग ओळखा:", listOf("पुल्लिंग", "स्त्रीलिंग", "नपुंसकलिंग", "सर्वनाम"), 1, "'ती' वापरून बोलतो ते कोणते लिंग?", "'ती' म्हणतो म्हणून नदी हे स्त्रीलिंग आहे.", "mr")
                    )
                ),
                PrimaryChapter(
                    id = "c2_mr_vyakaran",
                    subjectId = "marathi",
                    title = "2. सर्वनाम, विशेषण, समानार्थी-विरुद्धार्थी व परिच्छेद",
                    subtitle = "मी, तू, तो, ती • गुणविशेषणे आणि छोटे गोष्टीचे आकलन",
                    level = 2,
                    buddyIntro = "मराठी व्याकरणात सर्वनाम, विशेषण आणि गोष्टीवरून प्रश्नांची उत्तरे शोधूया!",
                    points = listOf(
                        PrimaryLessonPoint("समान व विरुद्ध", "अर्थपूर्ण शब्द", "समानार्थी: सूर्य = रवी, झाड = वृक्ष • विरुद्धार्थी: मोठा × लहान, उंच × ठेंगणा.", "उंच झाड आणि ठेंगणे रोपटे.", "सूर्य म्हणजे रवी, झाड म्हणजे वृक्ष", "mr"),
                        PrimaryLessonPoint("गोष्ट", "उतारा: प्रामाणिक लाकूडतोड्या", "नदीकाठी लाकूडतोड्याची लोखंडी कुऱ्हाड पाण्यात पडली. जलदेवतेने त्याला सोन्याची कुऱ्हाड दिली पण त्याने ती नाकारली. त्याच्या प्रामाणिकपणावर देवतेने खुश होऊन तिन्ही कुऱ्हाडी दिल्या.", "नेहमी खरे बोलावे!", "प्रामाणिकपणामुळे लाकूडतोड्याला तिन्ही कुऱ्हाडी मिळाल्या.", "mr")
                    ),
                    writingPrompt = "'माझी आवडती सहल' किंवा 'माझी शाळा' वर ३ ओळी लिहा:",
                    writingSample = "माझ्या शाळेचे नाव ज्ञानमंदिर आहे. आमच्या शाळेत सुंदर बाग आहे. मला अभ्यास करायला आवडते.",
                    questions = listOf(
                        PrimaryQuestion("c2_mr_q4", "'झाड' या शब्दाचा समानार्थी शब्द कोणता?", listOf("दगड", "वृक्ष", "नदी", "डोंगर"), 1, "ज्याला पाने, फांद्या व फळे येतात.", "झाड आणि वृक्ष समानार्थी शब्द आहेत.", "mr"),
                        PrimaryQuestion("c2_mr_q5", "गोष्टीत जलदेवतेने लाकूडतोड्याला तिन्ही कुऱ्हाडी का दिल्या?", listOf("तो जोरात रडला म्हणून", "त्याच्या प्रामाणिकपणामुळे", "तो धावला म्हणून", "त्याने गाणे म्हटले म्हणून"), 1, "त्याने सोन्याची कुऱ्हाड नाकारली कारण ती त्याची नव्हती.", "तो प्रामाणिक होता आणि खरे बोलला म्हणून त्याला तिन्ही कुऱ्हाडी मिळाल्या.", "mr")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "math",
            title = "Mathematics",
            icon = "🧮",
            colorHex = 0xFFE53935,
            description = "Numbers to 10,000, carry/borrow (+/-), tables 2–12, division, fractions, money, time & geometry",
            chapters = listOf(
                PrimaryChapter(
                    id = "c2_ma_numbers",
                    subjectId = "math",
                    title = "1. Numbers 1–10,000, Odd/Even & Carry/Borrow",
                    subtitle = "4-digit place value, 3-digit addition & subtraction with regrouping",
                    level = 1,
                    buddyIntro = "Ready for 4-digit numbers up to 10,000? Let's master Thousands, Hundreds, Tens, Ones and regrouping!",
                    points = listOf(
                        PrimaryLessonPoint("Place Value", "Thousands, Hundreds, Tens, Ones", "In 4,582 → 4 Thousands + 5 Hundreds + 8 Tens + 2 Ones.", "4,582 = 4000 + 500 + 80 + 2", "Four thousand five hundred eighty two."),
                        PrimaryLessonPoint("Even / Odd", "Look at the Ones Digit", "Even numbers end in 0, 2, 4, 6, 8. Odd numbers end in 1, 3, 5, 7, 9.", "346 is Even • 719 is Odd", "Numbers ending in 0, 2, 4, 6, 8 are even."),
                        PrimaryLessonPoint("Carry & Borrow", "3-Digit Addition & Subtraction", "Regroup 10 Ones into 1 Ten when adding, or borrow 1 Ten = 10 Ones when subtracting.", "268 + 157 = 425 • 502 - 146 = 356", "268 plus 157 equals 425.")
                    ),
                    writingPrompt = "Write 3,745 in expanded form and compute 348 + 275:",
                    writingSample = "3000 + 700 + 40 + 5 = 3,745. 348 + 275 = 623.",
                    questions = listOf(
                        PrimaryQuestion("c2_ma_q1", "What is the place value of 6 in 4,629?", listOf("6", "60", "600", "6,000"), 2, "6 is in the Hundreds place.", "In 4,629, the digit 6 stands for 6 Hundreds = 600."),
                        PrimaryQuestion("c2_ma_q2", "What is 285 + 167?", listOf("342", "442", "452", "352"), 2, "5+7=12 (write 2, carry 1); 1+8+6=15 (write 5, carry 1); 1+2+1=4.", "285 + 167 = 452."),
                        PrimaryQuestion("c2_ma_q3", "What is 500 - 164?", listOf("336", "346", "436", "334"), 0, "Check by adding back: 336 + 164 = 500.", "500 - 164 = 336."),
                        PrimaryQuestion("c2_ma_q4", "Which of these is an ODD number?", listOf("248", "510", "737", "894"), 2, "Check the last (ones) digit: odd ends in 1, 3, 5, 7, or 9.", "737 ends in 7, so it is an odd number.")
                    )
                ),
                PrimaryChapter(
                    id = "c2_ma_mult_div",
                    subjectId = "math",
                    title = "2. Tables 2–12, Division & Fractions (½, ¼, ¾)",
                    subtitle = "Multiplication, equal sharing division, 2-step problems & fractions",
                    level = 1,
                    buddyIntro = "Multiplication tables 2 to 12 unlock super speed! Plus let's slice pizzas into halves and quarters!",
                    points = listOf(
                        PrimaryLessonPoint("Tables 2–12", "Multiplication Speed", "8 × 7 = 56 • 9 × 6 = 54 • 12 × 4 = 48.", "Think: 8 groups of 7 equals 56.", "Eight times seven equals fifty six."),
                        PrimaryLessonPoint("Division", "Equal Grouping", "42 ÷ 6 = 7 because 6 × 7 = 42.", "48 sweets shared by 8 kids = 6 sweets each.", "48 divided by 8 equals 6."),
                        PrimaryLessonPoint("Fractions", "Halves (½) & Quarters (¼, ¾)", "Split 1 whole into equal parts.", "½ = 1 of 2 equal parts • ¾ = 3 of 4 equal parts", "One half and three quarters are equal parts of a whole.")
                    ),
                    writingPrompt = "Solve 2-step problem: Maya buys 4 packs of 8 stickers and gives 7 away. How many remain?",
                    writingSample = "4 × 8 = 32 stickers. 32 - 7 = 25 stickers remaining.",
                    questions = listOf(
                        PrimaryQuestion("c2_ma_q5", "What is 9 × 7?", listOf("56", "63", "72", "54"), 1, "10 × 7 is 70, minus 7 is...", "9 × 7 = 63."),
                        PrimaryQuestion("c2_ma_q6", "Solve: 54 ÷ 9 = ?", listOf("5", "6", "7", "8"), 1, "9 times what equals 54?", "9 × 6 = 54, so 54 ÷ 9 = 6."),
                        PrimaryQuestion("c2_ma_q7", "A cake is cut into 4 equal slices. You eat 3 slices. Which fraction did you eat?", listOf("¼", "½", "¾", "⅓"), 2, "3 slices out of 4 equal slices.", "3 out of 4 equal parts is ¾ (three-quarters)."),
                        PrimaryQuestion("c2_ma_q8", "A shopkeeper had 45 pens and sold 18. He then got 20 new pens. How many now?", listOf("47", "43", "37", "57"), 0, "Step 1: 45 - 18 = 27. Step 2: 27 + 20 = ?", "45 - 18 = 27, then 27 + 20 = 47 pens!")
                    )
                ),
                PrimaryChapter(
                    id = "c2_ma_applied",
                    subjectId = "math",
                    title = "3. Money, Measurement, Time & 2D/3D Shapes",
                    subtitle = "₹100 shopping change, m/cm/kg/g/L/mL, half-past/quarter-past & shapes",
                    level = 2,
                    buddyIntro = "Let's read clocks to the quarter hour, measure in centimeters and kilograms, and spot 3D shapes!",
                    points = listOf(
                        PrimaryLessonPoint("Measurement", "Standard Units", "1 m = 100 cm • 1 kg = 1000 g • 1 L = 1000 mL.", "Pencil = 15 cm, Watermelon = 2 kg", "One meter equals 100 centimeters. One kilogram equals 1000 grams."),
                        PrimaryLessonPoint("Time & Money", "Quarter-Past & Change", "Quarter-past 4 is 4:15. Half-past 6 is 6:30. Paying ₹100 for ₹68 leaves ₹32 change.", "100 - 68 = ₹32", "Quarter past four is four fifteen."),
                        PrimaryLessonPoint("2D & 3D Shapes", "Flat vs Solid", "Cube (6 square faces), Sphere (round ball), Cylinder (can), Cone (party hat).", "A dice is shaped like a cube.", "A dice has six square faces and is a cube.")
                    ),
                    writingPrompt = "Write 3 items you can measure in grams/kg and calculate change from ₹100 for a ₹65 book:",
                    writingSample = "Rice (kg), Grapes (g), Flour (kg). ₹100 - ₹65 = ₹35 change.",
                    questions = listOf(
                        PrimaryQuestion("c2_ma_q9", "How many centimeters are in 2 meters?", listOf("20 cm", "100 cm", "200 cm", "2000 cm"), 2, "1 meter = 100 cm.", "2 meters = 2 × 100 = 200 cm."),
                        PrimaryQuestion("c2_ma_q10", "You buy a toy for ₹74 and pay with a ₹100 note. How much change do you get?", listOf("₹24", "₹26", "₹36", "₹16"), 1, "Compute 100 - 74.", "74 + 26 = 100, so you receive ₹26 change."),
                        PrimaryQuestion("c2_ma_q11", "If the minute hand points to 3 and the hour hand is just past 7, what time is it?", listOf("7:30", "7:15", "3:35", "7:45"), 1, "3 on a clock means 3 × 5 = 15 minutes (quarter-past).", "The time is 7:15 (quarter-past 7)."),
                        PrimaryQuestion("c2_ma_q12", "Which 3D shape has 2 flat circular faces and 1 curved face like a soup can?", listOf("Cube", "Sphere", "Cylinder", "Pyramid"), 2, "Think of a cold-drink tin or drum.", "A cylinder has 2 flat circles and 1 curved side.")
                    )
                )
            )
        ),
        PrimarySubjectSpec(
            id = "evs",
            title = "EVS & Science",
            icon = "🌍",
            colorHex = 0xFF7B1FA2,
            description = "Our body, nutrition, plants, animal habitats, shelters, water conservation, weather, space & safety",
            chapters = listOf(
                PrimaryChapter(
                    id = "c2_ev_body",
                    subjectId = "evs",
                    title = "1. Our Body, Balanced Food & Houses",
                    subtitle = "Internal organs intro, healthy diet, clothes by season & types of shelters",
                    level = 1,
                    buddyIntro = "Inside our chest beats our heart, and inside our head is our brain! Let's also discover healthy food and houses!",
                    points = listOf(
                        PrimaryLessonPoint("Organs", "Heart, Lungs, Stomach & Brain", "Brain thinks, Heart pumps blood, Lungs breathe air, Stomach digests food.", "Take a deep breath—your lungs fill with air!", "Your brain thinks, heart pumps blood, and lungs breathe air."),
                        PrimaryLessonPoint("Nutrition", "Balanced Meal", "Eat fruits, vegetables, grains, pulses/milk, and drink clean water.", "Avoid excess sugary junk food.", "A balanced meal includes grains, vegetables, fruits, and proteins."),
                        PrimaryLessonPoint("Shelters", "Kutcha vs Pucca & Special Houses", "Huts (mud/straw), Brick Pucca houses, Igloos (snow), Houseboats (water).", "Clothes match weather: cotton in summer, wool in winter.", "Cotton clothes keep us cool in summer; wool keeps us warm in winter.")
                    ),
                    writingPrompt = "Name 2 internal organs and 2 foods that make a balanced lunch:",
                    writingSample = "Heart and Lungs. Dal-rice, green vegetables, and salad.",
                    questions = listOf(
                        PrimaryQuestion("c2_ev_q1", "Which organ pumps blood to every part of our body?", listOf("Stomach", "Heart", "Ear", "Teeth"), 1, "Put your hand on your left chest to feel its beat!", "The heart pumps blood throughout our body."),
                        PrimaryQuestion("c2_ev_q2", "What kind of clothes keep us cool in hot summer?", listOf("Thick wool", "Light cotton", "Raincoat", "Fur coat"), 1, "Light, breathable fabric absorbs sweat.", "Cotton clothes keep us cool during summer.")
                    )
                ),
                PrimaryChapter(
                    id = "c2_ev_nature",
                    subjectId = "evs",
                    title = "2. Plants, Animals, Water, Air & Earth in Space",
                    subtitle = "Plant parts, habitats, 3Rs recycling, seasons, directions (N/S/E/W) & solar system intro",
                    level = 2,
                    buddyIntro = "Roots drink water underground, leaves act like tiny kitchens making food, and Earth orbits the bright Sun!",
                    points = listOf(
                        PrimaryLessonPoint("Plants", "Parts & Photosynthesis Intro", "Roots hold soil, stem carries water, leaves use sunlight to make food!", "Leaves are the 'food factory' of a plant.", "Plant roots drink water and leaves make food using sunlight."),
                        PrimaryLessonPoint("Water & 3Rs", "Save Water, Reduce, Reuse, Recycle", "Turn off taps while brushing; sort paper, plastic, and wet waste.", "Don't waste clean drinking water!", "Reduce, Reuse, and Recycle keep Earth clean."),
                        PrimaryLessonPoint("Directions & Space", "Compass & Sun Rise", "Sun rises in the East and sets in the West. North & South complete the 4 directions.", "Earth moves around the Sun; Moon goes around Earth.", "The Sun rises in the East and sets in the West.")
                    ),
                    writingPrompt = "Write 2 ways your family can save water or electricity at home:",
                    writingSample = "Turn off taps while brushing and switch off lights when leaving a room.",
                    questions = listOf(
                        PrimaryQuestion("c2_ev_q3", "Which part of a plant makes food using sunlight?", listOf("Root", "Leaf", "Seed", "Bark"), 1, "It is usually green and catches sunlight.", "Leaves make food for the plant using sunlight, air, and water!"),
                        PrimaryQuestion("c2_ev_q4", "In which direction does the Sun rise every morning?", listOf("West", "North", "East", "South"), 2, "Face the morning Sun—that is East!", "The Sun rises in the East and sets in the West."),
                        PrimaryQuestion("c2_ev_q5", "Which habit helps reduce plastic pollution?", listOf("Using cloth shopping bags", "Throwing bottles in rivers", "Burning plastic", "Leaving taps open"), 0, "Choose a reusable option!", "Carrying reusable cloth bags reduces single-use plastic.")
                    )
                )
            )
        )
    )

    val games: List<PrimaryGameSpec> = listOf(
        PrimaryGameSpec("c2_word_builder", "Word & Compound Builder", "English", "🔤", "Form 5–7 letter & compound words", 0xFF1E88E5),
        PrimaryGameSpec("c2_grammar_detective", "Grammar Detective", "English", "🕵️", "Spot nouns, pronouns, verbs & adverbs", 0xFF3949AB),
        PrimaryGameSpec("c2_comprehension", "Reading Quest", "English", "📖", "Read short passages & pick clues", 0xFF00897B),
        PrimaryGameSpec("c2_hi_shabd", "हिन्दी शब्द व व्याकरण", "Hindi & Marathi", "🪷", "संयुक्ताक्षर, लिंग, वचन व विलोम", 0xFFE65100),
        PrimaryGameSpec("c2_mr_shabd", "मराठी जोडाक्षरे व वचन", "Hindi & Marathi", "🚩", "जोडाक्षरे, समानार्थी व म्हणी", 0xFF00796B),
        PrimaryGameSpec("c2_mult_factory", "Multiplication Factory", "Math", "✖️", "Tables 2–12 & fast products", 0xFFE53935),
        PrimaryGameSpec("c2_fraction_pizza", "Fraction Pizza Chef", "Math", "🍕", "Slice halves, quarters & three-quarters", 0xFFF4511E),
        PrimaryGameSpec("c2_money_shop", "Money Shopping Sim", "Math", "🪙", "Pay bills & calculate exact ₹ change", 0xFF43A047),
        PrimaryGameSpec("c2_plant_doctor", "Plant & Habitat Explorer", "Science & EVS", "🌿", "Diagnose plant needs & habitats", 0xFF2E7D32),
        PrimaryGameSpec("c2_recycle_mission", "Recycling Mission (3Rs)", "Science & EVS", "♻️", "Sort waste cleanly & save Earth", 0xFF0288D1)
    )
}
