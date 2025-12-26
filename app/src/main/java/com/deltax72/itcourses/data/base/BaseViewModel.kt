package com.deltax72.itcourses.data.base

import androidx.lifecycle.ViewModel
import com.deltax72.itcourses.utils.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

abstract class BaseViewModel<E: BaseContract.Event, S: BaseContract.ViewState>:
    ViewModel(),
    EventHandler<E>,
    BaseContract.ViewModel
{

    protected abstract val _state: MutableStateFlow<S>
    abstract val state: StateFlow<S>

    protected val _toastMessage: MutableStateFlow<String?> =
        MutableStateFlow(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    override fun onEvent(event: E) {
        return event.reduce(_state.value)
    }

    override fun onEvent(event: () -> E) {
        return onEvent(event())
    }

    override fun onEvent(vararg events: E) {
        events.forEach { event ->
            onEvent(event)
        }
    }

    override fun onEvent(vararg events: () -> E) {
        events.forEach { event ->
            onEvent(event)
        }
    }

    protected abstract fun E.reduce(state: S)

    fun clearToastMessage() {
        _toastMessage.update {
            null
        }
    }
}