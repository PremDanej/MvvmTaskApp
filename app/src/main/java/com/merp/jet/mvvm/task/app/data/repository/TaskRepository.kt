package com.merp.jet.mvvm.task.app.data.repository

import com.merp.jet.mvvm.task.app.data.dao.TaskDao
import com.merp.jet.mvvm.task.app.data.model.Task
import kotlinx.coroutines.flow.Flow

class TaskRepository(
    private val taskDao: TaskDao,
) {

    // Observe all task
    val allTasks: Flow<List<Task>> = taskDao.getAllTasks()

    // Add task
    suspend fun addTask(title: String) {
        val task = Task(title = title.trim())
        taskDao.addTask(task)
    }

    // Toggle task
    suspend fun toggleTask(id: Int) {
        taskDao.toggleTask(taskId = id)
    }

    suspend fun deleteTask(id: Int) {
        taskDao.deleteTask(taskId = id)
    }
}

