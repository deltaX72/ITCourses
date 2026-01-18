package com.deltax72.app.di

import com.deltax72.presentation.viewmodel.authorization.AuthorizationViewModel
import com.deltax72.presentation.viewmodel.favorites.FavoritesViewModel
import com.deltax72.presentation.viewmodel.home.HomeViewModel
import org.koin.dsl.module

val viewModelsModule = module {
    single<AuthorizationViewModel> {
        AuthorizationViewModel(
            validateUserAuthorizationUseCase = get()
        )
    }

    single<HomeViewModel> {
        HomeViewModel(
            getCoursesRemoteUseCase = get(),
            getAllCoursesLocalUseCase = get(),
            updateCourseHasLikeUseCase = get(),
            getSortedCoursesUseCase = get(),
            getCourseUseCase = get()
        )
    }

    single<FavoritesViewModel> {
        FavoritesViewModel(
            getFavoritesCoursesUseCase = get(),
            updateCourseHasLikeUseCase = get()
        )
    }
}