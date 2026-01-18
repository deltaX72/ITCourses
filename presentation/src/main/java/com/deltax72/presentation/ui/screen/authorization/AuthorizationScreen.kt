package com.deltax72.presentation.ui.screen.authorization

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalUriHandler
import com.deltax72.presentation.ui.screen.Screen
import com.deltax72.presentation.viewmodel.authorization.AuthorizationContract.*
import com.deltax72.presentation.viewmodel.authorization.AuthorizationViewModel
import com.deltax72.presentation.navigation.NavigationContract.Event.*
import com.deltax72.presentation.navigation.NavigationManager
import com.deltax72.presentation.util.BaseScreen
import com.deltax72.presentation.util.LifecycleEventHandler

@Composable
fun AuthorizationScreen(
    navigationManager: NavigationManager,
    viewModel: AuthorizationViewModel
) {
    BaseScreen<Event, ViewState>(
        navigationManager = navigationManager,
        viewModel = viewModel
    ) { lifecycleEvent, state ->
        BackHandler {
            onEvent(PopBackStack)
        }

        val uriHandler = LocalUriHandler.current

        when (state) {
            is ViewState.Display -> {
                AuthorizationViewDisplay(
                    onEmailValueChanged = {
                        viewModel.onEvent(Event.OnEmailChanged(it))
                    },
                    onPasswordValueChanged = {
                        viewModel.onEvent(Event.OnPasswordChanged(it))
                    },
                    onLoginButtonClicked = {
                        viewModel.onEvent(Event.OnLoginButtonClicked)
                    },
                    onVKLoginButtonClicked = {
                        uriHandler.openUri("https://vk.com")
                    },
                    onOKLoginButtonClicked = {
                        uriHandler.openUri("https://ok.ru")
                    }
                )
            }
            is ViewState.Authorize -> {
                onEvent(
                    NavigateTo(
                        Screen.Home,
                    )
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