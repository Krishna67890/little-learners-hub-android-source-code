package com.example.littlelearners.data

import androidx.compose.ui.graphics.Color

data class AnimalItem(
    val id: String,
    val name: String,
    val category: String,
    val emoji: String,
    val sound: String,
    val habitat: String,
    val funFact: String,
    val color: Color
)

data class DiscoveryWorldInfo(
    val id: String,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val color: Color,
    val requiredStars: Int,
    val routeKey: String?, // If null, opens rich built-in world activity modal
    val facts: List<String>,
    val quizQuestion: String,
    val quizOptions: List<String>,
    val quizAnswer: String
)

object AnimalSafariAndWorldsData {
    val animalCategories = listOf(
        "All", "Wild", "Domestic", "Birds", "Sea", "Insects", "Farm", "Dinosaurs"
    )

    val animals = listOf(
        // Wild
        AnimalItem("lion", "Lion", "Wild", "🦁", "Roar!", "Savanna", "Lions live in groups called prides.", Color(0xFFFFB74D)),
        AnimalItem("elephant", "Elephant", "Wild", "🐘", "Trumpet!", "Forest & Grassland", "Elephants are the largest land animals.", Color(0xFF90A4AE)),
        AnimalItem("giraffe", "Giraffe", "Wild", "🦒", "Hum!", "Savanna", "Giraffes have the longest necks on Earth.", Color(0xFFFFCA28)),
        // Domestic
        AnimalItem("dog", "Dog", "Domestic", "🐶", "Woof woof!", "Home", "Dogs love to play fetch and guard homes.", Color(0xFFA1887F)),
        AnimalItem("cat", "Cat", "Domestic", "🐱", "Meow!", "Home", "Cats purr softly when they feel cozy.", Color(0xFFFF8A65)),
        AnimalItem("rabbit", "Rabbit", "Domestic", "🐰", "Squeak!", "Garden & Burrow", "Rabbits hop with strong back legs.", Color(0xFFF48FB1)),
        // Birds
        AnimalItem("owl", "Owl", "Birds", "🦉", "Hoo hoo!", "Woodland Trees", "Owls can turn their heads far around.", Color(0xFF8D6E63)),
        AnimalItem("parrot", "Parrot", "Birds", "🦜", "Squawk!", "Tropical Forest", "Parrots have colorful feathers and mimic sounds.", Color(0xFF4CAF50)),
        AnimalItem("duck", "Duck", "Birds", "🦆", "Quack quack!", "Pond", "Ducks have webbed feet for swimming.", Color(0xFF26A69A)),
        // Sea
        AnimalItem("whale", "Whale", "Sea", "🐳", "Whistle & Splash!", "Deep Ocean", "Blue whales are the largest animals on Earth.", Color(0xFF42A5F5)),
        AnimalItem("octopus", "Octopus", "Sea", "🐙", "Bubble splash!", "Coral Reef", "Octopuses have eight clever arms.", Color(0xFFEC407A)),
        AnimalItem("dolphin", "Dolphin", "Sea", "🐬", "Click whistle!", "Open Ocean", "Dolphins are super smart and playful swimmers.", Color(0xFF29B6F6)),
        // Insects
        AnimalItem("butterfly", "Butterfly", "Insects", "🦋", "Flutter!", "Flower Garden", "Butterflies taste flowers with their feet!", Color(0xFFAB47BC)),
        AnimalItem("bee", "Honeybee", "Insects", "🐝", "Buzz buzz!", "Meadow", "Honeybees make sweet honey and help flowers grow.", Color(0xFFFFD54F)),
        AnimalItem("ladybug", "Ladybug", "Insects", "🐞", "Tickle flutter!", "Leafy Garden", "Ladybugs wear bright red coats with black spots.", Color(0xFFE53935)),
        // Farm
        AnimalItem("cow", "Cow", "Farm", "🐄", "Moo!", "Green Farm", "Cows eat grass and give us healthy milk.", Color(0xFF78909C)),
        AnimalItem("sheep", "Sheep", "Farm", "🐑", "Baa baa!", "Farm Meadow", "Sheep grow soft wool for warm sweaters.", Color(0xFFB0BEC5)),
        AnimalItem("hen", "Hen", "Farm", "🐔", "Cluck cluck!", "Farm Coop", "Hens lay fresh eggs every morning.", Color(0xFFFF7043)),
        // Dinosaurs
        AnimalItem("trex", "T-Rex", "Dinosaurs", "🦖", "Mega Roar!", "Prehistoric Valley", "Tyrannosaurus Rex had giant teeth and tiny arms.", Color(0xFF66BB6A)),
        AnimalItem("bronto", "Brontosaurus", "Dinosaurs", "🦕", "Gentle Rumble!", "Prehistoric Forest", "Long-necked dinosaurs ate tall tree leaves.", Color(0xFF5C6BC0)),
        AnimalItem("triceratops", "Triceratops", "Dinosaurs", "🦏", "Stomp!", "Cretaceous Plains", "Triceratops had three protective horns on its head.", Color(0xFF8D6E63))
    )

