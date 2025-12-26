package com.deltax72.itcourses.presentation.screens.authorization.views

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.byValue
import androidx.compose.foundation.text.input.maxLength
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.then
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.itcourses.presentation.ui.PreviewBox
import com.deltax72.itcourses.presentation.ui.theme.colors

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
            label = "Пароль",
            placeholderText = "Введите пароль"
        )
    }
}