package com.example.greetingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.greetingapp.ui.theme.GreetingAppTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class QuizActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingAppTheme {
                ScreenWrapper("My Quiz", onBack = { finish() }) {
                    QuizScreen()
                }
            }
        }
    }
}

class QuizViewModel : ViewModel() {
    private val _questions = listOf(
        Question("What is the process of wrapping data and methods into a single unit?", listOf("Inheritance", "Encapsulation", "Polymorphism", "Abstraction"), 1),
        Question("Which OOP principle allows a class to acquire properties of another class?", listOf("Abstraction", "Encapsulation", "Inheritance", "Overloading"), 2),
        Question("What is Polymorphism?", listOf("Many forms", "Data hiding", "Code reuse", "Strict types"), 0),
        Question("Which keyword is used to refer to the current instance of a class?", listOf("super", "self", "this", "parent"), 2),
        Question("What defines the blueprint or template for creating objects?", listOf("Method", "Class", "Interface", "Variable"), 1),
        Question("Hiding internal details and showing only functionality is called?", listOf("Abstraction", "Inheritance", "Polymorphism", "Nesting"), 0),
        Question("What is a constructor used for?", listOf("Deleting objects", "Inheriting data", "Initializing objects", "Running loops"), 2),
        Question("What is method overriding?", listOf("Same name, same params in child", "Same name, different params", "Changing variable types", "Static methods"), 0),
        Question("An interface in OOP can be described as a?", listOf("Data container", "Contract for classes", "Final class", "Memory manager"), 1),
        Question("Which is NOT a pillar of OOP?", listOf("Inheritance", "Compilation", "Encapsulation", "Polymorphism"), 1)
    )

    private val _uiState = MutableStateFlow(QuizState())
    val uiState: StateFlow<QuizState> = _uiState.asStateFlow()

    fun onOptionSelected(index: Int) {
        val currentState = _uiState.value
        if (currentState.isFinished) return

        val isCorrect = index == _questions[currentState.currentIndex].correctIndex
        val newScore = if (isCorrect) currentState.score + 1 else currentState.score
        
        if ((currentState.currentIndex + 1) < _questions.size) {
            _uiState.value = currentState.copy(
                currentIndex = currentState.currentIndex + 1,
                score = newScore
            )
        } else {
            _uiState.value = currentState.copy(
                score = newScore,
                isFinished = true
            )
        }
    }

    fun resetQuiz() {
        _uiState.value = QuizState()
    }

    fun getCurrentQuestion() = _questions[_uiState.value.currentIndex]
    fun getTotalQuestions() = _questions.size
}

data class QuizState(
    val currentIndex: Int = 0,
    val score: Int = 0,
    val isFinished: Boolean = false
)

@Composable
fun QuizScreen(viewModel: QuizViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.isFinished) {
        QuizResult(score = uiState.score, total = viewModel.getTotalQuestions()) { viewModel.resetQuiz() }
    } else {
        QuizQuestion(
            question = viewModel.getCurrentQuestion(),
            currentIdx = uiState.currentIndex,
            total = viewModel.getTotalQuestions(),
            onOptionSelected = { viewModel.onOptionSelected(it) }
        )
    }
}

@Composable
fun QuizQuestion(question: Question, currentIdx: Int, total: Int, onOptionSelected: (Int) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LinearProgressIndicator(
            progress = { (currentIdx + 1).toFloat() / total },
            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
            color = Color(0xFF007AFF)
        )
        Text("Question ${currentIdx + 1} of $total", modifier = Modifier.padding(top = 8.dp), color = Color.Gray)
        
        Spacer(modifier = Modifier.height(40.dp))
        
        Text(
            text = question.text,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            question.options.forEachIndexed { index, option ->
                Button(
                    onClick = { onOptionSelected(index) },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Black),
                    border = BorderStroke(1.dp, Color(0xFFC7C7CC))
                ) {
                    Text(option, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun QuizResult(score: Int, total: Int, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Quiz Completed!", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Your Score", fontSize = 20.sp, color = Color.Gray)
        Text("$score / $total", fontSize = 64.sp, fontWeight = FontWeight.Black, color = Color(0xFF34C759))
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(
            onClick = onRetry,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Try Again", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}
