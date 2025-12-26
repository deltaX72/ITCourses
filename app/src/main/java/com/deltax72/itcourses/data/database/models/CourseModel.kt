package com.deltax72.itcourses.data.database.models

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.serialization.Serializable

@Entity(
    tableName = "course_table"
)
@Serializable
data class CourseModel(
    @PrimaryKey
    val id: Long = -1,
    val title: String = "",
    val text: String = "",
    val price: String = "",
    val rate: String = "",
    val startDate: String = "",
    val hasLike: Boolean = false,
    val publishDate: String = ""
) {
    @Dao
    interface LocalDataSource {
        @Insert
        suspend fun createCourse(model: CourseModel)

        @Query("select * from course_table")
        suspend fun selectAllCourses(): List<CourseModel>

        @Query("select * from course_table where `id` = :id")
        suspend fun selectCourse(id: Long): CourseModel

        @Query("select count(*) from course_table where `id` = :id limit 1")
        suspend fun isExists(id: Long): Int

        @Query("select * from course_table order by publishDate desc")
        suspend fun sortCoursesByPublishDateDesc(): List<CourseModel>

        @Query("update course_table set `hasLike` = :hasLike where `id` = :id")
        suspend fun update(id: Long, hasLike: Boolean)
    }
}