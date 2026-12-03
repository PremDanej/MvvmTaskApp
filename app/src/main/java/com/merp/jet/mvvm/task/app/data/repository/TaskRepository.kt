package com.merp.jet.mvvm.task.app.data.repository

import com.merp.jet.mvvm.task.app.data.model.Task

class TaskRepository {

    private val tasks = mutableListOf<Task>()

    private var nextId = 1

    fun getTasks(): List<Task> {
        return tasks.toList()
    }

    fun addTask(title: String): List<Task> {
        val task = Task(nextId++, title)
        tasks.add(task)
        return getTasks()
    }

    // To change task status - Completed and Not.
    fun toggleTask(id: Int): List<Task> {
        val index = tasks.indexOfFirst { it.id == id }

        // The copy() function creates a new object with the updated property without modifying the original object.
        if(index != -1){
            val task = tasks[index]
            tasks[index] = task.copy(isCompleted = !task.isCompleted)
        }
        return  getTasks()
    }

    fun deleteTask(id: Int): List<Task> {
        tasks.removeAll { it.id == id }
        return getTasks()
    }

}

