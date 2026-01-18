package com.deltax72.presentation.navigation

import android.content.Context
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import com.deltax72.presentation.navigation.NavigationContract.Event
import com.deltax72.presentation.navigation.NavigationContract.Manager
import com.deltax72.presentation.navigation.NavigationContract.State
import com.deltax72.presentation.navigation.bottombar.model.BottomNavigationStateModel
import com.deltax72.presentation.navigation.bottombar.state.NavigationBarActiveState
import com.deltax72.presentation.viewmodel.EventHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NavigationManager(
    override val context: Context?
):
    Manager,
    EventHandler<Event>
{
    private val _state: MutableStateFlow<State> =
        MutableStateFlow(State.Closed)
    val state = _state.asStateFlow()

    private val _rootNavController: MutableStateFlow<NavHostController?> =
        MutableStateFlow(null)

    private val _bottomState: MutableStateFlow<BottomNavigationStateModel> =
        MutableStateFlow(BottomNavigationStateModel())

    val bottomState = _bottomState.asStateFlow()

    fun Event.reduce(
        state: State
    ) {
        when (state) {
            is State.Closed -> {
                when (this) {
                    is Event.EnterNavigation -> this(state)
                    else -> {}
                }
            }
            is State.Display -> {
                when (this) {
                    is Event.NavigateTo -> this(state)
                    is Event.NavigateToWithPopUp -> this(state)
                    is Event.NavigateToWithData -> this(state)
                    is Event.PopBackStack -> this(state)
                    is Event.Exit -> this(state)

                    is Event.NavigateToBottomNavigationItem -> this(state)
                    is Event.UpdateBottomNavigationBar -> this(state)

                    is Event.EnableBottomNavigationBar -> this(state)
                    is Event.DisableBottomNavigationBar -> this(state)
                    else -> {}
                }
            }
            is State.Exit -> {

            }
        }
    }

    override fun Event.EnterNavigation.invoke(
        state: State.Closed
    ) {
        _rootNavController.update {
            rootNavController
        }

        _state.update {
            State.Display
        }
    }

    override fun Event.Exit.invoke(
        state: State.Display
    ) {
        _state.update {
            State.Exit
        }
    }

    override fun Event.NavigateTo.invoke(
        state: State.Display
    ) {
        _rootNavController.value?.navigate(screen.route)
    }

    override fun Event.NavigateToWithData.invoke(
        state: State.Display
    ) {
        _rootNavController.value?.navigate(data)
    }

    override fun Event.NavigateToWithPopUp.invoke(
        state: State.Display
    ) {
        _rootNavController.value?.navigateWithPopUp(
            navigateTo = navigateTo.route,
            popUpTo = popUpTo.route,
            saveState = true
        )
    }

    override fun Event.PopBackStack.invoke(
        state: State.Display
    ) {
        with (_rootNavController.value!!) {
            popBackStack()
        }
    }

    override fun Event.EnableBottomNavigationBar.invoke(
        state: State.Display
    ) {
        _bottomState.update {
            it.copy(
                activeState = NavigationBarActiveState.Enabled
            )
        }
    }

    override fun Event.DisableBottomNavigationBar.invoke(
        state: State.Display
    ) {
        _bottomState.update {
            it.copy(
                activeState = NavigationBarActiveState.Disabled
            )
        }
    }

    override fun Event.NavigateToBottomNavigationItem.invoke(
        state: State.Display
    ) {
        with (_rootNavController.value!!) {
            navigate(navigateTo.route) {
                graph.findStartDestination().id.let { route ->
                    popUpTo(route) {
                        saveState = true
                    }
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    override fun Event.UpdateBottomNavigationBar.invoke(
        state: State.Display
    ) {
        _bottomState.update {
            it.copy(
                items = items,
                selectedItem = selectedItem
            )
        }
    }

    override fun onEvent(
        event: Event
    ) {
        event.reduce(_state.value)
    }

    override fun onEvent(
        event: () -> Event
    ) {
        onEvent(event())
    }

    override fun onEvent(
        vararg events: Event
    ) {
        events.forEach { event ->
            onEvent(event)
        }
    }

    override fun onEvent(
        vararg events: () -> Event
    ) {
        events.forEach { event ->
            onEvent(event())
        }
    }
}