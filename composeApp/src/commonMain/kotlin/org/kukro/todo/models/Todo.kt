package org.kukro.todo.models

import kotlinx.serialization.Serializable

@Serializable
data class Todo(
    val id: String,
    var title: String,
    var done: Boolean
)
