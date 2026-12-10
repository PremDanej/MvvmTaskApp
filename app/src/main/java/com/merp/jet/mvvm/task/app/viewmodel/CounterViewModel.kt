package com.merp.jet.mvvm.task.app.viewmodel

import androidx.lifecycle.ViewModel
import com.merp.jet.mvvm.task.app.model.CounterUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CounterViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CounterUIState())
    val uiState = _uiState.asStateFlow()

    fun increment() {
        _uiState.update { currentState -> currentState.copy(counter = currentState.counter + 1) }
    }

    fun decrement() {
        _uiState.update { currentState -> currentState.copy(counter = currentState.counter - 1) }
    }

    fun reset() {
        _uiState.update { currentState -> currentState.copy(counter = 0) }
    }
}