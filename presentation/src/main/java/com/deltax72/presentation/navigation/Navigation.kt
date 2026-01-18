package com.deltax72.presentation.navigation

import android.app.Activity
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.deltax72.presentation.ui.screen.Screen
import com.deltax72.presentation.viewmodel.authorization.AuthorizationViewModel
import com.deltax72.presentation.viewmodel.home.HomeViewModel
import com.deltax72.presentation.navigation.NavigationContract.Event
import com.deltax72.presentation.navigation.NavigationContract.State
import com.deltax72.presentation.navigation.bottombar.BottomNavigationBarView
import com.deltax72.presentation.navigation.NavigationManager
import com.deltax72.presentation.ui.screen.authorization.AuthorizationScreen
import com.deltax72.presentation.ui.screen.favorites.FavoritesScreen
import com.deltax72.presentation.ui.screen.home.HomeScreen
import com.deltax72.presentation.viewmodel.favorites.FavoritesViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun Navigation() {
    val context = LocalContext.current

    val navigation = remember {
        NavigationManager(
            context = context
        )
    }

    val rootNavController = rememberNavController()

    val state by navigation.state.collectAsStateWithLifecycle()

    val bottomState by navigation.bottomState.collectAsStateWithLifecycle()

    val activity = context as Activity

    Scaffold(
        bottomBar = {
            BottomNavigationBarView(
                state = bottomState,
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        when (state) {
            is State.Display -> {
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
                            navigationManager = navigation,
                            viewModel = viewModel
                        )
                    }

                    composable(
                        route = Screen.Home.route
                    ) {
                        val viewModel = koinViewModel<HomeViewModel>()

                        HomeScreen(
                            navigationManager = navigation,
                            viewModel = viewModel
                        )
                    }

                    composable(
                        route = Screen.Favorites.route
                    ) {
                        val viewModel = koinViewModel<FavoritesViewModel>()

                        FavoritesScreen(
                            navigationManager = navigation,
                            viewModel = viewModel
                        )
                    }

                    composable(
                        route = Screen.Account.route
                    ) {

                    }
                }
            }

            is State.Exit -> {
                activity.finish()
            }

            else -> {}
        }
    }

    LaunchedEffect(Unit) {
        navigation.onEvent(
            Event.EnterNavigation(
                rootNavController = rootNavController
            )
        )
    }
}