package com.deltax72.presentation.states

import com.deltax72.domain.model.user.UserModel
import com.deltax72.presentation.states.user.UserAuthorizationState

fun UserAuthorizationState.toDomain() = UserModel(
    email = email,
    password = password
)