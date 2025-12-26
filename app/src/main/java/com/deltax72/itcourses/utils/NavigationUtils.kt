package com.deltax72.itcourses.utils

import androidx.navigation.NavHostController

fun NavHostController.navigateWithPopUp(
    popUpTo: String,
    navigateTo: String,
    inclusive: Boolean = false,
    saveState: Boolean = false
) {
    navigate(navigateTo) {
        this.popUpTo(popUpTo) {
            this.inclusive = inclusive
            this.saveState = saveState
        }
    }
}