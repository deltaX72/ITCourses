package com.deltax72.presentation.ui.screen.home

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.deltax72.presentation.navigation.bottombar.model.BottomNavigationItemModel
import com.deltax72.presentation.navigation.bottombar.model.BottomNavigationBarModel
import com.deltax72.presentation.viewmodel.home.HomeContract.Event
import com.deltax72.presentation.viewmodel.home.HomeContract.ViewState
import com.deltax72.presentation.viewmodel.home.HomeViewModel
import com.deltax72.presentation.navigation.NavigationContract.Event.*
import com.deltax72.presentation.navigation.NavigationManager
import com.deltax72.presentation.util.BaseScreen
import com.deltax72.presentation.util.LifecycleEventHandler

@Composable
fun HomeScreen(
    navigationManager: NavigationManager,
    viewModel: HomeViewModel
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
                selectedItem = BottomNavigationItemModel.Home(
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
                HomeViewDisplay(
                    coursesStateFlow = viewModel.coursesState,
                    onBookmarkClicked = {
                        viewModel.onEvent(Event.OnBookmarkClicked(it))
                    },
                    onFilterButtonClicked = {
                        viewModel.onEvent(Event.OnFilterButtonClicked)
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