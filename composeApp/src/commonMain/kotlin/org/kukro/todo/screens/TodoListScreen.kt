package org.kukro.todo.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateSetOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.kukro.todo.components.TodoItem
import org.kukro.todo.repositories.TodoRepository

class TodoListScreen : Screen {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        var isSelectionMode by remember { mutableStateOf(false) }
        val selectedIds = remember { mutableStateSetOf<String>() }

        MaterialTheme {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text(text = if (isSelectionMode) "Selected: ${selectedIds.size}" else "Todo List")
                        },
                        actions = {
                            if (isSelectionMode) {
                                IconButton(onClick = {
                                    TodoRepository.removeTodos(selectedIds)
                                    selectedIds.clear()
                                    isSelectionMode = false
                                }) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Delete"
                                    )
                                }
                            }
                        },
                        navigationIcon = {
                            if (isSelectionMode) {
                                IconButton(onClick = {
                                    isSelectionMode = false
                                    selectedIds.clear()
                                }) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "exit selection mode"
                                    )
                                }
                            }
                        }
                    )
                }, floatingActionButton = {
                    FloatingActionButton(onClick = {
                        navigator.push(AddTodoScreen())
                    }) {
                        Text("+", style = MaterialTheme.typography.titleLarge)
                    }
                }, floatingActionButtonPosition = FabPosition.End
            ) { paddingValues ->
                Box(
                    modifier = Modifier.padding(paddingValues)
                ) {
                    LazyColumn {
                        items(TodoRepository.todos) { item ->
                            TodoItem(
                                todo = item,
                                onTodoToggle = {
                                    if (!isSelectionMode) TodoRepository.toggleTodo(item.id)
                                },
                                modifier = Modifier.combinedClickable(
                                    onClick = {
                                        if (isSelectionMode) {
                                            if (!selectedIds.add(item.id)) {  // add 返回 false 表示已存在
                                                selectedIds.remove(item.id)
                                            }
                                        } else {
                                            navigator.push(EditTodoScreen(item))
                                        }
                                    },
                                    onLongClick = {
                                        isSelectionMode = true
                                        selectedIds.add(item.id)
                                    }
                                ).background(
                                    color = if (isSelectionMode && selectedIds.contains(item.id)) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.background
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}