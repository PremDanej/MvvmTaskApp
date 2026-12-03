package com.merp.jet.mvvm.task.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.merp.jet.mvvm.task.app.data.model.Task
import com.merp.jet.mvvm.task.app.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class TaskUiState(
    val tasks: List<Task> = emptyList(),
)

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    // Store current UI State
    // When state changes, observers recieve the updated value.
    private val _uiState = MutableStateFlow(TaskUiState())

    // read only version of the State of UI.
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    init {
        loadTasks()
    }

    private fun loadTasks() {
        _uiState.value = TaskUiState(
            tasks = repository.getTasks()
        )
    }

    fun addTask(title: String) {
        if (title.isBlank() || title.isEmpty()) return
        val updatedTasks = repository.addTask(title.trim())
        _uiState.value = TaskUiState(tasks = updatedTasks)
    }

    fun toggleTask(id: Int) {
        val updatedTasks = repository.toggleTask(id)
        _uiState.value = TaskUiState(tasks = updatedTasks)
    }

    fun deleteTask(id: Int) {
        val updatedTasks = repository.deleteTask(id)
        _uiState.value = TaskUiState(tasks = updatedTasks)
    }

    companion object {
        val Factory = object : ViewModelProvider.Factory{
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if(modelClass.isAssignableFrom(TaskViewModel::class.java)){
                    @Suppress("UNCHECKED_CAST")
                    return TaskViewModel(TaskRepository()) as T
                }
                throw IllegalArgumentException("Unknown Viewmodel Class")
            }
        }
    }
}