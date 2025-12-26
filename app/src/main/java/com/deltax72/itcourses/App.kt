package com.deltax72.itcourses

import android.app.Application
import com.deltax72.itcourses.domain.di.appModule
import com.deltax72.itcourses.domain.di.localDataSourceModule
import com.deltax72.itcourses.domain.di.networkModule
import com.deltax72.itcourses.domain.di.remoteDataSourceModule
import com.deltax72.itcourses.domain.di.repositoriesModule
import com.deltax72.itcourses.domain.di.viewModelsModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class App: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@App)

            modules(
                appModule,
                viewModelsModule,
                repositoriesModule,
                localDataSourceModule,
                remoteDataSourceModule,
                networkModule
            )
        }
    }
}