package com.deltax72.domain.usecase.user

import com.deltax72.domain.model.user.UserModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ValidateUserAuthorizationUseCase {
    suspend operator fun invoke(
        model: UserModel
    ) = withContext(Dispatchers.Default) {
        with (model) {
            val isEmailValid = email.isNotEmpty() &&
                    "\\b[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}\\b".toRegex() in email &&
                    "[а-яА-Я]+".toRegex() !in email
            val isPasswordValid = password.isNotEmpty()

            return@with isEmailValid && isPasswordValid
        }
    }
}