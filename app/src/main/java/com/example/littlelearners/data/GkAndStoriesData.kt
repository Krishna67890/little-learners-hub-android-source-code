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
    val level: String,
    val content: String,
    val emoji: String,
    val accentColor: Color,
    val duration: String,
    val questions: List<StoryQuestion>,
    val category: String = "Animal"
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
        StoryItem(
            id = 1,
            title = "The Happy Caterpillar",
            level = "Nursery",
            content = "Once upon a time, a little caterpillar named Carl loved to eat leaves. He ate one leaf on Monday, two leaves on Tuesday, and kept eating all week long. He grew bigger and bigger until one day, he built a cocoon around himself. After two weeks, something amazing happened! Carl emerged as a beautiful butterfly with colorful wings.",
            emoji = "🐛🦋",
            accentColor = Color(0xFFFFB300),
            duration = "3 min",
            questions = listOf(
                StoryQuestion("What did Carl like to eat?", listOf("Leaves", "Flowers", "Candy"), 0),
                StoryQuestion("What did Carl become at the end?", listOf("Butterfly", "Bird", "Frog"), 0)
            )
        ),
        StoryItem(
            id = 2,
            title = "Counting with Bobby Bear",
            level = "Kindergarten",
            content = "Bobby Bear had 5 honey pots. He was very hungry and ate one pot of honey. Then he gave 2 pots to his friend Benny. How many honey pots does Bobby have left? Let's count together: 5 minus 1 is 4, and 4 minus 2 is 2. Bobby has 2 honey pots left!",
            emoji = "🐻🍯",
            accentColor = Color(0xFFFF7043),
            duration = "5 min",
            questions = listOf(
                StoryQuestion("How many honey pots did Bobby have?", listOf("3", "5", "7"), 1),
                StoryQuestion("How many did he give to Benny?", listOf("1", "2", "3"), 1),
                StoryQuestion("How many honey pots are left?", listOf("1", "2", "3"), 1)
            )
        ),
        StoryItem(
            id = 3,
            title = "The Alphabet Adventure",
            level = "1st Grade",
            content = "A went on an adventure with B and C. They met D the dinosaur who was dancing, E the elephant who was eating, and F the fox who was fishing. Then they found G the goat, H the horse, and I the iguana. They all decided to have a party together in the jungle!",
            emoji = "🦕🐘🦊",
            accentColor = Color(0xFF4CAF50),
            duration = "7 min",
            questions = listOf(
                StoryQuestion("Who did they meet first?", listOf("D the dinosaur", "E the elephant", "F the fox"), 0),
                StoryQuestion("What letter comes after C?", listOf("B", "D", "E"), 1),
                StoryQuestion("What was the elephant doing?", listOf("Dancing", "Eating", "Fishing"), 1)
            )
        ),
        StoryItem(
            id = 4,
            title = "The Rainbow Colors",
            level = "Nursery",
            content = "After the rain, a beautiful rainbow appeared in the sky. It had seven colors: Red, Orange, Yellow, Green, Blue, Indigo, and Violet. Each color was happy to be part of the rainbow. Red apples, orange oranges, yellow sun, green leaves, blue sky, indigo flowers, and violet grapes - all the colors of the rainbow!",
            emoji = "🌈✨",
            accentColor = Color(0xFFEC407A),
            duration = "4 min",
            questions = listOf(
                StoryQuestion("How many colors are in a rainbow?", listOf("5", "7", "10"), 1),
                StoryQuestion("Which color comes first in the rainbow?", listOf("Blue", "Red", "Green"), 1)
            )
        ),
        StoryItem(
            id = 5,
            title = "Shapes Around Us",
            level = "Kindergarten",
            content = "Look around! There are shapes everywhere. The sun is a circle, the window is a square, the door is a rectangle, and the roof is a triangle. Cookies are circles, sandwiches are squares or triangles, and balls are spheres. Learning shapes is fun!",
            emoji = "⭕🟥🔺",
            accentColor = Color(0xFF29B6F6),
            duration = "6 min",
            questions = listOf(
                StoryQuestion("What shape is the sun?", listOf("Square", "Circle", "Triangle"), 1),
                StoryQuestion("What shape is a door?", listOf("Circle", "Rectangle", "Triangle"), 1),
                StoryQuestion("What shape is a ball?", listOf("Circle", "Sphere", "Square"), 1)
            )
        ),
        StoryItem(
            id = 6,
            title = "The Four Seasons",
            level = "1st Grade",
            content = "There are four seasons in a year: Spring, Summer, Autumn, and Winter. In Spring, flowers bloom and baby animals are born. Summer is hot and sunny, perfect for swimming. Autumn leaves change color and fall from trees. Winter is cold with snow, and we wear warm clothes.",
            emoji = "🌸☀️🍂⛄",
            accentColor = Color(0xFF26A69A),
            duration = "8 min",
            questions = listOf(
                StoryQuestion("How many seasons are there?", listOf("3", "4", "5"), 1),
                StoryQuestion("Which season is hot and sunny?", listOf("Winter", "Summer", "Spring"), 1),
                StoryQuestion("When do leaves change color?", listOf("Spring", "Summer", "Autumn"), 2)
            )
        ),
        StoryItem(
            id = 7,
            title = "Animal Families",
            level = "Senior KG",
            content = "Animals live in families too! A baby cat is called a kitten, and its mother is a queen. A baby dog is a puppy, and its mother cares for it warmly. Baby cows are calves, and their mothers are cows. Baby horses are foals, with mothers called mares. All animal families take care of their babies!",
            emoji = "🐱🐶🐄🐴",
            accentColor = Color(0xFFAB47BC),
            duration = "7 min",
            questions = listOf(
                StoryQuestion("What is a baby cat called?", listOf("Puppy", "Kitten", "Calf"), 1),
                StoryQuestion("What is a baby horse called?", listOf("Puppy", "Kitten", "Foal"), 2),
                StoryQuestion("Who takes care of animal babies?", listOf("Their families", "No one", "Robots"), 0)
            ),
            category = "Animal"
        ),
        StoryItem(
            id = 8,
            title = "The Kind Little Squirrel",
            level = "Nursery",
            content = "Sammy the squirrel found extra acorns before winter. Instead of keeping all of them alone, he shared half with Bella the bunny and Pip the bird. Soon all three friends played happily under the golden oak tree. Sharing makes every friend smile!",
            emoji = "🐿️🌰",
            accentColor = Color(0xFF8D6E63),
            duration = "4 min",
            questions = listOf(
                StoryQuestion("What did Sammy share?", listOf("Acorns", "Stones", "Leaves"), 0),
                StoryQuestion("What is the lesson of this story?", listOf("Sharing brings joy", "Hide everything", "Never share"), 0)
            ),
            category = "Moral"
        ),
        StoryItem(
            id = 9,
            title = "Sleepy Little Moonbeam",
            level = "Nursery",
            content = "When the sky turns soft indigo, the bright little stars twinkle goodnight. The sleepy bunny tucks into bed, the birds rest in cozy nests, and a gentle moonbeam watches over all sweet dreams. Close your eyes and rest peacefully.",
            emoji = "🌙⭐",
            accentColor = Color(0xFF5C6BC0),
            duration = "3 min",
            questions = listOf(
                StoryQuestion("When do stars twinkle in the story?", listOf("At bedtime", "At lunch", "At noon"), 0),
                StoryQuestion("Where do birds rest?", listOf("Cozy nests", "On trains", "In puddles"), 0)
            ),
            category = "Bedtime"
        )
    )
}
