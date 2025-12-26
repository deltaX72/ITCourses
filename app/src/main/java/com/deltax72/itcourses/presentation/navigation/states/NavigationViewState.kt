package com.deltax72.itcourses.presentation.navigation.states

sealed class NavigationViewState {
    object Display: NavigationViewState()

    object Closed: NavigationViewState()

    object Exit: NavigationViewState()
}