package com.deltax72.presentation.viewmodel.authorization

import androidx.lifecycle.viewModelScope
import com.deltax72.domain.usecase.user.ValidateUserAuthorizationUseCase
import com.deltax72.presentation.viewmodel.BaseViewModel
import com.deltax72.presentation.states.user.UserAuthorizationState
import com.deltax72.presentation.states.toDomain
import com.deltax72.presentation.viewmodel.authorization.AuthorizationContract.Event
import com.deltax72.presentation.viewmodel.authorization.AuthorizationContract.ViewModel
import com.deltax72.presentation.viewmodel.authorization.AuthorizationContract.ViewState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthorizationViewModel(
    private val validateUserAuthorizationUseCase: ValidateUserAuthorizationUseCase
): BaseViewModel<Event, ViewState>(),
    ViewModel {

    override val _state: MutableStateFlow<ViewState> =
        MutableStateFlow(ViewState.Closed)
    override val state: StateFlow<ViewState> = _state.asStateFlow()

    private val _authorizationState: MutableStateFlow<UserAuthorizationState> =
        MutableStateFlow(UserAuthorizationState())

    override fun Event.reduce(
        state: ViewState
    ) {
        when (state) {
            is ViewState.Closed -> {
                when (this) {
                    is Event.EnterScreen -> this(state)
                    is Event.Display -> this(state)
                    else -> {}
                }
            }
            is ViewState.Display -> {
                when (this) {
                    is Event.ExitScreen -> this(state)

                    is Event.OnEmailChanged -> this(state)
                    is Event.OnPasswordChanged -> this(state)

                    is Event.OnLoginButtonClicked -> this(state)
                    else -> {}
                }
            }
            else -> {}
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
                if (validateUserAuthorizationUseCase(toDomain())) {
                    _state.update {
                        ViewState.Authorize
                    }
                }
            }
        }
    }
}