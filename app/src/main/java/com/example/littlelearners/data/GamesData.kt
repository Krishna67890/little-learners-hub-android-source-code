package com.example.littlelearners.data

import androidx.compose.ui.graphics.Color

data class MiniGameInfo(
    val id: String,
    val name: String,
    val icon: String,
    val color: Color,
    val description: String,
    val difficulty: List<String>
)

data class TriviaQuestion(
    val question: String,
    val options: List<String>,
    val answer: String
)

object GamesData {
    val games = listOf(
        MiniGameInfo("bubble_pop", "Pop the Bubbles", "🫧", Color(0xFF00ACC1), "Pop the requested letter or number bubble!", listOf("Nursery", "LKG")),
        MiniGameInfo("big_small", "Big vs Small", "🐘", Color(0xFF43A047), "Spot the bigger or smaller friend!", listOf("Nursery", "LKG")),
        MiniGameInfo("shadow_match", "Shadow Riddle Match", "🧸", Color(0xFFAB47BC), "Match the friendly shadow & silhouette!", listOf("Nursery", "LKG")),
        MiniGameInfo("body_parts", "Know Your Body", "🖐️", Color(0xFFFF7043), "Tap eyes, ears, nose, hands & feet!", listOf("Nursery", "LKG")),
        MiniGameInfo("good_habits", "Good Habits", "🪥", Color(0xFF26A69A), "Pick healthy & kind everyday habits!", listOf("Nursery", "LKG", "UKG")),
        MiniGameInfo("tall_short", "Tall, Fast & More", "🦒", Color(0xFFF39C12), "Compare tall/short & fast/slow!", listOf("Nursery", "LKG", "UKG")),
        MiniGameInfo("alpha_match", "Alphabet Match", "🔤", Color(0xFF3498DB), "Match letters to picture words", listOf("Nursery", "LKG")),
        MiniGameInfo("num_match", "Number Match", "🔢", Color(0xFFE74C3C), "Match numbers to star groups", listOf("Nursery", "LKG")),
        MiniGameInfo("memory", "Memory Cards", "🧠", Color(0xFFFF6B8B), "Match the pairs of cards", listOf("Nursery", "LKG", "UKG")),
        MiniGameInfo("odd_one", "Find the Odd One", "🔍", Color(0xFF8E24AA), "Spot the picture that doesn't belong", listOf("Nursery", "LKG", "UKG")),
        MiniGameInfo("pic_puzzle", "Picture Puzzle", "🧩", Color(0xFF00897B), "Swap tiles to order the picture grid", listOf("LKG", "UKG")),
        MiniGameInfo("color", "Color Matching", "🎨", Color(0xFF26A69A), "Match colors and shapes", listOf("Nursery", "LKG")),
        MiniGameInfo("shape_sort", "Shape Sorting", "🔺", Color(0xFFF39C12), "Sort shapes by their sides", listOf("Nursery", "LKG", "UKG")),
        MiniGameInfo("animal_sound", "Animal Sounds", "🦁", Color(0xFF43A047), "Guess who makes each sound", listOf("Nursery", "LKG")),
        MiniGameInfo("fruit_id", "Fruit Explorer", "🍓", Color(0xFFEF5350), "Identify yummy fruits & colors", listOf("Nursery", "LKG")),
        MiniGameInfo("word", "Word Building", "🔠", Color(0xFFFFB74D), "Build words from letters", listOf("LKG", "UKG", "1st Grade")),
        MiniGameInfo("counting", "Counting Challenge", "🍎", Color(0xFFFF7043), "Count objects fast & accurately", listOf("Nursery", "LKG", "UKG")),
        MiniGameInfo("pattern", "Pattern Quest", "🔶", Color(0xFF3949AB), "Complete the emoji pattern", listOf("LKG", "UKG")),
        MiniGameInfo("drag_drop", "Sort Basket", "🧺", Color(0xFF00ACC1), "Drag & tap items into right basket", listOf("Nursery", "LKG", "UKG")),
        MiniGameInfo("listen_select", "Listen & Select", "🔊", Color(0xFF5C6BC0), "Listen to Buddy & pick the item", listOf("Nursery", "LKG", "UKG")),
        MiniGameInfo("treasure_hunt", "Treasure Hunt", "🗺️", Color(0xFFD84315), "Solve clues to reach the treasure!", listOf("LKG", "UKG", "1st Grade")),
        MiniGameInfo("math", "Math Puzzle", "➗", Color(0xFFFF8A65), "Solve simple math problems", listOf("LKG", "UKG", "1st Grade")),
        MiniGameInfo("snake", "Snake Game", "🐍", Color(0xFF4CAF50), "Eat food with your snake", listOf("LKG", "UKG", "1st Grade")),
        MiniGameInfo("quiz", "Trivia Quiz", "❓", Color(0xFF5C6BC0), "Answer fun questions", listOf("UKG", "1st Grade")),
        MiniGameInfo("mixer", "Color Mixer", "🧪", Color(0xFFAB47BC), "Mix primary colors to make new colors!", listOf("Nursery", "LKG"))
    )

