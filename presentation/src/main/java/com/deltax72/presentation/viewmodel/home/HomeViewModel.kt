package com.deltax72.presentation.viewmodel.home

import androidx.lifecycle.viewModelScope
import com.deltax72.domain.model.course.CourseModel
import com.deltax72.domain.usecase.course.GetAllCoursesLocalUseCase
import com.deltax72.domain.usecase.course.GetCourseLocalUseCase
import com.deltax72.domain.usecase.course.GetCoursesRemoteUseCase
import com.deltax72.domain.usecase.course.GetSortedCoursesUseCase
import com.deltax72.domain.usecase.course.UpdateCourseHasLikeUseCase
import com.deltax72.presentation.viewmodel.BaseViewModel
import com.deltax72.presentation.viewmodel.home.HomeContract.Event
import com.deltax72.presentation.viewmodel.home.HomeContract.ViewModel
import com.deltax72.presentation.viewmodel.home.HomeContract.ViewState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    val getCoursesRemoteUseCase: GetCoursesRemoteUseCase,
    val getAllCoursesLocalUseCase: GetAllCoursesLocalUseCase,
    val updateCourseHasLikeUseCase: UpdateCourseHasLikeUseCase,
    val getSortedCoursesUseCase: GetSortedCoursesUseCase,
    val getCourseUseCase: GetCourseLocalUseCase
): BaseViewModel<Event, ViewState>(),
    ViewModel {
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
                    is Event.OnFilterButtonClicked -> this(state)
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
            _coursesState.update {
                getCoursesRemoteUseCase()
            }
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
                getAllCoursesLocalUseCase()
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
                it.map { course ->
                    if (course.id == id)
                        getCourseUseCase(id = id)
                    else
                        course
                }
            }
        }
    }

    override fun Event.OnFilterButtonClicked.invoke(
        state: ViewState.Display
    ) {
        viewModelScope.launch {
            _coursesState.update {
                getSortedCoursesUseCase()
            }
        }
    }
}