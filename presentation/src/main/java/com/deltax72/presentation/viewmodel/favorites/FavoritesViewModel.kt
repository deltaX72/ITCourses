package com.deltax72.presentation.viewmodel.favorites

import androidx.lifecycle.viewModelScope
import com.deltax72.domain.model.course.CourseModel
import com.deltax72.domain.usecase.course.GetFavoritesCoursesUseCase
import com.deltax72.domain.usecase.course.UpdateCourseHasLikeUseCase
import com.deltax72.presentation.viewmodel.BaseViewModel
import com.deltax72.presentation.viewmodel.favorites.FavoritesContract.Event
import com.deltax72.presentation.viewmodel.favorites.FavoritesContract.ViewModel
import com.deltax72.presentation.viewmodel.favorites.FavoritesContract.ViewState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FavoritesViewModel(
    val getFavoritesCoursesUseCase: GetFavoritesCoursesUseCase,
    val updateCourseHasLikeUseCase: UpdateCourseHasLikeUseCase
): BaseViewModel<Event, ViewState>(),
    ViewModel
{
    override val _state: MutableStateFlow<ViewState> =
        MutableStateFlow(ViewState.Closed)
    override val state: StateFlow<ViewState> = _state.asStateFlow()

    private val _coursesState: MutableStateFlow<List<CourseModel>> =
        MutableStateFlow(mutableListOf())
    val coursesState = _coursesState.asStateFlow()

    override fun Event.reduce(state: ViewState) {
        when (state) {
            is ViewState.Closed -> {
                when (this) {
                    is Event.EnterScreen -> this(state)
                    is Event.Display -> this(state)
                    else -> {}
                }
            }
            is ViewState.Display -> {
                when (this) {
                    is Event.ExitScreen -> this(state)

                    is Event.OnBookmarkClicked -> this(state)

                    else -> {}
                }
            }
            else -> {}
        }
    }

    override fun Event.EnterScreen.invoke(
        state: ViewState.Closed
    ) {
        viewModelScope.launch {
            _state.update {
                ViewState.Display
            }
        }
    }

    override fun Event.Display.invoke(
        state: ViewState.Closed
    ) {
        viewModelScope.launch {
            _coursesState.update {
                getFavoritesCoursesUseCase()
            }
            _state.update {
                ViewState.Display
            }
        }
    }

    override fun Event.ExitScreen.invoke(
        state: ViewState.Display
    ) {
        viewModelScope.launch {
            _state.update {
                ViewState.Closed
            }
        }
    }

    override fun Event.OnBookmarkClicked.invoke(
        state: ViewState.Display
    ) {
        viewModelScope.launch {
            updateCourseHasLikeUseCase(id = id)

            _coursesState.update {
                getFavoritesCoursesUseCase()
            }
        }
    }
}