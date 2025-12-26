package com.deltax72.itcourses.presentation.navigation.states

data class BottomNavigationState(
    val activeState: NavigationBarActiveState = NavigationBarActiveState.Disabled,
    val items: NavigationBarItems = NavigationBarItems.None,
    val selectedItem: NavigationBarItem = NavigationBarItem.None
)