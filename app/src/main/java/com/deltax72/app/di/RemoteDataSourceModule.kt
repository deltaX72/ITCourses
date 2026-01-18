package com.deltax72.app.di

import com.deltax72.data.remote.source.CourseRemoteDataSource
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit

val remoteDataSourceModule = module {
    single<CourseRemoteDataSource>(
        qualifier = named("course")
    ) {
        get<Retrofit>(
            qualifier = named("retrofit")
        ).create(CourseRemoteDataSource::class.java)
    }
}