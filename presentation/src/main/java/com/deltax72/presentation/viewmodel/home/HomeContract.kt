package com.deltax72.presentation.viewmodel.home

import com.deltax72.presentation.viewmodel.BaseContract

interface HomeContract: BaseContract {
    interface ViewModel: BaseContract.ViewModel {

        operator fun Event.EnterScreen.invoke(state: ViewState.Closed)
        operator fun Event.Display.invoke(state: ViewState.Closed)

        operator fun Event.ExitScreen.invoke(state: ViewState.Display)

        operator fun Event.OnBookmarkClicked.invoke(state: ViewState.Display)
        operator fun Event.OnFilterButtonClicked.invoke(state: ViewState.Display)
    }

    sealed interface ViewState: BaseContract.ViewState {
        data object Closed: ViewState

        data object Display: ViewState

        data object Exit: ViewState
    }

    sealed interface Event: BaseContract.Event {
        data object EnterScreen: Event

        data object Display: Event

        data object ExitScreen: Event

        data class OnBookmarkClicked(
            val id: Long
        ): Event

        data object OnFilterButtonClicked: Event
    }
}