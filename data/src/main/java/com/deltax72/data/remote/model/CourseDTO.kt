package com.deltax72.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class CourseDTO(
    val id: Long,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: String,
    val hasLike: Boolean,
    val publishDate: String,
)