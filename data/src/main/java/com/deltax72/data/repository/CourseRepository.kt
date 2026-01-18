package com.deltax72.data.repository

import com.deltax72.data.local.source.CourseLocalDataSource
import com.deltax72.data.remote.source.CourseRemoteDataSource
import com.deltax72.data.toDTO
import com.deltax72.data.toDomain
import com.deltax72.domain.repository.course.CourseContract
import com.deltax72.domain.model.course.CourseModel

class CourseRepository(
    val localDatsSource: CourseLocalDataSource,
    val remoteDataSource: CourseRemoteDataSource
): CourseContract.Repository {
    override suspend fun getCoursesRemote() =
        remoteDataSource.getCourses().courses.map {
            it.toDomain()
        }

    override suspend fun getCourse(id: Long): CourseModel =
        localDatsSource.getCourse(id).toDomain()

    override suspend fun saveCourse(model: CourseModel) =
        localDatsSource.createCourse(model.toDTO())

    override suspend fun selectAllCourses(): List<CourseModel> =
        localDatsSource.getAllCourses().map {
            it.toDomain()
        }

    override suspend fun getCoursesCount(id: Long): Int =
        localDatsSource.getCoursesCount(id)

    override suspend fun checkCourseExist(id: Long): Boolean =
        localDatsSource.checkCourseExist(id)

    override suspend fun sortCoursesByPublishDateDesc(): List<CourseModel> =
        localDatsSource.sortCoursesByPublishDateDesc().map {
            it.toDomain()
        }

    override suspend fun updateCourse(model: CourseModel) =
        localDatsSource.updateCourse(model.toDTO())
}