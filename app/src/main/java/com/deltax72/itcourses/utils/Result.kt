package com.deltax72.itcourses.utils

sealed class Result {
    class Success <T> (
        val value: T? = null
    ): Result()

    data class Failure (
        val value: String
    ): Result()
}