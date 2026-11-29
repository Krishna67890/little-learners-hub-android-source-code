package com.example.littlelearners.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.R
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.PastelLavender
import com.example.littlelearners.ui.theme.PastelMint
import com.example.littlelearners.ui.theme.PastelSkyBlue

private data class StandardChoice(
    val id: String,
    val label: String,
    val ageHint: String
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
    onComplete: (name: String, age: Int, standard: String, avatar: String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var age by remember { mutableIntStateOf(6) }
    var selectedStandard by remember { mutableStateOf("Class 1") }
    var selectedAvatar by remember { mutableStateOf("👧") }
    var showNameHint by remember { mutableStateOf(false) }

    val avatars = listOf("👧", "👦", "🧒", "🦁", "🐼", "🦋")
    val ages = (3..10).toList()
    val standards = listOf(
        StandardChoice("Nursery", "Nursery", "3–4 yrs"),
        StandardChoice("LKG", "LKG (Junior KG)", "4–5 yrs"),
        StandardChoice("UKG", "UKG (Senior KG)", "5–6 yrs"),
        StandardChoice("Class 1", "Class 1", "6–7 yrs"),
        StandardChoice("Class 2", "Class 2", "7–8 yrs"),
        StandardChoice("Class 3", "Class 3", "8–9 yrs")
    )

    fun suggestStandardForAge(a: Int): String = when {
        a <= 3 -> "Nursery"
        a == 4 -> "LKG"
        a == 5 -> "UKG"
        a == 6 -> "Class 1"
        a == 7 -> "Class 2"
        else -> "Class 3"
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(PastelSkyBlue, PastelLavender.copy(alpha = 0.7f), PastelMint.copy(alpha = 0.5f))
                )
            )
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 600.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(4.dp))
            Surface(
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 6.dp,
                modifier = Modifier.size(92.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_learners),
                    contentDescription = "Buddy Mascot",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize().clip(CircleShape)
                )
            }

            Text(
                text = "Welcome to Little Learners Hub!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = BrandIndigo,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Hi! I'm Buddy. Tell me who is learning today so I can prepare your classes in English, हिन्दी, मराठी, Math & Science!",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF1F2937),
                textAlign = TextAlign.Center
            )

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White, contentColor = Color.Black),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text("1. What's your name?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.Black)
                    OutlinedTextField(
                        value = name,
                        onValueChange = {
                            name = it
                            if (showNameHint && it.isNotBlank()) showNameHint = false
                        },
                        label = { Text("Enter child's name", color = Color.Black) },
                        placeholder = { Text("e.g., Kabir, Meera, Sara...", color = Color.Black) },
                        singleLine = true,
                        isError = showNameHint,
                        supportingText = if (showNameHint) {
                            { Text("Please enter your name so Buddy can greet you!") }
                        } else null,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            focusedPlaceholderColor = Color.Black,
                            unfocusedPlaceholderColor = Color.Black,
                            focusedLabelColor = BrandIndigo,
                            unfocusedLabelColor = Color.Black,
                            cursorColor = BrandIndigo,
                            focusedBorderColor = BrandIndigo,
                            unfocusedBorderColor = Color(0xFF424242)
                        ),
                        modifier = Modifier.fillMaxWidth().testTag("onboarding_name_input")
                    )

                    Text("2. Choose your buddy avatar", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.Black)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        avatars.forEach { av ->
                            FilterChip(
                                selected = selectedAvatar == av,
                                onClick = { selectedAvatar = av },
                                label = { Text(av, fontSize = 20.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = Color(0xFFF3F4F6),
                                    selectedContainerColor = Color(0xFFE0E7FF)
                                ),
                                modifier = Modifier.testTag("onboarding_avatar_$av")
                            )
                        }
                    }

                    Text("3. How old are you?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.Black)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ages.forEach { ageOpt ->
                            FilterChip(
                                selected = age == ageOpt,
                                onClick = {
                                    age = ageOpt
                                    selectedStandard = suggestStandardForAge(ageOpt)
                                },
                                label = { Text("$ageOpt yrs", fontWeight = FontWeight.SemiBold) },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = Color(0xFFF3F4F6),
                                    labelColor = Color.Black,
                                    selectedContainerColor = BrandIndigo,
                                    selectedLabelColor = Color.White
                                ),
                                modifier = Modifier.testTag("onboarding_age_$ageOpt")
                            )
                        }
                    }

                    Text("4. Select your Class / Standard", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.Black)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        standards.forEach { std ->
                            FilterChip(
                                selected = selectedStandard == std.id,
                                onClick = { selectedStandard = std.id },
                                label = { Text("${std.label} (${std.ageHint})", fontWeight = FontWeight.SemiBold) },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = Color(0xFFF3F4F6),
                                    labelColor = Color.Black,
                                    selectedContainerColor = BrandIndigo,
                                    selectedLabelColor = Color.White
                                ),
                                modifier = Modifier.testTag("onboarding_std_${std.id}")
                            )
                        }
                    }
                }
            }

            Button(
                onClick = {
                    if (name.trim().isEmpty()) {
                        showNameHint = true
                    } else {
                        onComplete(name.trim(), age, selectedStandard, selectedAvatar)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = BrandIndigo),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("onboarding_start_btn")
            ) {
                Text("Start Learning with Buddy! 😊", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
