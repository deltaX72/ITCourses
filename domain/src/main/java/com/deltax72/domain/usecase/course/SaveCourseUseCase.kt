package com.deltax72.domain.usecase.course

import com.deltax72.domain.repository.course.CourseContract
import com.deltax72.domain.model.course.CourseModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SaveCourseUseCase(
    private val courseRepository: CourseContract.Repository
) {
    suspend operator fun invoke(
        model: CourseModel
    ) = withContext(Dispatchers.Default) {
        courseRepository.saveCourse(model)
    }
}