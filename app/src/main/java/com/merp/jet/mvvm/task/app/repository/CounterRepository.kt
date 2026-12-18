package com.merp.jet.mvvm.task.app.repository

import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.time.Duration.Companion.milliseconds

@Singleton
class CounterRepository @Inject constructor() {

    suspend fun getInitialCounterValue(): Int {
        delay(1000.milliseconds)
        return 0
    }

    suspend fun updateCounter(newCount: Int): Int {
        delay(500.milliseconds)
        return newCount
    }
}