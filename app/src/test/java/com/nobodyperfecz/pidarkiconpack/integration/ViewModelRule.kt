/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.integration

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.job
import kotlinx.coroutines.joinAll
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

/**
 * Waits for the view model's jobs to end. A new state arrives just before its job does, and a
 * `refresh()` in that gap is dropped as a duplicate.
 */
fun ViewModel.awaitIdle() = runBlocking {
    withTimeout(10_000) { viewModelScope.coroutineContext.job.children.toList().joinAll() }
}
