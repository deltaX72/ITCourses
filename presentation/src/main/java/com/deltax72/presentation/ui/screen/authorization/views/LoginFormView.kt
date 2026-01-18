package com.deltax72.presentation.ui.screen.authorization.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.byValue
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.presentation.R
import com.deltax72.presentation.util.PreviewBox
import com.deltax72.presentation.util.PasswordOutputTransformation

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
            label = stringResource(R.string.email_label),
            placeholderText = stringResource(R.string.email_placeholder),
            inputTransformation = InputTransformation.byValue { current, proposed ->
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
            label = stringResource(R.string.password_label),
            placeholderText = stringResource(R.string.password_placeholder),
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