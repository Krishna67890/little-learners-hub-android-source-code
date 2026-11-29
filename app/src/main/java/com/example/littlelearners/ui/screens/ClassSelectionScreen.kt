package com.example.littlelearners.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.CategoryProgress
import com.example.littlelearners.data.ClassProgressState
import com.example.littlelearners.ui.navigation.Route
import com.example.littlelearners.ui.theme.BrandIndigo

private data class ClassSectionInfo(
    val id: String,
    val title: String,
    val ageBadge: String,
    val difficultyLabel: String,
    val summary: String,
    val color: Color,
    val emoji: String,
    val progressPct: Int,
    val stars: Int,
    val unlockedLevel: Int,
    val openRoute: Route?
)

@Composable
fun ClassSelectionScreen(
    activeClass: String,
    kgProgress: CategoryProgress,
    class1State: ClassProgressState,
    class2State: ClassProgressState,
    class3State: ClassProgressState,
    onSelectActiveClass: (String) -> Unit,
    onOpenRoute: (Route) -> Unit,
    onSpeak: (String) -> Unit
) {
    val sections = listOf(
        ClassSectionInfo(
            id = "Nursery",
            title = "Nursery",
            ageBadge = "Ages 3–4",
            difficultyLabel = "Starter Play",
            summary = "A–Z letters, numbers 1–20, colors, shapes, animals & little kids games",
            color = Color(0xFF4CAF50),
            emoji = "🧸",
            progressPct = kgProgress.overallPercentage(),
            stars = 10,
            unlockedLevel = 1,
            openRoute = Route.Alphabet
        ),
        ClassSectionInfo(
            id = "LKG",
            title = "LKG (Junior KG)",
            ageBadge = "Ages 4–5",
            difficultyLabel = "Early Phonics",
            summary = "Letter tracing, numbers 1–100, Hindi & Marathi Barakhadi foundations",
            color = Color(0xFF00ACC1),
            emoji = "🐣",
            progressPct = kgProgress.overallPercentage(),
            stars = 15,
            unlockedLevel = 1,
            openRoute = Route.HindiBarakhadi
        ),
        ClassSectionInfo(
            id = "UKG",
            title = "UKG (Senior KG)",
            ageBadge = "Ages 5–6",
            difficultyLabel = "School Ready",
            summary = "Barakhadi mastery, word formation, 1–1000 numbers, stories & GK",
            color = Color(0xFF7E57C2),
            emoji = "🦋",
            progressPct = kgProgress.overallPercentage(),
            stars = 20,
            unlockedLevel = 1,
            openRoute = Route.Numbers
        ),
        ClassSectionInfo(
            id = "Class 1",
            title = "Class 1 – Foundation",
            ageBadge = "Ages 6–7",
            difficultyLabel = "Level ${class1State.unlockedLevel} Unlocked",
            summary = "5 Subjects: English, हिन्दी, मराठी, Math (1–500, tables 2–5, 10) & EVS",
            color = Color(0xFF3F51B5),
            emoji = "1️⃣",
            progressPct = class1State.overallMastery(),
            stars = class1State.starsEarned,
            unlockedLevel = class1State.unlockedLevel,
            openRoute = Route.FirstStd
        ),
        ClassSectionInfo(
            id = "Class 2",
            title = "Class 2 – Core Building",
            ageBadge = "Ages 7–8",
            difficultyLabel = "Level ${class2State.unlockedLevel} Unlocked",
            summary = "5 Subjects: Grammar & passages, संयुक्ताक्षर/जोडाक्षरे, Math to 10,000, Fractions & EVS",
            color = Color(0xFF1E88E5),
            emoji = "2️⃣",
            progressPct = class2State.overallMastery(),
            stars = class2State.starsEarned,
            unlockedLevel = class2State.unlockedLevel,
            openRoute = Route.SecondStd
        ),
        ClassSectionInfo(
            id = "Class 3",
            title = "Class 3 – Advanced Primary",
            ageBadge = "Ages 8–9",
            difficultyLabel = "Level ${class3State.unlockedLevel} Unlocked",
            summary = "5 Subjects: Tenses, काल/म्हणी, Math to 1,00,000, Perimeter, Matter & Space",
            color = Color(0xFF6A1B9A),
            emoji = "3️⃣",
            progressPct = class3State.overallMastery(),
            stars = class3State.starsEarned,
            unlockedLevel = class3State.unlockedLevel,
            openRoute = Route.ThirdStd
        )
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        "🏫 Class Selection & Progress Hub",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = BrandIndigo
                    )
                    Text(
                        "Current Active Class: $activeClass • Level 1 of every class is unlocked by default so children and parents can switch anytime!",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        items(sections, key = { it.id }) { sec ->
            val isSelected = activeClass == sec.id
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) sec.color.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 5.dp else 2.dp),
                modifier = Modifier.fillMaxWidth().testTag("class_card_${sec.id}")
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(sec.emoji, fontSize = 32.sp)
                            Column {
                                Text(sec.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                Text(
                                    "${sec.ageBadge} • ${sec.difficultyLabel}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = sec.color,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                        if (isSelected) {
                            Surface(shape = RoundedCornerShape(50), color = sec.color) {
                                Text(
                                    "✓ Active",
                                    color = Color.White,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    Text(sec.summary, style = MaterialTheme.typography.bodyMedium)

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Progress: ${sec.progressPct}%", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                            Text("⭐ ${sec.stars} • Level ${sec.unlockedLevel} Open", style = MaterialTheme.typography.labelMedium)
                        }
                        LinearProgressIndicator(
                            progress = { sec.progressPct / 100f },
                            color = sec.color,
                            trackColor = sec.color.copy(alpha = 0.18f),
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50))
                        )
                    }

                    Spacer(Modifier.height(2.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(
                            onClick = {
                                onSelectActiveClass(sec.id)
                                onSpeak("Switched active class to ${sec.title}")
                            },
                            modifier = Modifier.weight(1f).testTag("set_active_class_${sec.id}")
                        ) {
                            Text(if (isSelected) "Active Class" else "Select Class")
                        }
                        Button(
                            onClick = {
                                onSelectActiveClass(sec.id)
                                sec.openRoute?.let(onOpenRoute)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = sec.color),
                            modifier = Modifier.weight(1.2f).testTag("open_class_${sec.id}")
                        ) {
                            Text("Open Lessons →", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
