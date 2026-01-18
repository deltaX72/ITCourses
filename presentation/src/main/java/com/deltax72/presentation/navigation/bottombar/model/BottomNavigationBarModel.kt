package com.deltax72.presentation.navigation.bottombar.model

import android.content.Context
import com.deltax72.presentation.navigation.NavigationContract.Event
import com.deltax72.presentation.navigation.NavigationContract.Manager
import com.deltax72.presentation.navigation.NavigationManager
import com.deltax72.presentation.ui.screen.Screen

sealed class BottomNavigationBarModel(
    open val navigationManager: Manager?,
    open val items: List<BottomNavigationItemModel>
) {
    data class None(
        override val navigationManager: Manager? = null,
        override val items: List<BottomNavigationItemModel> = emptyList()
    ) : BottomNavigationBarModel(
        navigationManager = navigationManager,
        items = items
    )

    data class BottomMainModel(
        override val navigationManager: NavigationManager,
        override val items: List<BottomNavigationItemModel> = listOf(
            BottomNavigationItemModel.Home(
                navigationManager = navigationManager
            ) {
                navigationManager.onEvent(
                    event = Event.NavigateToBottomNavigationItem(Screen.Home)
                )
            },
            BottomNavigationItemModel.Favorites(
                navigationManager = navigationManager
            ) {
                navigationManager.onEvent(
                    event = Event.NavigateToBottomNavigationItem(Screen.Favorites)
                )
            },
            BottomNavigationItemModel.Account(
                navigationManager = navigationManager
            ) {
                navigationManager.onEvent(
                    event = Event.NavigateToBottomNavigationItem(Screen.Account)
                )
            },
        )
    ): BottomNavigationBarModel(
        navigationManager = navigationManager,
        items = items
    )
}