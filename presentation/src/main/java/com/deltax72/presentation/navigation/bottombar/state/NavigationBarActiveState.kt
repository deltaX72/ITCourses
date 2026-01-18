package com.deltax72.presentation.navigation.bottombar.state

sealed class NavigationBarActiveState {
    object Enabled: NavigationBarActiveState()

    object Disabled: NavigationBarActiveState()
}