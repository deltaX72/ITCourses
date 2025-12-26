package com.deltax72.itcourses.domain.di

import com.deltax72.itcourses.data.screens.authorization.AuthorizationRepository
import com.deltax72.itcourses.data.screens.authorization.AuthorizationViewModel
import com.deltax72.itcourses.data.screens.main.MainRepository
import com.deltax72.itcourses.data.screens.main.MainViewModel
import com.deltax72.itcourses.presentation.navigation.NavigationViewModel
import org.koin.dsl.module

val viewModelsModule = module {
    factory<NavigationViewModel> {
        NavigationViewModel(

        )
    }

    factory<AuthorizationViewModel> {
        AuthorizationViewModel(
            repository = get<AuthorizationRepository>()
        )
    }

    factory<MainViewModel> {
        MainViewModel(
            repository = get<MainRepository>()
        )
    }
}