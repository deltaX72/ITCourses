package com.deltax72.data.remote.model

import com.deltax72.domain.model.course.CourseModel
import kotlinx.serialization.Serializable

@Serializable
data class CoursesResponse(
    val courses: List<CourseDTO>
)