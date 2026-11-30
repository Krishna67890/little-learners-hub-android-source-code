package com.example.littlelearners

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Games
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.littlelearners.data.ChildProfile
import com.example.littlelearners.ui.components.LittleLearnersTopBar
import com.example.littlelearners.ui.navigation.Route
import com.example.littlelearners.ui.screens.AboutUsScreen
import com.example.littlelearners.ui.screens.AlphabetScreen
import com.example.littlelearners.ui.screens.AnimalSafariScreen
import com.example.littlelearners.ui.screens.ArtStudioScreen
import com.example.littlelearners.ui.screens.ClassSelectionScreen
import com.example.littlelearners.ui.screens.DiscoveryWorldsScreen
import com.example.littlelearners.ui.screens.GamesScreen
import com.example.littlelearners.ui.screens.GkScreen
import com.example.littlelearners.ui.screens.HindiBarakhadiScreen
import com.example.littlelearners.ui.screens.HomeScreen
import com.example.littlelearners.ui.screens.LanguageAcademyScreen
import com.example.littlelearners.ui.screens.MarathiBarakhadiScreen
import com.example.littlelearners.ui.screens.NumbersScreen
import com.example.littlelearners.ui.screens.OnboardingScreen
import com.example.littlelearners.ui.screens.PrimaryClassScreen
import com.example.littlelearners.ui.screens.RewardsScreen
import com.example.littlelearners.ui.screens.RhymesScreen
import com.example.littlelearners.ui.screens.ShapesColorsScreen
import com.example.littlelearners.ui.screens.StoriesScreen
import com.example.littlelearners.ui.screens.VoiceAcademyScreen
import com.example.littlelearners.ui.theme.LittleLearnersTheme
import com.example.littlelearners.viewmodel.AppViewModel

private data class TopLevelDestination(
    val route: Route,
    val label: String,
    val icon: ImageVector,
    val testTag: String
)

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val windowSizeClass = calculateWindowSizeClass(this)
            val useNavRail = windowSizeClass.widthSizeClass != WindowWidthSizeClass.Compact
            val viewModel: AppViewModel = viewModel()
            val isOnboarded by viewModel.isOnboarded.collectAsStateWithLifecycle()
            LittleLearnersTheme {
                if (!isOnboarded) {
                    OnboardingScreen(
                        onComplete = { name, age, std, avatar ->
                            viewModel.completeOnboarding(name, age, std, avatar)
                        }
                    )
                } else {
                    LittleLearnersApp(viewModel = viewModel, useNavRail = useNavRail)
                }
            }
        }
    }
}

