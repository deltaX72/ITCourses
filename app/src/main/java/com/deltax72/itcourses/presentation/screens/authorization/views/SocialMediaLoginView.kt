package com.deltax72.itcourses.presentation.screens.authorization.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.itcourses.R
import com.deltax72.itcourses.presentation.ui.PreviewBox
import com.deltax72.itcourses.presentation.ui.theme.colors

@Composable
fun SocialMediaLoginView(
    modifier: Modifier = Modifier,
    onVKLoginButtonClicked: () -> Unit = {},
    onOKLoginButtonClicked: () -> Unit = {},
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Button(
            onClick = onVKLoginButtonClicked,
            colors = ButtonColors(
                containerColor = MaterialTheme.colors.blueVK,
                disabledContainerColor = MaterialTheme.colors.blueVK,
                contentColor = MaterialTheme.colors.blueVK,
                disabledContentColor = MaterialTheme.colors.blueVK
            ),
            contentPadding = PaddingValues(),
            modifier = Modifier
                .wrapContentSize()
                .fillMaxWidth()
                .padding(
                    end = 8.dp,
                )
                .weight(1f)
        ) {
            Image(
                painter = painterResource(
                    id = R.drawable.ic_vk
                ),
                contentDescription = "",
                modifier = Modifier
                    .size(
                        width = 50.dp,
                        height = 40.dp
                    )
            )
        }

        Button(
            onClick = onOKLoginButtonClicked,
            colors = ButtonColors(
                containerColor = MaterialTheme.colors.orangeOK,
                disabledContainerColor = MaterialTheme.colors.orangeOK,
                contentColor = MaterialTheme.colors.orangeOK,
                disabledContentColor = MaterialTheme.colors.orangeOK
            ),
            contentPadding = PaddingValues(),
            modifier = Modifier
                .wrapContentSize()
                .fillMaxWidth()
                .padding(
                    start = 8.dp,
                )
                .weight(1f)
        ) {
            Image(
                painter = painterResource(
                    id = R.drawable.ic_ok
                ),
                contentDescription = "",
                modifier = Modifier
                    .size(
                        width = 50.dp,
                        height = 40.dp
                    )
            )
        }
    }
}

@Preview
@Composable
fun SocialMediaLoginView_Preview() {
    PreviewBox {
        SocialMediaLoginView(

        )
    }
}