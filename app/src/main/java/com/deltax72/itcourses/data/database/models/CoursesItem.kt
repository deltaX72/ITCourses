package com.deltax72.itcourses.data.database.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.deltax72.itcourses.data.database.Converters
import kotlinx.serialization.Serializable

@Entity(
    tableName = "courses_item_table"
)
@Serializable
@TypeConverters(Converters::class)
data class CoursesItem(
    @PrimaryKey
    @ColumnInfo("courses")
    val courses: List<CourseModel> = emptyList()
) {

}