    val discoveryWorlds = listOf(
        DiscoveryWorldInfo(
            "number_kingdom", "Number Kingdom", "Count 1–1000 & visual math", "🏰", Color(0xFFE74C3C),
            0, "numbers",
            listOf("Count castles, towers, and royal gems!", "Learn English & Marathi number names."),
            "Which number comes right after 19?", listOf("18", "20", "21"), "20"
        ),
        DiscoveryWorldInfo(
            "math_adventure", "Math Adventure", "Add, subtract & solve puzzles", "🧮", Color(0xFFFF7043),
            0, "games",
            listOf("Combine apples and stars to master addition!", "Solve playful math quests."),
            "What is 4 + 5?", listOf("8", "9", "10"), "9"
        ),
        DiscoveryWorldInfo(
            "animal_safari", "Animal Safari", "Explore 7 animal habitats", "🦁", Color(0xFF43A047),
            0, "animals",
            listOf("Meet Wild, Farm, Sea, Bird, Insect & Dino friends!", "Hear animal sounds."),
            "Which animal says 'Moo'?", listOf("Sheep", "Cow", "Duck"), "Cow"
        ),
        DiscoveryWorldInfo(
            "dinosaur_valley", "Dinosaur Valley", "Prehistoric giants & fossils", "🦕", Color(0xFF558B2F),
            0, null,
            listOf("T-Rex walked on two strong back legs!", "Brontosaurus loved munching high tree leaves.", "Scientists study fossils to learn about dinosaurs."),
            "What did Brontosaurus eat?", listOf("Leaves", "Pizza", "Ice cream"), "Leaves"
        ),
        DiscoveryWorldInfo(
            "ocean_world", "Ocean World", "Dive with whales & reefs", "🐳", Color(0xFF039BE5),
            0, null,
            listOf("Oceans cover most of our blue planet Earth.", "Octopuses have 8 arms and 3 hearts!", "Sea turtles swim thousands of miles."),
            "How many arms does an octopus have?", listOf("6", "8", "10"), "8"
        ),
        DiscoveryWorldInfo(
            "space_explorer", "Space Explorer", "Planets, rockets & stars", "🚀", Color(0xFF5E35B1),
            10, null,
            listOf("The Sun is a bright star at the center of our solar system.", "Earth is our home planet with blue oceans.", "Mars is nicknamed the Red Planet."),
            "Which planet do we live on?", listOf("Mars", "Earth", "Jupiter"), "Earth"
        ),
        DiscoveryWorldInfo(
            "nature_garden", "Nature Garden", "Flowers, trees & weather", "🌸", Color(0xFF2E7D32),
            10, null,
            listOf("Plants need sunlight, water, and soil to grow.", "Bees carry pollen from flower to flower.", "Roots drink water under the ground."),
            "What helps plants make food?", listOf("Sunlight", "Flashlights", "Snow"), "Sunlight"
        ),
        DiscoveryWorldInfo(
            "color_shape_world", "Color & Shape World", "Rainbow colors & geometry", "🎨", Color(0xFFF39C12),
            0, "shapes",
            listOf("Circles have no corners, while triangles have 3!", "Red, Blue, and Yellow are primary colors."),
            "How many corners does a square have?", listOf("3", "4", "5"), "4"
        ),
        DiscoveryWorldInfo(
            "english_town", "English Speaking Town", "Greetings & everyday words", "🏘️", Color(0xFF00897B),
            0, "languages",
            listOf("Say 'Good Morning!' when you wake up.", "Use polite magic words: Please and Thank You!"),
            "What magic word do we say when receiving a gift?", listOf("Thank you", "Goodbye", "Later"), "Thank you"
        ),
        DiscoveryWorldInfo(
            "art_studio", "Creative Art Studio", "Draw, color & connect dots", "🖌️", Color(0xFFAB47BC),
            0, "art",
            listOf("Draw freely, color friendly outlines, and save artwork!", "Mix bright rainbow brushes."),
            "Which tool removes brush strokes?", listOf("Eraser", "Ruler", "Bell"), "Eraser"
        ),
        DiscoveryWorldInfo(
            "science_discovery", "Science Discovery World", "Curious experiments & senses", "🔬", Color(0xFF3949AB),
            15, null,
            listOf("Ice melts into liquid water when warmed!", "Magnets attract metal paperclips.", "A rainbow appears when sunlight shines through raindrops."),
            "What happens when ice gets warm?", listOf("It melts into water", "It turns into sand", "It bounces"), "It melts into water"
        ),
        DiscoveryWorldInfo(
            "storyland", "Storyland", "Illustrated audio storybooks", "📖", Color(0xFFFF7043),
            0, "stories",
            listOf("Listen to bedtime, animal, and moral stories!", "Answer fun story questions."),
            "Why do we read stories?", listOf("To learn & imagine", "To forget words", "To sleep only"), "To learn & imagine"
        )
    )
}
