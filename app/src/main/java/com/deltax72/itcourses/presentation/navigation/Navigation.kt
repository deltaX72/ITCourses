package com.deltax72.itcourses.presentation.navigation

import android.app.Activity
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.deltax72.itcourses.data.screens.authorization.AuthorizationViewModel
import com.deltax72.itcourses.data.screens.main.MainViewModel
import com.deltax72.itcourses.presentation.navigation.NavigationContract.Event
import com.deltax72.itcourses.presentation.navigation.NavigationContract.ViewState
import com.deltax72.itcourses.presentation.navigation.views.BottomNavigationBarView
import com.deltax72.itcourses.presentation.screens.Screen
import com.deltax72.itcourses.presentation.screens.authorization.AuthorizationScreen
import com.deltax72.itcourses.presentation.screens.main.MainScreen
import org.koin.androidx.compose.koinViewModel

@Composable
fun Navigation(
    navigationViewModel: NavigationViewModel
) {
    val rootNavController = rememberNavController()

    val state by navigationViewModel.state.collectAsStateWithLifecycle()

    val bottomState by navigationViewModel.bottomState.collectAsStateWithLifecycle()

    val activity = (LocalContext.current) as Activity

    Scaffold(
        bottomBar = {
            BottomNavigationBarView(
                state = bottomState,
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        when (state) {
            is ViewState.Display -> {
                NavHost(
                    navController = rootNavController,
                    startDestination = Screen.Authorization.route,
                    enterTransition = {
                        EnterTransition.None
                    },
                    exitTransition = {
                        ExitTransition.None
                    },
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable(
                        route = Screen.Authorization.route
                    ) {
                        val viewModel = koinViewModel<AuthorizationViewModel>()

                        AuthorizationScreen(
                            navigationViewModel = navigationViewModel,
                            viewModel = viewModel
                        )
                    }

                    composable(
                        route = Screen.Main.route
                    ) {
                        val viewModel = koinViewModel<MainViewModel>()

                        MainScreen(
                            navigationViewModel = navigationViewModel,
                            viewModel = viewModel
                        )
                    }
                }
            }

            is ViewState.Exit -> {
                activity.finish()
            }
        }
    }

    LaunchedEffect(Unit) {
        navigationViewModel.onEvent(
            Event.EnterNavigation(
                rootNavController = rootNavController
            )
        )
    }
}