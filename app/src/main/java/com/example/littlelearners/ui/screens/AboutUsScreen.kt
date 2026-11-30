package com.example.littlelearners.ui.screens

import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.littlelearners.R
import com.example.littlelearners.ui.theme.BrandIndigo
import com.example.littlelearners.ui.theme.ColorAbout
import com.example.littlelearners.ui.theme.ColorAlphabet
import com.example.littlelearners.ui.theme.ColorRhymes
import com.example.littlelearners.ui.theme.SuccessGreen

private data class TeamMember(
    val id: String,
    val name: String,
    val role: String,
    val emoji: String,
    val portfolioUrl: String? = null,
    val instagramUrl: String? = null
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AboutUsScreen(
    onSpeak: (String) -> Unit
) {
    val context = LocalContext.current
    val contactEmail = stringResource(R.string.about_contact_email)
    var selectedSection by remember { mutableStateOf("about_us") } // "about_us", "about_app"

    // Dynamic Version Resolution
    val packageInfo = remember(context) {
        runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                context.packageManager.getPackageInfo(context.packageName, PackageManager.PackageInfoFlags.of(0))
            } else {
                @Suppress("DEPRECATION")
                context.packageManager.getPackageInfo(context.packageName, 0)
            }
        }.getOrNull()
    }

    val versionName = packageInfo?.versionName ?: "1.2"
    val versionCode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        packageInfo?.longVersionCode ?: 2L
    } else {
        @Suppress("DEPRECATION")
        packageInfo?.versionCode?.toLong() ?: 2L
    }
    val packageNameStr = context.packageName

    val privacyPolicyUrl = "https://krishna67890.github.io/Little-Learners-Hub-Privacy-Policy/"

    val team = listOf(
        TeamMember(
            id = "krishna",
            name = "Krishna Patil Rajput",
            role = "Brand, Developer & Founder (Krishna Ajaysing Patil)",
            emoji = "👨‍💻",
            portfolioUrl = "https://krishna-patil-rajput.vercel.app/",
            instagramUrl = "https://www.instagram.com/mr.krishna_rajput_12?fqnt=OGZhMnNkMmhoNWtl"
        ),
        TeamMember(
            id = "gunjan",
            name = "Gunjan Mahesh Pande",
            role = "Team Member",
            emoji = "👨‍💻",
            instagramUrl = "https://www.instagram.com/gunjanp__?lqvp=OWFkcW95azBxeXFj"
        ),
        TeamMember(
            id = "sanket",
            name = "Sanket Balasaheb Jadhav",
            role = "Team Member",
            emoji = "👨‍💻",
            instagramUrl = "https://www.instagram.com/_sanketjadhavv_?knvt=ZzFid282dmFrbmti"
        )
    )

    val implementedFeatures = listOf(
        "🔤 ABCD and Alphabet Learning with Phonics & Tracing",
        "🔢 Numbers and Mathematics (Counting, Star Matching, Math Puzzles)",
        "🗣️ Speaking and Pronunciation Activities with Text-to-Speech",
        "❓ Interactive Questions and Answers & Quizzes",
        "🇮🇳 English, Hindi and Marathi Learning (Hindi & Marathi Barakhadi)",
        "🎵 Multilingual Nursery Rhymes (English, Hindi, Marathi)",
        "📚 Multilingual Stories with Morals & Quizzes (English, Hindi, Marathi)",
        "🎮 Educational Games (Memory, Math, Word Builder, Snake, Bubble Pop)",
        "🖌️ Art Studio – PC Paint Digital Drawing & Canvas Tools",
        "🖍️ Kids Colouring Book with Outlines (Animals, Alphabet, Numbers, Vehicles)",
        "🖼️ My Art Gallery – Local Artwork Storage & PNG Export"
    )

    fun openExternalUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        runCatching { context.startActivity(intent) }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Section Filter Chips
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(
                    selected = selectedSection == "about_us",
                    onClick = { selectedSection = "about_us" },
                    label = { Text("👥 About Us & Team", fontWeight = FontWeight.Bold) },
                    modifier = Modifier.testTag("about_us_chip")
                )
                FilterChip(
                    selected = selectedSection == "about_app",
                    onClick = { selectedSection = "about_app" },
                    label = { Text("📱 About App & Version", fontWeight = FontWeight.Bold) },
                    modifier = Modifier.testTag("about_app_chip")
                )
            }
        }

        if (selectedSection == "about_us") {
            // ABOUT US PAGE
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = BrandIndigo)
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("🌟 Little Learners Hub – Kids Learning Games", style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Bold)
                        Text("Tagline: Learn • Play • Explore • Grow", style = MaterialTheme.typography.titleMedium, color = Color(0xFFFFD54F), fontWeight = FontWeight.Bold)
                        Text("Brand & Developer: Krishna Patil Rajput", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.9f), fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Little Learners Hub is an interactive educational application designed to make learning enjoyable and engaging for young children. Our goal is to help children develop essential learning skills through educational games, creative activities, storytelling, rhymes and interactive experiences.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White.copy(alpha = 0.94f),
                            lineHeight = 22.sp
                        )
                        Button(
                            onClick = {
                                onSpeak("Welcome to Little Learners Hub by Krishna Patil Rajput! Learn, Play, Explore, and Grow together!")
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = BrandIndigo),
                            modifier = Modifier.testTag("about_listen_btn")
                        ) {
                            Text("🔊 Listen to Tagline & Overview")
                        }
                    }
                }
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ElevatedCard(modifier = Modifier.weight(1f), shape = RoundedCornerShape(18.dp)) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("🎯 Our Mission", style = MaterialTheme.typography.titleMedium, color = ColorAlphabet, fontWeight = FontWeight.Bold)
                            Text(
                                "To make early childhood learning simple, creative, accessible and enjoyable through technology.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                    ElevatedCard(modifier = Modifier.weight(1f), shape = RoundedCornerShape(18.dp)) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("🎓 Multilingual Hub", style = MaterialTheme.typography.titleMedium, color = ColorRhymes, fontWeight = FontWeight.Bold)
                            Text(
                                "Nursery through Class 3 foundational mastery in English, हिंदी, and मराठी with gentle audio guidance.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }

            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Groups, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(8.dp))
                    Text("Development Team", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    team.forEach { member ->
                        Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        modifier = Modifier.size(48.dp)
                                    ) {
                                        Column(
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.Center
                                        ) {
                                            Text(member.emoji, fontSize = 24.sp)
                                        }
                                    }
                                    Spacer(Modifier.width(12.dp))
                                    Column {
                                        Text(member.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                        Text(member.role, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }

                                if (member.portfolioUrl != null || member.instagramUrl != null) {
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        member.portfolioUrl?.let { url ->
                                            FilledTonalButton(
                                                onClick = { openExternalUrl(url) },
                                                modifier = Modifier.testTag("team_${member.id}_portfolio_btn")
                                            ) {
                                                Icon(Icons.Default.Language, contentDescription = null, modifier = Modifier.size(18.dp))
                                                Spacer(Modifier.width(6.dp))
                                                Text("Portfolio", fontWeight = FontWeight.SemiBold)
                                            }
                                        }
                                        member.instagramUrl?.let { url ->
                                            OutlinedButton(
                                                onClick = { openExternalUrl(url) },
                                                modifier = Modifier.testTag("team_${member.id}_instagram_btn")
                                            ) {
                                                Icon(Icons.Default.OpenInNew, contentDescription = null, modifier = Modifier.size(18.dp))
                                                Spacer(Modifier.width(6.dp))
                                                Text("Instagram", fontWeight = FontWeight.SemiBold)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // ABOUT APP PAGE
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Info, contentDescription = null, tint = BrandIndigo)
                            Spacer(Modifier.width(8.dp))
                            Text("Application Specifications", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        }

                        Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surface, modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("• Application Name: Little Learners Hub – Kids Learning Games", fontWeight = FontWeight.Bold)
                                Text("• Version Name: $versionName", fontWeight = FontWeight.Bold, color = SuccessGreen)
                                Text("• Version Code: $versionCode", fontWeight = FontWeight.Bold, color = SuccessGreen)
                                Text("• Package Name: $packageNameStr", fontWeight = FontWeight.SemiBold)
                                Text("• Developer: Krishna Patil Rajput", fontWeight = FontWeight.SemiBold)
                                Text("• Brand: Krishna Patil Rajput", fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }

            item {
                Card(shape = RoundedCornerShape(20.dp)) {
                    Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("✨ Main Application Features", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = BrandIndigo)
                        implementedFeatures.forEach { feature ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(feature, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }
            }

            item {
                Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                    Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.PrivacyTip, contentDescription = null, tint = ColorAbout)
                            Spacer(Modifier.width(8.dp))
                            Text("Privacy Policy & Security", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        Text(
                            "• Offline-first local progress storage — zero ads, zero tracking, and zero personal data collection.\n" +
                                "• Microphone permission is used exclusively for active speech practice in Voice Academy.\n" +
                                "• Drawings and Art Studio creations are saved locally on your device.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Button(
                            onClick = { openExternalUrl(privacyPolicyUrl) },
                            modifier = Modifier.fillMaxWidth().testTag("privacy_policy_btn")
                        ) {
                            Icon(Icons.Default.OpenInNew, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Open Privacy Policy Web Page")
                        }
                    }
                }
            }

            item {
                Card(shape = RoundedCornerShape(20.dp)) {
                    Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("🙏 Acknowledgements & Credits", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = BrandIndigo)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.School, contentDescription = null, tint = ColorAbout)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "Matoshri College of Engineering and Research Center",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Text("• Developer & Brand: Krishna Patil Rajput (Krishna Ajaysing Patil)")
                        Text("• Team Members: Gunjan Mahesh Pande, Sanket Balasaheb Jadhav")
                        Text("© 2025–2026 Krishna Patil Rajput. All rights reserved.", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        // Shared Help & Contact Footer
        item {
            Card(shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Help, contentDescription = null, tint = BrandIndigo)
                        Spacer(Modifier.width(8.dp))
                        Text("Help & Support Contact", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    Text("• App Version: $versionName (Build $versionCode)")
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = Uri.parse("mailto:$contactEmail")
                                putExtra(Intent.EXTRA_SUBJECT, "Little Learners Hub v$versionName Support")
                            }
                            runCatching { context.startActivity(intent) }
                        },
                        modifier = Modifier.fillMaxWidth().testTag("contact_email_button")
                    ) {
                        Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(contactEmail)
                    }
                }
            }
        }
    }
}
