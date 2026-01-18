package com.deltax72.data.remote.source

import com.deltax72.data.remote.model.CoursesResponse
import retrofit2.http.GET

interface CourseRemoteDataSource {
    @GET("uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download/")
    suspend fun getCourses(): CoursesResponse
}