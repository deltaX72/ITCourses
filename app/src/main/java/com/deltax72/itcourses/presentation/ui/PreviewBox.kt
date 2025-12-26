package com.deltax72.itcourses.presentation.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.deltax72.itcourses.presentation.ui.theme.ITCoursesTheme
import com.deltax72.itcourses.presentation.ui.theme.colors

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