package com.deltax72.domain.model.course

data class CourseModel(
    val id: Long = -1,
    val title: String = "",
    val text: String = "",
    val price: String = "",
    val rate: String = "",
    val startDate: String = "",
    val hasLike: Boolean = false,
    val publishDate: String = ""
)