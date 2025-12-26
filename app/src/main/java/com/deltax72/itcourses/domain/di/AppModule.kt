package com.deltax72.itcourses.domain.di

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import com.deltax72.itcourses.data.DataStoreManager
import com.deltax72.itcourses.data.database.AppDatabase
import org.koin.dsl.module

val appModule = module {

    single<SavedStateHandle> {
        SavedStateHandle()
    }

    single<DataStoreManager> {
        DataStoreManager(
            context = get<Context>()
        )
    }

    single<AppDatabase> {
        AppDatabase.getDatabase(
            context = get<Context>()
        )
    }
}