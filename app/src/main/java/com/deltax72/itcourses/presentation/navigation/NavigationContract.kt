package com.deltax72.itcourses.presentation.navigation

import androidx.navigation.NavHostController
import com.deltax72.itcourses.presentation.screens.Screen
import com.deltax72.itcourses.data.base.BaseContract
import com.deltax72.itcourses.presentation.navigation.states.NavigationBarItem
import com.deltax72.itcourses.presentation.navigation.states.NavigationBarItems

interface NavigationContract: BaseContract {

    interface Repository: BaseContract.Repository

    interface ViewModel: BaseContract.ViewModel {
        operator fun Event.EnterNavigation.invoke(state: ViewState.Closed)

        operator fun Event.Exit.invoke(state: ViewState.Display)
        operator fun Event.NavigateTo.invoke(state: ViewState.Display)
        operator fun Event.NavigateToWithData.invoke(state: ViewState.Display)
        operator fun Event.NavigateToWithPopUp.invoke(state: ViewState.Display)
        operator fun Event.PopBackStack.invoke(state: ViewState.Display)

        operator fun Event.NavigateToBottomNavigationItem.invoke(state: ViewState.Display)
        operator fun Event.UpdateBottomNavigationBar.invoke(state: ViewState.Display)
        operator fun Event.EnableBottomNavigationBar.invoke(state: ViewState.Display)
        operator fun Event.DisableBottomNavigationBar.invoke(state: ViewState.Display)
    }

    interface ViewState: BaseContract.ViewState {
        data object Closed: ViewState

        data object Display: ViewState

        data object Exit: ViewState
    }

    interface Event: BaseContract.Event {

        data class EnterNavigation(
            val rootNavController: NavHostController
        ) : Event

        data object Exit : Event

        data class NavigateTo(
            val screen: Screen
        ) : Event

        data class NavigateToWithPopUp(
            val navigateTo: Screen,
            val popUpTo: Screen
        ) : Event

        data class NavigateToWithData(
            val data: Screen.ScreenData
        ) : Event

        data object PopBackStack : Event

        data class NavigateToBottomNavigationItem(
            val navigateTo: Screen
        ): Event

        data class UpdateBottomNavigationBar(
            val selectedItem: NavigationBarItem,
            val items: NavigationBarItems
        ): Event

        object EnableBottomNavigationBar: Event

        object DisableBottomNavigationBar: Event
    }
}