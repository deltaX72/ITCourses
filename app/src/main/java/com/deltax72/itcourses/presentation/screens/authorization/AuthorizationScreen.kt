package com.deltax72.itcourses.presentation.screens.authorization

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.deltax72.itcourses.data.base.BaseScreen
import com.deltax72.itcourses.data.screens.authorization.AuthorizationContract
import com.deltax72.itcourses.data.screens.authorization.AuthorizationContract.Event
import com.deltax72.itcourses.data.screens.authorization.AuthorizationContract.ViewState
import com.deltax72.itcourses.data.screens.authorization.AuthorizationViewModel
import com.deltax72.itcourses.presentation.navigation.NavigationContract
import com.deltax72.itcourses.presentation.navigation.NavigationViewModel
import com.deltax72.itcourses.presentation.screens.Screen
import com.deltax72.itcourses.presentation.screens.authorization.views.AuthorizationViewDisplay
import com.deltax72.itcourses.utils.LifecycleEventHandler
import com.deltax72.itcourses.utils.Result

@Composable
fun AuthorizationScreen(
    navigationViewModel: NavigationViewModel,
    viewModel: AuthorizationViewModel
) {
    BaseScreen<Event, ViewState>(
        navigationViewModel = navigationViewModel,
        viewModel = viewModel
    ) { lifecycleEvent, state ->
        BackHandler {
            onEvent(NavigationContract.Event.PopBackStack)
        }

        val uriHandler = LocalUriHandler.current

        val authorizationState by viewModel.authorizationState.collectAsStateWithLifecycle()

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
                onEvent(NavigationContract.Event.NavigateTo(
                    Screen.Main,
                ))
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