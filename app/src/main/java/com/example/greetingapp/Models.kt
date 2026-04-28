package com.example.greetingapp

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import kotlin.random.Random

// --- DATA MODELS ---

data class Task(
    val id: Long = System.currentTimeMillis() + Random.nextLong(0, 1000),
    val title: String,
    val description: String,
    val isDone: Boolean = false
)

data class Recipe(
    val id: Int,
    val title: String,
    val description: String,
    val imageUrl: String,
    val ingredients: List<String>,
    val instructions: String
)

data class Question(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)

enum class Screen {
    Launcher, Greeting, ColorApp, Todo, Recipes, Quiz, BMICalc
}

data class AppIconData(val name: String, val icon: ImageVector, val color: Color, val screen: Screen)
