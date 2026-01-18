package com.deltax72.domain.usecase.course

import com.deltax72.domain.repository.course.CourseContract
import com.deltax72.domain.model.course.CourseModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class GetCoursesRemoteUseCase(
    private val courseRepository: CourseContract.Repository
) {
    suspend operator fun invoke() = withContext(Dispatchers.Default) {
        with (courseRepository) {
            getCoursesRemote()
                .filter { course ->
                    !checkCourseExist(course.id)
                }
                .forEach { course ->
                    saveCourse(course)
                }

            selectAllCourses()
        }
    }
}