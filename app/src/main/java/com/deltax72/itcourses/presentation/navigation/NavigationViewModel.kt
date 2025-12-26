package com.deltax72.itcourses.presentation.navigation

import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import com.deltax72.itcourses.data.base.BaseViewModel
import com.deltax72.itcourses.presentation.navigation.NavigationContract.Event
import com.deltax72.itcourses.presentation.navigation.NavigationContract.ViewState
import com.deltax72.itcourses.presentation.navigation.states.BottomNavigationState
import com.deltax72.itcourses.presentation.navigation.states.NavigationBarActiveState
import com.deltax72.itcourses.presentation.navigation.states.NavigationBarItem
import com.deltax72.itcourses.presentation.navigation.states.NavigationBarItems
import com.deltax72.itcourses.utils.navigateWithPopUp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NavigationViewModel:
    BaseViewModel<Event, ViewState>(),
    NavigationContract.ViewModel
{
    override val _state: MutableStateFlow<ViewState> =
        MutableStateFlow(ViewState.Closed)
    override val state = _state.asStateFlow()

    private val _rootNavController: MutableStateFlow<NavHostController?> =
        MutableStateFlow(null)

    private val _bottomActiveState: MutableStateFlow<NavigationBarActiveState> =
        MutableStateFlow(NavigationBarActiveState.Disabled)
    private val _bottomItemsState: MutableStateFlow<NavigationBarItems> =
        MutableStateFlow(NavigationBarItems.None)
    private val _bottomSelectedItemState: MutableStateFlow<NavigationBarItem> =
        MutableStateFlow(NavigationBarItem.None)

    val bottomState = combine(
        _bottomActiveState,
        _bottomItemsState,
        _bottomSelectedItemState
    ) { active, items, selected ->
        BottomNavigationState(
            activeState = active,
            items = items,
            selectedItem = selected
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), BottomNavigationState())

    override fun Event.reduce(state: ViewState) {
        when (state) {
            is ViewState.Closed -> {
                when (this) {
                    is Event.EnterNavigation -> this(state)
                }
            }
            is ViewState.Display -> {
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
                }
            }
            is ViewState.Exit -> {

            }
        }
    }

    override fun Event.EnterNavigation.invoke(state: ViewState.Closed) {
        _rootNavController.update {
            rootNavController
        }

        _state.update {
            ViewState.Display
        }
    }

    override fun Event.Exit.invoke(state: ViewState.Display) {
        viewModelScope.launch {
            _state.update {
                ViewState.Exit
            }
        }
    }

    override fun Event.NavigateTo.invoke(state: ViewState.Display) {
        _rootNavController.value?.navigate(screen.route)
    }

    override fun Event.NavigateToWithData.invoke(state: ViewState.Display) {
        _rootNavController.value?.navigate(data)
    }

    override fun Event.NavigateToWithPopUp.invoke(state: ViewState.Display) {
        _rootNavController.value?.navigateWithPopUp(
            navigateTo = navigateTo.route,
            popUpTo = popUpTo.route,
            saveState = true
        )
    }

    override fun Event.PopBackStack.invoke(state: ViewState.Display) {
        with (_rootNavController.value!!) {
            popBackStack()
        }
    }

    override fun Event.EnableBottomNavigationBar.invoke(
        state: ViewState.Display
    ) {
        _bottomActiveState.update {
            NavigationBarActiveState.Enabled
        }
    }

    override fun Event.DisableBottomNavigationBar.invoke(
        state: ViewState.Display
    ) {
        _bottomActiveState.update {
            NavigationBarActiveState.Disabled
        }
    }

    override fun Event.NavigateToBottomNavigationItem.invoke(
        state: ViewState.Display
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
        state: ViewState.Display
    ) {
        _bottomItemsState.update {
            items
        }
        _bottomSelectedItemState.update {
            selectedItem
        }
    }
}