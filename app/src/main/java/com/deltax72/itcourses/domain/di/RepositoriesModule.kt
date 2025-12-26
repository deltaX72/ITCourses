package com.deltax72.itcourses.domain.di

import com.deltax72.itcourses.data.database.models.CourseModel
import com.deltax72.itcourses.data.screens.authorization.AuthorizationRepository
import com.deltax72.itcourses.data.screens.main.MainContract
import com.deltax72.itcourses.data.screens.main.MainRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val repositoriesModule = module {
    single<AuthorizationRepository> {
        AuthorizationRepository()
    }

    single<MainRepository> {
        MainRepository(
            localDatsSource = get<CourseModel.LocalDataSource>(
                qualifier = named("course")
            ),
            remoteDataSource = get<MainContract.RemoteDataSource>(
                qualifier = named("course")
            )
        )
    }
}