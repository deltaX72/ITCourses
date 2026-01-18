package com.deltax72.app.di

import android.content.Context
import com.deltax72.data.local.CoursesDatabase
import com.deltax72.data.local.source.CourseLocalDataSource
import org.koin.core.qualifier.named
import org.koin.dsl.module

val localDataSourceModule = module {
    single<CoursesDatabase> {
        CoursesDatabase.getDatabase(
            context = get<Context>()
        )
    }

    single<CourseLocalDataSource>(
        qualifier = named("course")
    ) {
        get<CoursesDatabase>().courseDataSource
    }
}