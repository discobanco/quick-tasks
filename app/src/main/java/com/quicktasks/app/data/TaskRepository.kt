package com.quicktasks.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.taskDataStore: DataStore<Preferences> by preferencesDataStore(name = "tasks")

class TaskRepository(private val context: Context) {

    private val tasksKey = stringPreferencesKey("tasks_json")

    val tasks: Flow<List<Task>> = context.taskDataStore.data.map { preferences ->
        decodeTasks(preferences[tasksKey].orEmpty())
    }

    suspend fun addTask(title: String) {
        val trimmed = title.trim()
        if (trimmed.isEmpty()) return

        context.taskDataStore.edit { preferences ->
            val current = decodeTasks(preferences[tasksKey].orEmpty())
            val updated = current + Task(
                id = System.currentTimeMillis().toString(),
                title = trimmed,
            )
            preferences[tasksKey] = encodeTasks(updated)
        }
    }

    suspend fun toggleTask(id: String) {
        context.taskDataStore.edit { preferences ->
            val updated = decodeTasks(preferences[tasksKey].orEmpty()).map { task ->
                if (task.id == id) task.copy(isDone = !task.isDone) else task
            }
            preferences[tasksKey] = encodeTasks(updated)
        }
    }

    suspend fun deleteTask(id: String) {
        context.taskDataStore.edit { preferences ->
            val updated = decodeTasks(preferences[tasksKey].orEmpty()).filterNot { it.id == id }
            preferences[tasksKey] = encodeTasks(updated)
        }
    }

    suspend fun clearCompleted() {
        context.taskDataStore.edit { preferences ->
            val updated = decodeTasks(preferences[tasksKey].orEmpty()).filterNot { it.isDone }
            preferences[tasksKey] = encodeTasks(updated)
        }
    }

    private fun encodeTasks(tasks: List<Task>): String {
        val array = JSONArray()
        tasks.forEach { task ->
            array.put(
                JSONObject()
                    .put("id", task.id)
                    .put("title", task.title)
                    .put("isDone", task.isDone)
            )
        }
        return array.toString()
    }

    private fun decodeTasks(raw: String): List<Task> {
        if (raw.isBlank()) return emptyList()

        return try {
            val array = JSONArray(raw)
            buildList {
                for (index in 0 until array.length()) {
                    val item = array.getJSONObject(index)
                    add(
                        Task(
                            id = item.getString("id"),
                            title = item.getString("title"),
                            isDone = item.getBoolean("isDone"),
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }
}
