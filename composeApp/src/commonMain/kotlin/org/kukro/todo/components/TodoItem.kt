package org.kukro.todo.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.kukro.todo.models.Todo

@Composable
fun TodoItem(
    todo: Todo,
    onTodoToggle: (id: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = todo.done, onCheckedChange = { onTodoToggle(todo.id) })
        Text(
            text = todo.title,
            style = MaterialTheme.typography.titleMedium,
            color = if (todo.done) {
                Color.Gray.copy(alpha = 0.5f)
            } else {
                Color.Black
            },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TodoItemPreview() {
    MaterialTheme {
        Column {
            Row {
                TodoItem(
                    todo = Todo(id = "uuid1", title = "测试待办", done = false),
                    onTodoToggle = { }
                )
            }
            Row {
                TodoItem(
                    todo = Todo(id = "uuid2", title = "已完成待办", done = true),
                    onTodoToggle = {},
                )
            }
        }
    }
}