package com.deltax72.itcourses.data.screens.authorization

import com.deltax72.itcourses.data.base.BaseContract

interface AuthorizationContract: BaseContract {
    interface Repository: BaseContract.Repository {

    }

    interface ViewModel: BaseContract.ViewModel {
        operator fun Event.EnterScreen.invoke(state: ViewState.Closed)
        operator fun Event.Display.invoke(state: ViewState.Closed)

        operator fun Event.ExitScreen.invoke(state: ViewState.Display)
        operator fun Event.OnEmailChanged.invoke(state: ViewState.Display)
        operator fun Event.OnPasswordChanged.invoke(state: ViewState.Display)
        operator fun Event.OnLoginButtonClicked.invoke(state: ViewState.Display)
    }

    interface ViewState: BaseContract.ViewState {
        data object Closed: ViewState

        data object Display: ViewState

        data object Exit: ViewState

        data object Authorize: ViewState
    }

    interface Event: BaseContract.Event {
        data object EnterScreen: Event

        data object Display: Event

        data object ExitScreen: Event

        data class OnEmailChanged(
            val value: String,
        ): Event

        data class OnPasswordChanged(
            val value: String,
        ): Event

        data object OnLoginButtonClicked: Event
    }
}