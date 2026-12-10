package com.merp.jet.mvvm.task.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.merp.jet.mvvm.task.app.model.CounterUIState
import com.merp.jet.mvvm.task.app.repository.CounterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CounterViewModel(
    private val counterRepository: CounterRepository = CounterRepository(),
) : ViewModel() {

    private val _uiState = MutableStateFlow(CounterUIState(isLoading = true))
    val uiState = _uiState.asStateFlow()

    init {
        getInitialCounterValue()
    }

    private fun getInitialCounterValue() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val startingCounter = counterRepository.getInitialCounterValue()
            _uiState.update { it.copy(counter = startingCounter, isLoading = false) }
        }
    }

    private fun syncCount(newCounter: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val saveCount = counterRepository.updateCounter(newCounter)
            _uiState.update { it.copy(counter = saveCount, isLoading = false) }
        }
    }

    fun increment() {
        val incrementCounter = _uiState.value.counter + 1
        syncCount(incrementCounter)
    }

    fun decrement() {
        val decrementCounter = _uiState.value.counter - 1
        syncCount(decrementCounter)
    }

    fun reset() {
        syncCount(0)
    }
}