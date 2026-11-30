package com.example.littlelearners.data

import androidx.compose.ui.graphics.Color

data class GkQuestion(
    val question: String,
    val options: List<String>,
    val answer: String,
    val emoji: String
)

data class GkCategory(
    val name: String,
    val icon: String,
    val color: Color,
    val questions: List<GkQuestion>
)

data class StoryQuestion(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)

data class StoryItem(
    val id: Int,
    val title: String,
    val language: String, // "en", "hi", "mr"
    val level: String, // "Nursery", "Junior KG", "Senior KG", "Class 1", "Class 2", "Class 3"
    val category: String, // "Moral", "Animal", "Bedtime", "Panchatantra", "Folk"
    val content: String,
    val moral: String,
    val emoji: String,
    val accentColor: Color,
    val duration: String,
    val questions: List<StoryQuestion>,
    val isFavorite: Boolean = false
)

object GkAndStoriesData {
    val gkCategories = listOf(
        GkCategory(
            name = "Animals",
            icon = "🦁",
            color = Color(0xFFFF9F43),
            questions = listOf(
                GkQuestion("Which animal is called the 'King of the Jungle'?", listOf("Elephant", "Lion", "Giraffe"), "Lion", "🦁"),
                GkQuestion("Which animal gives us milk?", listOf("Dog", "Cat", "Cow"), "Cow", "🐄"),
                GkQuestion("Which bird can fly backwards?", listOf("Eagle", "Hummingbird", "Owl"), "Hummingbird", "🐦"),
                GkQuestion("What do you call a baby dog?", listOf("Cub", "Puppy", "Kitten"), "Puppy", "🐕"),
                GkQuestion("Which animal has a long trunk?", listOf("Giraffe", "Elephant", "Rhino"), "Elephant", "🐘"),
                GkQuestion("Which animal hops on two legs?", listOf("Kangaroo", "Bear", "Deer"), "Kangaroo", "🦘"),
                GkQuestion("Which animal is the tallest in the world?", listOf("Elephant", "Giraffe", "Polar Bear"), "Giraffe", "🦒"),
                GkQuestion("Which animal is known for its black and white stripes?", listOf("Tiger", "Zebra", "Cheetah"), "Zebra", "🦓"),
                GkQuestion("Which animal lives in the ocean and has eight arms?", listOf("Starfish", "Octopus", "Shark"), "Octopus", "🐙"),
                GkQuestion("Which animal is known as 'man's best friend'?", listOf("Cat", "Dog", "Parrot"), "Dog", "🐶")
            )
        ),
        GkCategory(
            name = "Fruits",
            icon = "🍎",
            color = Color(0xFFED5565),
            questions = listOf(
                GkQuestion("Which fruit is red and grows on trees?", listOf("Banana", "Apple", "Grapes"), "Apple", "🍎"),
                GkQuestion("Which fruit is yellow and monkeys love it?", listOf("Orange", "Banana", "Pear"), "Banana", "🍌"),
                GkQuestion("Which fruit is small, red, and has seeds on the outside?", listOf("Blueberry", "Strawberry", "Raspberry"), "Strawberry", "🍓"),
                GkQuestion("Which food is orange and good for your eyes?", listOf("Apple", "Carrot", "Orange"), "Carrot", "🥕"),
                GkQuestion("Which fruit is green on the outside and red on the inside?", listOf("Kiwi", "Watermelon", "Pear"), "Watermelon", "🍉"),
                GkQuestion("Which fruit is known as the 'king of fruits'?", listOf("Apple", "Mango", "Banana"), "Mango", "🥭"),
                GkQuestion("Which fruit is small, round, and comes in bunches?", listOf("Grapes", "Cherries", "Blueberries"), "Grapes", "🍇"),
                GkQuestion("Which fruit is sour and yellow?", listOf("Lemon", "Banana", "Peach"), "Lemon", "🍋"),
                GkQuestion("Which fruit is fuzzy and has a large pit inside?", listOf("Peach", "Pear", "Plum"), "Peach", "🍑"),
                GkQuestion("Which fruit is used to make raisins?", listOf("Apple", "Grape", "Orange"), "Grape", "🍇")
            )
        ),
        GkCategory(
            name = "Vehicles",
            icon = "🚗",
            color = Color(0xFF5D9CEC),
            questions = listOf(
                GkQuestion("What do we call a vehicle that flies in the sky?", listOf("Car", "Airplane", "Boat"), "Airplane", "✈️"),
                GkQuestion("Which vehicle has two wheels and pedals?", listOf("Car", "Bicycle", "Bus"), "Bicycle", "🚲"),
                GkQuestion("Which vehicle travels on tracks?", listOf("Train", "Car", "Truck"), "Train", "🚂"),
                GkQuestion("Which vehicle is used by firefighters?", listOf("Police Car", "Fire Truck", "Ambulance"), "Fire Truck", "🚒"),
                GkQuestion("Which vehicle floats on water?", listOf("Car", "Boat", "Airplane"), "Boat", "🚤"),
                GkQuestion("Which vehicle has flashing lights and takes sick people to hospital?", listOf("Police Car", "Ambulance", "Taxi"), "Ambulance", "🚑"),
                GkQuestion("Which vehicle is used to carry many passengers in cities?", listOf("Bus", "Car", "Bicycle"), "Bus", "🚌"),
                GkQuestion("Which vehicle is used to dig big holes?", listOf("Tractor", "Digger", "Crane"), "Digger", "🚜"),
                GkQuestion("Which vehicle has a siren and helps police officers?", listOf("Ambulance", "Police Car", "Fire Truck"), "Police Car", "🚓"),
                GkQuestion("Which vehicle carries astronauts to space?", listOf("Airplane", "Rocket", "Helicopter"), "Rocket", "🚀")
            )
        ),
        GkCategory(
            name = "Shapes",
            icon = "🟨",
            color = Color(0xFF7CB342),
            questions = listOf(
                GkQuestion("Which shape has 3 sides?", listOf("Circle", "Square", "Triangle"), "Triangle", "🔺"),
                GkQuestion("Which shape is round with no corners?", listOf("Square", "Circle", "Rectangle"), "Circle", "🔵"),
                GkQuestion("Which shape has 4 equal sides?", listOf("Rectangle", "Square", "Oval"), "Square", "🟥"),
                GkQuestion("Which shape looks like an egg?", listOf("Circle", "Oval", "Star"), "Oval", "🥚"),
                GkQuestion("Which shape has 5 sides?", listOf("Hexagon", "Pentagon", "Square"), "Pentagon", "⬟"),
                GkQuestion("Which shape has 6 sides?", listOf("Pentagon", "Hexagon", "Octagon"), "Hexagon", "⬢"),
                GkQuestion("Which shape is like a stretched circle?", listOf("Oval", "Square", "Triangle"), "Oval", "🏉"),
                GkQuestion("Which shape has 4 sides with two longer and two shorter sides?", listOf("Square", "Rectangle", "Diamond"), "Rectangle", "📏"),
                GkQuestion("Which shape has points like a star in the sky?", listOf("Circle", "Star", "Square"), "Star", "⭐"),
                GkQuestion("Which shape looks like a diamond?", listOf("Square", "Rhombus", "Triangle"), "Rhombus", "💠")
            )
        )
    )

