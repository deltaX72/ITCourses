package com.deltax72.domain.usecase.course

import com.deltax72.domain.repository.course.CourseContract
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UpdateCourseHasLikeUseCase(
    private val courseRepository: CourseContract.Repository
) {
    suspend operator fun invoke(
        id: Long
    ) = withContext(Dispatchers.Default) {
        courseRepository.apply {
            if (!checkCourseExist(id)) return@apply

            getCourse(id).apply {
                updateCourse(
                    model = copy(
                        hasLike = !hasLike
                    )
                )
            }
        }
    }
}