package com.deltax72.itcourses.presentation.screens.authorization.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.byValue
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.itcourses.presentation.screens.authorization.states.UserAuthorizationState
import com.deltax72.itcourses.presentation.ui.PreviewBox
import com.deltax72.itcourses.utils.PasswordOutputTransformation

@Composable
fun LoginFormView(
    modifier: Modifier = Modifier,
    onEmailValueChanged: (String) -> Unit = {},
    onPasswordValueChanged: (String) -> Unit = {},
) {
    Column(
        modifier = modifier
    ) {
        UserInputFieldView(
            label = "Email",
            placeholderText = "example@gmail.com",
            inputTransformation = InputTransformation.byValue { current, proposed ->
                if ("[а-яА-Я]+".toRegex() in proposed) {
                    return@byValue current
                }

                onEmailValueChanged(proposed.toString())
                proposed
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    bottom = 16.dp
                )
        )

        UserInputFieldView(
            label = "Пароль",
            placeholderText = "Введите пароль",
            inputTransformation = InputTransformation.byValue { current, proposed ->
                onPasswordValueChanged(proposed.toString())
                proposed
            },
            outputTransformation = PasswordOutputTransformation,
            modifier = Modifier
                .fillMaxWidth()
        )
    }
}

@Preview
@Composable
fun LoginFormView_Preview() {
    PreviewBox {
        LoginFormView()
    }
}