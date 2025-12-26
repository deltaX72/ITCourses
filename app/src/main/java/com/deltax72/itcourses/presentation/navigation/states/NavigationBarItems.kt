package com.deltax72.itcourses.presentation.navigation.states

import com.deltax72.itcourses.presentation.navigation.NavigationContract
import com.deltax72.itcourses.presentation.navigation.NavigationViewModel
import com.deltax72.itcourses.presentation.screens.Screen

sealed class NavigationBarItems(
    open val navigationViewModel: NavigationViewModel?,
    val items: List<NavigationBarItem>
) {
    object None : NavigationBarItems(null, emptyList())

    data class BottomMain(
        override val navigationViewModel: NavigationViewModel?,
    ): NavigationBarItems(
        navigationViewModel,
        items = listOf(
            NavigationBarItem.Main {
                navigationViewModel?.onEvent(
                    event = NavigationContract.Event.NavigateToBottomNavigationItem(Screen.Main)
                )
            },
            NavigationBarItem.Favorites {
//                navigationViewModel?.onEvent(
//                    event = NavigationContract.Event.NavigateToBottomNavigationItem(Screen.Favorites)
//                )
            },
            NavigationBarItem.Account {
//                navigationViewModel?.onEvent(
//                    event = NavigationContract.Event.NavigateToBottomNavigationItem(Screen.Account)
//                )
            }
        )
    )
}