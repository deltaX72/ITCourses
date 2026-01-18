package com.deltax72.app

import android.app.Application
import com.deltax72.app.di.localDataSourceModule
import com.deltax72.app.di.networkModule
import com.deltax72.app.di.remoteDataSourceModule
import com.deltax72.app.di.repositoriesModule
import com.deltax72.app.di.useCasesModule
import com.deltax72.app.di.viewModelsModule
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
                viewModelsModule,
                repositoriesModule,
                localDataSourceModule,
                remoteDataSourceModule,
                networkModule,
                useCasesModule
            )
        }
    }
}