package com.example.littlelearners.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.data.CurriculumAndRewardsData
import com.example.littlelearners.data.HubRewardsState
import com.example.littlelearners.ui.components.BuddyCompanionCard
import com.example.littlelearners.ui.components.BuddyMood
import com.example.littlelearners.ui.theme.BrandAmber
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.SuccessGreen

private enum class BadgeFilter(val label: String) {
    ALL("All Badges"),
    UNLOCKED("Earned"),
    TO_EARN("Next to Earn")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RewardsScreen(
    childName: String,
    ageGroup: String,
    hubState: HubRewardsState,
    onSelectLanguage: (String) -> Unit,
    onNavigateRouteKey: (String) -> Unit,
    onSpeak: (String, String) -> Unit
) {
    var badgeFilter by remember { mutableStateOf(BadgeFilter.ALL) }
    val allBadges = CurriculumAndRewardsData.badges
    val earnedCount = allBadges.count { it.id in hubState.earnedBadges }
    val nextBadge = allBadges.firstOrNull { it.id !in hubState.earnedBadges }
    val filteredBadges = remember(badgeFilter, hubState.earnedBadges) {
        when (badgeFilter) {
            BadgeFilter.ALL -> allBadges
            BadgeFilter.UNLOCKED -> allBadges.filter { it.id in hubState.earnedBadges }
            BadgeFilter.TO_EARN -> allBadges.filter { it.id !in hubState.earnedBadges }
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = BrandIndigo)) {
                Column(modifier = Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("🏆 Rewards & Badge Trophy Room", style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.ExtraBold)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(shape = RoundedCornerShape(14.dp), color = Color.White.copy(alpha = 0.2f)) {
                            Text("⭐ ${hubState.stars} Stars", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(10.dp))
                        }
                        Surface(shape = RoundedCornerShape(14.dp), color = Color.White.copy(alpha = 0.2f)) {
                            Text("🏅 $earnedCount/${allBadges.size} Badges", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(10.dp))
                        }
                        Surface(shape = RoundedCornerShape(14.dp), color = Color.White.copy(alpha = 0.2f)) {
                            Text("🔥 ${hubState.streakDays}-Day Streak", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(10.dp))
                        }
                        Surface(shape = RoundedCornerShape(14.dp), color = Color.White.copy(alpha = 0.2f)) {
                            Text("🌍 ${hubState.unlockedWorlds.size}/12 Worlds", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(10.dp))
                        }
                    }
                    LinearProgressIndicator(
                        progress = { if (allBadges.isEmpty()) 0f else earnedCount.toFloat() / allBadges.size.toFloat() },
                        color = BrandAmber,
                        trackColor = Color.White.copy(alpha = 0.25f),
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50))
                    )
                }
            }
        }

        item {
            BuddyCompanionCard(
                childName = childName,
                ageGroup = ageGroup,
                preferredLanguage = hubState.preferredLanguage,
                reducedMotion = hubState.reducedMotion,
                mood = BuddyMood.CHEERING,
                customMessage = "Hurray $childName! You unlocked $earnedCount of ${allBadges.size} badges! Tap any badge below to earn the next one!",
                onSelectLanguage = onSelectLanguage,
                onSpeak = onSpeak
            )
        }

        nextBadge?.let { goal ->
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = goal.accentColor.copy(alpha = 0.14f)),
                    border = BorderStroke(1.5.dp, goal.accentColor.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(goal.emoji, fontSize = 34.sp)
                            Column {
                                Text("🎯 Next Badge Goal", style = MaterialTheme.typography.labelMedium, color = goal.accentColor, fontWeight = FontWeight.Bold)
                                Text(goal.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(goal.description, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        Button(
                            onClick = { onNavigateRouteKey(goal.routeKey) },
                            colors = ButtonDefaults.buttonColors(containerColor = goal.accentColor),
                            modifier = Modifier.testTag("next_badge_go_btn")
                        ) {
                            Text("Earn It!", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        item {
            Text("Daily Missions (${hubState.dailyMissionsDone.size}/${CurriculumAndRewardsData.dailyMissions.size})", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }

        items(CurriculumAndRewardsData.dailyMissions) { mission ->
            val done = mission.id in hubState.dailyMissionsDone
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = if (done) SuccessGreen.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(if (done) "✅ ${mission.title}" else "🎯 ${mission.title}", fontWeight = FontWeight.Bold)
                        Text("Reward: +${mission.rewardStars} ⭐", style = MaterialTheme.typography.labelMedium)
                    }
                    if (!done) {
                        Button(onClick = { onNavigateRouteKey(mission.routeKey) }) { Text("Go") }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    "Achievement Badges ($earnedCount / ${allBadges.size})",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    BadgeFilter.entries.forEach { f ->
                        FilterChip(
                            selected = badgeFilter == f,
                            onClick = { badgeFilter = f },
                            label = { Text(f.label, fontWeight = FontWeight.SemiBold) },
                            modifier = Modifier.testTag("badge_filter_${f.name.lowercase()}")
                        )
                    }
                }
            }
        }

        items(filteredBadges.chunked(2)) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pair.forEach { badge ->
                    val unlocked = badge.id in hubState.earnedBadges
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (unlocked) badge.accentColor.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceVariant
                        ),
                        border = BorderStroke(
                            width = if (unlocked) 2.dp else 1.dp,
                            color = if (unlocked) badge.accentColor else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                if (unlocked) {
                                    onSpeak("Awesome! You earned the ${badge.title} badge!", "en")
                                } else {
                                    onNavigateRouteKey(badge.routeKey)
                                }
                            }
                            .testTag("badge_card_${badge.id}")
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(contentAlignment = Alignment.BottomEnd) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (unlocked) badge.accentColor.copy(alpha = 0.22f) else Color.White.copy(alpha = 0.55f),
                                    modifier = Modifier.size(60.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = badge.emoji,
                                            fontSize = 30.sp,
                                            modifier = Modifier.alpha(if (unlocked) 1f else 0.55f)
                                        )
                                    }
                                }
                                Surface(
                                    shape = CircleShape,
                                    color = if (unlocked) SuccessGreen else Color(0xFF616161)
                                ) {
                                    Text(
                                        text = if (unlocked) "✓" else "🔒",
                                        fontSize = 11.sp,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Text(
                                text = badge.title,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                maxLines = 2
                            )
                            Text(
                                text = badge.description,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                                minLines = 2
                            )
                            if (unlocked) {
                                Surface(shape = RoundedCornerShape(50), color = SuccessGreen) {
                                    Text(
                                        "★ EARNED",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                    )
                                }
                            } else {
                                OutlinedButton(
                                    onClick = { onNavigateRouteKey(badge.routeKey) },
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                ) {
                                    Text("Unlock →", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
                if (pair.size == 1) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }

        item {
            Card(shape = RoundedCornerShape(18.dp)) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Next Star Milestone", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    val target = ((hubState.stars / 25) + 1) * 25
                    LinearProgressIndicator(
                        progress = { (hubState.stars.toFloat() / target.toFloat()).coerceIn(0f, 1f) },
                        color = BrandAmber,
                        modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(50))
                    )
                    Text("${hubState.stars} / $target stars toward your next milestone!")
                }
            }
        }
    }
}
