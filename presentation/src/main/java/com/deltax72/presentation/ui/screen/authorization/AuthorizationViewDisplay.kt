package com.deltax72.presentation.ui.screen.authorization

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.presentation.R
import com.deltax72.presentation.util.PreviewBox
import com.deltax72.presentation.ui.screen.authorization.views.LoginButtonView
import com.deltax72.presentation.ui.screen.authorization.views.LoginFormView
import com.deltax72.presentation.ui.screen.authorization.views.SocialMediaLoginView
import com.deltax72.presentation.ui.screen.authorization.views.UserActionsView
import com.deltax72.presentation.ui.theme.colors
import com.deltax72.presentation.ui.theme.headline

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
            text = stringResource(R.string.login_header),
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