package com.deltax72.presentation.ui.screen.favorites

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.deltax72.presentation.navigation.NavigationContract.Event.EnableBottomNavigationBar
import com.deltax72.presentation.navigation.NavigationContract.Event.PopBackStack
import com.deltax72.presentation.navigation.NavigationContract.Event.UpdateBottomNavigationBar
import com.deltax72.presentation.navigation.NavigationManager
import com.deltax72.presentation.navigation.bottombar.model.BottomNavigationItemModel
import com.deltax72.presentation.navigation.bottombar.model.BottomNavigationBarModel
import com.deltax72.presentation.util.BaseScreen
import com.deltax72.presentation.util.LifecycleEventHandler
import com.deltax72.presentation.viewmodel.favorites.FavoritesContract.Event
import com.deltax72.presentation.viewmodel.favorites.FavoritesContract.ViewState
import com.deltax72.presentation.viewmodel.favorites.FavoritesViewModel

@Composable
fun FavoritesScreen(
    navigationManager: NavigationManager,
    viewModel: FavoritesViewModel
) {
    BaseScreen<Event, ViewState>(
        navigationManager = navigationManager,
        viewModel = viewModel
    ) { lifecycleEvent, state ->
        BackHandler {
            onEvent(PopBackStack)
        }

        onEvent(
            UpdateBottomNavigationBar(
                selectedItem = BottomNavigationItemModel.Favorites(
                    navigationManager = this
                ),
                items = BottomNavigationBarModel.BottomMainModel(
                    navigationManager = this
                )
            ),
            EnableBottomNavigationBar
        )

        when (state) {
            is ViewState.Display -> {
                FavoritesViewDisplay(
                    coursesStateFlow = viewModel.coursesState,
                    onBookmarkClicked = {
                        viewModel.onEvent(Event.OnBookmarkClicked(it))
                    }
                )
            }
            else -> {}
        }

        LifecycleEventHandler(
            lifecycleEvent = lifecycleEvent,
            onCreate = {
                viewModel.onEvent(Event.EnterScreen)
            },
            onResume = {
                viewModel.onEvent(Event.Display)
            },
            onStop = {
                viewModel.onEvent(Event.ExitScreen)
            }
        )
    }
}