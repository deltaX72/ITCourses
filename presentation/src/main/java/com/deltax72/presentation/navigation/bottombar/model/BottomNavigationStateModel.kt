package com.deltax72.presentation.navigation.bottombar.model

import com.deltax72.presentation.navigation.bottombar.state.NavigationBarActiveState

data class BottomNavigationStateModel(
    val activeState: NavigationBarActiveState = NavigationBarActiveState.Disabled,
    val items: BottomNavigationBarModel = BottomNavigationBarModel.None(),
    val selectedItem: BottomNavigationItemModel = BottomNavigationItemModel.None()
)