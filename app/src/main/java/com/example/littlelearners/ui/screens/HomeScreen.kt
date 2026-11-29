package com.example.littlelearners.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.R
import com.example.littlelearners.data.BarakhadiProgressState
import com.example.littlelearners.data.CategoryProgress
import com.example.littlelearners.data.ChildProfile
import com.example.littlelearners.data.CurriculumAndRewardsData
import com.example.littlelearners.data.GamesData
import com.example.littlelearners.data.HindiBarakhadiData
import com.example.littlelearners.data.HubRewardsState
import com.example.littlelearners.data.MarathiBarakhadiData
import com.example.littlelearners.ui.components.ActivityTileCard
import com.example.littlelearners.ui.components.BarakhadiHomeSection
import com.example.littlelearners.ui.components.BuddyCompanionCard
import com.example.littlelearners.ui.components.BuddyMood
import com.example.littlelearners.ui.components.LetterTracingDialog
import com.example.littlelearners.ui.navigation.Route
import com.example.littlelearners.ui.theme.ColorAbout
import com.example.littlelearners.ui.theme.ColorAlphabet
import com.example.littlelearners.ui.theme.ColorArt
import com.example.littlelearners.ui.theme.ColorGames
import com.example.littlelearners.ui.theme.ColorGk
import com.example.littlelearners.ui.theme.ColorGrades
import com.example.littlelearners.ui.theme.ColorLanguages
import com.example.littlelearners.ui.theme.ColorNumbers
import com.example.littlelearners.ui.theme.ColorRhymes
import com.example.littlelearners.ui.theme.ColorSafari
import com.example.littlelearners.ui.theme.ColorShapes
import com.example.littlelearners.ui.theme.ColorStories
import com.example.littlelearners.ui.theme.ColorVoice
import com.example.littlelearners.ui.theme.ColorWorlds
import com.example.littlelearners.ui.theme.PastelMint
import com.example.littlelearners.ui.theme.PastelSunshine

private data class HomeActivity(
    val title: String,
    val subtitle: String,
    val emoji: String,
    val color: Color,
    val route: Route,
    val tag: String
)

