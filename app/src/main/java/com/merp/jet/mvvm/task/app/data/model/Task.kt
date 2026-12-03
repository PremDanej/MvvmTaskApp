package com.merp.jet.mvvm.task.app.data.model

data class Task(
    val id: Int,
    val title: String,
    val isCompleted: Boolean = false
)