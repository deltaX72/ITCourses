package com.deltax72.itcourses.presentation.screens.main

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.deltax72.itcourses.presentation.ui.PreviewBox
import com.deltax72.itcourses.R
import com.deltax72.itcourses.data.base.BaseScreen
import com.deltax72.itcourses.data.screens.main.MainContract
import com.deltax72.itcourses.data.screens.main.MainContract.Event
import com.deltax72.itcourses.data.screens.main.MainContract.ViewState
import com.deltax72.itcourses.data.screens.main.MainViewModel
import com.deltax72.itcourses.presentation.navigation.NavigationContract
import com.deltax72.itcourses.presentation.navigation.NavigationViewModel
import com.deltax72.itcourses.presentation.navigation.states.NavigationBarItem
import com.deltax72.itcourses.presentation.navigation.states.NavigationBarItems
import com.deltax72.itcourses.presentation.screens.main.views.MainViewDisplay
import com.deltax72.itcourses.utils.LifecycleEventHandler

@Composable
fun MainScreen(
    navigationViewModel: NavigationViewModel,
    viewModel: MainViewModel
) {
    BaseScreen<Event, ViewState>(
        navigationViewModel = navigationViewModel,
        viewModel = viewModel
    ) { lifecycleEvent, state ->
        BackHandler {
            onEvent(NavigationContract.Event.PopBackStack)
        }

        navigationViewModel.apply {
            onEvent(
                NavigationContract.Event.UpdateBottomNavigationBar(
                    selectedItem = NavigationBarItem.Main(),
                    items = NavigationBarItems.BottomMain(this)
                ),
                NavigationContract.Event.EnableBottomNavigationBar
            )
        }

        val courses by viewModel.coursesState.collectAsStateWithLifecycle()

        when (state) {
            is ViewState.Display -> {
                MainViewDisplay(
                    courses = courses,
                    onBookmarkClicked = {
                        viewModel.onEvent(Event.OnBookmarkClicked(it))
                    },
                    onFilterButtonClicked = {
                        viewModel.onEvent(Event.OnFilterButtonClicked)
                    }
                )
            }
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