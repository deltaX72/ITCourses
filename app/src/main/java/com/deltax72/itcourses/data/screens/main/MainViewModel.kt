package com.deltax72.itcourses.data.screens.main

import androidx.lifecycle.viewModelScope
import com.deltax72.itcourses.data.base.BaseViewModel
import com.deltax72.itcourses.data.database.models.CourseModel
import com.deltax72.itcourses.data.screens.main.MainContract.Event
import com.deltax72.itcourses.data.screens.main.MainContract.ViewState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.collections.listOf

class MainViewModel(
    private val repository: MainContract.Repository
): BaseViewModel<Event, ViewState>(),
    MainContract.ViewModel {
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
                }
            }
            is ViewState.Display -> {
                when (this) {
                    is Event.ExitScreen -> this(state)

                    is Event.OnBookmarkClicked -> this(state)
                    is Event.OnFilterButtonClicked -> this(state)
                }
            }
        }
    }

    override fun Event.EnterScreen.invoke(
        state: ViewState.Closed
    ) {
        viewModelScope.launch {
            with (repository) {
                getCourses().courses.forEach { course ->
                    if (!isExists(course.id))
                        createCourse(course)
                }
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
            with (repository) {
                _coursesState.update {
                    selectAllCourses()
                }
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
            with (repository) {
                if (!isExists(value))
                    return@with

                val hasLike = !selectCourse(value).hasLike

                update(
                    id = value,
                    hasLike = hasLike
                )

                _coursesState.update { list ->
                    list.map {
                        if (it.id == value)
                            it.copy(
                                hasLike = hasLike
                            )
                        else it
                    }
                }
            }
        }
    }

    override fun Event.OnFilterButtonClicked.invoke(
        state: ViewState.Display
    ) {
        viewModelScope.launch {
            _coursesState.update {
                repository.sortCoursesByPublishDateDesc()
            }
        }
    }
}