package com.deltax72.presentation.ui.screen.authorization.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.presentation.util.PreviewBox
import com.deltax72.presentation.ui.theme.colors

@Composable
fun UserInputFieldView(
    modifier: Modifier = Modifier,
    label: String = "",
    placeholderText: String = "",
    inputTransformation: InputTransformation? = null,
    outputTransformation: OutputTransformation? = null
) {
    val textFieldState = rememberTextFieldState()

    Column(
        modifier = modifier
    ) {
        Text(
            text = label,
            color = MaterialTheme.colors.white,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    bottom = 8.dp
                )
        )

        TextField(
            state = textFieldState,
            inputTransformation = inputTransformation,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colors.lightGray,
                unfocusedContainerColor = MaterialTheme.colors.lightGray,

                focusedTextColor = MaterialTheme.colors.white,

                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Transparent,
            ),
            placeholder = {
                Text(
                    text = placeholderText,
                    color = MaterialTheme.colors.white50,
                    style = MaterialTheme.typography.bodyMedium,
                    overflow = TextOverflow.Visible,
                    modifier = Modifier
                        .fillMaxWidth()
                )
            },
            lineLimits = TextFieldLineLimits.SingleLine,
            contentPadding = PaddingValues(
                vertical = 0.dp,
                horizontal = 16.dp
            ),
            textStyle = MaterialTheme.typography.bodyMedium,
            outputTransformation = outputTransformation,
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp)
                .clip(shape = RoundedCornerShape(30.dp))
        )
    }
}

@Preview
@Composable
fun UserInputFieldView_Preview() {
    PreviewBox {
        UserInputFieldView(
            modifier = Modifier.fillMaxWidth(),
            label = "Email",
            placeholderText = "example@gmail.com"
        )
    }
}