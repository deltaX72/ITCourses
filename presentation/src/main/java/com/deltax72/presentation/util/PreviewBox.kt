package com.deltax72.presentation.util

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.deltax72.presentation.ui.theme.ITCoursesTheme
import com.deltax72.presentation.ui.theme.colors

@Composable
fun PreviewBox(content: @Composable () -> Unit) {
    ITCoursesTheme(darkTheme = true) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colors.dark
        ) {
            content()
        }
    }
}