    val stories = listOf(
        // --- English Stories ---
        StoryItem(
            id = 1,
            title = "The Clever Rabbit",
            language = "en",
            level = "Junior KG",
            category = "Panchatantra",
            content = "Once upon a time in a dense green forest, a roaring lion demanded one animal every day for his meal. When it was the clever rabbit's turn, he walked very slowly. He told the lion that another fierce lion lived in a deep well and claimed to be the real King of the Jungle. Furious, the lion rushed to the well, looked inside, saw his own reflection, roared, and jumped in! The clever rabbit saved all the forest animals with his wisdom.",
            moral = "Intelligence and wisdom can overcome raw strength.",
            emoji = "🐰🦁",
            accentColor = Color(0xFFFFB300),
            duration = "4 min",
            questions = listOf(
                StoryQuestion("Who was threatening the forest animals?", listOf("A fierce lion", "A big bear", "A wolf"), 0),
                StoryQuestion("How did the rabbit defeat the lion?", listOf("By tricking him with his reflection in a well", "By running faster", "By calling a hunter"), 0),
                StoryQuestion("What is the moral of the story?", listOf("Wisdom overcomes strength", "Always run fast", "Lions love water"), 0)
            )
        ),
        StoryItem(
            id = 2,
            title = "The Thirsty Crow",
            language = "en",
            level = "Nursery",
            category = "Moral",
            content = "On a hot summer afternoon, a thirsty crow flew all over the fields looking for water. At last, he saw a pitcher with a little water at the very bottom. His beak could not reach it! Instead of giving up, he noticed small pebbles on the ground. One by one, he dropped pebbles into the pitcher. Slowly, the water level rose to the top. The crow drank his fill and flew away happily.",
            moral = "Where there is a will, there is a way.",
            emoji = "🐦🏺",
            accentColor = Color(0xFF0288D1),
            duration = "3 min",
            questions = listOf(
                StoryQuestion("What was the crow looking for?", listOf("Water", "Grains", "A nest"), 0),
                StoryQuestion("How did the crow raise the water level?", listOf("By dropping pebbles into the pitcher", "By drinking fast", "By blowing wind"), 0)
            )
        ),
        StoryItem(
            id = 3,
            title = "The Lion and the Mouse",
            language = "en",
            level = "Senior KG",
            category = "Animal",
            content = "A little mouse accidentally woke up a sleeping lion. The lion caught the mouse and was about to eat him. 'Please spare me, King Lion! One day I might help you too,' begged the mouse. The lion laughed and let him go. Days later, hunters trapped the lion in a strong rope net. Hearing his roars, the tiny mouse ran over and gnawed the ropes with his sharp teeth, setting the giant lion free!",
            moral = "Even the smallest friend can be of great help.",
            emoji = "🦁🐭",
            accentColor = Color(0xFF8E24AA),
            duration = "5 min",
            questions = listOf(
                StoryQuestion("Why did the lion spare the mouse?", listOf("The mouse promised to help him one day", "The mouse ran away", "The lion wasn't hungry"), 0),
                StoryQuestion("How did the mouse free the lion?", listOf("By gnawing the hunter's net ropes", "By calling an elephant", "By lifting the cage"), 0)
            )
        ),
        StoryItem(
            id = 4,
            title = "The Honest Woodcutter",
            language = "en",
            level = "Class 1",
            category = "Moral",
            content = "An honest woodcutter was chopping wood near a river when his iron axe slipped into the deep water. He wept by the riverbank. Suddenly, the River Goddess appeared and brought out a shining Golden Axe. 'Is this yours?' she asked. 'No,' said the honest woodcutter. She brought out a Silver Axe, but he refused it too. Finally, she showed his old Iron Axe. He smiled with joy! Touched by his absolute honesty, the Goddess gifted him all three axes.",
            moral = "Honesty is the best policy.",
            emoji = "🪓🌊",
            accentColor = Color(0xFF4CAF50),
            duration = "6 min",
            questions = listOf(
                StoryQuestion("Which axe fell into the river?", listOf("Iron axe", "Gold axe", "Silver axe"), 0),
                StoryQuestion("Why did the River Goddess gift him all three axes?", listOf("Because he was completely honest", "Because he cried loudly", "Because he knew magic"), 0)
            )
        ),
        StoryItem(
            id = 5,
            title = "The Tortoise and the Hare",
            language = "en",
            level = "Junior KG",
            category = "Folk",
            content = "A boastful hare made fun of a slow tortoise and challenged him to a race. As soon as the race started, the hare zoomed ahead. Confident of winning easily, the hare stopped under a shady tree and fell fast asleep. Meanwhile, the steady tortoise kept walking step by step without stopping. When the hare woke up, he saw the tortoise crossing the finish line!",
            moral = "Slow and steady wins the race.",
            emoji = "🐢🐇",
            accentColor = Color(0xFFFF7043),
            duration = "4 min",
            questions = listOf(
                StoryQuestion("Why did the hare stop during the race?", listOf("He felt overconfident and slept", "He hurt his leg", "He ate carrots"), 0),
                StoryQuestion("Who won the race?", listOf("The steady tortoise", "The fast hare", "The owl referee"), 0)
            )
        ),
        StoryItem(
            id = 6,
            title = "The Golden Egg",
            language = "en",
            level = "Class 2",
            category = "Moral",
            content = "A farmer owned a magical goose that laid one pure golden egg every single morning. The farmer sold the golden eggs and became rich. But driven by greed, he wanted all the golden eggs at once! He foolishly decided to cut open the goose. Alas, he found no eggs inside and lost his precious golden goose forever.",
            moral = "Greed destroys prosperity.",
            emoji = "🪿🥚",
            accentColor = Color(0xFFFFD54F),
            duration = "5 min",
            questions = listOf(
                StoryQuestion("What made the farmer rich?", listOf("A goose that laid golden eggs", "A pot of gold", "Selling wheat"), 0),
                StoryQuestion("What happened when he let greed take over?", listOf("He lost his goose and got no extra eggs", "He got 100 eggs", "He bought another goose"), 0)
            )
        ),
        StoryItem(
            id = 7,
            title = "The Greedy Dog",
            language = "en",
            level = "Nursery",
            category = "Moral",
            content = "A dog found a juicy bone and carried it in his mouth across a wooden bridge. Looking down into the clear water, he saw his own reflection and thought it was another dog with a bigger bone. Greedily, he barked 'Woof!' to grab it. The bone fell from his open mouth into the river and sank to the bottom.",
            moral = "Be content with what you have.",
            emoji = "🐶🦴",
            accentColor = Color(0xFF795548),
            duration = "3 min",
            questions = listOf(
                StoryQuestion("What was the dog carrying?", listOf("A bone", "A ball", "A stick"), 0),
                StoryQuestion("What did he see in the water?", listOf("His own reflection", "A fish", "Another real dog"), 0)
            )
        ),
        StoryItem(
            id = 8,
            title = "The Helpful Friends",
            language = "en",
            level = "Senior KG",
            category = "Bedtime",
            content = "In a peaceful meadow, Benny Bunny, Pip Deer, and Oliver Owl always shared their berries and helped build warm nests before winter arrived. When Pip hurt his hoof, Benny brought sweet apples and Oliver watched over him at night. Working together warmly, the three friends stayed safe and cozy all winter long.",
            moral = "True friends care for and support each other.",
            emoji = "🐰🦌🦉",
            accentColor = Color(0xFF009688),
            duration = "5 min",
            questions = listOf(
                StoryQuestion("How did the friends help Pip Deer?", listOf("By bringing food and watching over him", "By leaving him alone", "By playing games"), 0)
            )
        ),
        StoryItem(
            id = 9,
            title = "The Magic Garden",
            language = "en",
            level = "Class 1",
            category = "Bedtime",
            content = "Lily planted a little flower seed in her garden. She watered it every morning with sunlight and kindness. Soon, a glowing golden flower bloomed, attracting fluttering butterflies and singing bluebirds. The garden filled the whole neighborhood with sweet scents, sparkling colors, and pure happiness.",
            moral = "Love and care nurture beautiful creations.",
            emoji = "🌺✨",
            accentColor = Color(0xFFE91E63),
            duration = "4 min",
            questions = listOf(
                StoryQuestion("How did Lily care for her seed?", listOf("With water, sunlight, and kindness", "She forgot about it", "She covered it in rocks"), 0)
            )
        ),
        StoryItem(
            id = 10,
            title = "The Little Star",
            language = "en",
            level = "Nursery",
            category = "Bedtime",
            content = "High up in the night sky, a small star named Twinkle worried that her light was too tiny compared to the big round moon. But when dark clouds covered the moon, Twinkle shone her brightest light to guide a lost little sailor boat safely back to the shore. She realized every little light matters!",
            moral = "Every person, no matter how small, has a unique purpose.",
            emoji = "🌟⛵",
            accentColor = Color(0xFF3F51B5),
            duration = "4 min",
            questions = listOf(
                StoryQuestion("How did Twinkle help the boat?", listOf("By shining her brightest light through dark clouds", "By making a loud sound", "By blowing wind"), 0)
            )
        ),

        // --- Hindi Stories (हिंदी कहानियाँ) ---
        StoryItem(
            id = 11,
            title = "चालाक खरगोश",
            language = "hi",
            level = "Junior KG",
            category = "Panchatantra",
            content = "एक विशाल जंगल में एक घमंडी शेर रहता था जो रोज़ कई जानवरों का शिकार करता था। जब खरगोश की बारी आई, तो उसने एक तरकीब सोची। उसने शेर से कहा कि रास्ते में उसे एक दूसरा शेर मिला जो खुद को जंगल का राजा बता रहा था। क्रोधित होकर शेर कुएँ के पास पहुँचा और पानी में अपनी परछाई देखकर उस पर छलांग लगा दी! चालाक खरगोश ने अपनी बुद्धिमानी से सभी जानवरों की जान बचाई।",
            moral = "बल से बुद्धि श्रेष्ठ होती है।",
            emoji = "🐰🦁",
            accentColor = Color(0xFFFF8F00),
            duration = "4 मिनट",
            questions = listOf(
                StoryQuestion("खरगोश ने शेर को कहाँ ले जाकर बेवकूफ बनाया?", listOf("एक गहरे कुएँ के पास", "एक गुफा में", "पेड़ के नीचे"), 0),
                StoryQuestion("इस कहानी से हमें क्या सीख मिलती है?", listOf("बुद्धि बल से बड़ी होती है", "हमेशा तेजी से भागना चाहिए", "शेर पानी में तैरते हैं"), 0)
            )
        ),
        StoryItem(
            id = 12,
            title = "प्यासा कौआ",
            language = "hi",
            level = "Nursery",
            category = "Moral",
            content = "गर्मी के दिन में एक प्यासे कौए को बहुत ढूँढने के बाद एक घड़ा मिला। घड़े में पानी बहुत कम था और उसकी चोंच नीचे तक नहीं पहुँच पा रही थी। कौए ने हार नहीं मानी! उसने आस-पास पड़े छोटे-छोटे कंकर उठाकर एक-एक करके घड़े में डाले। धीरे-धीरे पानी ऊपर आ गया। कौए ने जी भरकर पानी पिया और खुशी से उड़ गया।",
            moral = "जहाँ चाह, वहाँ राह।",
            emoji = "🐦🏺",
            accentColor = Color(0xFF0288D1),
            duration = "3 मिनट",
            questions = listOf(
                StoryQuestion("कौए ने पानी का स्तर ऊपर उठाने के लिए क्या किया?", listOf("घड़े में कंकर डाले", "घड़ा तोड़ दिया", "दूसरा पंछी बुलाया"), 0)
            )
        ),
        StoryItem(
            id = 13,
            title = "शेर और चूहा",
            language = "hi",
            level = "Senior KG",
            category = "Animal",
            content = "एक छोटे चूहे से सोते हुए शेर की नींद खुल गई। शेर ने उसे पंजे में पकड़ लिया। चूहे ने प्रार्थना की, 'महाराज! मुझे छोड़ दीजिए, कभी मैं भी आपके काम आऊँगा।' शेर हँस पड़ा और उसे छोड़ दिया। कुछ दिनों बाद शिकारी के जाल में शेर फँस गया। चूहे ने अपने नुकीले दाँतों से जाल की रस्सियाँ काट दीं और शेर को आज़ाद करा दिया!",
            moral = "कोई भी मित्र छोटा नहीं होता, सबका अपना महत्व है।",
            emoji = "🦁🐭",
            accentColor = Color(0xFF6A1B9A),
            duration = "5 मिनट",
            questions = listOf(
                StoryQuestion("चूहे ने शेर की मदद कैसे की?", listOf("जाल की रस्सियाँ काटकर", "शिकारी को डराकर", "कुएँ में कूदकर"), 0)
            )
        ),
        StoryItem(
            id = 14,
            title = "ईमानदार लकड़हारा",
            language = "hi",
            level = "Class 1",
            category = "Moral",
            content = "एक गरीब लकड़हारे की लोहे की कुल्हाड़ी नदी में गिर गई। वह नदी किनारे बैठकर रोने लगा। तभी जलपरी प्रकट हुईं और सोने की कुल्हाड़ी निकाली। लकड़हारे ने कहा, 'यह मेरी नहीं है।' फिर जलपरी ने चाँदी की कुल्हाड़ी दिखाई, लकड़हारे ने उसे भी लेने से मना कर दिया। अंत में जब लोहे की कुल्हाड़ी निकाली, तो वह खुशी से उछल पड़ा! उसकी सच्चाई से प्रसन्न होकर जलपरी ने तीनों कुल्हाड़ियाँ उसे उपहार में दे दीं।",
            moral = "ईमानदारी सबसे बड़ा गुण है।",
            emoji = "🪓🌊",
            accentColor = Color(0xFF2E7D32),
            duration = "5 मिनट",
            questions = listOf(
                StoryQuestion("जलपरी ने लकड़हारे को तीनों कुल्हाड़ियाँ क्यों दीं?", listOf("उसकी ईमानदारी से खुश होकर", "उसकी रोने की आवाज सुनकर", "वह डर गई थी"), 0)
            )
        ),
        StoryItem(
            id = 15,
            title = "लालची कुत्ता",
            language = "hi",
            level = "Nursery",
            category = "Moral",
            content = "एक कुत्ते को रोटी का टुकड़ा मिला। वह उसे मुँह में दबाकर पुल पार कर रहा था। पानी में उसने अपनी परछाई देखी और समझा कि दूसरा कुत्ता भी रोटी लिए खड़ा है। लालच में आकर उसने जैसे ही भौंकने के लिए मुँह खोला, उसकी अपनी रोटी भी नदी में गिर गई!",
            moral = "लालच का फल हमेशा बुरा होता है।",
            emoji = "🐶🦴",
            accentColor = Color(0xFFD84315),
            duration = "3 मिनट",
            questions = listOf(
                StoryQuestion("कुत्ते की रोटी पानी में क्यों गिर गई?", listOf("लालच में भौंकने के कारण", "पुल टूट गया", "हवा चल रही थी"), 0)
            )
        ),
        StoryItem(
            id = 16,
            title = "अकबर और बीरबल — सबसे बड़ा हथियार",
            language = "hi",
            level = "Class 2",
            category = "Folk",
            content = "बादशाह अकबर ने बीरबल से पूछा, 'बीरबल! दुनिया में सबसे बड़ा हथियार क्या है?' बीरबल ने उत्तर दिया, 'जहाँपनाह! आत्मविश्वास और आत्मबल ही सबसे बड़ा हथियार है।' अपनी बात साबित करने के लिए बीरबल ने एक पागल हाथी के सामने एक व्यक्ति को अपने आत्मविश्वास से सूँड पकड़कर डराते हुए दिखाया। अकबर बीरबल की चतुरता से बेहद प्रभावित हुए।",
            moral = "आत्मविश्वास से हर मुश्किल हल हो सकती है।",
            emoji = "👑🐘",
            accentColor = Color(0xFFC2185B),
            duration = "6 मिनट",
            questions = listOf(
                StoryQuestion("बीरबल के अनुसार दुनिया का सबसे बड़ा हथियार क्या है?", listOf("आत्मविश्वास और आत्मबल", "तलवार", "तीर-कमान"), 0)
            )
        ),
        StoryItem(
            id = 17,
            title = "पंचतंत्र की कहानी — बगुला और केकड़ा",
            language = "hi",
            level = "Class 3",
            category = "Panchatantra",
            content = "एक बूढ़ा बगुला तालाब की मछलियों को धोखे से खाने के लिए पहाड़ी पर ले जाता था। जब उसने केकड़े को भी ले जाने की बात कही, तो रास्ते में केकड़े ने मछलियों के काँटे देखे और बगुले की चालाकी समझ ली। केकड़े ने तुरंत अपने नुकीले पंजों से बगुले की गर्दन पकड़ ली और तालाब के सभी जीवों को बचा लिया।",
            moral = "धोखेबाज का अंत हमेशा बुरा होता है।",
            emoji = "🦩🦀",
            accentColor = Color(0xFF00838F),
            duration = "6 मिनट",
            questions = listOf(
                StoryQuestion("केकड़े ने बगुले की चालाकी कैसे समझी?", listOf("रास्ते में मछलियों के काँटे देखकर", "बगुले ने खुद बताया", "मछली ने चिल्लाया"), 0)
            )
        ),
        StoryItem(
            id = 18,
            title = "मेहनती चींटी",
            language = "hi",
            level = "Junior KG",
            category = "Moral",
            content = "गर्मी के मौसम में चींटी दिन-रात भोजन इकट्ठा करने में जुटी रहती थी, जबकि टिड्डा दिनभर गाता और सोता रहता था। जब कड़ाके की ठंड आई, तो चींटी के पास भरपूर अनाज था, जबकि टिड्डा भूखा तड़पने लगा। चींटी ने उसे सीख दी कि समय रहते मेहनत करना कितना जरूरी है।",
            moral = "मेहनत का फल हमेशा मीठा होता है।",
            emoji = "🐜🌾",
            accentColor = Color(0xFF1565C0),
            duration = "4 मिनट",
            questions = listOf(
                StoryQuestion("चींटी गर्मी के दिनों में क्या कर रही थी?", listOf("अनाज इकट्ठा कर रही थी", "सो रही थी", "नाच रही थी"), 0)
            )
        ),
        StoryItem(
            id = 19,
            title = "जादुई पेड़",
            language = "hi",
            level = "Senior KG",
            category = "Bedtime",
            content = "जंगल में एक सुंदर जादुई पेड़ था जिसके पत्तों पर रंग-बिरंगे फल उगते थे। पेड़ केवल उन्हीं बच्चों को फल देता था जो 'कृपया' और 'धन्यवाद' जैसे मीठे शब्दों का प्रयोग करते थे। रोहन नाम के छोटे बच्चे ने नम्रता से प्रार्थना की और उसे ढेर सारे मीठे रसीले फल और खिलौने मिले।",
            moral = "मीठी बोली और नम्रता से हर दरवाजा खुलता है।",
            emoji = "🌳✨",
            accentColor = Color(0xFF2E7D32),
            duration = "5 मिनट",
            questions = listOf(
                StoryQuestion("जादुई पेड़ किन बच्चों को फल देता था?", listOf("नम्रता और मीठे शब्द बोलने वालों को", "रोने वालों को", "दौड़ने वालों को"), 0)
            )
        ),
        StoryItem(
            id = 20,
            title = "सच्चे मित्र",
            language = "hi",
            level = "Class 1",
            category = "Moral",
            content = "जंगल में हिरण, कछुआ, कौआ और चूहा चार पक्के मित्र रहते थे। जब शिकारी ने हिरण को जाल में फँसा लिया, तो कौए ने ऊपर से दिशा दिखाई, चूहे ने जाल काटा और कछुए ने ध्यान भटकाया। चारों मित्रों की एकता ने शिकारी को हरा दिया और अपने मित्र की जान बचा ली।",
            moral = "सच्ची मित्रता में अटूट शक्ति होती है।",
            emoji = "🦌🐢🐦🐭",
            accentColor = Color(0xFF4527A0),
            duration = "6 मिनट",
            questions = listOf(
                StoryQuestion("चारों मित्रों ने किसकी जान बचाई?", listOf("हिरण की", "शेर की", "भालू की"), 0)
            )
        ),

        // --- Marathi Stories (मराठी गोष्टी) ---
        StoryItem(
            id = 21,
            title = "हुशार ससा",
            language = "mr",
            level = "Junior KG",
            category = "Panchatantra",
            content = "एका दाट जंगलात एक क्रूर सिंह रोज प्राण्यांची शिकार करत असे. जेव्हा हुशार सशाची वेळ आली, तेव्हा त्याने एका विहिरीपाशी जाऊन सिंहाला सांगितले की, 'विहिरीत दुसरा राजा सिंह राहतो!' सिंहाने विहिरीच्या पाण्यात स्वतःची सावली पाहिली, गर्जना केली आणि पाण्यात उडी मारली! हुशार सशाने युक्तीने संपूर्ण जंगलातील प्राण्यांचे प्राण वाचवले.",
            moral = "शक्तीपेक्षा बुद्धी श्रेष्ठ असते.",
            emoji = "🐰🦁",
            accentColor = Color(0xFFFF8F00),
            duration = "4 मिनिटे",
            questions = listOf(
                StoryQuestion("हुशार सशाने सिंहाला कोठे नेऊन फसवले?", listOf("विहिरीपाशी", "गुहेत", "झाडावर"), 0),
                StoryQuestion("या गोष्टीवरून कोणती शिकवण मिळते?", listOf("शक्तीपेक्षा बुद्धी श्रेष्ठ असते", "धावणे चांगले", "सिंह पाण्यात पोहतो"), 0)
            )
        ),
        StoryItem(
            id = 22,
            title = "तहानलेला कावळा",
            language = "mr",
            level = "Nursery",
            category = "Moral",
            content = "उन्हाळ्याच्या दिवसात एका तहानलेल्या कावळ्याला खूप शोध घेतल्यानंतर एक पाण्याचा माठ दिसला. माठात तळाशी थोडेच पाणी होते. कावळ्याने जिद्द न सोडता आजूबाजूचे लहान दगड एकापाठोपाठ माठात टाकले. पाणी हळूहळू वर आले. कावळ्याने पोटभर पाणी प्राशन केले आणि आनंदाने उडून गेला.",
            moral = "प्रयत्नांती परमेश्वर (इच्छा तिथे मार्ग).",
            emoji = "🐦🏺",
            accentColor = Color(0xFF0288D1),
            duration = "3 मिनिटे",
            questions = listOf(
                StoryQuestion("कावळ्याने पाण्याचा स्तर वर आणण्यासाठी काय केले?", listOf("माठात दगड टाकले", "माठ फोडला", "झाडावर बसला"), 0)
            )
        ),
        StoryItem(
            id = 23,
            title = "सिंह आणि उंदीर",
            language = "mr",
            level = "Senior KG",
            category = "Animal",
            content = "झोपलेल्या सिंहावर खेळताना लहान उंदरामुळे सिंहाला जाग आली. सिंहाने त्याला पंजात पकडले. उंदराने विनंती केली, 'महाराज! मला सोडा, कधीतरी मीही तुमच्या कामी येईन.' सिंह हसला आणि त्याला सोडले. काही दिवसांनी शिकारीच्या जाळ्यात सिंह अडकला. उंदराने आपल्या तीक्ष्ण दातांनी जाळ्याचे दोर कुरतडले आणि सिंहाला मुक्त केले!",
            moral = "लहान-मोठा असा भेद नसतो, प्रत्येकाची मदत मोलाची असते.",
            emoji = "🦁🐭",
            accentColor = Color(0xFF6A1B9A),
            duration = "5 मिनिटे",
            questions = listOf(
                StoryQuestion("उंदराने सिंहाला जाळ्यातून कसे सोडवले?", listOf("जाळ्याचे दोर कुरतडून", "शिकार्‍याला मारून", "हत्तीला बोलावून"), 0)
            )
        ),
        StoryItem(
            id = 24,
            title = "प्रामाणिक लाकूडतोड्या",
            language = "mr",
            level = "Class 1",
            category = "Moral",
            content = "एका प्रामाणिक लाकूडतोड्याची लोखंडी कुऱ्हाड नदीत पडली. तो दुःखी होऊन रडू लागला. जलदेवतेने प्रकट होऊन आधी सोन्याची व नंतर चांदीची कुऱ्हाड दाखवली. पण प्रामाणिक लाकूडतोड्याने स्वतःचीच लोखंडी कुऱ्हाड ओळखली. त्याच्या या प्रामाणिकपणावर खूश होऊन जलदेवतेने त्याला तिन्ही कुऱ्हाडी बक्षीस म्हणून दिल्या.",
            moral = "प्रामाणिकपणा हाच खरा गुण आहे.",
            emoji = "🪓🌊",
            accentColor = Color(0xFF2E7D32),
            duration = "5 मिनिटे",
            questions = listOf(
                StoryQuestion("जलदेवतेने लाकूडतोड्याला तिन्ही कुऱ्हाडी का दिल्या?", listOf("त्याच्या प्रामाणिकपणावर खूश होऊन", "तो रडत होता म्हणून", "तिला गरज नव्हती"), 0)
            )
        ),
        StoryItem(
            id = 25,
            title = "लोभी कुत्रा",
            language = "mr",
            level = "Nursery",
            category = "Moral",
            content = "एका कुत्र्याला भाकरीचा तुकडा सापडला. तो पुलावरून जाताना खाली पाण्यात स्वतःची सावली पाहिली. पाण्यात दुसरा कुत्रा भाकरी घेऊन उभा आहे असे समजून तो भुंकण्यासाठी ओरडला. तोंड उघडताच त्याची स्वतःची भाकरी पाण्यात पडली व वाहून गेली!",
            moral = "अति लोभ हा नेहमी विनाशास कारणीभूत ठरतो.",
            emoji = "🐶🦴",
            accentColor = Color(0xFFD84315),
            duration = "3 मिनिटे",
            questions = listOf(
                StoryQuestion("कुत्र्याची भाकरी पाण्यात का पडली?", listOf("लोभापोटी तोंड उघडल्यामुळे", "पुलावरून घसरून", "वार्याने"), 0)
            )
        ),
        StoryItem(
            id = 26,
            title = "चतुर कोल्हा",
            language = "mr",
            level = "Class 2",
            category = "Folk",
            content = "एका चतुर कोल्ह्याला द्राक्षांचा घोस उंचावर दिसला. त्याने अनेकदा उड्या मारल्या पण द्राक्षे मिळाली नाहीत. शेवटी तो म्हणाला, 'द्राक्षे आंबट आहेत!' पण जेव्हा त्याला गोड सफरचंद मिळाले, तेव्हा त्याने संयमाने ते मिळवले. संयम आणि चतुराईने कार्य सिद्धीस जाते.",
            moral = "संयम ठेवून योग्य प्रयत्न केल्यास यश मिळते.",
            emoji = "🦊🍇",
            accentColor = Color(0xFFD81B60),
            duration = "5 मिनिटे",
            questions = listOf(
                StoryQuestion("कोल्ह्याला काय मिळाले नाही?", listOf("द्राक्षे", "सफरचंद", "पाणी"), 0)
            )
        ),
        StoryItem(
            id = 27,
            title = "पंचतंत्रातील गोष्ट — कासव आणि हंस",
            language = "mr",
            level = "Class 3",
            category = "Panchatantra",
            content = "तलाव सुकल्यामुळे दोन हंस मित्र कासवाला काठीच्या साहाय्याने दुसऱ्या तलावावर घेऊन चालले होते. कासवाला काठी तोंडाने घट्ट पकडण्यास व वाटेत न बोलण्याची अट घातली होती. पण वाटेत लोकांनी आश्चर्य व्यक्त करताच कासव बोलण्यासाठी तोंड उघडले आणि खाली पडले! संयम न पाळल्याचा फटका बसला.",
            moral = "योग्य वेळी मौन बाळगणे अत्यंत गरजेचे असते.",
            emoji = "🐢🦢",
            accentColor = Color(0xFF00838F),
            duration = "6 मिनिटे",
            questions = listOf(
                StoryQuestion("कासव का पडले?", listOf("अट मोडून बोलण्यासाठी तोंड उघडल्यामुळे", "काठी तुटल्यामुळे", "वारा सुटल्यामुळे"), 0)
            )
        ),
        StoryItem(
            id = 28,
            title = "मैत्रीचे महत्त्व",
            language = "mr",
            level = "Junior KG",
            category = "Moral",
            content = "रानात ससा, हरण आणि मोर एकत्र खेळत असत. जेव्हा हरणाचा पाय काट्यात अडकला, तेव्हा सशाने हळुवार काटा काढला व मोराने त्याला सावली धरली. संकटाच्या वेळी परस्परांना मदत केल्यामुळे त्यांची मैत्री अधिक दृढ झाली.",
            moral = "संकटात मदत करतो तोच खरा मित्र.",
            emoji = "🐰🦌🦚",
            accentColor = Color(0xFF5E35B1),
            duration = "4 मिनिटे",
            questions = listOf(
                StoryQuestion("हरणाला कोणी मदत केली?", listOf("ससा आणि मोराने", "सिंहाने", "शिकार्‍याने"), 0)
            )
        ),
        StoryItem(
            id = 29,
            title = "जादुई झाड",
            language = "mr",
            level = "Senior KG",
            category = "Bedtime",
            content = "एका सुंदर बागेत जादुई झाड होते. जे मूल 'कृपया' आणि 'धन्यवाद' असे नम्र शब्द बोलेल, त्याला ते झाड रसाळ फळे व खेळणी देत असे. रोहन या लहान मुलाने नेहमी नम्रतेने संवाद साधला व बागेत आनंद पसरवला.",
            moral = "नम्रता आणि गोड शब्द मनात घर करतात.",
            emoji = "🌳✨",
            accentColor = Color(0xFF2E7D32),
            duration = "5 मिनिटे",
            questions = listOf(
                StoryQuestion("जादुई झाड कोणत्या शब्दांनी खूश होत असे?", listOf("कृपया आणि धन्यवाद", "मोठ्याने ओरडण्याने", "रडण्याने"), 0)
            )
        ),
        StoryItem(
            id = 30,
            title = "मेहनती मुंगी",
            language = "mr",
            level = "Class 1",
            category = "Moral",
            content = "उन्हाळ्यात लहान मुंगी धान्य साठवण्यासाठी मेहनत करत होती, तर टोळ गाणी गात उड्या मारत होता. हिवाळा आल्यावर मुंगीकडे भरपूर अन्न होते, पण टोळाला अन्नासाठी भटकावे लागले. मुंगीने वेळेचे महत्त्व व परिश्रमाची शिकवण दिली.",
            moral = "वेळेवर केलेले परिश्रम भविष्यात सुख देतात.",
            emoji = "🐜🌾",
            accentColor = Color(0xFF1565C0),
            duration = "4 मिनिटे",
            questions = listOf(
                StoryQuestion("हिवाळ्यात कोणाकडे अन्न होते?", listOf("मेहनती मुंगीकडे", "टोळाकडे", "कावळ्याकडे"), 0)
            )
        )
    )
}
