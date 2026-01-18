package com.deltax72.presentation.ui.screen

import com.deltax72.presentation.R

sealed class Screen(
    val route: String
) {
    interface ScreenData

    data object NoScreenData: ScreenData

    data object None: Screen(route = R.string.screen_name_none.toString())

    data object Authorization: Screen(route = R.string.screen_name_authorization.toString())

    data object Home: Screen(route = R.string.screen_name_home.toString())

    data object Favorites: Screen(route = R.string.screen_name_favorites.toString())

    data object Account: Screen(route = R.string.screen_name_account.toString())
}