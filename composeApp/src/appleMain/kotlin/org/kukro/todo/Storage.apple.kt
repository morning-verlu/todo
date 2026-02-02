package org.kukro.todo

import kotlinx.serialization.encodeToString
import org.kukro.todo.models.Todo
import platform.Foundation.NSUserDefaults
import kotlinx.serialization.json.Json


actual class TodoStorage{
    private val userDefaults = NSUserDefaults.standardUserDefaults

    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
    }

    private companion object {
        const val KEY_TODOS = "todos"
    }

    actual suspend fun saveTodos(todos: List<Todo>) {
        val todosJson = json.encodeToString(todos)
        userDefaults.setObject(todosJson, forKey = KEY_TODOS)
    }

    actual suspend fun loadTodos(): List<Todo> {
        val todosJson = userDefaults.stringForKey(KEY_TODOS) ?: return emptyList()
        return try {
            json.decodeFromString(todosJson)
        } catch (e: Exception) {
            emptyList()
        }
    }

    actual suspend fun clear() {
        userDefaults.removeObjectForKey(KEY_TODOS)
    }
}