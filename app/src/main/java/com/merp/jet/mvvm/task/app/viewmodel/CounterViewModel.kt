package com.merp.jet.mvvm.task.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.merp.jet.mvvm.task.app.model.CounterUIState
import com.merp.jet.mvvm.task.app.repository.CounterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CounterViewModel @Inject constructor(
    private val counterRepository: CounterRepository,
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

    fun increment() = syncCount(_uiState.value.counter + 1)
    fun decrement() = syncCount(_uiState.value.counter - 1)
    fun reset() = syncCount(0)
}