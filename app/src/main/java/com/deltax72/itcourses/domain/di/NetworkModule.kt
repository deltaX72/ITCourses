package com.deltax72.itcourses.domain.di

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

val networkModule = module {
    single<String>(
        qualifier = named("baseUrl")
    ) {
        "https://drive.usercontent.google.com/u/0/"
    }

    single<HttpLoggingInterceptor>(
        qualifier = named("httpLoggingInterceptor")
    ) {
        HttpLoggingInterceptor().also {
            it.level = HttpLoggingInterceptor.Level.BODY
        }
    }

    single<OkHttpClient>(
        qualifier = named("okHttpClient")
    ) {
        OkHttpClient
            .Builder()
            .addInterceptor(
                get<HttpLoggingInterceptor>(
                    qualifier = named("httpLoggingInterceptor")
                )
            )
            .build()
    }

    single<Moshi>(
        qualifier = named("moshi")
    ) {
        Moshi
            .Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }

    single<Retrofit>(
        qualifier = named("retrofit")
    ) {
        Retrofit.Builder()
            .client(
                get<OkHttpClient>(
                    qualifier = named("okHttpClient")
                )
            )
            .addConverterFactory(
                MoshiConverterFactory
                    .create(get<Moshi>(
                        qualifier = named("moshi")
                    )).asLenient()
            )
            .baseUrl(
                get<String>(
                    qualifier = named("baseUrl")
                )
            )
            .build()
    }
}