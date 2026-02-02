package org.kukro.todo

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import org.kukro.todo.screens.TodoListScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App() {
    Navigator(TodoListScreen()) { navigator ->
        SlideTransition(navigator)
    }
}


