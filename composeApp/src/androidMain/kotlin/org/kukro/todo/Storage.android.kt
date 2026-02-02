package org.kukro.todo

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.kukro.todo.models.Todo

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "todo_datastore")

actual class TodoStorage(private val context: Context) {
    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
    }

    private companion object {
        val KEY_TODOS = stringPreferencesKey("todos")
    }

    actual suspend fun saveTodos(todos: List<Todo>) {
        val todoJson = json.encodeToString(todos)
        context.dataStore.edit { preferences ->
            preferences[KEY_TODOS] = todoJson
        }
    }

    actual suspend fun loadTodos(): List<Todo> {
        val todoJson = context.dataStore.data.map { preferences ->
            preferences[KEY_TODOS]
        }.first()

        return if (todoJson != null) {
            try {
                json.decodeFromString(todoJson)
            } catch (e: Exception) {
                emptyList()
            }
        } else {
            emptyList()
        }
    }

    actual suspend fun clear() {
        context.dataStore.edit { preferences ->
            preferences.remove(KEY_TODOS)
        }
    }
}