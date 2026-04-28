package com.example.greetingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greetingapp.ui.theme.GreetingAppTheme
import kotlin.math.pow

class BMICalcActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingAppTheme {
                ScreenWrapper("BMI Calculator", onBack = { finish() }) {
                    BMICalculatorScreen()
                }
            }
        }
    }
}

@Composable
fun BMICalculatorScreen() {
    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var bmiResult by remember { mutableStateOf<Float?>(null) }
    var goalIndex by remember { mutableIntStateOf(0) }
    val goals = listOf("Maintain", "Lose Weight", "Gain Weight")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F2F7))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                TextField(
                    value = weight,
                    onValueChange = { weight = it },
                    label = { Text("Weight (kg)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                TextField(
                    value = height,
                    onValueChange = { height = it },
                    label = { Text("Height (cm)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {
                        val w = weight.toFloatOrNull()
                        val h = height.toFloatOrNull()
                        if (w != null && h != null && h > 0) {
                            bmiResult = w / (h / 100).pow(2)
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5AC8FA))
                ) {
                    Text("Calculate BMI", fontWeight = FontWeight.Bold)
                }
            }
        }

        bmiResult?.let { bmi ->
            Spacer(modifier = Modifier.height(32.dp))
            val (category, color) = when {
                bmi < 18.5 -> "Underweight" to Color(0xFFFFCC00)
                bmi < 25 -> "Normal" to Color(0xFF34C759)
                bmi < 30 -> "Overweight" to Color(0xFFFF9500)
                else -> "Obese" to Color(0xFFFF3B30)
            }

            Text("Your BMI", fontSize = 18.sp, color = Color.Gray)
            Text("%.1f".format(bmi), fontSize = 64.sp, fontWeight = FontWeight.Black, color = color)
            Text(category, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = color)

            Spacer(modifier = Modifier.height(40.dp))
            
            Text("Daily Calorie Suggestion", fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.Start))
            Spacer(modifier = Modifier.height(12.dp))
            
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                goals.forEachIndexed { index, label ->
                    SegmentedButton(
                        selected = goalIndex == index,
                        onClick = { goalIndex = index },
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = goals.size)
                    ) {
                        Text(label, fontSize = 12.sp)
                    }
                }
            }

            val baseCalories = 2000 // Estimated base
            val suggested = when(goalIndex) {
                1 -> baseCalories - 500 // Lose
                2 -> baseCalories + 500 // Gain
                else -> baseCalories // Maintain
            }

            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE5E5EA))
            ) {
                Text(
                    "Suggested Intake: $suggested kcal/day",
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp
                )
            }
        }
    }
}