    val wordsByLevel = mapOf(
        1 to listOf("cat", "dog", "sun", "hat", "bug"),
        2 to listOf("fish", "bird", "cake", "ball", "tree"),
        3 to listOf("apple", "house", "water", "smile", "cloud"),
        4 to listOf("school", "friend", "family", "animal", "garden"),
        5 to listOf("elephant", "butterfly", "adventure", "beautiful", "mountain"),
        6 to listOf("chocolate", "education", "rectangle", "helicopter", "volleyball"),
        7 to listOf("architecture", "communication", "entertainment", "organization", "photography"),
        8 to listOf("responsibility", "determination", "configuration", "transportation", "imagination"),
        9 to listOf("characteristic", "representative", "administration", "environmental", "understanding"),
        10 to listOf("international", "confrontation", "recommendation", "entertainment", "pronunciation")
    )

    val triviaByLevel = mapOf(
        1 to listOf(
            TriviaQuestion("What color is an apple?", listOf("Red", "Blue", "Green", "Yellow"), "Red"),
            TriviaQuestion("How many legs does a dog have?", listOf("2", "4", "6", "8"), "4"),
            TriviaQuestion("What do caterpillars turn into?", listOf("Birds", "Butterflies", "Fish", "Flowers"), "Butterflies")
        ),
        2 to listOf(
            TriviaQuestion("What is 5 + 3?", listOf("7", "8", "9", "10"), "8"),
            TriviaQuestion("Which month comes after April?", listOf("March", "May", "June", "July"), "May"),
            TriviaQuestion("How many sides does a triangle have?", listOf("2", "3", "4", "5"), "3")
        ),
        3 to listOf(
            TriviaQuestion("What is the capital of France?", listOf("London", "Berlin", "Paris", "Madrid"), "Paris"),
            TriviaQuestion("Which planet is known as the Red Planet?", listOf("Venus", "Mars", "Jupiter", "Saturn"), "Mars"),
            TriviaQuestion("What is 7 x 6?", listOf("42", "36", "49", "56"), "42")
        ),
        4 to listOf(
            TriviaQuestion("How many continents are there?", listOf("5", "6", "7", "8"), "7"),
            TriviaQuestion("What is the largest mammal?", listOf("Elephant", "Blue Whale", "Giraffe", "Hippo"), "Blue Whale"),
            TriviaQuestion("Which is not a primary color?", listOf("Red", "Blue", "Green", "Yellow"), "Green")
        ),
        5 to listOf(
            TriviaQuestion("What is the chemical symbol for gold?", listOf("Go", "Gd", "Au", "Ag"), "Au"),
            TriviaQuestion("Who painted the Mona Lisa?", listOf("Van Gogh", "Picasso", "Da Vinci", "Monet"), "Da Vinci"),
            TriviaQuestion("What is the largest planet in our solar system?", listOf("Earth", "Saturn", "Jupiter", "Neptune"), "Jupiter")
        ),
        6 to listOf(
            TriviaQuestion("What is the hardest natural substance?", listOf("Gold", "Iron", "Diamond", "Platinum"), "Diamond"),
            TriviaQuestion("How many elements are in the periodic table?", listOf("108", "118", "128", "138"), "118"),
            TriviaQuestion("Which animal sleeps standing up?", listOf("Horse", "Dog", "Cat", "Cow"), "Horse")
        ),
        7 to listOf(
            TriviaQuestion("What is the largest ocean?", listOf("Atlantic", "Indian", "Arctic", "Pacific"), "Pacific"),
            TriviaQuestion("Who wrote 'Romeo and Juliet'?", listOf("Dickens", "Shakespeare", "Twain", "Hemingway"), "Shakespeare"),
            TriviaQuestion("What is the square root of 144?", listOf("12", "14", "16", "18"), "12")
        ),
        8 to listOf(
            TriviaQuestion("Which planet has the most moons?", listOf("Jupiter", "Saturn", "Uranus", "Neptune"), "Saturn"),
            TriviaQuestion("What is the main gas in Earth's atmosphere?", listOf("Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen"), "Nitrogen"),
            TriviaQuestion("How many bones are in the human body?", listOf("186", "206", "226", "246"), "206")
        ),
        9 to listOf(
            TriviaQuestion("What is the smallest country in the world?", listOf("Monaco", "Maldives", "Vatican City", "San Marino"), "Vatican City"),
            TriviaQuestion("Who discovered penicillin?", listOf("Curie", "Einstein", "Fleming", "Pasteur"), "Fleming"),
            TriviaQuestion("What is the currency of Japan?", listOf("Yuan", "Won", "Yen", "Ringgit"), "Yen")
        ),
        10 to listOf(
            TriviaQuestion("Which element has the chemical symbol 'K'?", listOf("Potassium", "Krypton", "Calcium", "Phosphorus"), "Potassium"),
            TriviaQuestion("What is the largest desert in the world?", listOf("Gobi", "Sahara", "Arabian", "Antarctic"), "Antarctic"),
            TriviaQuestion("Who was the first woman to win a Nobel Prize?", listOf("Curie", "Franklin", "Goodall", "Meitner"), "Curie")
        )
    )
}
