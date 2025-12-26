package com.deltax72.itcourses.presentation.screens.authorization.views

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.itcourses.presentation.ui.PreviewBox
import com.deltax72.itcourses.presentation.ui.theme.button
import com.deltax72.itcourses.presentation.ui.theme.colors

@Composable
fun LoginButtonView(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Button(
        onClick = onClick,
        colors = ButtonColors(
            containerColor = MaterialTheme.colors.green,
            disabledContainerColor = MaterialTheme.colors.green,
            contentColor = MaterialTheme.colors.white,
            disabledContentColor = MaterialTheme.colors.white
        ),
        modifier = modifier
    ) {
        Text(
            text = "Вход",
            style = MaterialTheme.typography.button
        )
    }
}

@Preview
@Composable
fun LoginButtonView_Preview(

) {
    PreviewBox {
        LoginButtonView(
            modifier = Modifier
                .wrapContentSize()
                .fillMaxWidth()
        )
    }
}