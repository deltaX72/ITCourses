package com.deltax72.itcourses.data.screens.authorization

import androidx.lifecycle.viewModelScope
import com.deltax72.itcourses.data.base.BaseViewModel
import com.deltax72.itcourses.data.screens.authorization.AuthorizationContract.Event
import com.deltax72.itcourses.data.screens.authorization.AuthorizationContract.ViewState
import com.deltax72.itcourses.presentation.screens.authorization.states.UserAuthorizationState
import com.deltax72.itcourses.utils.Result
import com.deltax72.itcourses.utils.isContainsCyrillicSymbols
import com.deltax72.itcourses.utils.isContainsNotCyrillicSymbols
import com.deltax72.itcourses.utils.isEmailValid
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthorizationViewModel(
    private val repository: AuthorizationContract.Repository
): BaseViewModel<Event, ViewState>(),
    AuthorizationContract.ViewModel {

    override val _state: MutableStateFlow<ViewState> =
        MutableStateFlow(ViewState.Closed)
    override val state: StateFlow<ViewState> = _state.asStateFlow()

    private val _authorizationState: MutableStateFlow<UserAuthorizationState> =
        MutableStateFlow(UserAuthorizationState())
    val authorizationState = _authorizationState.asStateFlow()

    override fun Event.reduce(
        state: ViewState
    ) {
        when (state) {
            is ViewState.Closed -> {
                when (this) {
                    is Event.EnterScreen -> this(state)
                    is Event.Display -> this(state)
                }
            }
            is ViewState.Display -> {
                when (this) {
                    is Event.ExitScreen -> this(state)
                    
                    is Event.OnEmailChanged -> this(state)
                    is Event.OnPasswordChanged -> this(state)

                    is Event.OnLoginButtonClicked -> this(state)
                }
            }
        }
    }

    override fun Event.EnterScreen.invoke(
        state: ViewState.Closed
    ) {
        viewModelScope.launch {
            _state.update {
                ViewState.Display
            }
        }
    }

    override fun Event.Display.invoke(
        state: ViewState.Closed
    ) {
        viewModelScope.launch {
            _state.update {
                ViewState.Display
            }
        }
    }

    override fun Event.ExitScreen.invoke(
        state: ViewState.Display
    ) {
        viewModelScope.launch {
            _state.update {
                ViewState.Closed
            }
        }
    }

    override fun Event.OnEmailChanged.invoke(
        state: ViewState.Display
    ) {
        viewModelScope.launch {
            _authorizationState.update {
                it.copy(
                    email = value
                )
            }
        }
    }

    override fun Event.OnPasswordChanged.invoke(
        state: ViewState.Display
    ) {
        viewModelScope.launch {
            _authorizationState.update {
                it.copy(
                    password = value
                )
            }
        }
    }

    override fun Event.OnLoginButtonClicked.invoke(
        state: ViewState.Display
    ) {
        viewModelScope.launch {
            with (_authorizationState.value) {
                if (isEmailValid(email) && password.isNotEmpty()) {
                    _state.update {
                        ViewState.Authorize
                    }
                }
            }
        }
    }
}