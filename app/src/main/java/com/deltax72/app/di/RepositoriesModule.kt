package com.deltax72.app.di

import com.deltax72.data.local.source.CourseLocalDataSource
import com.deltax72.data.remote.source.CourseRemoteDataSource
import com.deltax72.data.repository.CourseRepository
import com.deltax72.domain.repository.course.CourseContract
import org.koin.core.qualifier.named
import org.koin.dsl.module

val repositoriesModule = module {
    single<CourseContract.Repository> {
        CourseRepository(
            localDatsSource = get<CourseLocalDataSource>(
                qualifier = named("course")
            ),
            remoteDataSource = get<CourseRemoteDataSource>(
                qualifier = named("course")
            )
        )
    }
}