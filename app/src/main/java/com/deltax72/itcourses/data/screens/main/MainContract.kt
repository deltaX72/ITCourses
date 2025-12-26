package com.deltax72.itcourses.data.screens.main

import com.deltax72.itcourses.data.base.BaseContract
import com.deltax72.itcourses.data.database.models.CourseModel
import com.deltax72.itcourses.data.database.models.CoursesItem
import retrofit2.http.GET

interface MainContract: BaseContract {

    interface Repository: BaseContract.Repository {
        suspend fun getCourses(): CoursesItem

        suspend fun createCourse(model: CourseModel)

        suspend fun selectAllCourses(): List<CourseModel>

        suspend fun selectCourse(id: Long): CourseModel

        suspend fun isExists(id: Long): Boolean

        suspend fun sortCoursesByPublishDateDesc(): List<CourseModel>

        suspend fun update(id: Long, hasLike: Boolean)
    }

    interface ViewModel: BaseContract.ViewModel {

        operator fun Event.EnterScreen.invoke(state: ViewState.Closed)
        operator fun Event.Display.invoke(state: ViewState.Closed)

        operator fun Event.ExitScreen.invoke(state: ViewState.Display)

        operator fun Event.OnBookmarkClicked.invoke(state: ViewState.Display)
        operator fun Event.OnFilterButtonClicked.invoke(state: ViewState.Display)
    }

    interface ViewState: BaseContract.ViewState {
        data object Closed: ViewState

        data object Display: ViewState

        data object Exit: ViewState
    }

    interface Event: BaseContract.Event {
        data object EnterScreen: Event

        data object Display: Event

        data object ExitScreen: Event

        data object OnSortButtonClicked: Event

        data class OnBookmarkClicked(
            val value: Long
        ): Event

        data object OnFilterButtonClicked: Event
    }

    interface RemoteDataSource {
        @GET("uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download/")
        suspend fun getCourses(): CoursesItem
    }
}