package com.nobodyperfecz.darkiconpack.integration

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.withTimeout
import org.junit.rules.TestWatcher
import org.junit.runner.Description

/**
 * Runs `viewModelScope` without a real main looper. The repositories still use `Dispatchers.IO`.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class ViewModelRule : TestWatcher() {
    override fun starting(description: Description) =
        Dispatchers.setMain(UnconfinedTestDispatcher())

    override fun finished(description: Description) = Dispatchers.resetMain()
}

/** The first value matching [predicate], which arrives from a background thread. */
fun <T> Flow<T>.await(predicate: (T) -> Boolean): T = runBlocking {
    withTimeout(10_000) { first(predicate) }
}
