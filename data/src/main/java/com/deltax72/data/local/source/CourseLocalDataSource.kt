package com.deltax72.data.local.source

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.deltax72.data.local.entity.CourseEntity

@Dao
interface CourseLocalDataSource {
    @Insert
    suspend fun createCourse(model: CourseEntity)

    @Query("select * from course_table")
    suspend fun getAllCourses(): List<CourseEntity>

    @Query("select * from course_table where `id` = :id")
    suspend fun getCourse(id: Long): CourseEntity

    @Query("select count(*) from course_table where `id` = :id")
    suspend fun getCoursesCount(id: Long): Int

    @Query("select exists (select * from course_table where `id` = :id)")
    suspend fun checkCourseExist(id: Long): Boolean

    @Query("select * from course_table order by publishDate desc")
    suspend fun sortCoursesByPublishDateDesc(): List<CourseEntity>

    @Update
    suspend fun updateCourse(model: CourseEntity)

    @Update
    suspend fun updateCourses(vararg model: CourseEntity): Int
}