package org.kukro.todo.repositories

import androidx.compose.runtime.mutableStateListOf
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.kukro.todo.TodoStorage
import org.kukro.todo.models.Todo
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

object TodoRepository {

    private val _todos = mutableStateListOf(
        Todo(
            id = this.generateTodoId(), title = "init", done = false
        )
    )
    val todos = _todos

    private var storage: TodoStorage? = null
    private val scope = CoroutineScope(Dispatchers.Default)

    init {
        loadTodos()
    }

    fun setStorage(storage: TodoStorage){
        this.storage = storage
    }

    private fun loadTodos() {
        scope.launch {
            val loaded = storage?.loadTodos() ?: emptyList()
            _todos.clear()
            _todos.addAll(loaded)
        }
    }

    private fun saveTodos(){
        scope.launch {
            storage?.saveTodos(_todos)
        }
    }

    private fun clearTodos(){
        scope.launch {
            storage?.clear()
        }
    }

    fun addTodo(title: String): Todo {
        val todo = Todo(
            id = this.generateTodoId(),
            title = title,
            done = false
        )
        _todos.add(todo)
        saveTodos()
        return todo
    }

    fun removeTodo(id: String) {
        val index = _todos.indexOfFirst { it.id == id }
        if (index == -1) throw Exception("Todo not found")
        _todos.removeAt(index)
        saveTodos()
    }

    fun removeTodos(idList: Set<String>) {
        idList.forEach { id ->
            val index = _todos.indexOfFirst { it.id == id }
            _todos.removeAt(index)
        }
        saveTodos()
    }

    fun updateTodo(id: String, title: String): Todo {
        val index = _todos.indexOfFirst { it.id == id }
        if (index == -1) throw Exception("Todo not found")
        _todos[index] = _todos[index].copy(title = title)
        saveTodos()
        return _todos[index]
    }

    fun toggleTodo(id: String): Todo {
        val index = _todos.indexOfFirst { it.id == id }
        if (index == -1) throw Exception("Todo not found")
        _todos[index] = _todos[index].copy(done = !_todos[index].done)
        saveTodos()
        return _todos[index]
    }

    fun getTodo(id: String): Todo? {
        return _todos.find { it.id == id }
    }

    @OptIn(ExperimentalUuidApi::class)
    private fun generateTodoId(): String {
        return Uuid.generateV4().toString()
    }
}