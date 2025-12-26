package com.deltax72.itcourses.presentation.navigation.states

import com.deltax72.itcourses.R
import com.deltax72.itcourses.presentation.screens.Screen

sealed class NavigationBarItem(
    open val title: String = "",
    open val icon: Int? = null,
    open val screen: Screen = Screen.None,
    open val onEvent: () -> Unit = {}
) {
    object None: NavigationBarItem()

    data class Main(
        override val title: String = "Главная",
        override val icon: Int? = R.drawable.ic_house,
        override val screen: Screen = Screen.Main,
        override val onEvent: () -> Unit = {}
    ): NavigationBarItem(
        title = title,
        icon = icon,
        screen = screen,
        onEvent = onEvent
    )

    data class Favorites(
        override val title: String = "Избранное",
        override val icon: Int? = R.drawable.ic_bookmark,
        override val screen: Screen = Screen.Favorites,
        override val onEvent: () -> Unit = {}
    ): NavigationBarItem(
        title = title,
        icon = icon,
        screen = screen,
        onEvent = onEvent
    )

    data class Account(
        override val title: String = "Аккаунт",
        override val icon: Int? = R.drawable.ic_person,
        override val screen: Screen = Screen.Account,
        override val onEvent: () -> Unit = {}
    ): NavigationBarItem(
        title = title,
        icon = icon,
        screen = screen,
        onEvent = onEvent
    )
}