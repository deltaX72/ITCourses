package com.deltax72.itcourses.domain.di

import com.deltax72.itcourses.data.database.AppDatabase
import com.deltax72.itcourses.data.database.models.CourseModel
import com.deltax72.itcourses.data.screens.main.MainContract
import org.koin.core.qualifier.named
import org.koin.dsl.module

val localDataSourceModule = module {
    single<CourseModel.LocalDataSource>(
        qualifier = named("course")
    ) {
        get<AppDatabase>().courseDataSource
    }
}