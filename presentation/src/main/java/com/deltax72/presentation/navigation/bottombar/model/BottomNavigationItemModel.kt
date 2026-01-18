package com.deltax72.presentation.navigation.bottombar.model

import com.deltax72.presentation.R
import com.deltax72.presentation.navigation.NavigationContract
import com.deltax72.presentation.ui.screen.Screen

sealed class BottomNavigationItemModel(
    open val navigationManager: NavigationContract.Manager?,
    open val title: String,
    open val icon: Int?,
    open val screen: Screen,
    open val onEvent: () -> Unit
) {
    data class None(
        override val navigationManager: NavigationContract.Manager? = null,
        override val title: String = "",
        override val icon: Int? = null,
        override val screen: Screen = Screen.None,
        override val onEvent: () -> Unit = {}
    ): BottomNavigationItemModel(
        navigationManager = navigationManager,
        title = title,
        icon = icon,
        screen = screen,
        onEvent = onEvent
    )

    data class Home(
        override val navigationManager: NavigationContract.Manager,
        override val title: String = navigationManager
            .context
            ?.getString(R.string.bottom_navigation_bar_item_home)!!,
        override val icon: Int? = R.drawable.ic_house,
        override val screen: Screen = Screen.Home,
        override val onEvent: () -> Unit = {}
    ): BottomNavigationItemModel(
        navigationManager = navigationManager,
        title = title,
        icon = icon,
        screen = screen,
        onEvent = onEvent
    )

    data class Favorites(
        override val navigationManager: NavigationContract.Manager,
        override val title: String = navigationManager
            .context
            ?.getString(R.string.bottom_navigation_bar_item_favorites)!!,
        override val icon: Int? = R.drawable.ic_bookmark,
        override val screen: Screen = Screen.Favorites,
        override val onEvent: () -> Unit = {}
    ): BottomNavigationItemModel(
        navigationManager = navigationManager,
        title = title,
        icon = icon,
        screen = screen,
        onEvent = onEvent
    )

    data class Account(
        override val navigationManager: NavigationContract.Manager,
        override val title: String = navigationManager
            .context
            ?.getString(R.string.bottom_navigation_bar_item_account)!!,
        override val icon: Int? = R.drawable.ic_person,
        override val screen: Screen = Screen.Account,
        override val onEvent: () -> Unit = {}
    ): BottomNavigationItemModel(
        navigationManager = navigationManager,
        title = title,
        icon = icon,
        screen = screen,
        onEvent = onEvent
    )
}