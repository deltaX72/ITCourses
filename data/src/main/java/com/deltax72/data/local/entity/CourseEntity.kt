package com.deltax72.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.deltax72.domain.model.course.CourseModel

@Entity(
    tableName = "course_table"
)
data class CourseEntity(
    @PrimaryKey
    val id: Long = -1,
    val title: String = "",
    val text: String = "",
    val price: String = "",
    val rate: String = "",
    val startDate: String = "",
    val hasLike: Boolean = false,
    val publishDate: String = "",
)