package com.example.greetingapp

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

fun saveTasks(context: Context, fileName: String, tasks: List<Task>) {
    val jsonArray = JSONArray()
    tasks.forEach { task ->
        val jsonObject = JSONObject().apply {
            put("id", task.id); put("title", task.title); put("description", task.description); put("isDone", task.isDone)
        }
        jsonArray.put(jsonObject)
    }
    context.openFileOutput(fileName, Context.MODE_PRIVATE).use { it.write(jsonArray.toString().toByteArray()) }
}

fun loadTasks(context: Context, fileName: String): List<Task> {
    val file = File(context.filesDir, fileName)
    if (!file.exists()) return emptyList()
    return try {
        val jsonString = context.openFileInput(fileName).bufferedReader().use { it.readText() }
        val jsonArray = JSONArray(jsonString)
        val list = mutableListOf<Task>()
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            list.add(Task(id = obj.getLong("id"), title = obj.getString("title"), description = obj.getString("description"), isDone = obj.getBoolean("isDone")))
        }
        list
    } catch (_: Exception) { emptyList() }
}