@Composable
private fun LittleLearnersApp(
    viewModel: AppViewModel,
    useNavRail: Boolean
) {
    val context = LocalContext.current
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDest = backStackEntry?.destination

    val ageGroup by viewModel.selectedAgeGroup.collectAsStateWithLifecycle()
    val soundEnabled by viewModel.soundEnabled.collectAsStateWithLifecycle()
    val progress by viewModel.categoryProgress.collectAsStateWithLifecycle()
    val gameHistory by viewModel.gameHistory.collectAsStateWithLifecycle()
    val hubState by viewModel.hubState.collectAsStateWithLifecycle()
    val children by viewModel.children.collectAsStateWithLifecycle()
    val activeChildId by viewModel.activeChildId.collectAsStateWithLifecycle()
    val hindiBarakhadiState by viewModel.hindiBarakhadiState.collectAsStateWithLifecycle()
    val marathiBarakhadiState by viewModel.marathiBarakhadiState.collectAsStateWithLifecycle()
    val class1State by viewModel.class1State.collectAsStateWithLifecycle()
    val class2State by viewModel.class2State.collectAsStateWithLifecycle()
    val class3State by viewModel.class3State.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.isSpeaking.collectAsStateWithLifecycle()
    val ttsStatus by viewModel.ttsLanguageStatus.collectAsStateWithLifecycle()

    val activeChild = children.firstOrNull { it.id == activeChildId }
        ?: children.firstOrNull()
        ?: ChildProfile(0, "Learner", 6, "🌟", ageGroup)

    val topDestinations = listOf(
        TopLevelDestination(Route.Home, "Home", Icons.Default.Home, "nav_home"),
        TopLevelDestination(Route.DiscoveryWorlds, "Worlds", Icons.Default.Explore, "nav_worlds"),
        TopLevelDestination(Route.LanguageAcademy, "Languages", Icons.Default.Translate, "nav_languages"),
        TopLevelDestination(Route.Games, "Games", Icons.Default.Games, "nav_games"),
        TopLevelDestination(Route.ArtStudio, "Art Studio", Icons.Default.Brush, "nav_art")
    )

    val isHome = currentDest?.hasRoute<Route.Home>() ?: true
    val screenTitle = when {
        currentDest?.hasRoute<Route.ClassSelection>() == true -> "Class Selection"
        currentDest?.hasRoute<Route.Alphabet>() == true -> "Alphabet"
        currentDest?.hasRoute<Route.Numbers>() == true -> "Number Kingdom"
        currentDest?.hasRoute<Route.LanguageAcademy>() == true -> "Language Academy"
        currentDest?.hasRoute<Route.AnimalSafari>() == true -> "Animal Safari"
        currentDest?.hasRoute<Route.DiscoveryWorlds>() == true -> "Discovery Worlds"
        currentDest?.hasRoute<Route.ArtStudio>() == true -> "Art Studio"
        currentDest?.hasRoute<Route.VoiceAcademy>() == true -> "Voice Academy"
        currentDest?.hasRoute<Route.ShapesColors>() == true -> "Shapes & Colors"
        currentDest?.hasRoute<Route.Rhymes>() == true -> "Rhymes"
        currentDest?.hasRoute<Route.Songs>() == true -> "Songs"
        currentDest?.hasRoute<Route.GeneralKnowledge>() == true -> "General Knowledge"
        currentDest?.hasRoute<Route.Stories>() == true -> "Story Time"
        currentDest?.hasRoute<Route.Games>() == true -> "Games"
        currentDest?.hasRoute<Route.Rewards>() == true -> "Rewards"
        currentDest?.hasRoute<Route.FirstStd>() == true -> "Class 1 Academy"
        currentDest?.hasRoute<Route.SecondStd>() == true -> "Class 2 Academy"
        currentDest?.hasRoute<Route.ThirdStd>() == true -> "Class 3 Academy"
        currentDest?.hasRoute<Route.AboutUs>() == true -> "About Us"
        currentDest?.hasRoute<Route.HindiBarakhadi>() == true -> "हिंदी बाराखड़ी"
        currentDest?.hasRoute<Route.MarathiBarakhadi>() == true -> "मराठी बाराखडी"
        else -> "Little Learners Hub"
    }

    fun navigateTopLevel(route: Route) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun navigateByRouteKey(key: String) {
        val route = when (key) {
            "class_selection" -> Route.ClassSelection
            "alphabet" -> Route.Alphabet
            "numbers" -> Route.Numbers
            "languages" -> Route.LanguageAcademy
            "hindi_barakhadi" -> Route.HindiBarakhadi
            "marathi_barakhadi" -> Route.MarathiBarakhadi
            "animals" -> Route.AnimalSafari
            "worlds" -> Route.DiscoveryWorlds
            "art" -> Route.ArtStudio
            "voice" -> Route.VoiceAcademy
            "shapes" -> Route.ShapesColors
            "stories" -> Route.Stories
            "games" -> Route.Games
            "gk" -> Route.GeneralKnowledge
            "first_std" -> Route.FirstStd
            "second_std" -> Route.SecondStd
            "third_std" -> Route.ThirdStd
            else -> Route.Alphabet
        }
        val label = when (key) {
            "class_selection" -> "Class Selection"
            "alphabet" -> "Alphabet Adventure"
            "numbers" -> "Number Kingdom"
            "languages" -> "Language Academy"
            "hindi_barakhadi" -> "Hindi Barakhadi"
            "marathi_barakhadi" -> "Marathi Barakhadi"
            "animals" -> "Animal Safari"
            "worlds" -> "Discovery Worlds"
            "art" -> "Creative Art Studio"
            "voice" -> "Voice Learning Academy"
            "shapes" -> "Shapes & Colors"
            "stories" -> "Story Time"
            "games" -> "Educational Games"
            "first_std" -> "Class 1 Academy"
            "second_std" -> "Class 2 Academy"
            "third_std" -> "Class 3 Academy"
            else -> "Learning Adventure"
        }
        viewModel.setContinueLearning(label, key)
        navController.navigate(route)
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            LittleLearnersTopBar(
                title = screenTitle,
                canNavigateBack = !isHome,
                onNavigateBack = { navController.popBackStack() },
                soundEnabled = soundEnabled,
                onToggleSound = { viewModel.toggleSound() },
                overallProgress = progress.overallPercentage(),
                starsCount = hubState.stars,
                onSelectGrade = { grade ->
                    val dest = when (grade) {
                        1 -> Route.FirstStd
                        2 -> Route.SecondStd
                        else -> Route.ThirdStd
                    }
                    navController.navigate(dest)
                },
                onNavigateClassSelection = { navController.navigate(Route.ClassSelection) },
                onNavigateRewards = { navController.navigate(Route.Rewards) },
                onNavigateAbout = { navController.navigate(Route.AboutUs) }
            )
        },
        bottomBar = {
            if (!useNavRail) {
                NavigationBar {
                    topDestinations.forEach { item ->
                        val selected = when (item.route) {
                            Route.Home -> currentDest?.hasRoute<Route.Home>() == true
                            Route.DiscoveryWorlds -> currentDest?.hasRoute<Route.DiscoveryWorlds>() == true
                            Route.LanguageAcademy -> currentDest?.hasRoute<Route.LanguageAcademy>() == true
                            Route.Games -> currentDest?.hasRoute<Route.Games>() == true
                            Route.ArtStudio -> currentDest?.hasRoute<Route.ArtStudio>() == true
                            else -> false
                        }
                        NavigationBarItem(
                            selected = selected,
                            onClick = { navigateTopLevel(item.route) },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label, maxLines = 1) },
                            modifier = Modifier.testTag(item.testTag)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (useNavRail) {
                NavigationRail {
                    topDestinations.forEach { item ->
                        val selected = when (item.route) {
                            Route.Home -> currentDest?.hasRoute<Route.Home>() == true
                            Route.DiscoveryWorlds -> currentDest?.hasRoute<Route.DiscoveryWorlds>() == true
                            Route.LanguageAcademy -> currentDest?.hasRoute<Route.LanguageAcademy>() == true
                            Route.Games -> currentDest?.hasRoute<Route.Games>() == true
                            Route.ArtStudio -> currentDest?.hasRoute<Route.ArtStudio>() == true
                            else -> false
                        }
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateTopLevel(item.route) },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            modifier = Modifier.testTag(item.testTag)
                        )
                    }
                }
            }

            Box(
                modifier = Modifier.weight(1f).fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                Box(modifier = Modifier.widthIn(max = 980.dp).fillMaxSize()) {
                    NavHost(
                        navController = navController,
                        startDestination = Route.Home
                    ) {
                        composable<Route.Home> {
                            HomeScreen(
                                selectedAgeGroup = ageGroup,
                                onSelectAgeGroup = viewModel::selectAgeGroup,
                                children = children,
                                activeChildId = activeChildId,
                                onSelectChild = viewModel::selectActiveChild,
                                onAddChildProfile = viewModel::addChildProfile,
                                hubState = hubState,
                                onSelectLanguage = viewModel::setPreferredLanguage,
                                onToggleReducedMotion = viewModel::setReducedMotion,
                                progress = progress,
                                hindiBarakhadiProgress = hindiBarakhadiState,
                                marathiBarakhadiProgress = marathiBarakhadiState,
                                onAdjustProgress = viewModel::updateCategoryProgress,
                                onNavigate = { route -> navController.navigate(route) },
                                onNavigateRouteKey = ::navigateByRouteKey,
                                onSpeak = { text, lang -> viewModel.speak(text, languageCode = lang) },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onTracedMilestone = { viewModel.recordLearningMilestone("alphabet", 5) }
                            )
                        }
                        composable<Route.ClassSelection> {
                            ClassSelectionScreen(
                                activeClass = ageGroup,
                                kgProgress = progress,
                                class1State = class1State,
                                class2State = class2State,
                                class3State = class3State,
                                onSelectActiveClass = viewModel::selectAgeGroup,
                                onOpenRoute = { route -> navController.navigate(route) },
                                onSpeak = { viewModel.speak(it) }
                            )
                        }
                        composable<Route.Alphabet> {
                            AlphabetScreen(
                                isSpeaking = isSpeaking,
                                reducedMotion = hubState.reducedMotion,
                                onSpeak = { text, lang -> viewModel.speak(text, languageCode = lang) },
                                onStopSpeak = viewModel::stopSpeaking,
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() },
                                onMilestone = { viewModel.recordLearningMilestone("alphabet", 5) }
                            )
                        }
                        composable<Route.Numbers> {
                            NumbersScreen(
                                isSpeaking = isSpeaking,
                                onSpeak = { text, lang -> viewModel.speak(text, languageCode = lang) },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() },
                                onMilestone = { viewModel.recordLearningMilestone("numbers", 5) }
                            )
                        }
                        composable<Route.LanguageAcademy> {
                            LanguageAcademyScreen(
                                initialLang = hubState.preferredLanguage,
                                ttsStatus = ttsStatus,
                                onOpenTtsInstaller = { viewModel.audioManager.openInstallTtsData(context) },
                                onSpeak = { text, lang, phonetic ->
                                    viewModel.speak(text, languageCode = lang, phoneticFallback = phonetic)
                                },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() },
                                onMilestone = { viewModel.recordLearningMilestone("alphabet", 5) }
                            )
                        }
                        composable<Route.AnimalSafari> {
                            AnimalSafariScreen(
                                onSpeak = { viewModel.speak(it) },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() },
                                onMilestone = { viewModel.recordLearningMilestone("gk", 5) }
                            )
                        }
                        composable<Route.DiscoveryWorlds> {
                            DiscoveryWorldsScreen(
                                starsCount = hubState.stars,
                                unlockedWorlds = hubState.unlockedWorlds,
                                onUnlockWorld = viewModel::unlockWorld,
                                onNavigateRouteKey = ::navigateByRouteKey,
                                onSpeak = { viewModel.speak(it) },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() },
                                onEarnWorldStars = { worldTitle ->
                                    viewModel.awardLessonAndStars("World: $worldTitle", starsToAdd = 3)
                                    viewModel.completeDailyMission("mission_explore", starReward = 5)
                                }
                            )
                        }
                        composable<Route.ArtStudio> {
                            ArtStudioScreen(
                                onSpeak = { viewModel.speak(it) },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onArtworkSaved = {
                                    viewModel.awardLessonAndStars("Art Studio Creation", starsToAdd = 4, badgeId = "art_creator")
                                }
                            )
                        }
                        composable<Route.VoiceAcademy> {
                            VoiceAcademyScreen(
                                onSpeak = { text, lang -> viewModel.speak(text, languageCode = lang) },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onMilestone = {
                                    viewModel.awardLessonAndStars("Voice Speaking Practice", starsToAdd = 2)
                                }
                            )
                        }
                        composable<Route.ShapesColors> {
                            ShapesColorsScreen(
                                isSpeaking = isSpeaking,
                                reducedMotion = hubState.reducedMotion,
                                onSpeak = { text, rate, pitch -> viewModel.speak(text, rate = rate, pitch = pitch) },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() },
                                onMilestone = { viewModel.recordLearningMilestone("shapes", 10) }
                            )
                        }
                        composable<Route.Rhymes> {
                            RhymesScreen(
                                titleLabel = "🎵 Nursery Rhymes",
                                isSpeaking = isSpeaking,
                                onSpeak = { text, rate, pitch -> viewModel.speak(text, rate = rate, pitch = pitch) },
                                onSpeakLang = { text, lang, rate, pitch -> viewModel.speak(text, languageCode = lang, rate = rate, pitch = pitch) },
                                onStopSpeak = viewModel::stopSpeaking,
                                onMilestone = { viewModel.recordLearningMilestone("rhymes", 8) }
                            )
                        }
                        composable<Route.Songs> {
                            RhymesScreen(
                                titleLabel = "🎶 Kids Songs",
                                isSpeaking = isSpeaking,
                                onSpeak = { text, rate, pitch -> viewModel.speak(text, rate = rate, pitch = pitch) },
                                onSpeakLang = { text, lang, rate, pitch -> viewModel.speak(text, languageCode = lang, rate = rate, pitch = pitch) },
                                onStopSpeak = viewModel::stopSpeaking,
                                onMilestone = { viewModel.recordLearningMilestone("rhymes", 8) }
                            )
                        }
                        composable<Route.GeneralKnowledge> {
                            GkScreen(
                                isSpeaking = isSpeaking,
                                reducedMotion = hubState.reducedMotion,
                                onSpeak = { viewModel.speak(it) },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() },
                                onMilestone = { viewModel.recordLearningMilestone("gk", 10) }
                            )
                        }
                        composable<Route.Stories> {
                            StoriesScreen(
                                isSpeaking = isSpeaking,
                                reducedMotion = hubState.reducedMotion,
                                onSpeak = { text, rate, pitch -> viewModel.speak(text, rate = rate, pitch = pitch) },
                                onSpeakLang = { text, lang, rate, pitch -> viewModel.speak(text, languageCode = lang, rate = rate, pitch = pitch) },
                                onStopSpeak = viewModel::stopSpeaking,
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() }
                            )
                        }
                        composable<Route.Games> {
                            GamesScreen(
                                gameHistory = gameHistory,
                                onSaveHistory = viewModel::addGameHistory,
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() },
                                onSpeak = { viewModel.speak(it) }
                            )
                        }
                        composable<Route.Rewards> {
                            RewardsScreen(
                                childName = activeChild.name,
                                ageGroup = ageGroup,
                                hubState = hubState,
                                onSelectLanguage = viewModel::setPreferredLanguage,
                                onNavigateRouteKey = ::navigateByRouteKey,
                                onSpeak = { text, lang -> viewModel.speak(text, languageCode = lang) }
                            )
                        }
                        composable<Route.FirstStd> {
                            PrimaryClassScreen(
                                classLevel = 1,
                                childName = activeChild.name,
                                streakDays = hubState.streakDays,
                                classState = class1State,
                                reducedMotion = hubState.reducedMotion,
                                onSpeak = { text, lang -> viewModel.speak(text, languageCode = lang) },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() },
                                onSetDifficulty = { viewModel.setClassDifficulty(1, it) },
                                onRecordPractice = { subj, ch, qId, ok -> viewModel.recordPrimaryPractice(1, subj, ch, qId, ok) },
                                onMarkChapterComplete = { subj, ch -> viewModel.markPrimaryChapterComplete(1, subj, ch) },
                                onRecordAssessment = { key, pct, stars -> viewModel.recordPrimaryAssessment(1, key, pct, stars) },
                                onGameWin = { title, stars -> viewModel.recordPrimaryGameWin(1, title, stars) }
                            )
                        }
                        composable<Route.SecondStd> {
                            PrimaryClassScreen(
                                classLevel = 2,
                                childName = activeChild.name,
                                streakDays = hubState.streakDays,
                                classState = class2State,
                                reducedMotion = hubState.reducedMotion,
                                onSpeak = { text, lang -> viewModel.speak(text, languageCode = lang) },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() },
                                onSetDifficulty = { viewModel.setClassDifficulty(2, it) },
                                onRecordPractice = { subj, ch, qId, ok -> viewModel.recordPrimaryPractice(2, subj, ch, qId, ok) },
                                onMarkChapterComplete = { subj, ch -> viewModel.markPrimaryChapterComplete(2, subj, ch) },
                                onRecordAssessment = { key, pct, stars -> viewModel.recordPrimaryAssessment(2, key, pct, stars) },
                                onGameWin = { title, stars -> viewModel.recordPrimaryGameWin(2, title, stars) }
                            )
                        }
                        composable<Route.ThirdStd> {
                            PrimaryClassScreen(
                                classLevel = 3,
                                childName = activeChild.name,
                                streakDays = hubState.streakDays,
                                classState = class3State,
                                reducedMotion = hubState.reducedMotion,
                                onSpeak = { text, lang -> viewModel.speak(text, languageCode = lang) },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() },
                                onSetDifficulty = { viewModel.setClassDifficulty(3, it) },
                                onRecordPractice = { subj, ch, qId, ok -> viewModel.recordPrimaryPractice(3, subj, ch, qId, ok) },
                                onMarkChapterComplete = { subj, ch -> viewModel.markPrimaryChapterComplete(3, subj, ch) },
                                onRecordAssessment = { key, pct, stars -> viewModel.recordPrimaryAssessment(3, key, pct, stars) },
                                onGameWin = { title, stars -> viewModel.recordPrimaryGameWin(3, title, stars) }
                            )
                        }
                        composable<Route.AboutUs> {
                            AboutUsScreen(onSpeak = { viewModel.speak(it) })
                        }
                        composable<Route.HindiBarakhadi> {
                            HindiBarakhadiScreen(
                                progressState = hindiBarakhadiState,
                                ttsStatus = ttsStatus,
                                reducedMotion = hubState.reducedMotion,
                                onOpenTtsInstaller = { viewModel.audioManager.openInstallTtsData(context) },
                                onSelectConsonant = { c -> viewModel.selectBarakhadiConsonant(isMarathi = false, consonant = c) },
                                onPracticeCompleted = { cellId, consonant, stars ->
                                    viewModel.recordBarakhadiPractice(isMarathi = false, cellId = cellId, consonant = consonant, starsReward = stars)
                                },
                                onGameWin = { gameName, stars ->
                                    viewModel.recordBarakhadiGameWin(isMarathi = false, gameName = gameName, starsReward = stars)
                                },
                                onSpeak = { text, lang, phonetic ->
                                    viewModel.speak(text, languageCode = lang, phoneticFallback = phonetic)
                                },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() }
                            )
                        }
                        composable<Route.MarathiBarakhadi> {
                            MarathiBarakhadiScreen(
                                progressState = marathiBarakhadiState,
                                ttsStatus = ttsStatus,
                                reducedMotion = hubState.reducedMotion,
                                onOpenTtsInstaller = { viewModel.audioManager.openInstallTtsData(context) },
                                onSelectConsonant = { c -> viewModel.selectBarakhadiConsonant(isMarathi = true, consonant = c) },
                                onPracticeCompleted = { cellId, consonant, stars ->
                                    viewModel.recordBarakhadiPractice(isMarathi = true, cellId = cellId, consonant = consonant, starsReward = stars)
                                },
                                onGameWin = { gameName, stars ->
                                    viewModel.recordBarakhadiGameWin(isMarathi = true, gameName = gameName, starsReward = stars)
                                },
                                onSpeak = { text, lang, phonetic ->
                                    viewModel.speak(text, languageCode = lang, phoneticFallback = phonetic)
                                },
                                onPlaySuccess = { viewModel.audioManager.playSuccessTone() },
                                onPlayError = { viewModel.audioManager.playErrorTone() }
                            )
                        }
                    }
                }
            }
        }
    }
}
