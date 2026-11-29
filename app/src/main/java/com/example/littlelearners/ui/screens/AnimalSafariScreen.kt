package com.example.littlelearners.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.AnimalSafariAndWorldsData
import com.example.littlelearners.ui.components.BuddyTipBanner
import com.example.littlelearners.ui.theme.ColorSafari
import com.example.littlelearners.ui.theme.ErrorRed
import com.example.littlelearners.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AnimalSafariScreen(
    onSpeak: (String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onMilestone: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf("All") }
    val filteredAnimals = remember(selectedCategory) {
        if (selectedCategory == "All") AnimalSafariAndWorldsData.animals
        else AnimalSafariAndWorldsData.animals.filter { it.category == selectedCategory }
    }
    var selectedAnimal by remember(selectedCategory) { mutableStateOf(filteredAnimals.first()) }
    var quizMode by remember { mutableStateOf("sound") } // "sound" or "habitat"
    var roundSeed by remember { mutableIntStateOf(0) }
    var quizFeedback by remember(quizMode, roundSeed) { mutableStateOf<Pair<Boolean, String>?>(null) }

    val targetQuizAnimal = remember(quizMode, roundSeed) { AnimalSafariAndWorldsData.animals.random() }
    val quizOptions = remember(quizMode, roundSeed) {
        (listOf(targetQuizAnimal) + AnimalSafariAndWorldsData.animals.filter { it.id != targetQuizAnimal.id }.shuffled().take(3)).shuffled()
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = ColorSafari)) {
                Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("🦁 Animal Safari", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                    Text(
                        "Explore Wild, Domestic, Birds, Sea, Insects, Farm animals & Dinosaurs!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                }
            }
        }

        item {
            BuddyTipBanner(
                message = "Tap any animal to hear its sound, habitat, and fun fact!",
                onSpeak = {
                    onSpeak("The ${selectedAnimal.name} lives in the ${selectedAnimal.habitat} and says ${selectedAnimal.sound}")
                }
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(AnimalSafariAndWorldsData.animalCategories) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(cat) },
                        modifier = Modifier.testTag("safari_cat_$cat")
                    )
                }
            }
        }

        // Featured Animal Showcase Card
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = selectedAnimal.color.copy(alpha = 0.16f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(selectedAnimal.emoji, fontSize = 68.sp)
                    Text(selectedAnimal.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("${selectedAnimal.category} • Habitat: ${selectedAnimal.habitat}", style = MaterialTheme.typography.labelLarge)
                    Surface(shape = RoundedCornerShape(50), color = selectedAnimal.color) {
                        Text(
                            "Sound: ${selectedAnimal.sound}",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }
                    Text(selectedAnimal.funFact, style = MaterialTheme.typography.bodyMedium)
                    Button(
                        onClick = {
                            onSpeak("${selectedAnimal.name}! ${selectedAnimal.sound} ${selectedAnimal.funFact}")
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = selectedAnimal.color),
                        modifier = Modifier.testTag("safari_hear_animal_btn")
                    ) {
                        Text("🔊 Hear ${selectedAnimal.name}")
                    }
                }
            }
        }

        // Animal Cards Grid
        item {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                filteredAnimals.forEach { animal ->
                    val isSel = animal.id == selectedAnimal.id
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSel) animal.color else MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp,
                        modifier = Modifier
                            .width(108.dp)
                            .testTag("safari_animal_${animal.id}")
                            .clickable {
                                selectedAnimal = animal
                                onSpeak("${animal.name} says ${animal.sound}")
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(animal.emoji, fontSize = 34.sp)
                            Text(
                                animal.name,
                                fontWeight = FontWeight.Bold,
                                color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface,
                                maxLines = 1
                            )
                            Text(
                                animal.category,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSel) Color.White.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Guess the Animal / Sound Quiz
        item {
            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("🎯 Animal Safari Quiz", style = MaterialTheme.typography.titleLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(selected = quizMode == "sound", onClick = { quizMode = "sound"; roundSeed++ }, label = { Text("Guess the Sound") })
                        FilterChip(selected = quizMode == "habitat", onClick = { quizMode = "habitat"; roundSeed++ }, label = { Text("Guess the Habitat") })
                    }
                    val prompt = if (quizMode == "sound") {
                        "Which animal makes the sound: \"${targetQuizAnimal.sound}\"?"
                    } else {
                        "Which animal lives in: ${targetQuizAnimal.habitat}?"
                    }
                    Text(prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    OutlinedButton(onClick = { onSpeak(prompt) }) { Text("🔊 Read Question") }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        quizOptions.forEach { opt ->
                            Button(
                                onClick = {
                                    val ok = opt.id == targetQuizAnimal.id
                                    if (ok) {
                                        onPlaySuccess()
                                        onSpeak("Yes! ${opt.name} says ${opt.sound}")
                                        onMilestone()
                                        quizFeedback = true to "Spot on! ${opt.emoji} ${opt.name}!"
                                    } else {
                                        onPlayError()
                                        quizFeedback = false to "That's ${opt.name}. Try listening again!"
                                    }
                                }
                            ) {
                                Text("${opt.emoji} ${opt.name}")
                            }
                        }
                    }
                    quizFeedback?.let { (ok, msg) ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (ok) SuccessGreen.copy(alpha = 0.16f) else ErrorRed.copy(alpha = 0.16f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(msg, modifier = Modifier.weight(1f))
                                OutlinedButton(onClick = { roundSeed++ }) { Text("Next →") }
                            }
                        }
                    }
                }
            }
        }
    }
}
