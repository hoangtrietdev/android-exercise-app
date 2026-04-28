package com.example.greetingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greetingapp.ui.theme.GreetingAppTheme
import kotlin.random.Random

class ColorAppActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingAppTheme {
                ScreenWrapper("Color App", onBack = { finish() }) {
                    ColorScreen()
                }
            }
        }
    }
}

@Composable
fun ColorScreen() {
    val descriptions = remember {
        listOf(
            "A serene morning mist over the valley.",
            "The vibrant energy of a summer sunset.",
            "Deep ocean depths filled with mystery.",
            "The crisp feeling of first autumn leaves.",
            "Electric neon lights in a bustling city.",
            "Soft pastel dreams of a spring garden.",
            "The warmth of a crackling fireplace.",
            "A royal velvet cloak in a grand hall.",
            "The fresh scent of rain on dry earth.",
            "Infinite stars shining in the dark void."
        )
    }

    var gradientColors by remember { mutableStateOf(listOf(Color(0xFF6200EE), Color(0xFF03DAC5))) }
    var descriptionIndex by remember { mutableIntStateOf(0) }

    fun generateRandomColor(): Color {
        return Color(Random.nextFloat(), Random.nextFloat(), Random.nextFloat(), 1f)
    }

    val avgLuminance = (gradientColors[0].luminance() + gradientColors[1].luminance()) / 2
    val textColor = if (avgLuminance > 0.5f) Color.Black else Color.White

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(gradientColors))
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = descriptions[descriptionIndex],
                color = textColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 32.dp)
            )
            Spacer(modifier = Modifier.height(48.dp))
            Button(
                onClick = {
                    gradientColors = listOf(generateRandomColor(), generateRandomColor())
                    descriptionIndex = Random.nextInt(descriptions.size)
                },
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = textColor.copy(alpha = 0.2f)),
                border = BorderStroke(1.dp, textColor)
            ) {
                Text("Change Atmosphere", color = textColor)
            }
        }
    }
}
