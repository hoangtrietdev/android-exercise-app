package com.example.greetingapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.greetingapp.ui.theme.GreetingAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingAppTheme {
                LauncherScreen { screen ->
                    val intent = when (screen) {
                        Screen.Greeting -> Intent(this, GreetingActivity::class.java)
                        Screen.ColorApp -> Intent(this, ColorAppActivity::class.java)
                        Screen.Todo -> Intent(this, TodoActivity::class.java)
                        Screen.Recipes -> Intent(this, RecipesActivity::class.java)
                        Screen.Quiz -> Intent(this, QuizActivity::class.java)
                        Screen.BMICalc -> Intent(this, BMICalcActivity::class.java)
                        else -> null
                    }
                    intent?.let { startActivity(it) }
                }
            }
        }
    }
}

@Composable
fun LauncherScreen(onAppClick: (Screen) -> Unit) {
    val apps = listOf(
        AppIconData("Greeting", Icons.Default.Face, Color(0xFFFF9500), Screen.Greeting),
        AppIconData("Colors", Icons.Default.Palette, Color(0xFF5856D6), Screen.ColorApp),
        AppIconData("Tasks", Icons.AutoMirrored.Filled.FormatListBulleted, Color(0xFF34C759), Screen.Todo),
        AppIconData("Recipes", Icons.Default.Restaurant, Color(0xFFFF2D55), Screen.Recipes),
        AppIconData("Quiz", Icons.Default.Quiz, Color(0xFF007AFF), Screen.Quiz),
        AppIconData("BMI Calc", Icons.Default.MonitorWeight, Color(0xFF5AC8FA), Screen.BMICalc)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFE5E5EA), Color(0xFFF2F2F7))))
            .padding(24.dp)
    ) {
        Spacer(modifier = Modifier.height(48.dp))
        Text(
            "My Apps",
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(32.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(apps) { app ->
                AppIcon(app, onClick = { onAppClick(app.screen) })
            }
        }
    }
}
