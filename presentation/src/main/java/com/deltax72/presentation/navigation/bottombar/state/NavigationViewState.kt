package com.deltax72.presentation.navigation.bottombar.state

sealed class NavigationViewState {
    object Display: NavigationViewState()

    object Closed: NavigationViewState()

    object Exit: NavigationViewState()
}