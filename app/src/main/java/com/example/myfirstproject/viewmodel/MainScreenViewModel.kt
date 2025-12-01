package com.example.myfirstproject.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstproject.Dispatcher
import com.example.myfirstproject.Exceptions
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlin.math.roundToInt
import kotlin.random.Random

class MainScreenViewModel: ViewModel() {
    private val _state = MutableStateFlow(UiState())

    val state = _state.asStateFlow()

    private var activeJob: Job? = null

    fun updateCoroutineCount(count: Float) {
        val newCount = (count / 5).roundToInt() * 5
        _state.value = _state.value.copy(coroutineCount = newCount)
    }

    fun updateSelectedDispatcher(dispatcher: Dispatcher) {
        _state.value = _state.value.copy(selectedDispatcher = dispatcher)
    }

    fun setSequentialMode(enabled: Boolean) {
        _state.value = _state.value.copy(
            isSequential = enabled,
            isParallel = !enabled
        )
    }

    fun setParallelMode(enabled: Boolean) {
        _state.value = _state.value.copy(
            isParallel = enabled,
            isSequential = !enabled
        )
    }

    fun setLazyMode(enabled: Boolean) {
        _state.value = _state.value.copy(
            isLazy = enabled
        )
    }

    fun setLoading(isLoading: Boolean) {
        _state.value = _state.value.copy(isLoading = isLoading)
    }

    fun startCoroutines() {
        val previousJob = activeJob

        _state.value = _state.value.copy(
            isLoading = true,
            showCancelButton = true
        )

        activeJob = viewModelScope.launch {
            previousJob?.apply {
                cancel()
                join()
            }

            try {
                if (state.value.isSequential) {
                    startSequentialCoroutines()
                } else {
                    startParallelСoroutines()
                }
            } finally {
                _state.value = _state.value.copy(
                    isLoading = false,
                    showCancelButton = false
                )
                activeJob = null
            }
        }
    }

    fun cancelCoroutines() {
        activeJob?.cancel()
        _state.value = _state.value.copy(
            isLoading = false,
            showCancelButton = false,
            completedCoroutines = 0
        )
        activeJob = null
    }

    private suspend fun startSequentialCoroutines() = coroutineScope {
        val dispatcher = state.value.selectedDispatcher.toCoroutineDispatcher()

        for (i in 1..state.value.coroutineCount) {
            val job = launch(dispatcher) {
                try {
                    heavyWork(i)
                } catch (e: Exception) {
                    handleException(e)
                }
            }
            job.join()
            _state.value = _state.value.copy(completedCoroutines = i)
        }
        _state.value = _state.value.copy(completedCoroutines = 0)

    }

    private suspend fun startParallelСoroutines() = coroutineScope {
        val dispatcher = state.value.selectedDispatcher.toCoroutineDispatcher()
        val jobs = mutableListOf<Job>()

        var completed = 0

        for (i in 1..state.value.coroutineCount) {
            val job = if (state.value.isLazy) {
                launch(dispatcher, start = CoroutineStart.LAZY) {
                    try {
                        heavyWork(i)
                        synchronized(this){
                            completed++
                        }
                        _state.value = _state.value.copy(completedCoroutines = completed)
                    } catch (e: Exception) {
                        handleException(e)
                    }
                }
            } else {
                launch(dispatcher) {
                    try {
                        heavyWork(i)
                        synchronized(this) {
                            completed++
                        }
                        _state.value = _state.value.copy(completedCoroutines = completed)
                        Log.d("ViewModel", "${i}")
                    } catch (e: Exception) {
                        handleException(e)
                    }
                }
            }
            jobs.add(job)
        }
        if (state.value.isLazy) {
            jobs.forEach { it.start() }
        }

        jobs.joinAll()
        _state.value = _state.value.copy(completedCoroutines = 0)


    }


    private val _uiEvents = MutableSharedFlow<UiEvent>()
    val uiEvents = _uiEvents.asSharedFlow()


    private suspend fun heavyWork(index: Int) {
        val delayTime = (1000L..10000L).random()
        delay(delayTime)

        if (delayTime >= 7000 && Random.nextFloat() < 0.3f) {
            throwRandomException()
        }
    }

    private fun throwRandomException() {
        when (Random.nextInt(1, 4)) {
            1 -> throw Exceptions.ToastException()
            2 -> throw Exceptions.SnackbarException()
            3 -> throw Exceptions.ResetException()
        }
    }

    private suspend fun handleException(exception: Exception) {
        when (exception) {
            is Exceptions.ToastException -> {
                _uiEvents.emit(UiEvent.ShowToast("${exception.message}"))
            }

            is Exceptions.SnackbarException -> {
                _uiEvents.emit(UiEvent.ShowSnackbar("${exception.message}"))
            }

            is Exceptions.ResetException -> {
                resetSettings()
                _uiEvents.emit(UiEvent.ResetSettings)
            }

            else -> {
                _uiEvents.emit(UiEvent.ShowToast("${exception.message}"))
            }
        }
    }

    private fun resetSettings() {
        _state.value = _state.value.copy(
            coroutineCount = 10,
            selectedDispatcher = Dispatcher.DEFAULT,
            isSequential = true,
            isParallel = false,
            isLazy = false
        )
    }

}


sealed class UiEvent {
    data class ShowToast(val message: String) : UiEvent()
    data class ShowSnackbar(val message: String) : UiEvent()
    object ResetSettings : UiEvent()
}

data class UiState(
    val coroutineCount: Int = 10,
    val selectedDispatcher: Dispatcher = Dispatcher.DEFAULT,
    val isSequential: Boolean = true,
    val isParallel: Boolean = false,
    val isLazy: Boolean = false,
    val isLoading: Boolean = false,
    val showCancelButton: Boolean = false,
    val completedCoroutines: Int = 0
)



