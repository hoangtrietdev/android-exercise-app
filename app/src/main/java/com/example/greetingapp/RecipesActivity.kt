package com.example.greetingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.greetingapp.ui.theme.GreetingAppTheme

class RecipesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingAppTheme {
                ScreenWrapper("Recipes", onBack = { finish() }) {
                    RecipesScreen()
                }
            }
        }
    }
}

@Composable
fun RecipesScreen() {
    var selectedRecipe by remember { mutableStateOf<Recipe?>(null) }
    val sampleRecipes = remember {
        listOf(
            Recipe(1, "Classic Margherita Pizza", "Delicious Italian pizza with fresh basil.", "https://static.toiimg.com/thumb/56868564.cms?width=1200&height=900", listOf("Dough", "Sauce", "Cheese", "Basil"), "Bake at 450°F."),
            Recipe(2, "Avocado Toast", "Healthy breakfast with poached eggs.", "https://www.foodrepublic.com/img/gallery/for-elevated-avocado-toast-add-one-creamy-ingredient/l-intro-1728991984.jpg", listOf("Bread", "Avocado", "Eggs"), "Toast and assemble."),
            Recipe(3, "Garden Salad", "Fresh greens with balsamic vinaigrette.", "https://hellolittlehome.com/wp-content/uploads/2022/08/garden-salad-recipe-2.jpg", listOf("Greens", "Tomatoes", "Cucumber"), "Wash and toss.")
        )
    }

    if (selectedRecipe == null) {
        Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF2F2F7)).padding(16.dp)) {
            Text("Recipes", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.padding(top = 16.dp)) {
                items(sampleRecipes) { recipe ->
                    Card(onClick = { selectedRecipe = recipe }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
                        Column {
                            AsyncImage(model = recipe.imageUrl, contentDescription = null, modifier = Modifier.fillMaxWidth().height(150.dp), contentScale = ContentScale.Crop)
                            Text(recipe.title, modifier = Modifier.padding(12.dp), fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    } else {
        RecipeDetail(selectedRecipe!!, onBack = { selectedRecipe = null })
    }
}

@Composable
fun RecipeDetail(recipe: Recipe, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        AsyncImage(model = recipe.imageUrl, contentDescription = null, modifier = Modifier.fillMaxWidth().height(250.dp), contentScale = ContentScale.Crop)
        Column(modifier = Modifier.padding(20.dp)) {
            Text(recipe.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("Ingredients", modifier = Modifier.padding(top = 16.dp), fontWeight = FontWeight.Bold, color = Color(0xFF007AFF))
            recipe.ingredients.forEach { Text("• $it") }
            Text("Instructions", modifier = Modifier.padding(top = 16.dp), fontWeight = FontWeight.Bold, color = Color(0xFF007AFF))
            Text(recipe.instructions)
            Button(onClick = onBack, modifier = Modifier.padding(top = 24.dp).fillMaxWidth()) { Text("Back to List") }
        }
    }
}
