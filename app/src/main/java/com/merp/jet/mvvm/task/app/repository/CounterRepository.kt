package com.merp.jet.mvvm.task.app.repository

import kotlinx.coroutines.delay

class CounterRepository {

    suspend fun getInitialCounterValue(): Int {
        delay(1000)
        return 10
    }

    suspend fun updateCounter(newCount: Int): Int {
        delay(500)
        return newCount
    }
}