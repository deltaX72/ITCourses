package com.deltax72.itcourses.presentation.screens

sealed class Screen(
    val route: String
) {
    interface ScreenData

    data object NoScreenData: ScreenData

    data object None: Screen("none_screen")

    data object Authorization: Screen("authorization_screen")

    data object Main: Screen("main_screen")

    data object Favorites: Screen("favorites_screen")

    data object Account: Screen("account_screen")
}