package com.example.littlelearners.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.R
import com.example.littlelearners.data.AnimalSafariAndWorldsData
import com.example.littlelearners.data.DiscoveryWorldInfo
import com.example.littlelearners.ui.theme.ErrorRed
import com.example.littlelearners.ui.theme.SuccessGreen

@Composable
fun DiscoveryWorldsScreen(
    starsCount: Int,
    unlockedWorlds: Set<String>,
    onUnlockWorld: (String) -> Unit,
    onNavigateRouteKey: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onPlaySuccess: () -> Unit,
    onPlayError: () -> Unit,
    onEarnWorldStars: (String) -> Unit
) {
    var activeBuiltInWorld by remember { mutableStateOf<DiscoveryWorldInfo?>(null) }
    var worldFeedback by remember(activeBuiltInWorld) { mutableStateOf<Pair<Boolean, String>?>(null) }

    BackHandler(enabled = activeBuiltInWorld != null) {
        activeBuiltInWorld = null
    }

    val builtIn = activeBuiltInWorld
    if (builtIn != null) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                OutlinedButton(onClick = { activeBuiltInWorld = null }) {
                    Text("← All 12 Discovery Worlds")
                }
            }
            item {
                Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = builtIn.color)) {
                    Column(modifier = Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(builtIn.emoji, fontSize = 52.sp)
                        Text(builtIn.title, style = MaterialTheme.typography.headlineMedium, color = Color.White)
                        Text(builtIn.subtitle, style = MaterialTheme.typography.bodyLarge, color = Color.White.copy(alpha = 0.9f))
                    }
                }
            }
            item {
                Text("Explore & Discover", style = MaterialTheme.typography.titleLarge)
            }
            items(builtIn.facts) { fact ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = builtIn.color.copy(alpha = 0.12f),
                    modifier = Modifier.fillMaxWidth().clickable { onSpeak(fact) }
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(fact, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                        Text("🔊", fontSize = 20.sp)
                    }
                }
            }
            item {
                Card(shape = RoundedCornerShape(20.dp)) {
                    Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("⭐ World Quest Challenge", style = MaterialTheme.typography.titleLarge)
                        Text(builtIn.quizQuestion, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        builtIn.quizOptions.forEach { opt ->
                            Button(
                                onClick = {
                                    val ok = opt == builtIn.quizAnswer
                                    if (ok) {
                                        onPlaySuccess()
                                        onSpeak("Amazing! $opt is right!")
                                        onEarnWorldStars(builtIn.title)
                                        worldFeedback = true to "Quest complete! +3 Stars earned ⭐"
                                    } else {
                                        onPlayError()
                                        worldFeedback = false to "Good try! Hint: check the discovery facts above."
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = builtIn.color),
                                modifier = Modifier.fillMaxWidth()
                            ) { Text(opt) }
                        }
                        worldFeedback?.let { (ok, msg) ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (ok) SuccessGreen.copy(alpha = 0.16f) else ErrorRed.copy(alpha = 0.16f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(msg, modifier = Modifier.padding(12.dp), fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.fillMaxWidth().height(165.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.img_safari_worlds),
                        contentDescription = "Discovery Worlds panorama",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Brush.verticalGradient(listOf(Color.Transparent, Color(0xCC1E164B))))
                    )
                    Column(modifier = Modifier.align(Alignment.BottomStart).padding(18.dp)) {
                        Text("🌍 12 Discovery Worlds", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                        Text("Your Stars: ⭐ $starsCount • Tap any world to explore!", color = Color.White.copy(alpha = 0.9f))
                    }
                }
            }
        }

        items(AnimalSafariAndWorldsData.discoveryWorlds.chunked(2)) { pair ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                pair.forEach { world ->
                    val unlocked = world.id in unlockedWorlds || starsCount >= world.requiredStars
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (unlocked) world.color else MaterialTheme.colorScheme.surfaceVariant
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("world_card_${world.id}")
                            .clickable {
                                if (!unlocked) {
                                    onUnlockWorld(world.id)
                                    onSpeak("Unlocked ${world.title}! Let's explore!")
                                }
                                if (world.routeKey != null) {
                                    onNavigateRouteKey(world.routeKey)
                                } else {
                                    activeBuiltInWorld = world
                                    onSpeak("Welcome to ${world.title}!")
                                }
                            }
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(world.emoji, fontSize = 30.sp)
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = Color.White.copy(alpha = 0.25f)
                                ) {
                                    Text(
                                        text = if (unlocked) "Open" else "⭐ ${world.requiredStars}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (unlocked) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Text(
                                world.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (unlocked) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                world.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (unlocked) Color.White.copy(alpha = 0.9f) else MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2
                            )
                        }
                    }
                }
                if (pair.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}
