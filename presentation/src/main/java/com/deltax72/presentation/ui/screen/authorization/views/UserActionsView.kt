package com.deltax72.presentation.ui.screen.authorization.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import com.deltax72.presentation.ui.theme.buttonSmall
import com.deltax72.presentation.ui.theme.colors

@Composable
fun UserActionsView(
    modifier: Modifier = Modifier,
    onRegistrationButtonClicked: () -> Unit = {}
) {
    Column(
        modifier = modifier
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    bottom = 8.dp
                )
        ) {
            Text(
                text = stringResource(R.string.no_account_label),
                color = MaterialTheme.colors.white,
                style = MaterialTheme.typography.buttonSmall
            )

            Text(
                text = stringResource(R.string.registration_button),
                color = MaterialTheme.colors.green,
                style = MaterialTheme.typography.buttonSmall,
                modifier = Modifier
                    .clickable(
                        enabled = false,
                        onClick = onRegistrationButtonClicked
                    )
            )
        }

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.forgot_password_button),
                color = MaterialTheme.colors.green,
                style = MaterialTheme.typography.buttonSmall,
                modifier = Modifier
                    .clickable(
                        enabled = false
                    ) {

                    }
            )
        }
    }
}

@Preview
@Composable
fun UserActionsView_Preview() {
    PreviewBox {
        UserActionsView(

        )
    }
}