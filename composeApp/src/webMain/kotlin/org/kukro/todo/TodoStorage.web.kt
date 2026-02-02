package org.kukro.todo

import org.kukro.todo.models.Todo

actual class TodoStorage {
    actual suspend fun saveTodos(todos: List<Todo>) {
    }

    actual suspend fun loadTodos(): List<Todo> {
        TODO("Not yet implemented")
    }

    actual suspend fun clear() {
    }
}