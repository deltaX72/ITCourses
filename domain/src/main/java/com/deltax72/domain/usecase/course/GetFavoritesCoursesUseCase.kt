package com.deltax72.domain.usecase.course

import com.deltax72.domain.repository.course.CourseContract
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GetFavoritesCoursesUseCase(
    private val coursesRepository: CourseContract.Repository
) {
    suspend operator fun invoke(

    ) = withContext(Dispatchers.Default) {
        coursesRepository
            .selectAllCourses()
            .filter {
                it.hasLike
            }
    }
}