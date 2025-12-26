package com.deltax72.itcourses.presentation.navigation.states

sealed class NavigationBarActiveState {
    object Enabled: NavigationBarActiveState()

    object Disabled: NavigationBarActiveState()
}