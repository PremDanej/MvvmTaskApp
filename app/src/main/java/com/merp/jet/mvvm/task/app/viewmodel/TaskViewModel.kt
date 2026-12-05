package com.merp.jet.mvvm.task.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.merp.jet.mvvm.task.app.data.model.Task
import com.merp.jet.mvvm.task.app.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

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
        viewModelScope.launch {
            repository.allTasks.collect { tasks ->
                _uiState.value = TaskUiState(tasks = tasks)
            }
        }
    }

    fun addTask(title: String) {
        if (title.isBlank() || title.isEmpty()) return
        viewModelScope.launch {
            repository.addTask(title.trim())
        }
    }

    fun toggleTask(id: Int) {
        viewModelScope.launch { repository.toggleTask(id) }
    }

    fun deleteTask(id: Int) {
        viewModelScope.launch { repository.deleteTask(id) }
    }

}

class TaskViewModelFactory(
    private val repository: TaskRepository,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}