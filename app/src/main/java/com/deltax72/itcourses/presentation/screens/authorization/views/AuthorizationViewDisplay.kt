package com.deltax72.itcourses.presentation.screens.authorization.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.itcourses.presentation.screens.authorization.states.UserAuthorizationState
import com.deltax72.itcourses.presentation.ui.PreviewBox
import com.deltax72.itcourses.presentation.ui.theme.headline
import com.deltax72.itcourses.presentation.ui.theme.colors

@Composable
fun AuthorizationViewDisplay(
    onEmailValueChanged: (String) -> Unit = {},
    onPasswordValueChanged: (String) -> Unit = {},
    onLoginButtonClicked: () -> Unit = {},
    onVKLoginButtonClicked: () -> Unit = {},
    onOKLoginButtonClicked: () -> Unit = {}
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start,
        modifier = Modifier
            .fillMaxSize()
            .padding(
                horizontal = 16.dp,
                vertical = 16.dp
            )
    ) {
        Text(
            text = "Вход",
            color = MaterialTheme.colors.white,
            style = MaterialTheme.typography.headline,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    bottom = 28.dp
                )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            LoginFormView(
                onEmailValueChanged = onEmailValueChanged,
                onPasswordValueChanged = onPasswordValueChanged,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        bottom = 24.dp
                    )
            )

            LoginButtonView(
                onClick = onLoginButtonClicked,
                modifier = Modifier
                    .wrapContentSize()
                    .fillMaxWidth()
                    .padding(
                        bottom = 16.dp
                    )
            )

            UserActionsView(
                modifier = Modifier
                    .fillMaxWidth()
            )

            HorizontalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colors.stroke,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        vertical = 32.dp
                    )
            )

            SocialMediaLoginView(
                onVKLoginButtonClicked = onVKLoginButtonClicked,
                onOKLoginButtonClicked = onOKLoginButtonClicked,
                modifier = Modifier
                    .wrapContentSize()
                    .fillMaxWidth()
            )
        }
    }
}

@Preview
@Composable
fun AuthorizationViewDisplay_Preview() {
    PreviewBox {
        AuthorizationViewDisplay(

        )
    }
}