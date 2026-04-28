package com.example.greetingapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.greetingapp.ui.theme.GreetingAppTheme

class TodoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingAppTheme {
                ScreenWrapper("Todo Memo", onBack = { finish() }) {
                    TodoMemoScreen()
                }
            }
        }
    }
}

@Composable
fun TodoMemoScreen() {
    val context = LocalContext.current
    val fileName = "tasks.json"
    var tasks by remember { mutableStateOf(listOf<Task>()) }
    var newTaskTitle by remember { mutableStateOf("") }
    var newTaskDesc by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { tasks = loadTasks(context, fileName) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F2F7))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("MY MEMO APP", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
        Text("Please enter the text below", color = Color.Gray, modifier = Modifier.padding(bottom = 16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                TextField(value = newTaskTitle, onValueChange = { newTaskTitle = it }, placeholder = { Text("Task Title") }, modifier = Modifier.fillMaxWidth())
                TextField(value = newTaskDesc, onValueChange = { newTaskDesc = it }, placeholder = { Text("Description") }, modifier = Modifier.fillMaxWidth())
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                if (newTaskTitle.isNotBlank()) {
                    val newList = tasks + Task(title = newTaskTitle, description = newTaskDesc)
                    tasks = newList
                    saveTasks(context, fileName, newList)
                    Toast.makeText(context, "Saved tasks to JSON", Toast.LENGTH_SHORT).show()
                    newTaskTitle = ""
                    newTaskDesc = ""
                }
            }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007AFF))) { Text("SAVE") }
            
            Button(onClick = { tasks = loadTasks(context, fileName) }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5856D6))) { Text("LOAD") }
            
            Button(onClick = { newTaskTitle = ""; newTaskDesc = "" }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9500))) { Text("CLEAR") }
        }

        LazyColumn(modifier = Modifier.weight(1f).padding(top = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(tasks) { task ->
                TaskItem(task, onToggle = {
                    val newList = tasks.map { if (it.id == task.id) it.copy(isDone = !it.isDone) else it }
                    tasks = newList
                    saveTasks(context, fileName, newList)
                }) {
                    val newList = tasks.filter { it.id != task.id }
                    tasks = newList
                    saveTasks(context, fileName, newList)
                }
            }
        }
    }
}

@Composable
fun TaskItem(task: Task, onToggle: () -> Unit, onDelete: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = task.isDone, onCheckedChange = { onToggle() })
            Column(modifier = Modifier.weight(1f).padding(start = 8.dp)) {
                Text(task.title, fontWeight = FontWeight.Bold, textDecoration = if (task.isDone) TextDecoration.LineThrough else null)
                if (task.description.isNotBlank()) Text(task.description, fontSize = 12.sp, color = Color.Gray)
            }
            IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red) }
        }
    }
}
