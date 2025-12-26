package com.deltax72.itcourses.data.screens.main

import com.deltax72.itcourses.data.database.models.CourseModel

class MainRepository(
    val localDatsSource: CourseModel.LocalDataSource,
    val remoteDataSource: MainContract.RemoteDataSource
): MainContract.Repository {

    override suspend fun getCourses() =
        remoteDataSource.getCourses()

    override suspend fun createCourse(model: CourseModel) =
        localDatsSource.createCourse(model)

    override suspend fun selectAllCourses(): List<CourseModel> =
        localDatsSource.selectAllCourses()

    override suspend fun selectCourse(id: Long): CourseModel =
        localDatsSource.selectCourse(id)

    override suspend fun isExists(id: Long): Boolean =
        localDatsSource.isExists(id) == 1

    override suspend fun sortCoursesByPublishDateDesc(): List<CourseModel> =
        localDatsSource.sortCoursesByPublishDateDesc()

    override suspend fun update(id: Long, hasLike: Boolean) =
        localDatsSource.update(id, hasLike)
}