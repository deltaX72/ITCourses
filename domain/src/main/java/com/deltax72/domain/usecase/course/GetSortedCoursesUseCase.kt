package com.deltax72.domain.usecase.course

import com.deltax72.domain.repository.course.CourseContract
import com.deltax72.domain.model.course.CourseModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GetSortedCoursesUseCase(
    val courseRepository: CourseContract.Repository
) {
    suspend operator fun invoke() = withContext(Dispatchers.Default) {
        courseRepository
            .selectAllCourses()
            .sortedBy { course ->
                course.publishDate
            }
    }
}