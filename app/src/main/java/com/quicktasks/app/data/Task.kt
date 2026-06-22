package com.quicktasks.app.data

data class Task(
    val id: String,
    val title: String,
    val isDone: Boolean = false,
)
