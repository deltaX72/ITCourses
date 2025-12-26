package com.deltax72.itcourses.domain.di

import com.deltax72.itcourses.data.screens.main.MainContract
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit

val remoteDataSourceModule = module {
    single<MainContract.RemoteDataSource>(
        qualifier = named("course")
    ) {
        get<Retrofit>(
            qualifier = named("retrofit")
        ).create(MainContract.RemoteDataSource::class.java)
    }
}