package org.kukro.todo

import org.kukro.todo.models.Todo

expect class TodoStorage {
    suspend fun saveTodos(todos: List<Todo>)
    suspend fun loadTodos(): List<Todo>
    suspend fun clear()
}