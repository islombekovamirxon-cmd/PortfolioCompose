package com.example.portfoliocompose_a

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Background = Color(0xFF101827)
val CardColor = Color(0xFF1D2939)
val Accent = Color(0xFF38BDF8)
val White = Color.White
val Gray = Color(0xFFB0BEC5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                PortfolioApp()
            }
        }
    }
}

@Composable
fun PortfolioApp() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Background
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(25.dp))

            // PROFILE
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .background(Accent, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "ME",
                    fontSize = 35.sp,
                    fontWeight = FontWeight.Bold,
                    color = Background
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Your Name",
                color = White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Android Developer",
                color = Accent,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(25.dp))

            // ABOUT ME
            SectionTitle("About Me")

            PortfolioCard {
                Text(
                    text = "Hello! I am an aspiring Android developer. " +
                            "I enjoy creating modern applications " +
                            "using Kotlin and Jetpack Compose.",
                    color = Gray,
                    fontSize = 15.sp
                )
            }

            // SKILLS
            SectionTitle("My Skills")

            PortfolioCard {
                val skills = listOf(
                    "Kotlin",
                    "Jetpack Compose",
                    "Android Studio",
                    "UI / UX Design"
                )

                skills.forEach { skill ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("✦", color = Accent)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(skill, color = White, fontSize = 15.sp)
                    }
                }
            }

            // PROJECTS
            SectionTitle("My Projects")

            ProjectCard(
                "Portfolio App",
                "A personal portfolio application."
            )

            ProjectCard(
                "Weather App",
                "An application for checking weather."
            )

            ProjectCard(
                "Calculator App",
                "A simple and modern calculator."
            )

            // CONTACT
            SectionTitle("Contact Me")

            PortfolioCard {
                Text(
                    text = "Email: your@email.com",
                    color = White,
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Telegram: @yourusername",
                    color = White,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "© 2026 Your Name",
                color = Gray,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        color = White,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 25.dp, bottom = 12.dp)
    )
}

@Composable
fun PortfolioCard(
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            content = content
        )
    }
}

@Composable
fun ProjectCard(
    title: String,
    description: String
) {
    PortfolioCard {
        Text(
            text = title,
            color = Accent,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = description,
            color = Gray,
            fontSize = 14.sp
        )
    }

    Spacer(modifier = Modifier.height(12.dp))
}
