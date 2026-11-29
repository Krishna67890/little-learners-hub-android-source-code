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
    val lyrics: List<String>,
    val color: Color,
    val emoji: String,
    val durationSec: Int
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
        RhymeItem(
            id = "twinkle",
            title = "Twinkle Twinkle Little Star",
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
        )
    )
}
