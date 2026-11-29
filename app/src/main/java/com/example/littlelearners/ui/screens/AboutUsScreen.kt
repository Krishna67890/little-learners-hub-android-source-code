package com.example.littlelearners.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Help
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
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
    val team = listOf(
        TeamMember(
            id = "krishna",
            name = "Krishna Ajaysing Patil",
            role = "Founder & Lead Developer",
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

    fun openExternalUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        runCatching { context.startActivity(intent) }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = BrandIndigo)
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🌟 Little Learners Hub", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                    Text("Brand: Krishna Patil Rajput", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.85f))
                    Text(
                        "A child-safe, interactive multilingual learning platform for Nursery, LKG, UKG, Class 1, Class 2, and Class 3 learners.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White.copy(alpha = 0.94f)
                    )
                    Button(
                        onClick = {
                            onSpeak("Welcome to Little Learners Hub by Krishna Patil Rajput! An interactive multilingual learning platform for Nursery through Class 3 children.")
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = BrandIndigo),
                        modifier = Modifier.testTag("about_listen_btn")
                    ) {
                        Text("🔊 Listen to Mission")
                    }
                }
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ElevatedCard(modifier = Modifier.weight(1f), shape = RoundedCornerShape(18.dp)) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("🎯 Mission & Vision", style = MaterialTheme.typography.titleMedium, color = ColorAlphabet)
                        Text(
                            "Make foundational literacy, numeracy, and creativity joyful and accessible in English, Hindi, and Marathi.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
                ElevatedCard(modifier = Modifier.weight(1f), shape = RoundedCornerShape(18.dp)) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("🎓 Learning Objectives", style = MaterialTheme.typography.titleMedium, color = ColorRhymes)
                        Text(
                            "Nursery to Class 3 mastery with interactive worlds, Barakhadi, audio pronunciation, and gentle rewards.",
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
                Text("Project Team", style = MaterialTheme.typography.titleLarge)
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

        item {
            Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.PrivacyTip, contentDescription = null, tint = ColorAbout)
                        Spacer(Modifier.width(8.dp))
                        Text("Child Privacy & Safety", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    Text(
                        "• Offline-first local progress storage — no personal tracking or targeted ads.\n" +
                            "• Microphone is requested only during active Voice Academy practice and never recorded in background.\n" +
                            "• Saved Art Studio drawings go directly to your device's Photos gallery without uploading anywhere.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        item {
            Card(shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Help, contentDescription = null, tint = BrandIndigo)
                        Spacer(Modifier.width(8.dp))
                        Text("Help & Support", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    Text("• No sound? Check the Speaker icon in the top bar or device volume.")
                    Text("• Offline access: All core lessons and saved drawings work offline automatically.")
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.School, contentDescription = null, tint = ColorAbout)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "Matoshri College of Engineering and Research Center",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = Uri.parse("mailto:$contactEmail")
                                putExtra(Intent.EXTRA_SUBJECT, "Little Learners Hub Support")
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
