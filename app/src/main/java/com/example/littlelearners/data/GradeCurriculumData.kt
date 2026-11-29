package com.example.littlelearners.data

import androidx.compose.ui.graphics.Color

data class LessonItem(
    val type: String,
    val content: String
)

data class GradeTopic(
    val title: String,
    val content: String,
    val lessons: List<LessonItem>
)

data class GradeSubject(
    val id: String,
    val title: String,
    val description: String,
    val icon: String,
    val color: Color,
    val topics: List<GradeTopic>
)

data class GradeQuizQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswer: Int
)

data class AchievementBadge(
    val id: Int,
    val name: String,
    val icon: String,
    val description: String,
    val subjectHint: String = ""
)

object GradeCurriculumData {
    val firstStdSubjects = listOf(
        GradeSubject(
            id = "english",
            title = "English",
            description = "Learn basic English vocabulary, reading, and writing",
            icon = "📚",
            color = Color(0xFF4CAF50),
            topics = listOf(
                GradeTopic(
                    title = "Alphabet",
                    content = "Learn all 26 letters of the alphabet with fun examples!",
                    lessons = listOf(
                        LessonItem("text", "A is for Apple 🍎"),
                        LessonItem("text", "B is for Ball ⚽"),
                        LessonItem("text", "C is for Cat 🐱")
                    )
                ),
                GradeTopic(
                    title = "Simple Words",
                    content = "Start reading simple three-letter words.",
                    lessons = listOf(
                        LessonItem("text", "CAT • DOG • SUN"),
                        LessonItem("audio", "CAT, DOG, SUN — tap Hear to practice reading aloud!")
                    )
                ),
                GradeTopic(
                    title = "Basic Sentences",
                    content = "Form simple sentences with the words you know.",
                    lessons = listOf(
                        LessonItem("text", "I see a cat."),
                        LessonItem("text", "The sun is hot."),
                        LessonItem("text", "My dog runs fast.")
                    )
                ),
                GradeTopic(
                    title = "Phonics",
                    content = "Learn the sounds that letters make.",
                    lessons = listOf(
                        LessonItem("text", "The letter \"A\" says /a/ as in apple."),
                        LessonItem("text", "The letter \"B\" says /b/ as in ball."),
                        LessonItem("text", "The letter \"C\" says /c/ as in cat.")
                    )
                )
            )
        ),
        GradeSubject(
            id = "math",
            title = "Mathematics",
            description = "Introduction to numbers and basic operations",
            icon = "➕",
            color = Color(0xFF2196F3),
            topics = listOf(
                GradeTopic(
                    title = "Numbers 1-100",
                    content = "Count from 1 to 100 with fun activities!",
                    lessons = listOf(
                        LessonItem("text", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10..."),
                        LessonItem("text", "Counting objects around us"),
                        LessonItem("game", "Count the apples: 🍎🍎🍎 (3 apples)")
                    )
                ),
                GradeTopic(
                    title = "Addition",
                    content = "Learn to add numbers together.",
                    lessons = listOf(
                        LessonItem("text", "2 + 3 = 5"),
                        LessonItem("text", "Using objects to add: 🍎 + 🍎🍎 = 🍎🍎🍎")
                    )
                ),
                GradeTopic(
                    title = "Subtraction",
                    content = "Learn to take away numbers.",
                    lessons = listOf(
                        LessonItem("text", "5 - 2 = 3"),
                        LessonItem("text", "Using objects: 🍎🍎🍎🍎🍎 - 🍎🍎 = 🍎🍎🍎")
                    )
                ),
                GradeTopic(
                    title = "Shapes",
                    content = "Identify different shapes in your environment.",
                    lessons = listOf(
                        LessonItem("text", "Circle ⭕, Square ◼️, Triangle 🔺"),
                        LessonItem("activity", "Look around your room and name 3 shapes you see!")
                    )
                )
            )
        ),
        GradeSubject(
            id = "evs",
            title = "Environmental Science",
            description = "Learn about the world around us",
            icon = "🌳",
            color = Color(0xFFFF9800),
            topics = listOf(
                GradeTopic(
                    title = "My Family",
                    content = "Learn about different family members and relationships.",
                    lessons = listOf(
                        LessonItem("text", "Mother, Father, Brother, Sister"),
                        LessonItem("text", "How families care for and help each other")
                    )
                ),
                GradeTopic(
                    title = "Plants",
                    content = "Discover how plants grow and why they are important.",
                    lessons = listOf(
                        LessonItem("text", "Parts of a plant: roots, stem, leaves, flowers"),
                        LessonItem("activity", "Water a bean seed and watch it sprout!")
                    )
                ),
                GradeTopic(
                    title = "Animals",
                    content = "Learn about different animals and their habitats.",
                    lessons = listOf(
                        LessonItem("text", "Farm animals: cow 🐄, pig 🐷, chicken 🐔"),
                        LessonItem("text", "Wild animals: lion 🦁, elephant 🐘, monkey 🐒")
                    )
                ),
                GradeTopic(
                    title = "Seasons",
                    content = "Understand the four seasons and their characteristics.",
                    lessons = listOf(
                        LessonItem("text", "Spring 🌸, Summer ☀️, Autumn 🍂, Winter ⛄")
                    )
                )
            )
        )
    )

    val firstStdQuizzes = mapOf(
        "english" to listOf(
            GradeQuizQuestion("Which letter does 'Apple' start with?", listOf("A", "B", "C", "D"), 0),
            GradeQuizQuestion("What is this word: C-A-T?", listOf("Dog", "Cat", "Rat", "Bat"), 1),
            GradeQuizQuestion("Complete the sentence: The ___ is shining.", listOf("moon", "sun", "star", "cloud"), 1)
        ),
        "math" to listOf(
            GradeQuizQuestion("What is 2 + 3?", listOf("4", "5", "6", "7"), 1),
            GradeQuizQuestion("How many sides does a triangle have?", listOf("2", "3", "4", "5"), 1),
            GradeQuizQuestion("What is 5 - 2?", listOf("2", "3", "4", "5"), 1)
        ),
        "evs" to listOf(
            GradeQuizQuestion("Which animal gives us milk?", listOf("Lion", "Cow", "Tiger", "Elephant"), 1),
            GradeQuizQuestion("Which season comes after winter?", listOf("Spring", "Summer", "Autumn", "Monsoon"), 0),
            GradeQuizQuestion("Which part of a plant is under the ground?", listOf("Stem", "Leaf", "Flower", "Root"), 3)
        )
    )

    val secondStdSubjects = listOf(
        GradeSubject(
            id = "english",
            title = "English",
            description = "Grammar, reading comprehension, and writing skills",
            icon = "📚",
            color = Color(0xFF4CAF50),
            topics = listOf(
                GradeTopic("Grammar Basics", "Learn about nouns, verbs, adjectives, and adverbs", listOf(
                    LessonItem("text", "Nouns are naming words (e.g., dog, city, love)."),
                    LessonItem("text", "Verbs are action words (e.g., run, think, create).")
                )),
                GradeTopic("Reading Comprehension", "Understand and interpret short stories", listOf(
                    LessonItem("text", "Read the story and answer questions."),
                    LessonItem("text", "The Ant and the Grasshopper: A fable about hard work and preparation.")
                )),
                GradeTopic("Creative Writing", "Express ideas through short paragraphs and stories", listOf(
                    LessonItem("text", "Write 3 sentences about your favorite animal."),
                    LessonItem("activity", "Describe a memorable sunny day with your family.")
                ))
            )
        ),
        GradeSubject(
            id = "math",
            title = "Mathematics",
            description = "Advanced arithmetic, geometry, and problem solving",
            icon = "➕",
            color = Color(0xFF2196F3),
            topics = listOf(
                GradeTopic("Multiplication", "Learn multiplication tables and techniques", listOf(
                    LessonItem("text", "Multiplication is repeated addition."),
                    LessonItem("text", "2 × 3 = 2 + 2 + 2 = 6")
                )),
                GradeTopic("Basic Geometry", "Shapes, angles, and their properties", listOf(
                    LessonItem("text", "Triangles have 3 sides and 3 angles."),
                    LessonItem("text", "Rectangles have 4 right angles.")
                )),
                GradeTopic("Word Problems", "Apply math skills to solve real-world problems", listOf(
                    LessonItem("text", "If Sarah has 5 apples and gives 2 to John, she has 3 left."),
                    LessonItem("text", "A classroom has 12 rows with 8 desks each = 96 desks.")
                ))
            )
        ),
        GradeSubject(
            id = "science",
            title = "Science",
            description = "Explore the natural world through observation",
            icon = "🔬",
            color = Color(0xFFFF9800),
            topics = listOf(
                GradeTopic("Plants and Photosynthesis", "How plants make their own food", listOf(
                    LessonItem("text", "Plants use sunlight to convert CO₂ and water into glucose."),
                    LessonItem("text", "Chlorophyll gives plants their green color.")
                )),
                GradeTopic("States of Matter", "Solids, liquids, and gases", listOf(
                    LessonItem("text", "Solids have fixed shape and volume."),
                    LessonItem("text", "Liquids take the shape of their container."),
                    LessonItem("experiment", "Observe ice melting into water and evaporating!")
                )),
                GradeTopic("Solar System", "Planets, stars, and space exploration", listOf(
                    LessonItem("text", "Our solar system has 8 planets orbiting the Sun."),
                    LessonItem("text", "Earth is the only planet known to support life.")
                ))
            )
        )
    )

    val secondStdQuizzes = mapOf(
        "english" to listOf(
            GradeQuizQuestion("Which word is a noun?", listOf("Run", "Beautiful", "School", "Quickly"), 2),
            GradeQuizQuestion("What is the past tense of 'play'?", listOf("Played", "Plays", "Playing", "Play"), 0),
            GradeQuizQuestion("Which sentence is correctly punctuated?", listOf("I like apples oranges and bananas.", "I like apples, oranges and bananas.", "I like apples, oranges, and bananas.", "I like apples oranges, and bananas."), 2)
        ),
        "math" to listOf(
            GradeQuizQuestion("What is 7 × 8?", listOf("54", "56", "64", "72"), 1),
            GradeQuizQuestion("How many sides does a hexagon have?", listOf("5", "6", "7", "8"), 1),
            GradeQuizQuestion("If a pizza has 8 slices and you eat 3, what fraction remains?", listOf("3/8", "5/8", "3/5", "5/3"), 1)
        ),
        "science" to listOf(
            GradeQuizQuestion("What process do plants use to make food?", listOf("Respiration", "Photosynthesis", "Digestion", "Transpiration"), 1),
            GradeQuizQuestion("Which of these is a gas?", listOf("Water", "Oxygen", "Rock", "Ice"), 1),
            GradeQuizQuestion("Which planet is known as the Red Planet?", listOf("Venus", "Jupiter", "Mars", "Saturn"), 2)
        )
    )

    val thirdStdSubjects = listOf(
        GradeSubject(
            id = "english",
            title = "English",
            description = "Advanced grammar, reading, and writing skills",
            icon = "📚",
            color = Color(0xFF4CAF50),
            topics = listOf(
                GradeTopic("Advanced Grammar", "Parts of speech, tenses, and sentence structure", listOf(
                    LessonItem("text", "Nouns, pronouns, verbs, adjectives, adverbs, prepositions, conjunctions, and interjections."),
                    LessonItem("text", "Present, past, and future tenses with examples.")
                )),
                GradeTopic("Reading Comprehension", "Analyzing texts and extracting information", listOf(
                    LessonItem("text", "Reading strategies: predicting, questioning, clarifying, and summarizing."),
                    LessonItem("text", "Main idea, supporting details, and inference skills.")
                )),
                GradeTopic("Creative Writing", "Developing stories and expressing ideas", listOf(
                    LessonItem("text", "Story elements: characters, setting, plot, conflict, and resolution."),
                    LessonItem("text", "Writing process: prewriting, drafting, revising, editing, and publishing.")
                ))
            )
        ),
        GradeSubject(
            id = "math",
            title = "Mathematics",
            description = "Multiplication, division, fractions, and geometry",
            icon = "➕",
            color = Color(0xFF2196F3),
            topics = listOf(
                GradeTopic("Multiplication & Division", "Advanced operations and problem solving", listOf(
                    LessonItem("text", "Multiplication tables up to 12."),
                    LessonItem("text", "Division as equal sharing and repeated subtraction.")
                )),
                GradeTopic("Fractions", "Understanding and working with fractions", listOf(
                    LessonItem("text", "Parts of a fraction: numerator and denominator."),
                    LessonItem("text", "Equivalent fractions and comparing fractions (2/3 = 4/6).")
                )),
                GradeTopic("Geometry", "Shapes, angles, and measurements", listOf(
                    LessonItem("text", "Polygons: triangles, quadrilaterals, pentagons, hexagons."),
                    LessonItem("text", "Lines, line segments, rays, and angles.")
                ))
            )
        ),
        GradeSubject(
            id = "science",
            title = "Science",
            description = "Earth science, life science, and physical science",
            icon = "🔬",
            color = Color(0xFFFF9800),
            topics = listOf(
                GradeTopic("Earth Science", "Rocks, minerals, and the water cycle", listOf(
                    LessonItem("text", "Types of rocks: igneous, sedimentary, and metamorphic."),
                    LessonItem("text", "The water cycle: evaporation, condensation, precipitation, and collection.")
                )),
                GradeTopic("Life Science", "Ecosystems, food chains, and adaptations", listOf(
                    LessonItem("text", "Producers, consumers, and decomposers in food chains."),
                    LessonItem("text", "Animal adaptations for survival.")
                )),
                GradeTopic("Physical Science", "Matter, energy, and simple machines", listOf(
                    LessonItem("text", "States of matter: solid, liquid, gas, and plasma."),
                    LessonItem("text", "Simple machines: lever, pulley, wheel and axle, inclined plane, wedge, and screw.")
                ))
            )
        ),
        GradeSubject(
            id = "social",
            title = "Social Studies",
            description = "Communities, geography, and history",
            icon = "🌎",
            color = Color(0xFFE91E63),
            topics = listOf(
                GradeTopic("Communities", "Types of communities and community helpers", listOf(
                    LessonItem("text", "Urban, suburban, and rural communities."),
                    LessonItem("text", "Community helpers: firefighters, police officers, teachers, doctors.")
                )),
                GradeTopic("Geography", "Maps, landforms, and continents", listOf(
                    LessonItem("text", "Map skills: cardinal directions, map key, scale, and symbols."),
                    LessonItem("text", "Major landforms: mountains, valleys, plains, plateaus, islands, and peninsulas.")
                )),
                GradeTopic("History", "Historical figures and events", listOf(
                    LessonItem("text", "Important historical figures and their contributions."),
                    LessonItem("text", "Timelines and chronological order.")
                ))
            )
        )
    )

    val thirdStdQuizzes = mapOf(
        "english" to listOf(
            GradeQuizQuestion("Which word is an adverb?", listOf("Run", "Beautiful", "School", "Quickly"), 3),
            GradeQuizQuestion("What is the past tense of 'write'?", listOf("Writed", "Writes", "Writing", "Wrote"), 3),
            GradeQuizQuestion("Which sentence contains a simile?", listOf("The sky is blue.", "He is as brave as a lion.", "She ran quickly.", "They ate pizza."), 1)
        ),
        "math" to listOf(
            GradeQuizQuestion("What is 12 × 9?", listOf("108", "98", "118", "128"), 0),
            GradeQuizQuestion("Which fraction is equivalent to 2/3?", listOf("4/6", "3/6", "5/8", "1/3"), 0),
            GradeQuizQuestion("How many sides does a pentagon have?", listOf("4", "5", "6", "7"), 1)
        ),
        "science" to listOf(
            GradeQuizQuestion("Which rock type is formed from cooled lava?", listOf("Sedimentary", "Metamorphic", "Igneous", "Mineral"), 2),
            GradeQuizQuestion("What is the first stage of the water cycle?", listOf("Condensation", "Precipitation", "Evaporation", "Collection"), 2),
            GradeQuizQuestion("Which simple machine is a ramp?", listOf("Lever", "Pulley", "Inclined Plane", "Wedge"), 2)
        ),
        "social" to listOf(
            GradeQuizQuestion("Which is an example of a rural community?", listOf("Skyscrapers", "Subdivision", "Farm", "Shopping mall"), 2),
            GradeQuizQuestion("What are the cardinal directions?", listOf("North, South, East, West", "Up, Down, Left, Right", "Top, Bottom, Side, Middle", "Front, Back, Side, End"), 0),
            GradeQuizQuestion("What does a historian study?", listOf("Plants", "Animals", "Rocks", "Past events"), 3)
        )
    )

    val thirdStdBadges = listOf(
        AchievementBadge(1, "Grammar Master", "🏆", "Completed English with excellence", "english"),
        AchievementBadge(2, "Math Whiz", "⭐", "Aced all Math quizzes", "math"),
        AchievementBadge(3, "Science Explorer", "🔍", "Explored all Science topics", "science"),
        AchievementBadge(4, "History Buff", "📜", "Mastered Social Studies", "social"),
        AchievementBadge(5, "Quick Learner", "⚡", "Completed a topic in record time"),
        AchievementBadge(6, "Quiz Champion", "🎯", "Perfect score on a difficult quiz")
    )
}