@Composable
fun HomeScreen(
    selectedAgeGroup: String,
    onSelectAgeGroup: (String) -> Unit,
    children: List<ChildProfile>,
    activeChildId: Int,
    onSelectChild: (Int) -> Unit,
    onAddChildProfile: (name: String, age: Int, grade: String, avatar: String) -> Unit,
    hubState: HubRewardsState,
    onSelectLanguage: (String) -> Unit,
    onToggleReducedMotion: (Boolean) -> Unit,
    progress: CategoryProgress,
    hindiBarakhadiProgress: BarakhadiProgressState = BarakhadiProgressState(),
    marathiBarakhadiProgress: BarakhadiProgressState = BarakhadiProgressState(),
    onAdjustProgress: (String, Int) -> Unit,
    onNavigate: (Route) -> Unit,
    onNavigateRouteKey: (String) -> Unit,
    onSpeak: (String, String) -> Unit,
    onPlaySuccess: () -> Unit,
    onTracedMilestone: () -> Unit
) {
    var showLetterTracing by remember { mutableStateOf(false) }
    var showAddProfileDialog by remember { mutableStateOf(false) }
    var newChildName by remember { mutableStateOf("") }
    var newChildAvatar by remember { mutableStateOf("👧") }

    val activeChild = children.firstOrNull { it.id == activeChildId }
        ?: children.firstOrNull()
        ?: ChildProfile(0, "Learner", 6, "🌟", selectedAgeGroup)
    val ageGroups = CurriculumAndRewardsData.kindergartenLevels

    val activities = remember {
        listOf(
            HomeActivity("Class Selection Hub", "Nursery to Class 3", "🏫", ColorGrades, Route.ClassSelection, "card_grades"),
            HomeActivity("Alphabet Adventure", "A–Z, हिन्दी & मराठी", "🔤", ColorAlphabet, Route.Alphabet, "card_alphabet"),
            HomeActivity("Number Kingdom", "1–1000 & Visual Math", "🏰", ColorNumbers, Route.Numbers, "card_numbers"),
            HomeActivity("Language Academy", "EN, हिन्दी & मराठी", "🗣️", ColorLanguages, Route.LanguageAcademy, "card_languages"),
            HomeActivity("Animal Safari", "7 Habitats & Sounds", "🦁", ColorSafari, Route.AnimalSafari, "card_animals"),
            HomeActivity("12 Discovery Worlds", "Space, Ocean & Dinos", "🌍", ColorWorlds, Route.DiscoveryWorlds, "card_worlds"),
            HomeActivity("Creative Art Studio", "Draw & Save to Photos", "🖌️", ColorArt, Route.ArtStudio, "card_art"),
            HomeActivity("Educational Games", "${GamesData.games.size} Playable Games", "🎮", ColorGames, Route.Games, "card_games"),
            HomeActivity("Voice Academy", "Listen & Speak Safe", "🎤", ColorVoice, Route.VoiceAcademy, "card_voice"),
            HomeActivity("Shapes & Colors", "Explore & Quiz", "🟨", ColorShapes, Route.ShapesColors, "card_shapes"),
            HomeActivity("Story Time", "Animal, Moral & Bedtime", "📚", ColorStories, Route.Stories, "card_stories"),
            HomeActivity("Rhymes & Songs", "Sing-Along Player", "🎵", ColorRhymes, Route.Rhymes, "card_rhymes"),
            HomeActivity("General Knowledge", "40 Quiz Questions", "🧠", ColorGk, Route.GeneralKnowledge, "card_gk"),
            HomeActivity("Rewards & Badges", "Stars & Streaks", "🏆", Color(0xFFFFA000), Route.Rewards, "card_rewards"),
            HomeActivity("About Us", "Team & Mission", "👥", ColorAbout, Route.AboutUs, "card_about")
        )
    }

    val levelCurriculum = CurriculumAndRewardsData.curriculumByLevel[selectedAgeGroup]
        ?: CurriculumAndRewardsData.curriculumByLevel["Nursery"].orEmpty()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val columns = if (maxWidth >= 720.dp) 3 else 2

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Welcome Hero Banner
            item {
                Card(
                    shape = RoundedCornerShape(26.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.fillMaxWidth().height(172.dp)) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_learners),
                            contentDescription = "Little Learners Hub banner",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(Color(0xCC24156E), Color(0x6624156E), Color.Transparent)
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(20.dp)
                                .fillMaxWidth(0.84f)
                        ) {
                            Text(
                                text = stringResource(R.string.home_welcome_title),
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = stringResource(R.string.home_welcome_subtitle),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.92f)
                            )
                        }
                    }
                }
            }

            // Buddy Mascot Interactive Card
            item {
                BuddyCompanionCard(
                    childName = activeChild.name,
                    ageGroup = selectedAgeGroup,
                    preferredLanguage = hubState.preferredLanguage,
                    reducedMotion = hubState.reducedMotion,
                    mood = BuddyMood.HAPPY,
                    onSelectLanguage = onSelectLanguage,
                    onSpeak = onSpeak
                )
            }

            // Child Profile + Stats Strip (Stars, Streak, Daily Missions)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(children, key = { it.id }) { child ->
                            FilterChip(
                                selected = child.id == activeChild.id,
                                onClick = { onSelectChild(child.id) },
                                label = { Text("${child.avatar} ${child.name}") },
                                modifier = Modifier.testTag("home_child_${child.id}")
                            )
                        }
                        item {
                            OutlinedButton(
                                onClick = { showAddProfileDialog = true },
                                modifier = Modifier.testTag("home_add_child_btn")
                            ) {
                                Text("+ Learner")
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = PastelSunshine,
                            modifier = Modifier.weight(1f).clickable { onNavigate(Route.Rewards) }
                        ) {
                            Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("⭐ ${hubState.stars}", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF423000))
                                Text("Stars", style = MaterialTheme.typography.labelSmall, color = Color(0xFF5E4700))
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = PastelMint,
                            modifier = Modifier.weight(1f).clickable { onNavigate(Route.Rewards) }
                        ) {
                            Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("🔥 ${hubState.streakDays} Days", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF103E2B))
                                Text("Streak", style = MaterialTheme.typography.labelSmall, color = Color(0xFF1E5B41))
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            modifier = Modifier.weight(1f).clickable { onNavigate(Route.Rewards) }
                        ) {
                            Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("🎯 ${hubState.dailyMissionsDone.size}/3", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                Text("Missions", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }

                    // Badge Collection Showcase Strip
                    val totalBadges = CurriculumAndRewardsData.badges.size
                    val earnedBadgesCount = CurriculumAndRewardsData.badges.count { it.id in hubState.earnedBadges }
                    val nextGoalBadge = CurriculumAndRewardsData.badges.firstOrNull { it.id !in hubState.earnedBadges }
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color(0xFFFFF3E0),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigate(Route.Rewards) }
                            .testTag("home_badges_showcase_card")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "🏅 Badges Collected: $earnedBadgesCount / $totalBadges",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFE65100)
                                )
                                Text(
                                    nextGoalBadge?.let { "Next: ${it.emoji} ${it.title} — ${it.description}" }
                                        ?: "All $totalBadges badges unlocked! You are a Super Champion!",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF5D4037),
                                    maxLines = 2
                                )
                            }
                            Text("View →", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                        }
                    }
                }
            }

            // Continue Learning
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    modifier = Modifier.fillMaxWidth().clickable { onNavigateRouteKey(hubState.lastContinueRouteKey) }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Continue Learning", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            Text(hubState.lastContinueTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text("Recommended for $selectedAgeGroup • Tap to jump back in!", style = MaterialTheme.typography.bodySmall)
                        }
                        Button(onClick = { onNavigateRouteKey(hubState.lastContinueRouteKey) }, modifier = Modifier.testTag("home_continue_btn")) {
                            Text("Go →")
                        }
                    }
                }
            }

            // Barakhadi Learning Section (Dedicated Hindi & Marathi Cards)
            item {
                BarakhadiHomeSection(
                    hindiProgress = hindiBarakhadiProgress,
                    marathiProgress = marathiBarakhadiProgress,
                    hindiTotalConsonants = HindiBarakhadiData.allConsonants.size,
                    marathiTotalConsonants = MarathiBarakhadiData.allConsonants.size,
                    onOpenHindiBarakhadi = { onNavigate(Route.HindiBarakhadi) },
                    onOpenMarathiBarakhadi = { onNavigate(Route.MarathiBarakhadi) }
                )
            }

            // Nursery / LKG / UKG / 1st Grade Selector + Tailored Recommended Lessons
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(stringResource(R.string.age_group_label), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.primaryContainer) {
                            Text(
                                "Active: $selectedAgeGroup",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(ageGroups) { group ->
                            val selected = selectedAgeGroup == group
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    onSelectAgeGroup(group)
                                    onSpeak("Selected $group level", "en")
                                },
                                label = { Text(group, fontWeight = FontWeight.Bold) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = Color.White
                                ),
                                modifier = Modifier.testTag("age_chip_$group")
                            )
                        }
                    }
                    when (selectedAgeGroup) {
                        "Class 1", "1st Grade" -> OutlinedButton(
                            onClick = { onNavigate(Route.FirstStd) },
                            modifier = Modifier.fillMaxWidth().testTag("home_open_first_std_btn")
                        ) {
                            Text("1️⃣ Open Class 1 Academy (5 Subjects & Games) →", fontWeight = FontWeight.Bold)
                        }
                        "Class 2" -> OutlinedButton(
                            onClick = { onNavigate(Route.SecondStd) },
                            modifier = Modifier.fillMaxWidth().testTag("home_open_second_std_btn")
                        ) {
                            Text("2️⃣ Open Class 2 Academy (5 Subjects & Games) →", fontWeight = FontWeight.Bold)
                        }
                        "Class 3" -> OutlinedButton(
                            onClick = { onNavigate(Route.ThirdStd) },
                            modifier = Modifier.fillMaxWidth().testTag("home_open_third_std_btn")
                        ) {
                            Text("3️⃣ Open Class 3 Academy (5 Subjects & Games) →", fontWeight = FontWeight.Bold)
                        }
                    }
                    OutlinedButton(
                        onClick = { onNavigate(Route.ClassSelection) },
                        modifier = Modifier.fillMaxWidth().testTag("home_open_class_selection_btn")
                    ) {
                        Text("🏫 View All Classes & Progress (Nursery – Class 3)", fontWeight = FontWeight.Bold)
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(levelCurriculum) { lesson ->
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = lesson.color.copy(alpha = 0.14f)),
                                modifier = Modifier
                                    .width(178.dp)
                                    .clickable { onNavigateRouteKey(lesson.routeKey) }
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(lesson.emoji, fontSize = 26.sp)
                                    Text(lesson.title, fontWeight = FontWeight.Bold, maxLines = 1)
                                    Text(lesson.subtitle, style = MaterialTheme.typography.labelSmall, maxLines = 2)
                                }
                            }
                        }
                    }
                }
            }

            // Explore All Worlds & Activities
            item {
                Text("Explore Worlds & Activities", style = MaterialTheme.typography.titleLarge)
            }

            items(activities.chunked(columns)) { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { act ->
                        ActivityTileCard(
                            title = act.title,
                            subtitle = act.subtitle,
                            emoji = act.emoji,
                            color = act.color,
                            tag = act.tag,
                            onClick = { onNavigate(act.route) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    repeat(columns - rowItems.size) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }

            // Today's Featured Activity (Letter Tracing)
            item {
                Card(shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.linearGradient(listOf(Color(0xFF6E48AA), Color(0xFF9D50BB))))
                            .padding(20.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(stringResource(R.string.featured_card_title), style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(4.dp))
                                Text(stringResource(R.string.featured_card_desc), style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.9f))
                                Spacer(Modifier.height(10.dp))
                                Button(
                                    onClick = { showLetterTracing = true },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color(0xFF6E48AA)),
                                    modifier = Modifier.testTag("start_letter_tracing_button")
                                ) {
                                    Text(stringResource(R.string.start_now), fontWeight = FontWeight.Bold)
                                }
                            }
                            Text("✏️📝", fontSize = 42.sp)
                        }
                    }
                }
            }

            // Progress Tracker & Reduced Motion Toggle
            item {
                ProgressTrackerSection(
                    progress = progress,
                    earnedBadgesCount = hubState.earnedBadges.size,
                    reducedMotion = hubState.reducedMotion,
                    onToggleReducedMotion = onToggleReducedMotion,
                    onAdjust = onAdjustProgress
                )
            }
        }
    }

    if (showLetterTracing) {
        LetterTracingDialog(
            initialLanguage = hubState.preferredLanguage,
            onDismiss = { showLetterTracing = false },
            onSpeakLetter = onSpeak,
            onPlaySuccess = onPlaySuccess,
            onTracedLetter = { onTracedMilestone() }
        )
    }

    if (showAddProfileDialog) {
        AlertDialog(
            onDismissRequest = { showAddProfileDialog = false },
            title = { Text("Add Learner Profile") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = newChildName,
                        onValueChange = { newChildName = it },
                        label = { Text("Child Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("👧", "👦", "🧒", "👶").forEach { av ->
                            FilterChip(
                                selected = newChildAvatar == av,
                                onClick = { newChildAvatar = av },
                                label = { Text(av, fontSize = 18.sp) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    enabled = newChildName.isNotBlank(),
                    onClick = {
                        onAddChildProfile(newChildName, 5, selectedAgeGroup, newChildAvatar)
                        newChildName = ""
                        showAddProfileDialog = false
                    }
                ) { Text("Add") }
            },
            dismissButton = {
                TextButton(onClick = { showAddProfileDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun ProgressTrackerSection(
    progress: CategoryProgress,
    earnedBadgesCount: Int,
    reducedMotion: Boolean,
    onToggleReducedMotion: (Boolean) -> Unit,
    onAdjust: (String, Int) -> Unit
) {
    val rows = listOf(
        Triple("alphabet", "Alphabet 🔤", Pair(progress.alphabet, ColorAlphabet)),
        Triple("numbers", "Numbers 🔢", Pair(progress.numbers, ColorNumbers)),
        Triple("shapes", "Shapes & Colors 🟨", Pair(progress.shapes, ColorShapes)),
        Triple("rhymes", "Rhymes 🎵", Pair(progress.rhymes, ColorRhymes)),
        Triple("gk", "General Knowledge 🧠", Pair(progress.gk, ColorGk))
    )

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Learning Progress", style = MaterialTheme.typography.titleLarge)
                    Text(
                        "Overall: ${progress.overallPercentage()}% • $earnedBadgesCount Badges earned",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(54.dp)) {
                    CircularProgressIndicator(progress = { progress.overallPercentage() / 100f }, strokeWidth = 6.dp, modifier = Modifier.fillMaxSize())
                    Text("${progress.overallPercentage()}%", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }
            }

            rows.forEach { (key, label, pair) ->
                val (pct, color) = pair
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(label, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = { onAdjust(key, -10) },
                                enabled = pct > 0,
                                modifier = Modifier.size(36.dp).testTag("progress_dec_$key")
                            ) { Icon(Icons.Default.Remove, contentDescription = "Decrease $label") }
                            Text("$pct%", style = MaterialTheme.typography.labelLarge, modifier = Modifier.width(42.dp))
                            IconButton(
                                onClick = { onAdjust(key, 10) },
                                enabled = pct < 100,
                                modifier = Modifier.size(36.dp).testTag("progress_inc_$key")
                            ) { Icon(Icons.Default.Add, contentDescription = "Increase $label") }
                        }
                    }
                    LinearProgressIndicator(
                        progress = { pct / 100f },
                        color = color,
                        trackColor = color.copy(alpha = 0.18f),
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50))
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Reduced Motion Mode", style = MaterialTheme.typography.bodyMedium)
                Switch(checked = reducedMotion, onCheckedChange = onToggleReducedMotion)
            }
        }
    }
}
