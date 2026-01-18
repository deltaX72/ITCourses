package com.deltax72.app.di

import com.deltax72.domain.usecase.course.CheckCourseExistUseCase
import com.deltax72.domain.usecase.course.GetAllCoursesLocalUseCase
import com.deltax72.domain.usecase.course.GetCourseLocalUseCase
import com.deltax72.domain.usecase.course.GetCoursesRemoteUseCase
import com.deltax72.domain.usecase.course.GetFavoritesCoursesUseCase
import com.deltax72.domain.usecase.course.GetSortedCoursesUseCase
import com.deltax72.domain.usecase.course.SaveCourseUseCase
import com.deltax72.domain.usecase.course.UpdateCourseHasLikeUseCase
import com.deltax72.domain.usecase.course.UpdateCourseUseCase
import com.deltax72.domain.usecase.user.ValidateUserAuthorizationUseCase
import org.koin.dsl.module

val useCasesModule = module {
    factory<CheckCourseExistUseCase> {
        CheckCourseExistUseCase(
            courseRepository = get()
        )
    }

    factory<GetAllCoursesLocalUseCase> {
        GetAllCoursesLocalUseCase(
            courseRepository = get()
        )
    }

    factory<GetCourseLocalUseCase> {
        GetCourseLocalUseCase(
            courseRepository = get()
        )
    }

    factory<GetCoursesRemoteUseCase> {
        GetCoursesRemoteUseCase(
            courseRepository = get()
        )
    }

    factory<GetSortedCoursesUseCase> {
        GetSortedCoursesUseCase(
            courseRepository = get()
        )
    }

    factory<SaveCourseUseCase> {
        SaveCourseUseCase(
            courseRepository = get()
        )
    }

    factory<UpdateCourseHasLikeUseCase> {
        UpdateCourseHasLikeUseCase(
            courseRepository = get()
        )
    }

    factory<UpdateCourseUseCase> {
        UpdateCourseUseCase(
            courseRepository = get()
        )
    }

    factory<ValidateUserAuthorizationUseCase> {
        ValidateUserAuthorizationUseCase(

        )
    }

    factory<GetFavoritesCoursesUseCase> {
        GetFavoritesCoursesUseCase(
            coursesRepository = get()
        )
    }
}