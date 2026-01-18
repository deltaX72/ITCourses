package com.deltax72.domain.repository.course

import com.deltax72.domain.model.course.CourseModel

interface CourseContract {
    interface Repository {
        suspend fun getCoursesRemote(): List<CourseModel>

        suspend fun getCourse(id: Long): CourseModel

        suspend fun saveCourse(model: CourseModel)

        suspend fun selectAllCourses(): List<CourseModel>

        suspend fun getCoursesCount(id: Long): Int

        suspend fun checkCourseExist(id: Long): Boolean

        suspend fun sortCoursesByPublishDateDesc(): List<CourseModel>

        suspend fun updateCourse(model: CourseModel)
    }
}