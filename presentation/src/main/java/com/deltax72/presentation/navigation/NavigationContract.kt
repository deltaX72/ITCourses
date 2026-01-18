package com.deltax72.presentation.navigation

import android.content.Context
import androidx.navigation.NavHostController
import com.deltax72.presentation.ui.screen.Screen
import com.deltax72.presentation.navigation.bottombar.model.BottomNavigationItemModel
import com.deltax72.presentation.navigation.bottombar.model.BottomNavigationBarModel

interface NavigationContract {
    interface Manager {
        val context: Context?

        operator fun Event.EnterNavigation.invoke(state: State.Closed)

        operator fun Event.Exit.invoke(state: State.Display)
        operator fun Event.NavigateTo.invoke(state: State.Display)
        operator fun Event.NavigateToWithData.invoke(state: State.Display)
        operator fun Event.NavigateToWithPopUp.invoke(state: State.Display)
        operator fun Event.PopBackStack.invoke(state: State.Display)

        operator fun Event.NavigateToBottomNavigationItem.invoke(state: State.Display)
        operator fun Event.UpdateBottomNavigationBar.invoke(state: State.Display)
        operator fun Event.EnableBottomNavigationBar.invoke(state: State.Display)
        operator fun Event.DisableBottomNavigationBar.invoke(state: State.Display)
    }

    sealed interface State {
        data object Closed: State

        data object Display: State

        data object Exit: State
    }

    sealed interface Event {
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
            val selectedItem: BottomNavigationItemModel,
            val items: BottomNavigationBarModel
        ): Event

        object EnableBottomNavigationBar: Event

        object DisableBottomNavigationBar: Event
    }
}